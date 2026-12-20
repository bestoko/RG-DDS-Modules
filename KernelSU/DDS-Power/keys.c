// RG DDS arm64. Only claim the dedicated power button when closed or both panels are lit.
typedef unsigned long size_t;
struct event {long sec,usec; unsigned short type,code; int value;};
struct pollfd {int fd;short events,revents;};
extern int open(const char*,int,...), close(int), ioctl(int,unsigned,...), poll(struct pollfd*,unsigned,int);
extern long read(int,void*,size_t);
extern int access(const char*,int), usleep(unsigned), fork(void), execl(const char*,const char*,...),chdir(const char*);
extern int snprintf(char*,size_t,const char*,...), strcmp(const char*,const char*);
extern void _exit(int) __attribute__((noreturn));
extern void *signal(int,void*);
extern int clock_gettime(int,long*);
extern char **environ;
static long ms(void){long t[2];clock_gettime(1,t);return t[0]*1000+t[1]/1000000;}
static int get(const char *path,char *s,int n){
 int f=open(path,0); if(f<0)return 0;
 int r=read(f,s,n-1);close(f);if(r<=0)return 0;s[r]=0;return 1;
}
static int lit(void){
 char a[24],b[24];
 return get("/sys/class/backlight/panel0-backlight/brightness",a,24)&&a[0]!='0'&&
 get("/sys/class/backlight/panel1-backlight/brightness",b,24)&&b[0]!='0';
}
static int device(const char *target){
 char path[128],name[64];
 for(int i=0;i<64;i++){
  snprintf(path,128,"/sys/class/input/event%d/device/name",i);
  if(get(path,name,64)&&!strcmp(name,target)){
   snprintf(path,128,"/dev/input/event%d",i);
   return open(path,02000000|04000);
  }
 }
 return -1;
}
static void trigger(int held,int preview){
 if(fork()==0){
  signal(17,0);
  if(!held&&!preview)execl("/system/bin/input","input","keyevent","26",(char*)0);
  else execl("/system/bin/sh","sh","./service.sh",held?"menu":"short",preview?"preview":"live",(char*)0);
  _exit(1);
 }
}
static int enabled(void){return access("disable",0)&&access("remove",0)&&!access("service.sh",4)&&!access("menu.apk",4);}
extern int dprintf(int,const char*,...);
static int lidstate(int lid){
 unsigned long bits=0;
 if(ioctl(lid,0x8008451bU,&bits)<0)return -1;
 return bits&1;
}
static void status(int closed,int claimed,unsigned blocked){
 int f=open("lid.status",01001|0100,0600);
 if(f>=0){
  dprintf(f,"closed=%d grabbed=%d blocked_down=%u\n",closed,claimed,blocked);
  close(f);
 }
}
static int watch(int preview){
 int fd=device("pmic_pwrkey\n"),lid=device("gpio-keys\n");
 if(fd<0)return 2;
 long startTime=ms(),deadline=0;
 int claimed=0,down=0,last=-3;
 unsigned blocked=0;
 signal(17,(void*)1);
 while(enabled()&&(!preview||ms()-startTime<20000)){
  int closed=lid<0?-1:lidstate(lid);
  if(closed<0&&lid>=0){close(lid);lid=-1;}
  // A press spanning a lid transition must never be replayed.
  if(closed==1&&down)down=3;
  if(!down){
   int want=closed==1||lit();
   if(!want&&claimed){
    close(fd);fd=device("pmic_pwrkey\n");if(fd<0)return 3;
    claimed=0;
   }else if(want&&!claimed){
    unsigned char bits[96];
    if(ioctl(fd,0x80604518U,bits)<0)return 4;
    if(!(bits[14]&16)){
     if(ioctl(fd,0x40044590U,1)<0)return 5;
     claimed=1;
    }
   }
  }
  if(last!=closed*2+claimed){
   status(closed,claimed,blocked);last=closed*2+claimed;
  }
  long wait=down==1?deadline-ms():250;
  if(wait<0)wait=0;
  struct pollfd p[2]={{fd,1,0},{lid,1,0}};
  int ready=poll(p,2,wait);
  if(ready<0||p[0].revents&56)return 6;
  if(p[1].revents){
   struct event events[32];
   if(read(lid,events,sizeof events)<=0){close(lid);lid=-1;}
   continue;
  }
  if(p[0].revents&1){
   struct event e;
   if(read(fd,&e,sizeof e)!=sizeof e)return 7;
   if(!claimed||e.type!=1||e.code!=116)continue;
   if(e.value==1&&!down){
    deadline=ms()+500;
    down=closed==1?3:1;
    if(down==3)status(closed,claimed,++blocked);
   }
   if(!e.value&&down){
    if(down==1&&lidstate(lid)!=1)trigger(ms()>=deadline,preview);
    down=0;
   }
  }
  if(down==1&&ms()>=deadline){
   down=2;if(lidstate(lid)!=1)trigger(1,preview);
  }
  if(down&&ms()>deadline+10000)down=0;
 }
 close(fd);if(lid>=0)close(lid);return 0;
}
void run(long *stack){
 char **args=(char**)(stack+1);
 environ=args+stack[0]+1;
 _exit(watch(stack[0]>1&&!strcmp(args[1],"preview")));
}
__asm__(".global start\nstart: mov x0,sp\nb run");

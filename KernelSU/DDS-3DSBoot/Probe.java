import android.view.*;
import android.graphics.*;
import android.os.SystemClock;
public class Probe {
 static Object call(Object o,String name,Class<?>[] types,Object... args)throws Exception{
  return o.getClass().getMethod(name,types).invoke(o,args);
 }
 static Class<?>[] none={};
 static SurfaceControl[] layers=new SurfaceControl[2];
 static Surface[] surfaces=new Surface[2];
 static int[] widths={1200,960};
 static void init(int i)throws Exception{
  int w=widths[i];
  Object b=SurfaceControl.Builder.class.getConstructor().newInstance();
  call(b,"setName",new Class[]{String.class},"DDSAnmBoot"+i);
  call(b,"setBufferSize",new Class[]{int.class,int.class},w,720);
  layers[i]=(SurfaceControl)call(b,"build",none);
  surfaces[i]=Surface.class.getConstructor(SurfaceControl.class).newInstance(layers[i]);
 }
 static void run(boolean preview)throws Exception{
  ClassLoader loader=(ClassLoader)Class.forName("com.android.internal.os.ClassLoaderFactory").getMethod("createClassLoader",String.class,String.class,String.class,ClassLoader.class,int.class,boolean.class,String.class).invoke(null,"/system/framework/services.jar",null,null,ClassLoader.getSystemClassLoader(),36,true,null);
  java.lang.reflect.Method load=Runtime.class.getDeclaredMethod("loadLibrary0",ClassLoader.class,String.class);
  load.setAccessible(true);
  loader.loadClass("com.android.server.display.DisplayControl");
  load.invoke(Runtime.getRuntime(),loader,"android_servers");
  Class<?> dc=Class.forName("com.android.server.display.DisplayControl",true,loader);
  long bottom=4630947136022936452L;
  long[] ids=(long[])dc.getMethod("getPhysicalDisplayIds").invoke(null);
  System.out.println(java.util.Arrays.toString(ids));
  if(ids.length!=2 || !java.util.Arrays.stream(ids).anyMatch(v->v==bottom)
     || !java.util.Arrays.stream(ids).anyMatch(v->v==4630947208275769219L))return;
  Object token=dc.getMethod("getPhysicalDisplayToken",long.class).invoke(null,bottom);
  if(token==null)return;
  int[] stacks={0,2};
  SurfaceControl.Transaction t=new SurfaceControl.Transaction();
  Class<?> binder=android.os.IBinder.class;
  call(t,"setDisplayLayerStack",new Class[]{binder,int.class},token,2);
  Rect r=new Rect(0,0,960,720);
  call(t,"setDisplayProjection",new Class[]{binder,int.class,Rect.class,Rect.class},token,1,r,r);
  if(preview){System.out.println("dry run ok");t.close();return;}
  if(!running() || SystemClock.elapsedRealtime()>15000)return;
  Bitmap[] top=new Bitmap[135], lower=new Bitmap[17];
  try(java.io.DataInputStream in=new java.io.DataInputStream(new java.util.zip.GZIPInputStream(
      new java.io.FileInputStream("frames.gz"),65536))){
   byte[] pixels=new byte[400*240*4];
   for(int j=0;j<135;j++){
    top[j]=readFrame(in,pixels,400);
    if(j<17)lower[j]=readFrame(in,pixels,320);
   }
   if(in.read()!=-1)throw new java.io.IOException("frame count");
  }
  Paint p=new Paint(Paint.FILTER_BITMAP_FLAG);
  for(int i=0;i<2;i++){
   init(i);
   call(t,"setLayerStack",new Class[]{SurfaceControl.class,int.class},layers[i],stacks[i]);
   t.setLayer(layers[i],Integer.MAX_VALUE-10);
   t.setVisibility(layers[i],true);
  }
  long start=SystemClock.elapsedRealtime();
  int n=0,lastBottom=-1,previous=-1;
  while(SystemClock.elapsedRealtime()-start< (preview?3500:14500)){
   if(!preview && (!running() || "1".equals(Class.forName("android.os.SystemProperties").getMethod("get",String.class).invoke(null,"service.bootanim.exit"))))break;
   // 60 Hz entrance, 18 wave cycles, natural decay, static handoff.
   int tick=(int)((SystemClock.elapsedRealtime()-start)*60/1000);
   if(tick>previous+3 && previous<60){tick=previous+1;start=SystemClock.elapsedRealtime()-tick*1000L/60;}
   previous=tick;
   int idx=tick<60?tick:tick<600?60+(tick-60)%30:Math.min(134,90+tick-600);
   for(int i=0;i<2;i++){
    if(i==1 && lastBottom==16)continue;
    Canvas c=surfaces[i].lockCanvas(null);
    Bitmap image=i==0?top[idx]:lower[Math.min(idx,16)];
    c.drawBitmap(image,null,new Rect(0,0,widths[i],720),p);
    surfaces[i].unlockCanvasAndPost(c);
    if(i==1)lastBottom=Math.min(idx,16);
   }
   if(n==0){t.apply();start=SystemClock.elapsedRealtime();}
   if(n%30==0)System.out.println("frame="+idx+" posted="+n+" uptime="+SystemClock.elapsedRealtime());
   n++;
   long wait=start+((tick+1)*1000L+59)/60-SystemClock.elapsedRealtime();
   if(wait>0)Thread.sleep(wait);
  }
  System.out.println("done "+n);
 }
 static Bitmap readFrame(java.io.DataInputStream in,byte[] data,int w)throws Exception{
  in.readFully(data,0,w*240*4);
  Bitmap b=Bitmap.createBitmap(w,240,Bitmap.Config.ARGB_8888);
  b.copyPixelsFromBuffer(java.nio.ByteBuffer.wrap(data));
  return b;
 }
 static boolean running()throws Exception{
  return "running".equals(Class.forName("android.os.SystemProperties").getMethod("get",String.class).invoke(null,"init.svc.bootanim"));
 }
 public static void main(String[] a)throws Exception{
  try{run(a.length>0);}catch(Throwable e){e.printStackTrace(System.out);throw e;}finally{
   for(Surface s:surfaces)if(s!=null)s.release();
   for(SurfaceControl l:layers)if(l!=null)l.release();
   // Skip crashing libandroid_servers static destructors after releasing surfaces.
   System.out.println("released");System.out.flush();
   android.os.Process.killProcess(android.os.Process.myPid());
  }
 }
}

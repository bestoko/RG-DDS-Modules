package io.github.bestoko.dds.power;
import android.app.*;
import android.content.*;
import android.view.*;
import android.os.*;
import android.graphics.*;
import android.hardware.display.DisplayManager;
import java.io.*;

public class Menu extends Activity {
 Panel upper,lower;
 static Menu active;
 public static class Bottom extends Activity {
  Menu owner;
  public void onCreate(Bundle b){
   super.onCreate(b);
   owner=active;
   if(owner==null||getDisplay().getDisplayId()==0){finish();return;}
   owner.bottom=this;
   owner.lower=owner.new Panel(this,false);
   setContentView(owner.lower);
   owner.lower.setFocusableInTouchMode(true);owner.lower.requestFocus();
   setup(getWindow());
  }
  public boolean dispatchKeyEvent(KeyEvent e){return (owner!=null&&owner.handle(e))||super.dispatchKeyEvent(e);}
  public boolean dispatchGenericMotionEvent(MotionEvent e){return (owner!=null&&owner.stick(e))||super.dispatchGenericMotionEvent(e);}
  public void onBackPressed(){if(owner!=null)owner.onBackPressed();else finish();}
  public void onStop(){super.onStop();if(owner!=null)owner.finish();finish();}
 }
 public static class Remote extends Activity {
  final Handler handler=new Handler(Looper.getMainLooper());
  volatile long readAt;
  FileObserver observer;
  String nonce;
  int seq,stick;
  final java.util.ArrayDeque<String> events=new java.util.ArrayDeque<>();
  final Runnable check=new Runnable(){public void run(){
   if(SystemClock.elapsedRealtime()-readAt>1800)finish();
   else handler.postDelayed(this,500);
  }};
  public void onNewIntent(Intent i){super.onNewIntent(i);start(i);}
  void start(Intent i){
   nonce=i.getStringExtra("nonce");seq=0;events.clear();
   readAt=SystemClock.elapsedRealtime();
  }
  public void onCreate(Bundle b){
   super.onCreate(b);start(getIntent());
   if(getDisplay().getDisplayId()==0||nonce==null){finish();return;}
   try{new File(getFilesDir(),"remote").createNewFile();}catch(IOException e){finish();return;}
   observer=new FileObserver(getFilesDir(),FileObserver.OPEN){
    public void onEvent(int event,String path){if("remote".equals(path))readAt=SystemClock.elapsedRealtime();}
   };
   observer.startWatching();handler.postDelayed(check,500);
   boolean zh="zh".equals(getResources().getConfiguration().getLocales().get(0).getLanguage());
   android.widget.LinearLayout box=new android.widget.LinearLayout(this);
   box.setOrientation(1);box.setGravity(Gravity.CENTER);box.setBackgroundColor(0xff171b2c);
   for(String line:new String[]{"DDS Power",zh?"方向键 / 摇杆　移动":"D-pad / Stick    Move",zh?"A　选择":"A    Select",zh?"双按 B / X　退出":"B twice / X    Exit"}){
    android.widget.TextView v=new android.widget.TextView(this);
    v.setGravity(Gravity.CENTER);v.setText(line);v.setTextSize(line.startsWith("DDS")?30:20);v.setTextColor(line.startsWith("DDS")?0xff9beadf:0xfffafbff);
    v.setPadding(0,18,0,18);box.addView(v);
   }
   setContentView(box);setup(getWindow());
  }
  public void onStop(){super.onStop();finish();}
  public void onDestroy(){handler.removeCallbacksAndMessages(null);if(observer!=null)observer.stopWatching();super.onDestroy();}
  void key(String name){
   events.add(nonce+" "+(++seq)+" "+name);if(events.size()>16)events.removeFirst();
   File tmp=new File(getFilesDir(),"remote.tmp");
   try(FileOutputStream out=new FileOutputStream(tmp)){out.write(String.join("\n",events).getBytes("UTF-8"));}
   catch(IOException e){finish();return;}
   if(!tmp.renameTo(new File(getFilesDir(),"remote")))finish();
  }
 @Override public boolean dispatchGenericMotionEvent(MotionEvent e){
  if(!e.isFromSource(InputDevice.SOURCE_CLASS_JOYSTICK))return super.dispatchGenericMotionEvent(e);
  float x=e.getAxisValue(0),y=e.getAxisValue(1);
  int d=Math.max(Math.abs(x),Math.abs(y))<.6f?0:Math.abs(x)>Math.abs(y)?(x>0?1:2):(y>0?3:4);
  if(d!=stick&&d!=0)key(new String[]{"","Right","Left","Down","Up"}[d]);
  stick=d;return true;
 }
 @Override public void onBackPressed(){key("B");}
 @Override public boolean dispatchKeyEvent(KeyEvent e){
  int k=e.getKeyCode();
  String name;
  if(k==KeyEvent.KEYCODE_BUTTON_B||k==KeyEvent.KEYCODE_BACK)name="B";
  else if(k==KeyEvent.KEYCODE_BUTTON_X)name="X";
  else if(k==KeyEvent.KEYCODE_BUTTON_A)name="A";
  else if(k>=19&&k<=22){
   if(e.getAction()==0)key(new String[]{"Up","Down","Left","Right"}[k-19]);
   return true;
  }else return super.dispatchKeyEvent(e);
  if(e.getAction()==KeyEvent.ACTION_UP&&!e.isCanceled())key(name);
  return true;
 }

 }
 Bottom bottom;
 int page,index,focus=0;
 String token;
 boolean en,preview;
 String tr(String zh,String english){return en?english:zh;}
 long backUntil;
 String[][] labels={{"休眠","关机","重启","高级重启"},{"恢复模式","引导模式","用户空间快启","紧急下载"},{"取消","确认"}};
 String[][] info={{"休眠　熄灭屏幕，按电源键唤醒。","关机　关闭设备，长按电源键开机。","重启　关闭应用并重新启动系统。","高级重启　选择其他启动模式。"},
 {"恢复模式（Recovery）用于维护系统。","引导模式（Bootloader / Fastboot）用于刷机。","用户空间快启（Fastbootd）用于管理分区。","紧急下载（9008 / EDL）用于高通设备救援。"}};
 String[] targets={"","关机","重新启动系统","","恢复模式（Recovery）","引导模式（Fastboot）","用户空间快启（Fastbootd）","紧急下载模式（9008 / EDL）"};
 Handler h=new Handler(Looper.getMainLooper());
 public void onCreate(Bundle b){
  super.onCreate(b);
  en=!"zh".equals(getResources().getConfiguration().getLocales().get(0).getLanguage());
  preview=getIntent().getBooleanExtra("preview",false);
  if(en){
   labels=new String[][]{{"Sleep","Power off","Restart","Advanced restart"},{"Recovery","Bootloader","Fastbootd","Emergency (EDL)"},{"Cancel","Confirm"}};
   info=new String[][]{{"Sleep turns off both screens. Press Power to wake.","Power off shuts down the device.","Restart closes apps and boots Android again.","Advanced restart opens more boot options."},
    {"Recovery opens maintenance tools.","Bootloader opens Fastboot mode.","Fastbootd manages dynamic partitions.","EDL (9008) is for emergency recovery."}};
   targets=new String[]{"","power off","restart Android","","enter Recovery","enter Fastboot","enter Fastbootd","enter EDL (9008)"};
  }
  token=getIntent().getStringExtra("session");
  Display d=null;
  for(Display x:getSystemService(DisplayManager.class).getDisplays())
   if(x.getDisplayId()!=0 && x.getName().contains("HDMI") && x.getState()==Display.STATE_ON){d=x;break;}
  if(d==null){finish();return;}
  active=this;
  upper=new Panel(this,true);
  setContentView(upper);
  setup(getWindow());
  ActivityOptions opts=ActivityOptions.makeBasic().setLaunchDisplayId(d.getDisplayId());
  startActivity(new Intent(this,Bottom.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),opts.toBundle());
  h.postDelayed(this::finish,1000L*getIntent().getIntExtra("timeout",45));
 }
 static void setup(Window w){
   w.setDecorFitsSystemWindows(false);
   w.getInsetsController().hide(WindowInsets.Type.systemBars());
   w.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
 }
 boolean sent;
 public void onStop(){super.onStop();if(!sent)send(-1);finish();}
 public void onDestroy(){h.removeCallbacksAndMessages(null);if(active==this)active=null;if(bottom!=null)bottom.finish();super.onDestroy();}
 void refresh(){upper.invalidate();if(lower!=null)lower.invalidate();}
 void go(int n){int from=page;page=n;focus=n==2?1:from==2?index%4:from==1?3:0;refresh();}
 public void onBackPressed(){if(page==0)finish();else go(page==2 && index>=4?1:0);}
 void choose(int i){backUntil=0;
  if(i==labels[page].length){onBackPressed();return;}
  if(page==2){
   if(i==0)onBackPressed();else send(index);
  }else if(page==0 && i==3)go(1);
  else if(page==0 && i==0)send(0);
  else{index=page*4+i;go(2);}
 }
 void send(int id){
  if(sent || (id>=0 && (isFinishing() || getSystemService(KeyguardManager.class).isKeyguardLocked())))return;
  sent=true;
  if(!preview && token!=null && token.matches("[0-9a-f-]{36}")){
   try(FileOutputStream f=openFileOutput("choice",MODE_PRIVATE)){
    f.write((token+" "+id+"\n").getBytes());
   }catch(IOException e){android.util.Log.e("DDSPower","无法提交操作",e);}
  }
  finish();
 }
 int direction,armed=-1;
 long next;
 void move(int delta){
  backUntil=0;int count=labels[page].length+1;
  focus=(focus+count+delta)%count;refresh();
 }
 boolean stick(MotionEvent e){
  if(!e.isFromSource(InputDevice.SOURCE_CLASS_JOYSTICK))return false;
  float v=0;
  for(int axis:new int[]{16,15,1,0,14,11}){
   float f=e.getAxisValue(axis);if(Math.abs(f)>Math.abs(v))v=f;
  }
  if(Math.abs(v)<.32f)direction=0;
  else if(Math.abs(v)>.62f){
   int d=v>0?1:-1;
   if(d!=direction){move(d);direction=d;}
  }
  return true;
 }
 public boolean dispatchGenericMotionEvent(MotionEvent e){return stick(e)||super.dispatchGenericMotionEvent(e);}
 public boolean dispatchKeyEvent(KeyEvent e){return handle(e)||super.dispatchKeyEvent(e);}
 boolean handle(KeyEvent e){
  int k=e.getKeyCode();
  if(k==99){if(e.getAction()==1&&!e.isCanceled())finish();return true;}
  if(k==4||k==97||k==96||k==23||k==66){
   if(e.getAction()==0&&e.getRepeatCount()==0)armed=k;
   if(e.getAction()==1&&armed==k){
    armed=-1;
    if(!e.isCanceled()){
     if(k==4||k==97){
      if(page!=0)onBackPressed();
      else if(SystemClock.uptimeMillis()<backUntil)finish();
      else{backUntil=SystemClock.uptimeMillis()+2000;refresh();h.postDelayed(()->{if(!isFinishing())refresh();},2050);}
     }

     else if(focus>=0)choose(focus);
    }
   }
   return true;
  }
  if(k>=19&&k<=22){
   if(e.getAction()==0&&(e.getRepeatCount()==0||SystemClock.uptimeMillis()>=next)){
    next=SystemClock.uptimeMillis()+150;move(k==19||k==21?-1:1);
   }
   return true;
  }
  return false;
 } class Panel extends View{
  boolean top;
  Paint p=new Paint(3);
  RectF[] hits=new RectF[5];
  int down=-1;
  Panel(Context c,boolean t){super(c);top=t;setFilterTouchesWhenObscured(true);}
  void gradient(Canvas c,RectF r,float radius,int...colors){
   p.reset();p.setAntiAlias(true);
   p.setShader(new LinearGradient(0,r.top,0,r.bottom,colors,null,Shader.TileMode.CLAMP));
   c.drawRoundRect(r,radius,radius,p);p.setShader(null);
  }
  void text(Canvas c,String s,float x,float y,float size,boolean left,boolean white){
   p.reset();p.setAntiAlias(true);p.setTextSize(size);
   p.setTextAlign(left?Paint.Align.LEFT:Paint.Align.CENTER);
   p.setColor(white?0xfffdfcf6:0xff464657);
   if(white){p.setFakeBoldText(true);p.setShadowLayer(4,1,3,0x990e1026);}
   c.drawText(s,x,y-(p.ascent()+p.descent())/2,p);
  }
  void icon(Canvas c,int id,float x,float y){
   c.save();c.translate(x,y);
   p.reset();p.setAntiAlias(true);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(4);p.setStrokeCap(Paint.Cap.ROUND);p.setColor(0xff505367);
   c.drawRoundRect(-25,-25,25,25,6,6,p);
   if(id==1){c.drawArc(-14,-13,14,15,-53,286,false,p);c.drawLine(0,-16,0,0,p);}
   else if(id==0){Path a=new Path();a.moveTo(-3,-15);a.cubicTo(-24,-10,-15,25,15,10);a.cubicTo(0,11,-6,0,-3,-15);c.drawPath(a,p);}
   else if(id==2){c.drawArc(-14,-14,14,14,-45,284,false,p);c.drawLine(10,-10,10,-17,p);c.drawLine(10,-10,2,-10,p);}
   else if(id==3){for(int j=-11;j<=11;j+=11)c.drawCircle(j,0,1,p);}
   else{c.drawLine(0,-14,0,9,p);c.drawLine(-10,0,0,10,p);c.drawLine(10,0,0,10,p);c.drawLine(-12,16,12,16,p);}
   c.restore();
  }
  protected void onDraw(Canvas c){
   int w=top?1200:960;
   c.scale(getWidth()/(float)w,getHeight()/720f);
   gradient(c,new RectF(0,0,w,720),0,0xff353851,0xff646888,0xff444963);
   p.setColor(0x20071028);for(int y=0;y<720;y+=4)c.drawRect(0,y,w,y+1,p);
   int line=top?522:605;
   gradient(c,new RectF(22,line,w-22,line+3),0,0xffffffff,0x99ffffff);
   if(top){
    text(c,(en?new String[]{"Power menu","Advanced restart","Confirm action"}:new String[]{"请选择电源操作","高级重启","请确认操作"})[page],600,85,62,false,true);
    if(page<2)for(int i=0;i<4;i++)text(c,"·  "+info[page][i],en?86:page==0?200:105,200+i*84,en?34:page==0?43:39,true,true);
    else{
     text(c,en?"Do you want to "+targets[index]+"?":(index>=4?"要进入":"要")+targets[index]+"吗？",600,245,47,false,true);
     text(c,index==7?tr("屏幕可能持续黑屏，退出可能需要电脑和专用工具。","EDL may need a PC to recover a black screen."):tr("未保存的进度可能会丢失。","Unsaved progress may be lost."),600,370,39,false,true);
    }
    text(c,preview?tr("预览模式 · 不执行电源操作","Preview only · No power actions"):page==0?tr("关机或重启前，请先保存进度。","Save your work before powering off or restarting."):page==1?tr("部分设备可能不支持这些模式。","Some boot modes may be unavailable."):tr("选择「取消」可返回上一页。","Select Cancel to go back."),600,580,35,false,true);
    text(c,SystemClock.uptimeMillis()<backUntil?tr("再按一次 B 退出","Press B again to exit"):tr("方向键 / 摇杆 移动    A 选择    B 返回    X 退出","D-pad / Stick   Move      A   Select      B   Back      X   Exit"),600,661,29,false,true);
    return;
   }
   int n=labels[page].length;
   for(int i=0;i<n;i++){
    int y=300+(2*i-n+1)*70;
    RectF r=hits[i]=new RectF(167,y-53,793,y+53);
    if(focus==i){p.setColor(0xff77efe6);c.drawRoundRect(160,y-60,800,y+60,32,32,p);}
    p.setColor(0x880f142a);c.drawRoundRect(167,y-46,793,y+62,26,26,p);
    gradient(c,r,26,0xffffffff,0xffefeff7,0xffcecfdf);
    gradient(c,new RectF(170,y-50,790,y+47),23,0xffffffff,0xfff9f9ff,0xffe6e6f1);
    String s=labels[page][i];
    if(page!=2)icon(c,page*4+i,en?235:480-s.length()*23-38,y);
    else{
     p.setColor(0xff505367);c.drawCircle(en?342:396,y,26,p);
     text(c,i==0?"B":"A",en?342:396,y,37,false,true);
    }
    text(c,s,518,y,en?40:46,false,false);
   }
   hits[n]=new RectF(0,605,960,720);
   if(focus==n){p.setColor(0x558affff);c.drawRect(hits[n],p);}
   text(c,page==0?tr("返回原画面","Exit"):tr("返回上一页","Back"),511,660,44,false,true);
   Path home=new Path();
   home.setFillType(Path.FillType.EVEN_ODD);
   home.moveTo(361,637);home.lineTo(386,659);home.lineTo(380,659);
   home.lineTo(380,681);home.lineTo(342,681);home.lineTo(342,659);
   home.lineTo(336,659);home.close();
   home.addRect(354,660,368,674,Path.Direction.CW);
   c.drawPath(home,p);
  }
  public boolean onTouchEvent(MotionEvent e){
   if(top)return true;
   int i=labels[page].length;
   while(i>=0&&(hits[i]==null||!hits[i].contains(e.getX()*960/getWidth(),e.getY()*720/getHeight())))i--;
   switch(e.getActionMasked()){
    case 0:down=focus=i;refresh();break;
    case 1:int old=down;down=-1;refresh();if(i>=0&&old==i)choose(i);break;
    case 2:if(i==down)break;
    default:down=-1;focus=0;refresh();
   }
   return true;
  }
 }
}

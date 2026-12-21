package io.github.bestoko.dds.color;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.view.*;
import android.webkit.*;
import java.io.*;
public class Panel extends Activity {
 WebView w;
 android.os.FileObserver watch;
 volatile long lastRead;
 final Runnable check=new Runnable(){
  public void run(){
   if(isFinishing()||isDestroyed())return;
   if(android.os.SystemClock.elapsedRealtime()-lastRead>5000)finish();
   else w.postDelayed(this,1000);
  }
 };
 public void onDestroy(){
  if(watch!=null)watch.stopWatching();
  if(w!=null)w.removeCallbacks(check);
  super.onDestroy();
 }
 public void onCreate(Bundle b){
  super.onCreate(b);
  getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

  onNewIntent(getIntent());
 }
 public void onNewIntent(Intent i){
  super.onNewIntent(i);
  String token=i.getStringExtra("token"),rgb=i.getStringExtra("rgb");
  if(token==null||!token.matches("[0-9a-f]{32}")||rgb==null||!rgb.matches("[0-9,]{7,15}")){finish();return;}
  if(w!=null){w.removeCallbacks(check);w.destroy();}
  lastRead=android.os.SystemClock.elapsedRealtime();
  if(watch==null){
   try{new File(getFilesDir(),"event").createNewFile();}catch(IOException e){finish();return;}
   watch=new android.os.FileObserver(getFilesDir(),android.os.FileObserver.OPEN){
    public void onEvent(int event,String path){
     if("event".equals(path))lastRead=android.os.SystemClock.elapsedRealtime();
    }
   };
   watch.startWatching();
  }
  w=new WebView(this);w.postDelayed(check,1000);
  setContentView(w);getWindow().getInsetsController().hide(WindowInsets.Type.systemBars());
  w.getSettings().setJavaScriptEnabled(true);
  w.getSettings().setBlockNetworkLoads(true);
  w.addJavascriptInterface(new Object(){
   int seq; java.util.ArrayDeque<String> events=new java.util.ArrayDeque<>();
   @JavascriptInterface public void send(String msg)throws Exception{
    if(!msg.matches("(apply|save|chart|help|exit|restore|zh|en) [0-9 ]{7,15} [012] [01]"))return;
    events.add(token+" "+(++seq)+" "+msg);if(events.size()>12)events.removeFirst();
    File t=new File(getFilesDir(),"tmp");
    try(FileOutputStream f=new FileOutputStream(t)){f.write(String.join("\n",events).getBytes("UTF-8"));}
    if(!t.renameTo(new File(getFilesDir(),"event")))throw new IOException();
    if(msg.startsWith("exit "))runOnUiThread(Panel.this::finish);
   }
  },"Panel");
  String lang="en".equals(i.getStringExtra("lang"))?"en":"zh";
  int chart="1".equals(i.getStringExtra("chart"))?1:0;
  String tone=i.getStringExtra("tone");
  if(tone==null||!tone.matches("[012]"))tone="2";
  int gamut="1".equals(i.getStringExtra("gamut"))?1:0;
  w.loadUrl("file:///android_asset/index.html?gamut="+gamut+"&tone="+tone+"&lang="+lang+"&chart="+chart+"#"+rgb);
 }
 private void key(String name){if(w!=null)w.evaluateJavascript("pad('"+name+"')",null);}
 int stick;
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
  else if(k==KeyEvent.KEYCODE_BUTTON_Y)name="Y";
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

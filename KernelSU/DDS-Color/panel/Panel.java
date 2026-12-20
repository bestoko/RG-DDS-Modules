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
    if(!msg.matches("(apply|save|chart|exit|restore) [0-9 ]{7,15}"))return;
    events.add(token+" "+(++seq)+" "+msg);if(events.size()>12)events.removeFirst();
    File t=new File(getFilesDir(),"tmp");
    try(FileOutputStream f=new FileOutputStream(t)){f.write(String.join("\n",events).getBytes("UTF-8"));}
    if(!t.renameTo(new File(getFilesDir(),"event")))throw new IOException();
    if(msg.startsWith("exit "))runOnUiThread(Panel.this::finish);
   }
  },"Panel");
  w.loadUrl("file:///android_asset/index.html#"+rgb);
 }
 private void key(String name){if(w!=null)w.evaluateJavascript("exitKey('"+name+"')",null);}
 @Override public void onBackPressed(){key("B");}
 @Override public boolean dispatchKeyEvent(KeyEvent e){
  int k=e.getKeyCode();
  String name;
  if(k==KeyEvent.KEYCODE_BUTTON_B||k==KeyEvent.KEYCODE_BACK)name="B";
  else if(k==KeyEvent.KEYCODE_BUTTON_X)name="X";
  else if(k==KeyEvent.KEYCODE_BUTTON_A)name="A";
  else return super.dispatchKeyEvent(e);
  if(e.getAction()==KeyEvent.ACTION_UP&&!e.isCanceled())key(name);
  return true;
 }
}

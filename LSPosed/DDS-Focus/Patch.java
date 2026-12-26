package io.github.bestoko.dds.focus;

import android.app.*;
import android.content.ComponentName;
import android.content.Context;
import android.os.*;
import android.util.Log;
import de.robv.android.xposed.*;
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam;

public final class Patch implements IXposedHookLoadPackage {
    private static final String TAG="DDS-Focus";
    private static final String PKG="com.anbernic.control";
    private static int generation;
    private static Snapshot saved;

    private static final class Snapshot {
        int focused=-1, upper=-1, lower=-1;
        ComponentName top, bottom;
        Object atm;
        Class<?> api;
        Snapshot(Context ctx) throws Exception {
            api=Class.forName("android.app.IActivityTaskManager");
            atm=Class.forName("android.app.ActivityTaskManager").getMethod("getService").invoke(null);
            Object root=api.getMethod("getFocusedRootTaskInfo").invoke(atm);
            focused=root.getClass().getField("displayId").getInt(root);
            for(ActivityManager.RunningTaskInfo t:ctx.getSystemService(ActivityManager.class).getRunningTasks(64)){
                int display=t.getClass().getField("displayId").getInt(t);
                if(display==0 && upper<0){ upper=t.taskId; top=t.topActivity; }
                if(display==2 && lower<0){ lower=t.taskId; bottom=t.topActivity; }
                if(upper>=0 && lower>=0) break;
            }
            Log.i(TAG,"focusedDisplay="+focused+" upper="+upper+" lower="+lower);
        }
        void restore(Context ctx) throws Exception {
            if(!ctx.getSystemService(PowerManager.class).isInteractive() ||
                ctx.getSystemService(KeyguardManager.class).isKeyguardLocked()) return;
            Snapshot now=new Snapshot(ctx);
            if(now.focused!=2 || now.upper!=upper || now.lower!=lower ||
                !top.equals(now.top) || !bottom.equals(now.bottom)) return;
            api.getMethod("setFocusedTask",int.class).invoke(atm,upper);
            Log.i(TAG,"restored task "+upper);
        }
    }
    public void handleLoadPackage(LoadPackageParam p) {
        if(!PKG.equals(p.packageName)||!PKG.equals(p.processName)) return;
        try {
            Class<?> cls=p.classLoader.loadClass(PKG+".service.overlay.ComposeOverlayWindow");
            XposedHelpers.findAndHookMethod(cls,"show",new XC_MethodHook(){
                protected void beforeHookedMethod(MethodHookParam param){
                    try {
                        Object w=param.thisObject;
                        if((int)XposedHelpers.callMethod(w,"getDisplayId")!=2) return;
                        generation++;
                        saved=null;
                        Snapshot s=new Snapshot((Context)XposedHelpers.getObjectField(w,"service"));
                        if(s.focused==0 && s.top!=null && s.bottom!=null) saved=s;
                    } catch(Throwable e){ Log.w(TAG,"capture",e); }
                }
            });
            XposedHelpers.findAndHookMethod(cls,"hide",boolean.class,new XC_MethodHook(){
                protected void afterHookedMethod(MethodHookParam param){
                    try {
                        Object w=param.thisObject;
                        if((int)XposedHelpers.callMethod(w,"getDisplayId")!=2) return;
                        Snapshot s=saved;
                        saved=null;
                        if(s==null || param.hasThrowable()) return;
                        int ticket=generation;
                        Context ctx=(Context)XposedHelpers.getObjectField(w,"service");
                        new Handler(Looper.getMainLooper()).post(()->{
                            try {
                                if(ticket==generation && !(boolean)XposedHelpers.callMethod(w,"isShowing")) s.restore(ctx);
                            } catch(Throwable e){ Log.w(TAG,"restore",e); }
                        });
                    } catch(Throwable e){ Log.w(TAG,"hide",e); }
                }
            });
            Log.i(TAG,"ready uid="+android.os.Process.myUid());
        } catch(Throwable e){ Log.w(TAG,"unsupported overlay",e); }
    }
}

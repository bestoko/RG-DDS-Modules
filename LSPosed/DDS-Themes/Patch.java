package io.github.bestoko.dds.themes;

import android.app.Application;
import android.graphics.*;
import android.content.Context;
import android.content.pm.PackageInfo;
import java.lang.reflect.*;
import de.robv.android.xposed.*;
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam;

public final class Patch implements IXposedHookLoadPackage {
    private static final String TARGET = "com.anbernic.control";
    // Cache an independent opaque surface for each physical display size.
    private static final android.util.LruCache<Long, Bitmap> backgrounds=new android.util.LruCache<>(2);
    private static Bitmap background(int w,int h) {
        long key=((long)w<<32)|h;
        Bitmap b=backgrounds.get(key);
        if(b!=null) return b;
        b=Bitmap.createBitmap(w,h,Bitmap.Config.ARGB_8888);
        Canvas c=new Canvas(b);
        Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);
        p.setShader(new LinearGradient(0,0,w,h,new int[]{0xff3b3913,0xff101519,0xff092e36},null,Shader.TileMode.CLAMP));
        c.drawPaint(p);
        p.setShader(null);
        p.setColor(0x242fb6be);
        for(int i=0;i<w;i+=32)c.drawLine(i,0,i,h,p);
        for(int i=0;i<h;i+=32)c.drawLine(0,i,w,i,p);
        p.setStyle(Paint.Style.STROKE);
        for(int i=0;i<9;i++){
            int x=100+i*16;
            p.setStrokeWidth(i==2?3:1);
            p.setColor(i==2?0xbaffef00:0x6096a047);
            Path line=new Path();
            line.moveTo(x,0); line.lineTo(x,42); line.lineTo(x+92,134);
            line.lineTo(x+92,360); line.lineTo(x+20,432); line.lineTo(x+20,h);
            c.drawPath(line,p);
            p.setColor(i==2?0xac00edff:0x5500b3bb);
            c.save();c.rotate(180,w/2f,h/2f);c.drawPath(line,p);c.restore();
        }
        p.setStrokeWidth(5);
        for(int j=0;j<9;j++){
            p.setColor(0xffffee00);c.drawLine(110+j*10,42,117+j*10,30,p);
            p.setColor(0xff00e8ef);c.drawLine(w-110-j*10,h-42,w-117-j*10,h-30,p);
        }
        backgrounds.put(key,b);
        return b;
    }
    private static volatile boolean active;

    private static final java.util.WeakHashMap<android.view.View,Boolean> views=new java.util.WeakHashMap<>();
    private static android.content.SharedPreferences.OnSharedPreferenceChangeListener listener;
    private static void themes(Context ctx,ClassLoader loader) throws ClassNotFoundException {
        android.content.SharedPreferences prefs=ctx.getSharedPreferences("anbernic_settings",0);
        active=prefs.getInt("theme_mode",2)==2;
        XposedHelpers.findAndHookMethod("kb.s",loader,"V",loader.loadClass("u0.k"),int.class,new XC_MethodHook(){
            protected void afterHookedMethod(MethodHookParam p){
                switch((int)p.args[1]){
                    case 0x7f120319: p.setResult("原厂明亮"); break;
                    case 0x7f120316: p.setResult("原厂暗黑"); break;
                    case 0x7f12031c: p.setResult("赛博朋克"); break;
                }
            }
        });
        XposedHelpers.findAndHookMethod("j2.y0",loader,"setContent",loader.loadClass("v8.p"),new XC_MethodHook(){
            protected void afterHookedMethod(MethodHookParam p){
                views.put((android.view.View)p.thisObject,true);
            }
        });
        listener=(sp,key)->{
            if(!"theme_mode".equals(key)) return;
            boolean next=sp.getInt(key,2)==2;
            if(active==next) return;
            active=next;
            // Recompose both windows outside the click callback to drop cached brushes.
            new android.os.Handler(android.os.Looper.getMainLooper()).post(()->{
                for(android.view.View v:new java.util.ArrayList<>(views.keySet())){
                    if(v==null || !v.isAttachedToWindow()) continue;
                    try {
                        XposedHelpers.callMethod(v,"e");
                        XposedHelpers.callMethod(v,"d");
                    }catch(Throwable ex){XposedBridge.log(ex);}
                }
            });
        };
        prefs.registerOnSharedPreferenceChangeListener(listener);
    }
    public void handleLoadPackage(LoadPackageParam p) {
        if (!TARGET.equals(p.packageName) || !TARGET.equals(p.processName)) return;
        XposedHelpers.findAndHookMethod(Application.class, "attach", Context.class,
            new XC_MethodHook() {
                protected void afterHookedMethod(MethodHookParam param) throws Throwable {
                    Context ctx = (Context)param.args[0];
                    PackageInfo info = ctx.getPackageManager().getPackageInfo(TARGET, 0);
                    if (info.getLongVersionCode()!=41 || !"1.0.41_261211".equals(info.versionName)) return;
                    install(ctx.getClassLoader());
                    themes(ctx,ctx.getClassLoader());
                }
            });
    }

    private static void install(ClassLoader loader) throws Exception {
        Class<?> scope = loader.loadClass("i2.h0");
        Class<?> draw = loader.loadClass("t1.d");
        Class<?> panel = loader.loadClass("r6.f");
        Method content = scope.getDeclaredMethod("c");
        Method size = scope.getDeclaredMethod("a");
        Method density = scope.getDeclaredMethod("b");
        Method rect = draw.getDeclaredMethod("S0", draw, long.class, long.class,
                long.class, long.class, int.class);
        Field tint = panel.getDeclaredField("k");
        Method invoke = loader.loadClass("v8.l").getDeclaredMethod("invoke", Object.class);
        for (AccessibleObject member : new AccessibleObject[]{content,size,density,rect,tint,invoke})
            member.setAccessible(true);

        XC_MethodHook flat = new XC_MethodHook() {
            protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                if (!active) return;
                Object canvas = param.args[0];
                if (param.thisObject.getClass()==panel) {
                    try {
                        Object layer=tint.get(param.thisObject);
                        String kind=layer==null?"":layer.getClass().getName();
                        if((kind.equals("b7.h") && XposedHelpers.getIntField(layer,"f")>=12) || kind.equals("d.d") || (kind.equals("w6.c0") && XposedHelpers.getIntField(layer,"f")==10)) return;
                        long packed = (Long)size.invoke(canvas);
                        float dp = (Float)density.invoke(canvas);
                        float shortSide = Math.min(Float.intBitsToFloat((int)(packed>>>32)),
                                                   Float.intBitsToFloat((int)packed))/dp;
                        // Compose packs sRGB in the upper 32 bits. Keep vendor state overlays.
                        long color = shortSide >= 220 ? 0xff080b0d00000000L :
                                     shortSide >= 72 ? 0xff161e2100000000L : 0xff14434a00000000L;
                        if (shortSide<32 && Float.intBitsToFloat((int)(packed>>>32))/dp>180) color=0xffffed0000000000L;
                        long radius = Float.floatToRawIntBits(dp * (shortSide>=72 ? 20f : 12f)) & 0xffffffffL;
                        rect.invoke(null,canvas,color,0L,0L,(radius<<32)|radius,6);
                        Object overlay = layer;
                        if (overlay!=null) invoke.invoke(overlay,canvas);
                    } catch (Throwable error) {
                        active=false;
                        XposedBridge.log(error);
                        return;
                    }
                }
                param.setResult(null);
                try { content.invoke(canvas); }
                catch (InvocationTargetException error) { param.setThrowable(error.getCause()); }
            }
        };
        for (String name : new String[]{"r6.f","u6.c","v6.e","v6.j"})
            XposedBridge.hookMethod(loader.loadClass(name).getDeclaredMethod("e0",scope),flat);
        XposedHelpers.findAndHookMethod("s6.e",loader,"e0",scope,new XC_MethodHook(){
            protected void beforeHookedMethod(MethodHookParam p) throws Throwable {
                if (!active) return;
                Object c=p.args[0];
                long s=(Long)size.invoke(c);
                float w=Float.intBitsToFloat((int)(s>>>32)), h=Float.intBitsToFloat((int)s);
                if(w>=900 && h>=670){
                    Object context=XposedHelpers.callMethod(c,"l0");
                    Object wrapper=XposedHelpers.callMethod(context,"e");
                    Canvas out=(Canvas)XposedHelpers.getObjectField(wrapper,"a");
                    out.drawBitmap(background((int)w,(int)h),0,0,null);
                    p.setResult(null);
                }
            }
        });
        XposedHelpers.findAndHookMethod("r1.a0",loader,"A",long.class,new XC_MethodHook(){
            protected void beforeHookedMethod(MethodHookParam p) {
                if (!active) return;
                long color=(Long)p.args[0];
                if ((int)color!=0) return;
                switch ((int)(color>>>32)) {
                    case 0xff1a76ff: case 0xbf1a76ff: case 0xcc332fff: case 0xff0088ff: p.setResult(0xff006978); break;
                    case 0xdf1a76ff: p.setResult(0xff12ecfa); break;
                    case 0xffddff98: case 0xff15ba24: p.setResult(0xffffec00); break;
                    case 0xff42e3f8: case 0xff2196f3: p.setResult(0xff0df4fa); break;
                    case 0xffd9d9d9: p.setResult(0xffb7d6da); break;
                    case 0xffc5c5c7: p.setResult(0xffffdf00); break;
                    case 0xfff6f3f3: p.setResult(0xfff1f7f7); break;
                    case 0xccffffff: case 0xccfdfdfd: p.setResult(0xff17edfa); break;
                    case 0xe6ffffff: p.setResult(0xffffe900); break;
                    case 0xffffc81f: p.setResult(0xff945019); break;
                    case 0xffffe081: p.setResult(0xff9e5219); break;
                    case 0xff30afff: p.setResult(0xff007e91); break;
                    case 0xff8ed4ff: p.setResult(0xff00738a); break;
                    case 0x33d9d9d9: p.setResult(0x5535656b); break;
                    case 0xff30d158: p.setResult(0xff008d9b); break;
                    case 0x80f6f3f3: case 0x7ff6f3f3: case 0x80ffffff:
                        p.setResult(0xff42f7ff); break;
                    case 0x1afffefe: p.setResult(0xff131a1d); break;
                    case 0x661e1e1e: p.setResult(0xff34474b); break;
                    case 0x66121212: p.setResult(0xff05090a); break;
                    case 0x1affffff: p.setResult(0x3320eaff); break;
                }
            }
        });
        // The original selection layer carries glyphs. Keep it, skip its RenderEffect.
        XposedHelpers.findAndHookMethod(panel,"U0",new XC_MethodHook(){
            protected void beforeHookedMethod(MethodHookParam p) {
                if(active) p.setResult(null);
            }
        });
        // Only the automatic theme branch consults this Compose system flag.
        XposedHelpers.findAndHookMethod("z.l",loader,"n",loader.loadClass("u0.k"),new XC_MethodHook(){
            protected void afterHookedMethod(MethodHookParam p) {
                if(active) p.setResult(true);
            }
        });
        Class<?> weight=loader.loadClass("v2.k");
        XposedHelpers.findAndHookConstructor(loader.loadClass("s2.m0"),long.class,long.class,weight,int.class,new XC_MethodHook(){
            protected void beforeHookedMethod(MethodHookParam p){
                if(active && (long)p.args[0]==0xfff6f3f300000000L &&
                   p.args[2]!=null && p.args[2]==XposedHelpers.getStaticObjectField(weight,"k"))
                    p.args[0]=0xffffed0000000000L;
            }
        });
        XposedBridge.hookAllMethods(loader.loadClass("w6.i"),"e",new XC_MethodHook(){
            protected void beforeHookedMethod(MethodHookParam p) {
                if(active && p.args.length==10 && Long.valueOf(0xdf1a76ff00000000L).equals(p.args[5]))
                    p.args[5]=0xff00657400000000L;
            }
        });
        java.util.WeakHashMap<Object,Integer> icons=new java.util.WeakHashMap<>();
        XposedHelpers.findAndHookMethod("l1.o",loader,"G",int.class,loader.loadClass("u0.k"),int.class,new XC_MethodHook(){
            protected void afterHookedMethod(MethodHookParam p){
                int id=(int)p.args[0];
                if(active && p.getResult()!=null && (id==0x7f0800e5 || id==0x7f0800f1 || id==0x7f0800f5))
                    icons.put(p.getResult(),id);
            }
        });
        XposedHelpers.findAndHookMethod(TARGET+".ui.widget.FanCurveView",loader,"changeDark",boolean.class,new XC_MethodHook(){
            protected void afterHookedMethod(MethodHookParam p){
                if(!active) return;
                android.view.View view=(android.view.View)p.thisObject;
                view.setBackgroundColor(0xff0c1417);
                String[] fields={"linePaint","nodePaint","nodeSelectedPaint","gridPaint","labelPaint"};
                int[] colors={0xff00f5ff,0xffffed00,0xffffffff,0x4021d2d8,0xffedffff};
                for(int i=0;i<fields.length;i++)
                    ((Paint)XposedHelpers.getObjectField(view,fields[i])).setColor(colors[i]);
            }
        });
        XposedHelpers.findAndHookMethod("r0.t",loader,"a",loader.loadClass("v1.b"),String.class,
                loader.loadClass("k1.l"),long.class,loader.loadClass("u0.k"),int.class,new XC_MethodHook(){
            protected void beforeHookedMethod(MethodHookParam p){
                if(active && icons.containsKey(p.args[0])) p.args[3]=0xff070d1000000000L;
            }
        });
        XposedHelpers.findAndHookMethod("r1.f",loader,"c",long.class,new XC_MethodHook(){
            protected void beforeHookedMethod(MethodHookParam p){
                if(active && (long)p.args[0]==0xdf1a76ff00000000L) p.args[0]=0xff00657400000000L;
                if(active && (long)p.args[0]==0xffffffff00000000L) p.args[0]=0xffffeb0000000000L;
            }
        });
        XposedBridge.log("DDS-Themes: 1.3.2 loaded for RGCubeCS 41");
    }
}

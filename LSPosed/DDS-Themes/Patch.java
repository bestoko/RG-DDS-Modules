package io.github.bestoko.dds.themes;

import android.app.Application;
import android.app.Activity;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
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
        int id=style; long key=((long)w<<32)|h|((long)id<<56);
        Bitmap b=backgrounds.get(key);
        if(b!=null) return b;
        b=Bitmap.createBitmap(w,h,Bitmap.Config.ARGB_8888);
        Canvas c=new Canvas(b);
        Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);
        if(id>0){motif(c,p,w,h,id); backgrounds.put(key,b); return b;}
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
    private static volatile int style;
    private static final String[] names={"赛博朋克","P3R","P5R","明日方舟","终末地","Starfield"};
    // Accent, secondary, card, track, well, action, ink.
    private static final int[][] palettes={
        {0xffffed00,0xff24efff,0xff131a1d,0xff34474b,0xff05090a,0xff006574,0xff080c12},
        {0xff42edff,0xffeefaff,0xff07308b,0xff1255ba,0xff001649,0xff0053bd,0xff001748},
        {0xffff3547,0xffffffff,0xff161316,0xff50323b,0xff040405,0xffad0016,0xff060608},
        {0xffffac47,0xff9bdfff,0xff202b34,0xff425360,0xff10171f,0xff315878,0xff15191d},
        {0xffffeb12,0xffedf1e9,0xfffafbf7,0xffa2aba9,0xffe3e6e1,0xff67736c,0xff121512},
        {0xffefbc67,0xffa9dcf9,0xff162636,0xff354d63,0xff0a1725,0xff325b78,0xff101c26}
    };
    private static int tone(int v){
        if(style==0)return v;
        int[] t=palettes[style];
        if(style==4)switch(v){
            case 0x331e1e1e:return 0x09ffffff;
            case 0xff34c759:return 0xff927800;
            case 0x80000000:case 0x99000000:return 0xff343633;
            case 0xff00f5ff:case 0xffedffff:case 0xffffffff: case 0xfff1f7f7: case 0xff42f7ff: case 0xffffed00: case 0xff46ffd6: return 0xff181c20;
            case 0xff17edfa:case 0xff0df4fa:return 0xffffd000;
            case 0xff006574:case 0xff006978:case 0xff008d9b:return 0xffffd000;
            case 0x1a000000:return 0x40ffbf00;
            case 0x3320eaff:return 0x42ffcc00;
        }
        switch(v){
            case 0xffffed00:case 0xffffeb00:case 0xffffec00:case 0xffffdf00:case 0xffffe900:return t[0];
            case 0xff00f5ff:case 0xff17edfa:case 0xff12ecfa:case 0xff42f7ff:case 0xff0df4fa:return t[1];
            case 0xff131a1d:case 0xff161e21:case 0xff0c1417:return t[2];
            case 0xff34474b:case 0xff14434a:return t[3];
            case 0xff080b0d:case 0xff05090a:return t[4];
            case 0xff006574:case 0xff006978:case 0xff008d9b:return t[5];
            case 0xff070d10:case 0xff945019:case 0xff9e5219:case 0xff00738a:case 0xff007e91:return t[6];
            case 0x3320eaff:return (t[0]&0xffffff)|0x38000000;
            case 0x5535656b:return (t[3]&0xffffff)|0x55000000;
            case 0xff46ffd6:return t[1];
            default:return v;
        }
    }
    private static void motif(Canvas c,Paint p,int w,int h,int id){
        c.scale(w/960f,h/720f);
        if(id==5){
            p.setShader(new RadialGradient(658,427,720,0xff344965,0xff071323,Shader.TileMode.CLAMP));
            c.drawPaint(p);p.setShader(null);
            java.util.Random rng=new java.util.Random(1977);
            for(int i=0;i<830;i++){
                p.setColor((rng.nextInt(185)+70)<<24|0xfff7e4);
                c.drawCircle(rng.nextInt(960),rng.nextInt(720),i%23==0?1.9f:.85f,p);
            }
            p.setStyle(Paint.Style.STROKE);p.setColor(0x78eae4ce);
            c.save();c.translate(667,492);c.rotate(-21);
            for(int r=125;r<530;r+=69)c.drawOval(-r,-r*.62f,r,r*.62f,p);
            for(int j=0;j<120;j++){
                c.drawLine(0,217,0,j%5==0?231:222,p);c.rotate(3);
            }
            c.restore();
            p.setStyle(Paint.Style.FILL);
            int[] stripe={0xffbd4438,0xffe88040,0xffefbd51,0xff77aed0};
            for(int i=0;i<4;i++){
                p.setColor(stripe[i]);c.drawRect(0,682+i*7,960,689+i*7,p);
                c.drawRect(154+i*26,23,180+i*26,36,p);
            }
            p.setTypeface(Typeface.MONOSPACE);p.setTextSize(14);p.setColor(0xfff4efde);
            c.drawText("S O L   /   0 3      +      O R B I T A L    N A V",350,663,p);
            return;
        }
        if(id==1){
            p.setShader(new LinearGradient(0,0,820,720,0xff0087ee,0xff010c59,Shader.TileMode.CLAMP));
            c.drawPaint(p);p.setShader(null);
            for(int j=0;j<5;j++){
                Path a=new Path();a.moveTo(0,220+j*70);a.cubicTo(420,540+j*60,590,-90+j*120,960,95+j*90);
                a.lineTo(960,720);a.lineTo(0,720);a.close();p.setColor(0x3600128a);c.drawPath(a,p);
            }
            p.setStyle(Paint.Style.STROKE);
            for(int j=0;j<6;j++){
                p.setStrokeWidth(2+j*3);p.setColor(0x2525edff);
                c.drawOval(340-j*54,606-j*14,750+j*54,675+j*14,p);
            }
            for(int j=1;j<34;j++){p.setStrokeWidth(j%3+1);p.setColor(0x754adcff);c.drawCircle((j*173)%960,(j*337)%720,6+j*3,p);}
        }else if(id==2){
            c.drawColor(0xffcc001c);
            for(int y=0;y<720;y+=9)for(int x=0;x<960;x+=9){p.setColor(0x55000000);c.drawCircle(x,y,1+x%7/3f,p);}
            for(int j=0;j<8;j++){
                Path a=new Path();a.moveTo(-20,j*120+160);a.lineTo(980,j*120-170);a.lineTo(980,j*120-90);a.close();
                p.setColor(j%3==0?0xfff9f6ee:0xff090809);c.drawPath(a,p);
            }
        }else{
            c.drawColor(id==3?0xff394856:0xffd7dad6);
            p.setColor(id==3?0x4059b6d2:0x44616762);
            for(int x=0;x<960;x+=40)c.drawLine(x,0,x,720,p);
            for(int y=0;y<720;y+=40)c.drawLine(0,y,960,y,p);
            if(id==3){
                p.setStyle(Paint.Style.STROKE);
                for(int j=0;j<8;j++)c.drawCircle(770,520,50+j*48,p);
                for(int x=40;x<960;x+=80)for(int y=40;y<720;y+=80){p.setColor(0x99ffffff);c.drawLine(x-5,y,x+5,y,p);c.drawLine(x,y-5,x,y+5,p);}
                p.setColor(0xffff982e);p.setStrokeWidth(4);c.drawLine(0,664,960,227,p);
            }else{
                p.setColor(0xffffea00);c.drawRect(0,45,960,68,p);c.drawRect(0,695,960,720,p);
                p.setColor(0xff262828);p.setStrokeWidth(8);
                for(int x=0;x<220;x+=17){c.drawLine(x,45,x+13,68,p);c.drawLine(945-x,695,958-x,720,p);}
                p.setStrokeWidth(2);for(int j=0;j<40;j++)c.drawLine(520+j*10,600,520+j*10,600+(j%5==0?25:10),p);
            }
        }

        if(id==2){
            for(int j=0;j<5;j++){
                Path star=new Path();
                for(int k=0;k<10;k++){
                    double a=k*Math.PI/5-1.25;
                    float r=(k%2==0?1f:.42f)*(24+j*6);
                    float x=120+j*168+r*(float)Math.cos(a),y=655-(j%2)*55+r*(float)Math.sin(a);
                    if(k==0)star.moveTo(x,y);else star.lineTo(x,y);
                }
                star.close();p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(5);p.setColor(Color.BLACK);c.drawPath(star,p);
                p.setStyle(Paint.Style.FILL);p.setColor(0xfffaf8ef);c.drawPath(star,p);
            }
        }
        if(id==3){
            p.setStyle(Paint.Style.FILL);p.setTypeface(Typeface.MONOSPACE);p.setTextSize(12);
            p.setColor(0xffeef7ff);c.drawText("SYS.READY  //  FIELD TERMINAL     +   03",530,696,p);
        }
        if(id==4 && w<h*1.5f){
            p.setStyle(Paint.Style.FILL);p.setColor(0xff202628);
            Path tab=new Path();tab.moveTo(0,0);tab.lineTo(140,0);tab.lineTo(112,60);tab.lineTo(0,60);tab.close();
            c.drawPath(tab,p);c.save();c.translate(960,0);c.scale(-1.34f,1);c.drawPath(tab,p);c.restore();
        }
    }


    private static Object proxy(Class<?> cls,InvocationHandler handler){
        return Proxy.newProxyInstance(cls.getClassLoader(),new Class[]{cls},(o,m,a)->{
            if(m.getName().equals("hashCode"))return System.identityHashCode(o);
            if(m.getName().equals("equals"))return o==a[0];
            if(m.getName().equals("toString"))return "DDS theme";
            return handler.invoke(o,m,a);
        });
    }
    private static void choices(ClassLoader loader,android.content.SharedPreferences prefs)throws ClassNotFoundException{
        Class<?> fn=loader.loadClass("v8.l"),androidView=loader.loadClass("h3.k");
        Object unit=XposedHelpers.getStaticObjectField(loader.loadClass("i8.a0"),"a");
        ThreadLocal<Boolean> inPicker=new ThreadLocal<>();
        XposedBridge.hookAllMethods(loader.loadClass("y6.d"),"g",new XC_MethodHook(){
            protected void beforeHookedMethod(MethodHookParam p){inPicker.set(true);}
            protected void afterHookedMethod(MethodHookParam p){inPicker.remove();}
        });
        XposedBridge.hookAllMethods(loader.loadClass("e0.a1"),"d",new XC_MethodHook(){
            protected void beforeHookedMethod(MethodHookParam p){
                if(inPicker.get()!=null && Float.valueOf(50).equals(p.args[1]))p.args[1]=174f;
            }
        });
        XposedBridge.hookAllMethods(loader.loadClass("z6.g0"),"a",new XC_MethodHook(){
            protected void beforeHookedMethod(MethodHookParam p){
                if(p.args.length!=9 || XposedHelpers.getIntField(p.args[5],"f")!=-2087704504)return;
                Object change=XposedHelpers.getObjectField(XposedHelpers.getObjectField(p.args[5],"h"),"g");
                int selected=(int)p.args[0];
                Object factory=proxy(fn,(o,m,a)->new android.widget.LinearLayout((Context)a[0]));
                Object update=proxy(fn,(o,m,a)->{
                    android.widget.LinearLayout box=(android.widget.LinearLayout)a[0];
                    box.setOrientation(1);
                    box.removeAllViews();
                    int[] order={-2,-1,0,1,3,4,2,5};
                    boolean light=selected==0 || (active && style==4);
                    android.widget.LinearLayout row=null;
                    for(int i=0;i<9;i++){
                        if(i%3==0){
                            row=new android.widget.LinearLayout(box.getContext());
                            box.addView(row,new android.widget.LinearLayout.LayoutParams(-1,0,1));
                        }
                        android.widget.TextView b=new android.widget.TextView(box.getContext());
                        android.widget.LinearLayout.LayoutParams lp=new android.widget.LinearLayout.LayoutParams(0,-1,1);
                        lp.setMargins(5,5,5,5);row.addView(b,lp);
                        if(i>=order.length)continue;
                        int id=order[i];
                        boolean on=selected==(id<0?id+2:2) && (id<0||style==id);
                        int accent=id<0?(light?0xff222832:0xfff2f4f4):palettes[id][0];
                        android.graphics.drawable.GradientDrawable bg=new android.graphics.drawable.GradientDrawable();
                        bg.setCornerRadius(style==3||style==4?7:20);
                        bg.setColor(on?accent:light?0xffe1e5e6:0xff151b22);
                        bg.setStroke(2,on?accent:light?0xffb5bbbc:0xff45505b);
                        b.setBackground(bg);b.setGravity(17);b.setTextSize(0,18);b.setTypeface(Typeface.DEFAULT_BOLD);
                        b.setTextColor(on?(id<0&&light?Color.WHITE:0xff090d14):light?0xff141819:Color.WHITE);
                        b.setText((on?"✓  ":"")+(id==-2?"原厂明亮":id==-1?"原厂暗黑":names[id]));
                        b.setSelected(on);b.setFocusable(true);
                        b.setOnFocusChangeListener((v,f)->bg.setStroke(f?4:2,f?0xff0aaaff:on?accent:light?0xffb5bbbc:0xff45505b));
                        b.setOnClickListener(v->{
                            if(id>=0)prefs.edit().putInt("dds_style",id).apply();
                            XposedHelpers.callMethod(change,"invoke",Integer.valueOf(id<0?id+2:2));
                        });
                    }
                    return unit;
                });
                XposedHelpers.callStaticMethod(androidView,"a",factory,p.args[4],update,p.args[6],48);
                p.setResult(null);
            }
        });
    }

    private static volatile boolean active;

    private static final java.util.WeakHashMap<android.view.View,Boolean> views=new java.util.WeakHashMap<>();
    private static android.content.SharedPreferences.OnSharedPreferenceChangeListener listener;
    private static void themes(Context ctx,ClassLoader loader) throws ClassNotFoundException {
        android.content.SharedPreferences prefs=ctx.getSharedPreferences("anbernic_settings",0);
        style=Math.max(0,Math.min(names.length-1,prefs.getInt("dds_style",0)));
        choices(loader,prefs);
        active=prefs.getInt("theme_mode",2)==2;
        XposedHelpers.findAndHookMethod("j2.y0",loader,"setContent",loader.loadClass("v8.p"),new XC_MethodHook(){
            protected void afterHookedMethod(MethodHookParam p){
                views.put((android.view.View)p.thisObject,true);
            }
        });
        listener=(sp,key)->{
            if(!"theme_mode".equals(key) && !"dds_style".equals(key)) return;
            boolean next=sp.getInt("theme_mode",2)==2;
            int variant=Math.max(0,Math.min(names.length-1,sp.getInt("dds_style",0)));
            if(active==next && variant==style) return;
            style=variant;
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
    private static final class SettingsExit implements Application.ActivityLifecycleCallbacks {
        private final Handler main = new Handler(Looper.getMainLooper());
        private final Runnable recover;
        SettingsExit(Context context) {
            recover = () -> new Thread(() -> {
                try {
                    restartMix(context);
                } catch (RuntimeException e) {
                    Log.w("DDS-Themes", "Silent track failed", e);
                }
            }, "DDS-SilentTrack").start();
        }
        private boolean settings(Activity a) {
            return (TARGET+".ui.composes.SettingsComposerActivity").equals(a.getClass().getName());
        }
        public void onActivityStarted(Activity a) {
            if (settings(a)) main.removeCallbacks(recover);
        }
        public void onActivityStopped(Activity a) {
            if (!settings(a) || a.isChangingConfigurations()) return;
            // Back finishes the activity, Home only stops it. Let the launcher resume first.
            main.removeCallbacks(recover);
            main.postDelayed(recover, 350);
        }
        public void onActivityCreated(Activity a, Bundle b) {}
        public void onActivityResumed(Activity a) {}
        public void onActivityPaused(Activity a) {}
        public void onActivitySaveInstanceState(Activity a, Bundle b) {}
        public void onActivityDestroyed(Activity a) {}
    }

    private static void restartMix(Context ctx) {
        // Match the device-tested silent PCM stream without requesting audio focus.
        AudioTrack track = new AudioTrack.Builder().setContext(ctx)
            .setAudioAttributes(new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_NOTIFICATION)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build())
            .setAudioFormat(new AudioFormat.Builder().setSampleRate(48000)
                .setChannelMask(AudioFormat.CHANNEL_OUT_STEREO)
                .setEncoding(AudioFormat.ENCODING_PCM_16BIT).build())
            .setBufferSizeInBytes(19200).build();
        try {
            short[] silence = new short[48000 * 2];
            track.play();
            int written = track.write(silence, 0, silence.length);
            track.stop();
            Log.i("DDS-Themes", "Settings exit silent samples=" + written);
        } finally {
            track.release();
        }
    }

    public void handleLoadPackage(LoadPackageParam p) {
        if (!TARGET.equals(p.packageName) || !TARGET.equals(p.processName)) return;
        XposedHelpers.findAndHookMethod(Application.class, "attach", Context.class,
            new XC_MethodHook() {
                protected void afterHookedMethod(MethodHookParam param) throws Throwable {
                    Context ctx = (Context)param.args[0];
                    PackageInfo info = ctx.getPackageManager().getPackageInfo(TARGET, 0);
                    if (info.getLongVersionCode()!=41 || !"1.0.41_261211".equals(info.versionName)) return;
                    ((Application)param.thisObject).registerActivityLifecycleCallbacks(new SettingsExit(ctx));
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
                int value=(int)(color>>>32);
                int mapped=tone(value);
                if(value!=mapped){p.setResult(mapped);return;}
                switch (value) {
                    case 0xff1a76ff: case 0xbf1a76ff: case 0xcc332fff: case 0xff0088ff: p.setResult(tone(0xff006978)); break;
                    case 0xdf1a76ff: p.setResult(tone(0xff12ecfa)); break;
                    case 0xffddff98: case 0xff15ba24: p.setResult(tone(0xffffec00)); break;
                    case 0xff42e3f8: case 0xff2196f3: p.setResult(tone(0xff0df4fa)); break;
                    case 0xffd9d9d9: p.setResult(tone(0xffb5b9b9)); break;
                    case 0xffc5c5c7: p.setResult(tone(0xffffdf00)); break;
                    case 0xfff6f3f3: p.setResult(tone(0xfff1f7f7)); break;
                    case 0xccffffff: case 0xccfdfdfd: p.setResult(tone(0xff17edfa)); break;
                    case 0xe6ffffff: p.setResult(tone(0xffffe900)); break;
                    case 0xffffc81f: p.setResult(tone(0xff945019)); break;
                    case 0xffffe081: p.setResult(tone(0xff9e5219)); break;
                    case 0xff30afff: p.setResult(tone(0xff007e91)); break;
                    case 0xff8ed4ff: p.setResult(tone(0xff00738a)); break;
                    case 0x33d9d9d9: p.setResult(tone(0x5535656b)); break;
                    case 0xff30d158: p.setResult(tone(0xff008d9b)); break;
                    case 0x80f6f3f3: case 0x7ff6f3f3: case 0x80ffffff:
                        p.setResult(tone(0xff42f7ff)); break;
                    case 0x1afffefe: p.setResult(tone(0xff131a1d)); break;
                    case 0x661e1e1e: p.setResult(tone(0xff34474b)); break;
                    case 0x66121212: p.setResult(tone(0xff05090a)); break;
                    case 0x1affffff: p.setResult(tone(0x3320eaff)); break;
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
                if(active) p.setResult(style!=4);
            }
        });
        XposedBridge.hookAllMethods(loader.loadClass("w6.i"),"c",new XC_MethodHook(){
            protected void beforeHookedMethod(MethodHookParam p){
                if(!active || style==0 || p.args.length!=8)return;
                int[] t=palettes[style];
                p.args[2]=(long)(style==4?0xff202529:t[1])<<32;
                p.args[3]=(long)(style==4?0xffa1aaa9:t[0])<<32;
                p.args[5]=(long)(style==4?0xff252a2c:t[1])<<32;
            }
        });
        ThreadLocal<Boolean> battery=new ThreadLocal<>();
        XposedBridge.hookAllMethods(loader.loadClass("b7.j"),"invoke",new XC_MethodHook(){
            protected void beforeHookedMethod(MethodHookParam p){battery.set(true);}
            protected void afterHookedMethod(MethodHookParam p){battery.remove();}
        });
        Class<?> weight=loader.loadClass("v2.k");
        XposedHelpers.findAndHookConstructor(loader.loadClass("s2.m0"),long.class,long.class,weight,int.class,new XC_MethodHook(){
            protected void beforeHookedMethod(MethodHookParam p){
                if(active && style==4 && battery.get()!=null && (long)p.args[0]==0xffffffff00000000L &&
                   ((Long)p.args[1]).intValue()==Float.floatToRawIntBits(25f))
                    p.args[0]=0xfffefefc00000000L;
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
                view.setBackgroundColor(tone(0xff0c1417));
                String[] fields={"linePaint","nodePaint","nodeSelectedPaint","gridPaint","labelPaint"};
                int[] colors={0xff00f5ff,0xffffed00,0xffffffff,0x4021d2d8,0xffedffff};
                for(int i=0;i<fields.length;i++)
                    ((Paint)XposedHelpers.getObjectField(view,fields[i])).setColor(tone(colors[i]));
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
                if(active && (long)p.args[0]==0xffffffff00000000L) p.args[0]=style==4?0xfffcfcfa00000000L:0xffffeb0000000000L;
            }
        });
        XposedBridge.log("DDS-Themes: 1.4.2 loaded for RGCubeCS 41");
    }
}

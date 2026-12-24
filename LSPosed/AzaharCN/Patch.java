package io.github.bestoko.azaharcn;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.widget.TextView;
import android.widget.EditText;
import android.util.SparseArray;
import de.robv.android.xposed.*;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public final class Patch implements IXposedHookLoadPackage {
    private final SparseArray<String> cache = new SparseArray<>();
    private String target;

    private synchronized String lookup(Resources r, int id) {
        if ((id >>> 24) != 0x7f) return null;
        int index = cache.indexOfKey(id);
        if (index >= 0) return cache.valueAt(index);
        try {
            if (!target.equals(r.getResourcePackageName(id)) ||
                !"string".equals(r.getResourceTypeName(id))) return null;
            String value = Words.get(r.getResourceEntryName(id));
            cache.put(id, value);
            return value;
        } catch (Resources.NotFoundException ignored) { return null; }
    }

    private static boolean enabled(Resources r) {
        java.util.Locale locale = r.getConfiguration().getLocales().get(0);
        return "zh".equals(locale.getLanguage()) && !"Hant".equals(locale.getScript())
            && !("TW".equals(locale.getCountry()) || "HK".equals(locale.getCountry()) || "MO".equals(locale.getCountry()));
    }

    @Override public void handleLoadPackage(XC_LoadPackage.LoadPackageParam p) {
        if (!"io.github.lime3ds.android".equals(p.packageName) &&
            !"io.github.rfandango.azahar".equals(p.packageName)) return;
        target = p.packageName;
        XC_MethodHook strings = new XC_MethodHook() {
            @Override protected void afterHookedMethod(MethodHookParam m) {
                if (!(m.getResult() instanceof CharSequence)) return;
                Resources r;
                int id = (int)m.args[0];
                if (m.thisObject instanceof TypedArray) {
                    // XML menu titles are resolved through TypedArray.
                    TypedArray a = (TypedArray)m.thisObject;
                    r = a.getResources();
                    id = a.getResourceId(id, 0);
                } else r = (Resources)m.thisObject;
                String value = lookup(r,id);
                if (value != null && enabled(r)) m.setResult(value);
            }
        };
        XposedBridge.hookAllMethods(Resources.class,"getText",strings);
        XposedBridge.hookAllMethods(TypedArray.class,"getText",strings);
        XposedBridge.hookAllMethods(TypedArray.class,"getString",strings);
        XC_MethodHook arrays = new XC_MethodHook() {
            @Override protected void afterHookedMethod(MethodHookParam m) {
                Resources r = (Resources)m.thisObject;
                if (!(m.getResult() instanceof CharSequence[]) || !enabled(r)) return;
                int id = (int)m.args[0];
                if ((id >>> 24) != 0x7f) return;
                CharSequence[] items = (CharSequence[])m.getResult();
                TypedArray a = r.obtainTypedArray(id);
                try {
                    for (int i=0;i<Math.min(items.length,a.length());i++) {
                        String value = lookup(r,a.getResourceId(i,0));
                        if (value != null) items[i] = value;
                    }
                } finally { a.recycle(); }
            }
        };
        XposedBridge.hookAllMethods(Resources.class,"getStringArray",arrays);
        XposedBridge.hookAllMethods(Resources.class,"getTextArray",arrays);
        XposedHelpers.findAndHookMethod(TextView.class,"setText",CharSequence.class,
            TextView.BufferType.class,new XC_MethodHook() {
                @Override protected void beforeHookedMethod(MethodHookParam m) {
                    if (!(m.args[0] instanceof String) || m.thisObject instanceof EditText) return;
                    String zh;
                    switch ((String)m.args[0]) {
                        case "Custom Landscape Layout": zh="自定义横屏布局"; break;
                        case "Custom Portrait Layout": zh="自定义竖屏布局"; break;
                        case "Performance Overlay": zh="性能监测浮层"; break;
                        default: return;
                    }
                    if (enabled(((TextView)m.thisObject).getResources())) m.args[0]=zh;
                }
            });
        XposedBridge.log("AzaharCN loaded: "+target);
    }
}

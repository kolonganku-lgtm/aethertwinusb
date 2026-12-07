package b0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class e extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Class<?> f2379b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Constructor<?> f2380c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f2381d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Method f2382e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f2383f = false;

    public static boolean e(Object obj, String str, int i3, boolean z3) throws NoSuchMethodException {
        f();
        try {
            return ((Boolean) f2381d.invoke(obj, str, Integer.valueOf(i3), Boolean.valueOf(z3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }

    public static void f() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f2383f) {
            return;
        }
        f2383f = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e4) {
            Log.e("TypefaceCompatApi21Impl", e4.getClass().getName(), e4);
            method = null;
            cls = null;
            method2 = null;
        }
        f2380c = constructor;
        f2379b = cls;
        f2381d = method2;
        f2382e = method;
    }

    @Override // b0.i
    public Typeface a(Context context, a0.a.b bVar, Resources resources, int i3) throws NoSuchMethodException {
        f();
        try {
            Object objNewInstance = f2380c.newInstance(new Object[0]);
            for (a0.a.c cVar : bVar.f4a) {
                File fileC = j.c(context);
                if (fileC == null) {
                    return null;
                }
                try {
                    if (!j.a(fileC, resources, cVar.f10f)) {
                        return null;
                    }
                    if (!e(objNewInstance, fileC.getPath(), cVar.f6b, cVar.f7c)) {
                        return null;
                    }
                    fileC.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileC.delete();
                }
            }
            f();
            try {
                Object objNewInstance2 = Array.newInstance(f2379b, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) f2382e.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e4) {
                throw new RuntimeException(e4);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e5) {
            throw new RuntimeException(e5);
        }
    }
}

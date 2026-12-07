package b0;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import f0.l;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class<?> f2384g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Constructor<?> f2385h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Method f2386i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Method f2387j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Method f2388k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Method f2389l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Method f2390m;

    public f() throws NoSuchMethodException {
        Method methodO;
        Method method;
        Constructor<?> constructor;
        Method methodM;
        Method methodN;
        Method method2;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(new Class[0]);
            methodM = m(cls2);
            methodN = n(cls2);
            method2 = cls2.getMethod("freeze", new Class[0]);
            method = cls2.getMethod("abortCreation", new Class[0]);
            methodO = o(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e4) {
            StringBuilder sbA = android.support.v4.media.b.a("Unable to collect necessary methods for class ");
            sbA.append(e4.getClass().getName());
            Log.e("TypefaceCompatApi26Impl", sbA.toString(), e4);
            methodO = null;
            method = null;
            constructor = null;
            methodM = null;
            methodN = null;
            method2 = null;
        }
        this.f2384g = cls;
        this.f2385h = constructor;
        this.f2386i = methodM;
        this.f2387j = methodN;
        this.f2388k = method2;
        this.f2389l = method;
        this.f2390m = methodO;
    }

    private Object l() {
        try {
            return this.f2385h.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // b0.e, b0.i
    public Typeface a(Context context, a0.a.b bVar, Resources resources, int i3) {
        if (!k()) {
            return super.a(context, bVar, resources, i3);
        }
        Object objL = l();
        if (objL == null) {
            return null;
        }
        for (a0.a.c cVar : bVar.f4a) {
            if (!h(context, objL, cVar.f5a, cVar.f9e, cVar.f6b, cVar.f7c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(cVar.f8d))) {
                g(objL);
                return null;
            }
        }
        if (j(objL)) {
            return i(objL);
        }
        return null;
    }

    @Override // b0.i
    public Typeface b(Context context, CancellationSignal cancellationSignal, l[] lVarArr, int i3) {
        Typeface typefaceI;
        boolean zBooleanValue;
        if (lVarArr.length < 1) {
            return null;
        }
        if (!k()) {
            l lVarD = d(lVarArr, i3);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(lVarD.f3752a, "r", cancellationSignal);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(lVarD.f3754c).setItalic(lVarD.f3755d).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException unused) {
                return null;
            }
        }
        HashMap map = new HashMap();
        for (l lVar : lVarArr) {
            if (lVar.f3756e == 0) {
                Uri uri = lVar.f3752a;
                if (!map.containsKey(uri)) {
                    map.put(uri, j.d(context, cancellationSignal, uri));
                }
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        Object objL = l();
        if (objL == null) {
            return null;
        }
        int length = lVarArr.length;
        int i4 = 0;
        boolean z3 = false;
        while (i4 < length) {
            l lVar2 = lVarArr[i4];
            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(lVar2.f3752a);
            if (byteBuffer != null) {
                try {
                    zBooleanValue = ((Boolean) this.f2387j.invoke(objL, byteBuffer, Integer.valueOf(lVar2.f3753b), null, Integer.valueOf(lVar2.f3754c), Integer.valueOf(lVar2.f3755d ? 1 : 0))).booleanValue();
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    g(objL);
                    return null;
                }
                z3 = true;
            }
            i4++;
            z3 = z3;
        }
        if (!z3) {
            g(objL);
            return null;
        }
        if (j(objL) && (typefaceI = i(objL)) != null) {
            return Typeface.create(typefaceI, i3);
        }
        return null;
    }

    @Override // b0.i
    public Typeface c(Context context, Resources resources, int i3, String str, int i4) {
        if (!k()) {
            return super.c(context, resources, i3, str, i4);
        }
        Object objL = l();
        if (objL == null) {
            return null;
        }
        if (!h(context, objL, str, 0, -1, -1, null)) {
            g(objL);
            return null;
        }
        if (j(objL)) {
            return i(objL);
        }
        return null;
    }

    public final void g(Object obj) {
        try {
            this.f2389l.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean h(Context context, Object obj, String str, int i3, int i4, int i5, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f2386i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface i(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.f2384g, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f2390m.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean j(Object obj) {
        try {
            return ((Boolean) this.f2388k.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean k() {
        if (this.f2386i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f2386i != null;
    }

    public Method m(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public Method n(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    public Method o(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}

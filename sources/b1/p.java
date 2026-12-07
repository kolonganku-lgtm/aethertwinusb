package b1;

import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f2463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Property<View, Float> f2464b;

    public static class a extends Property<View, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(View view) {
            return Float.valueOf(p.a(view));
        }

        @Override // android.util.Property
        public void set(View view, Float f4) {
            float fFloatValue = f4.floatValue();
            p.f2463a.e(view, fFloatValue);
        }
    }

    public static class b extends Property<View, Rect> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Rect get(View view) {
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            return view.getClipBounds();
        }

        @Override // android.util.Property
        public void set(View view, Rect rect) {
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            view.setClipBounds(rect);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f2463a = new u();
        } else {
            f2463a = new t();
        }
        f2464b = new a(Float.class, "translationAlpha");
        new b(Rect.class, "clipBounds");
    }

    public static float a(View view) {
        return f2463a.b(view);
    }

    public static void b(View view, int i3, int i4, int i5, int i6) {
        f2463a.d(view, i3, i4, i5, i6);
    }
}

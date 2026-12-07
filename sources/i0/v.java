package i0;

import android.annotation.SuppressLint;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v f4082b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f4083a;

    public static class c extends b {
        public c() {
        }

        public c(v vVar) {
            super(vVar);
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v f4091a;

        public d() {
            this(new v((v) null));
        }

        public final void a() {
        }

        public v b() {
            throw null;
        }

        public void c(b0.b bVar) {
            throw null;
        }

        public void d(b0.b bVar) {
            throw null;
        }

        public d(v vVar) {
            this.f4091a = vVar;
        }
    }

    public static class e extends j {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static boolean f4092g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static Method f4093h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static Class<?> f4094i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static Class<?> f4095j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static Field f4096k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static Field f4097l;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WindowInsets f4098c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b0.b f4099d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public v f4100e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public b0.b f4101f;

        public e(v vVar, WindowInsets windowInsets) {
            super(vVar);
            this.f4099d = null;
            this.f4098c = windowInsets;
        }

        @SuppressLint({"PrivateApi"})
        public static void q() {
            try {
                f4093h = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                f4094i = Class.forName("android.view.ViewRootImpl");
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f4095j = cls;
                f4096k = cls.getDeclaredField("mVisibleInsets");
                f4097l = f4094i.getDeclaredField("mAttachInfo");
                f4096k.setAccessible(true);
                f4097l.setAccessible(true);
            } catch (ReflectiveOperationException e4) {
                StringBuilder sbA = android.support.v4.media.b.a("Failed to get visible insets. (Reflection error). ");
                sbA.append(e4.getMessage());
                Log.e("WindowInsetsCompat", sbA.toString(), e4);
            }
            f4092g = true;
        }

        @Override // i0.v.j
        public void d(View view) {
            b0.b bVarP = p(view);
            if (bVarP == null) {
                bVarP = b0.b.f2371e;
            }
            r(bVarP);
        }

        @Override // i0.v.j
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f4101f, ((e) obj).f4101f);
            }
            return false;
        }

        @Override // i0.v.j
        public final b0.b i() {
            if (this.f4099d == null) {
                this.f4099d = b0.b.a(this.f4098c.getSystemWindowInsetLeft(), this.f4098c.getSystemWindowInsetTop(), this.f4098c.getSystemWindowInsetRight(), this.f4098c.getSystemWindowInsetBottom());
            }
            return this.f4099d;
        }

        @Override // i0.v.j
        public v j(int i3, int i4, int i5, int i6) {
            d bVar;
            v vVarI = v.i(this.f4098c);
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 30) {
                bVar = new c(vVarI);
            } else {
                bVar = i7 >= 29 ? new b(vVarI) : new a(vVarI);
            }
            bVar.d(v.f(i(), i3, i4, i5, i6));
            bVar.c(v.f(g(), i3, i4, i5, i6));
            return bVar.b();
        }

        @Override // i0.v.j
        public boolean l() {
            return this.f4098c.isRound();
        }

        @Override // i0.v.j
        public void m(b0.b[] bVarArr) {
        }

        @Override // i0.v.j
        public void n(v vVar) {
            this.f4100e = vVar;
        }

        public final b0.b p(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f4092g) {
                q();
            }
            Method method = f4093h;
            if (method != null && f4095j != null && f4096k != null) {
                try {
                    Object objInvoke = method.invoke(view, new Object[0]);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f4096k.get(f4097l.get(objInvoke));
                    if (rect != null) {
                        return b0.b.a(rect.left, rect.top, rect.right, rect.bottom);
                    }
                    return null;
                } catch (ReflectiveOperationException e4) {
                    StringBuilder sbA = android.support.v4.media.b.a("Failed to get visible insets. (Reflection error). ");
                    sbA.append(e4.getMessage());
                    Log.e("WindowInsetsCompat", sbA.toString(), e4);
                }
            }
            return null;
        }

        public void r(b0.b bVar) {
            this.f4101f = bVar;
        }
    }

    public static class f extends e {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public b0.b f4102m;

        public f(v vVar, WindowInsets windowInsets) {
            super(vVar, windowInsets);
            this.f4102m = null;
        }

        @Override // i0.v.j
        public v b() {
            return v.i(this.f4098c.consumeStableInsets());
        }

        @Override // i0.v.j
        public v c() {
            return v.i(this.f4098c.consumeSystemWindowInsets());
        }

        @Override // i0.v.j
        public final b0.b g() {
            if (this.f4102m == null) {
                this.f4102m = b0.b.a(this.f4098c.getStableInsetLeft(), this.f4098c.getStableInsetTop(), this.f4098c.getStableInsetRight(), this.f4098c.getStableInsetBottom());
            }
            return this.f4102m;
        }

        @Override // i0.v.j
        public boolean k() {
            return this.f4098c.isConsumed();
        }

        @Override // i0.v.j
        public void o(b0.b bVar) {
            this.f4102m = bVar;
        }
    }

    public static class g extends f {
        public g(v vVar, WindowInsets windowInsets) {
            super(vVar, windowInsets);
        }

        @Override // i0.v.j
        public v a() {
            return v.i(this.f4098c.consumeDisplayCutout());
        }

        @Override // i0.v.j
        public i0.d e() {
            DisplayCutout displayCutout = this.f4098c.getDisplayCutout();
            if (displayCutout == null) {
                return null;
            }
            return new i0.d(displayCutout);
        }

        @Override // i0.v.e, i0.v.j
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Objects.equals(this.f4098c, gVar.f4098c) && Objects.equals(this.f4101f, gVar.f4101f);
        }

        @Override // i0.v.j
        public int hashCode() {
            return this.f4098c.hashCode();
        }
    }

    public static class h extends g {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public b0.b f4103n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public b0.b f4104o;

        public h(v vVar, WindowInsets windowInsets) {
            super(vVar, windowInsets);
            this.f4103n = null;
            this.f4104o = null;
        }

        @Override // i0.v.j
        public b0.b f() {
            if (this.f4104o == null) {
                Insets mandatorySystemGestureInsets = this.f4098c.getMandatorySystemGestureInsets();
                this.f4104o = b0.b.a(mandatorySystemGestureInsets.left, mandatorySystemGestureInsets.top, mandatorySystemGestureInsets.right, mandatorySystemGestureInsets.bottom);
            }
            return this.f4104o;
        }

        @Override // i0.v.j
        public b0.b h() {
            if (this.f4103n == null) {
                Insets systemGestureInsets = this.f4098c.getSystemGestureInsets();
                this.f4103n = b0.b.a(systemGestureInsets.left, systemGestureInsets.top, systemGestureInsets.right, systemGestureInsets.bottom);
            }
            return this.f4103n;
        }

        @Override // i0.v.e, i0.v.j
        public v j(int i3, int i4, int i5, int i6) {
            return v.i(this.f4098c.inset(i3, i4, i5, i6));
        }

        @Override // i0.v.f, i0.v.j
        public void o(b0.b bVar) {
        }
    }

    public static class i extends h {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final v f4105p = v.i(WindowInsets.CONSUMED);

        public i(v vVar, WindowInsets windowInsets) {
            super(vVar, windowInsets);
        }

        @Override // i0.v.e, i0.v.j
        public final void d(View view) {
        }
    }

    public static class j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final v f4106b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v f4107a;

        static {
            d bVar;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                bVar = new c();
            } else {
                bVar = i3 >= 29 ? new b() : new a();
            }
            f4106b = bVar.b().f4083a.a().f4083a.b().a();
        }

        public j(v vVar) {
            this.f4107a = vVar;
        }

        public v a() {
            return this.f4107a;
        }

        public v b() {
            return this.f4107a;
        }

        public v c() {
            return this.f4107a;
        }

        public void d(View view) {
        }

        public i0.d e() {
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return l() == jVar.l() && k() == jVar.k() && Objects.equals(i(), jVar.i()) && Objects.equals(g(), jVar.g()) && Objects.equals(e(), jVar.e());
        }

        public b0.b f() {
            return i();
        }

        public b0.b g() {
            return b0.b.f2371e;
        }

        public b0.b h() {
            return i();
        }

        public int hashCode() {
            return Objects.hash(Boolean.valueOf(l()), Boolean.valueOf(k()), i(), g(), e());
        }

        public b0.b i() {
            return b0.b.f2371e;
        }

        public v j(int i3, int i4, int i5, int i6) {
            return f4106b;
        }

        public boolean k() {
            return false;
        }

        public boolean l() {
            return false;
        }

        public void m(b0.b[] bVarArr) {
        }

        public void n(v vVar) {
        }

        public void o(b0.b bVar) {
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f4082b = i.f4105p;
        } else {
            f4082b = j.f4106b;
        }
    }

    public v(WindowInsets windowInsets) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            this.f4083a = new i(this, windowInsets);
            return;
        }
        if (i3 >= 29) {
            this.f4083a = new h(this, windowInsets);
        } else if (i3 >= 28) {
            this.f4083a = new g(this, windowInsets);
        } else {
            this.f4083a = new f(this, windowInsets);
        }
    }

    public static b0.b f(b0.b bVar, int i3, int i4, int i5, int i6) {
        int iMax = Math.max(0, bVar.f2372a - i3);
        int iMax2 = Math.max(0, bVar.f2373b - i4);
        int iMax3 = Math.max(0, bVar.f2374c - i5);
        int iMax4 = Math.max(0, bVar.f2375d - i6);
        return (iMax == i3 && iMax2 == i4 && iMax3 == i5 && iMax4 == i6) ? bVar : b0.b.a(iMax, iMax2, iMax3, iMax4);
    }

    public static v i(WindowInsets windowInsets) {
        return j(windowInsets, null);
    }

    public static v j(WindowInsets windowInsets, View view) {
        Objects.requireNonNull(windowInsets);
        v vVar = new v(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            vVar.f4083a.n(o.d.a(view));
            vVar.f4083a.d(view.getRootView());
        }
        return vVar;
    }

    @Deprecated
    public v a() {
        return this.f4083a.c();
    }

    @Deprecated
    public int b() {
        return this.f4083a.i().f2375d;
    }

    @Deprecated
    public int c() {
        return this.f4083a.i().f2372a;
    }

    @Deprecated
    public int d() {
        return this.f4083a.i().f2374c;
    }

    @Deprecated
    public int e() {
        return this.f4083a.i().f2373b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v) {
            return Objects.equals(this.f4083a, ((v) obj).f4083a);
        }
        return false;
    }

    public boolean g() {
        return this.f4083a.k();
    }

    public WindowInsets h() {
        j jVar = this.f4083a;
        if (jVar instanceof e) {
            return ((e) jVar).f4098c;
        }
        return null;
    }

    public int hashCode() {
        j jVar = this.f4083a;
        if (jVar == null) {
            return 0;
        }
        return jVar.hashCode();
    }

    public static class a extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static Field f4084d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static boolean f4085e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static Constructor<WindowInsets> f4086f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static boolean f4087g = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WindowInsets f4088b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b0.b f4089c;

        public a() {
            this.f4088b = e();
        }

        public static WindowInsets e() {
            if (!f4085e) {
                try {
                    f4084d = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e4);
                }
                f4085e = true;
            }
            Field field = f4084d;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e5) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e5);
                }
            }
            if (!f4087g) {
                try {
                    f4086f = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e6) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e6);
                }
                f4087g = true;
            }
            Constructor<WindowInsets> constructor = f4086f;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e7) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e7);
                }
            }
            return null;
        }

        @Override // i0.v.d
        public v b() {
            a();
            v vVarI = v.i(this.f4088b);
            vVarI.f4083a.m(null);
            vVarI.f4083a.o(this.f4089c);
            return vVarI;
        }

        @Override // i0.v.d
        public void c(b0.b bVar) {
            this.f4089c = bVar;
        }

        @Override // i0.v.d
        public void d(b0.b bVar) {
            WindowInsets windowInsets = this.f4088b;
            if (windowInsets != null) {
                this.f4088b = windowInsets.replaceSystemWindowInsets(bVar.f2372a, bVar.f2373b, bVar.f2374c, bVar.f2375d);
            }
        }

        public a(v vVar) {
            this.f4088b = vVar.h();
        }
    }

    public static class b extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WindowInsets.Builder f4090b;

        public b() {
            this.f4090b = new WindowInsets.Builder();
        }

        @Override // i0.v.d
        public v b() {
            a();
            v vVarI = v.i(this.f4090b.build());
            vVarI.f4083a.m(null);
            return vVarI;
        }

        @Override // i0.v.d
        public void c(b0.b bVar) {
            this.f4090b.setStableInsets(bVar.b());
        }

        @Override // i0.v.d
        public void d(b0.b bVar) {
            this.f4090b.setSystemWindowInsets(bVar.b());
        }

        public b(v vVar) {
            WindowInsets.Builder builder;
            WindowInsets windowInsetsH = vVar.h();
            if (windowInsetsH != null) {
                builder = new WindowInsets.Builder(windowInsetsH);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.f4090b = builder;
        }
    }

    public v(v vVar) {
        this.f4083a = new j(this);
    }
}

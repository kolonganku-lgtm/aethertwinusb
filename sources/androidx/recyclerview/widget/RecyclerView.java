package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements i0.f {
    public static final int[] A0 = {R.attr.nestedScrollingEnabled};
    public static final Class<?>[] B0;
    public static final Interpolator C0;
    public boolean A;
    public int B;
    public boolean C;
    public final AccessibilityManager D;
    public List<o> E;
    public boolean F;
    public boolean G;
    public int H;
    public int I;
    public i J;
    public EdgeEffect K;
    public EdgeEffect L;
    public EdgeEffect M;
    public EdgeEffect N;
    public j O;
    public int P;
    public int Q;
    public VelocityTracker R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public p f1878a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final int f1879b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final int f1880c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f1881d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f1882d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f1883e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f1884e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public w f1885f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f1886f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.recyclerview.widget.a f1887g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final a0 f1888g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.recyclerview.widget.c f1889h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public androidx.recyclerview.widget.o f1890h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e0 f1891i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public androidx.recyclerview.widget.o.b f1892i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1893j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final y f1894j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Runnable f1895k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public r f1896k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f1897l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public List<r> f1898l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f1899m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f1900m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final RectF f1901n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f1902n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public e f1903o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public j.b f1904o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public m f1905p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f1906p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public u f1907q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public androidx.recyclerview.widget.z f1908q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList<l> f1909r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public h f1910r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList<q> f1911s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final int[] f1912s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public q f1913t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public i0.g f1914t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1915u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final int[] f1916u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1917v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final int[] f1918v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1919w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final int[] f1920w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1921x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final List<b0> f1922x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1923y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public Runnable f1924y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1925z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final e0.b f1926z0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f1919w || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.f1915u) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.f1925z) {
                recyclerView2.f1923y = true;
            } else {
                recyclerView2.n();
            }
        }
    }

    public class a0 implements Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1928d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1929e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public OverScroller f1930f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Interpolator f1931g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f1932h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f1933i;

        public a0() {
            Interpolator interpolator = RecyclerView.C0;
            this.f1931g = interpolator;
            this.f1932h = false;
            this.f1933i = false;
            this.f1930f = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        public void a() {
            if (this.f1932h) {
                this.f1933i = true;
                return;
            }
            RecyclerView.this.removeCallbacks(this);
            RecyclerView recyclerView = RecyclerView.this;
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            recyclerView.postOnAnimation(this);
        }

        public void b(int i3, int i4, int i5, Interpolator interpolator) {
            int iRound;
            if (i5 == Integer.MIN_VALUE) {
                int iAbs = Math.abs(i3);
                int iAbs2 = Math.abs(i4);
                boolean z3 = iAbs > iAbs2;
                int iSqrt = (int) Math.sqrt(0);
                int iSqrt2 = (int) Math.sqrt((i4 * i4) + (i3 * i3));
                RecyclerView recyclerView = RecyclerView.this;
                int width = z3 ? recyclerView.getWidth() : recyclerView.getHeight();
                int i6 = width / 2;
                float f4 = width;
                float f5 = i6;
                float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f4) - 0.5f) * 0.47123894f)) * f5) + f5;
                if (iSqrt > 0) {
                    iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
                } else {
                    if (!z3) {
                        iAbs = iAbs2;
                    }
                    iRound = (int) (((iAbs / f4) + 1.0f) * 300.0f);
                }
                i5 = Math.min(iRound, 2000);
            }
            int i7 = i5;
            if (interpolator == null) {
                interpolator = RecyclerView.C0;
            }
            if (this.f1931g != interpolator) {
                this.f1931g = interpolator;
                this.f1930f = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f1929e = 0;
            this.f1928d = 0;
            RecyclerView.this.setScrollState(2);
            this.f1930f.startScroll(0, 0, i3, i4, i7);
            a();
        }

        public void c() {
            RecyclerView.this.removeCallbacks(this);
            this.f1930f.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i3;
            int i4;
            int i5;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f1905p == null) {
                c();
                return;
            }
            this.f1933i = false;
            this.f1932h = true;
            recyclerView.n();
            OverScroller overScroller = this.f1930f;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i6 = currX - this.f1928d;
                int i7 = currY - this.f1929e;
                this.f1928d = currX;
                this.f1929e = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f1920w0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.t(i6, i7, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f1920w0;
                    i6 -= iArr2[0];
                    i7 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.m(i6, i7);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f1903o != null) {
                    int[] iArr3 = recyclerView3.f1920w0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.f0(i6, i7, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f1920w0;
                    i4 = iArr4[0];
                    i3 = iArr4[1];
                    i6 -= i4;
                    i7 -= i3;
                    x xVar = recyclerView4.f1905p.f1971e;
                    if (xVar != null && !xVar.f2011d && xVar.f2012e) {
                        int iB = recyclerView4.f1894j0.b();
                        if (iB == 0) {
                            xVar.d();
                        } else if (xVar.f2008a >= iB) {
                            xVar.f2008a = iB - 1;
                            xVar.b(i4, i3);
                        } else {
                            xVar.b(i4, i3);
                        }
                    }
                } else {
                    i3 = 0;
                    i4 = 0;
                }
                if (!RecyclerView.this.f1909r.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f1920w0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.u(i4, i3, i6, i7, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f1920w0;
                int i8 = i6 - iArr6[0];
                int i9 = i7 - iArr6[1];
                if (i4 != 0 || i3 != 0) {
                    recyclerView6.v(i4, i3);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z3 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i8 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i9 != 0));
                RecyclerView recyclerView7 = RecyclerView.this;
                x xVar2 = recyclerView7.f1905p.f1971e;
                if ((xVar2 != null && xVar2.f2011d) || !z3) {
                    a();
                    RecyclerView recyclerView8 = RecyclerView.this;
                    androidx.recyclerview.widget.o oVar = recyclerView8.f1890h0;
                    if (oVar != null) {
                        oVar.a(recyclerView8, i4, i3);
                    }
                } else {
                    if (recyclerView7.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i8 < 0) {
                            i5 = -currVelocity;
                        } else {
                            i5 = i8 > 0 ? currVelocity : 0;
                        }
                        if (i9 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i9 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView recyclerView9 = RecyclerView.this;
                        Objects.requireNonNull(recyclerView9);
                        if (i5 < 0) {
                            recyclerView9.x();
                            if (recyclerView9.K.isFinished()) {
                                recyclerView9.K.onAbsorb(-i5);
                            }
                        } else if (i5 > 0) {
                            recyclerView9.y();
                            if (recyclerView9.M.isFinished()) {
                                recyclerView9.M.onAbsorb(i5);
                            }
                        }
                        if (currVelocity < 0) {
                            recyclerView9.z();
                            if (recyclerView9.L.isFinished()) {
                                recyclerView9.L.onAbsorb(-currVelocity);
                            }
                        } else if (currVelocity > 0) {
                            recyclerView9.w();
                            if (recyclerView9.N.isFinished()) {
                                recyclerView9.N.onAbsorb(currVelocity);
                            }
                        }
                        if (i5 != 0 || currVelocity != 0) {
                            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                            recyclerView9.postInvalidateOnAnimation();
                        }
                    }
                    int[] iArr7 = RecyclerView.A0;
                    androidx.recyclerview.widget.o.b bVar = RecyclerView.this.f1892i0;
                    int[] iArr8 = bVar.f2206c;
                    if (iArr8 != null) {
                        Arrays.fill(iArr8, -1);
                    }
                    bVar.f2207d = 0;
                }
            }
            x xVar3 = RecyclerView.this.f1905p.f1971e;
            if (xVar3 != null && xVar3.f2011d) {
                xVar3.b(0, 0);
            }
            this.f1932h = false;
            if (!this.f1933i) {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.n0(1);
            } else {
                RecyclerView.this.removeCallbacks(this);
                RecyclerView recyclerView10 = RecyclerView.this;
                WeakHashMap<View, i0.r> weakHashMap2 = i0.o.f4062a;
                recyclerView10.postOnAnimation(this);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j jVar = RecyclerView.this.O;
            if (jVar != null) {
                androidx.recyclerview.widget.l lVar = (androidx.recyclerview.widget.l) jVar;
                boolean z3 = !lVar.f2141h.isEmpty();
                boolean z4 = !lVar.f2143j.isEmpty();
                boolean z5 = !lVar.f2144k.isEmpty();
                boolean z6 = !lVar.f2142i.isEmpty();
                if (z3 || z4 || z6 || z5) {
                    for (b0 b0Var : lVar.f2141h) {
                        View view = b0Var.f1937d;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        lVar.f2150q.add(b0Var);
                        viewPropertyAnimatorAnimate.setDuration(lVar.f1961d).alpha(0.0f).setListener(new androidx.recyclerview.widget.g(lVar, b0Var, viewPropertyAnimatorAnimate, view)).start();
                    }
                    lVar.f2141h.clear();
                    if (z4) {
                        ArrayList<androidx.recyclerview.widget.l.b> arrayList = new ArrayList<>();
                        arrayList.addAll(lVar.f2143j);
                        lVar.f2146m.add(arrayList);
                        lVar.f2143j.clear();
                        androidx.recyclerview.widget.d dVar = new androidx.recyclerview.widget.d(lVar, arrayList);
                        if (z3) {
                            View view2 = arrayList.get(0).f2158a.f1937d;
                            long j3 = lVar.f1961d;
                            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                            view2.postOnAnimationDelayed(dVar, j3);
                        } else {
                            dVar.run();
                        }
                    }
                    if (z5) {
                        ArrayList<androidx.recyclerview.widget.l.a> arrayList2 = new ArrayList<>();
                        arrayList2.addAll(lVar.f2144k);
                        lVar.f2147n.add(arrayList2);
                        lVar.f2144k.clear();
                        androidx.recyclerview.widget.e eVar = new androidx.recyclerview.widget.e(lVar, arrayList2);
                        if (z3) {
                            View view3 = arrayList2.get(0).f2152a.f1937d;
                            long j4 = lVar.f1961d;
                            WeakHashMap<View, i0.r> weakHashMap2 = i0.o.f4062a;
                            view3.postOnAnimationDelayed(eVar, j4);
                        } else {
                            eVar.run();
                        }
                    }
                    if (z6) {
                        ArrayList<b0> arrayList3 = new ArrayList<>();
                        arrayList3.addAll(lVar.f2142i);
                        lVar.f2145l.add(arrayList3);
                        lVar.f2142i.clear();
                        androidx.recyclerview.widget.f fVar = new androidx.recyclerview.widget.f(lVar, arrayList3);
                        if (z3 || z4 || z5) {
                            long jMax = Math.max(z4 ? lVar.f1962e : 0L, z5 ? lVar.f1963f : 0L) + (z3 ? lVar.f1961d : 0L);
                            View view4 = arrayList3.get(0).f1937d;
                            WeakHashMap<View, i0.r> weakHashMap3 = i0.o.f4062a;
                            view4.postOnAnimationDelayed(fVar, jMax);
                        } else {
                            fVar.run();
                        }
                    }
                }
            }
            RecyclerView.this.f1906p0 = false;
        }
    }

    public static abstract class b0 {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final List<Object> f1936v = Collections.emptyList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final View f1937d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public WeakReference<RecyclerView> f1938e;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f1946m;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public RecyclerView f1954u;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1939f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1940g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f1941h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1942i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1943j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public b0 f1944k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public b0 f1945l = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public List<Object> f1947n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public List<Object> f1948o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f1949p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public t f1950q = null;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f1951r = false;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f1952s = 0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f1953t = -1;

        public b0(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f1937d = view;
        }

        public void a(Object obj) {
            if (obj == null) {
                b(1024);
                return;
            }
            if ((1024 & this.f1946m) == 0) {
                if (this.f1947n == null) {
                    ArrayList arrayList = new ArrayList();
                    this.f1947n = arrayList;
                    this.f1948o = Collections.unmodifiableList(arrayList);
                }
                this.f1947n.add(obj);
            }
        }

        public void b(int i3) {
            this.f1946m = i3 | this.f1946m;
        }

        public void c() {
            this.f1940g = -1;
            this.f1943j = -1;
        }

        public void d() {
            this.f1946m &= -33;
        }

        public final int e() {
            RecyclerView recyclerView = this.f1954u;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.H(this);
        }

        public final int f() {
            int i3 = this.f1943j;
            return i3 == -1 ? this.f1939f : i3;
        }

        public List<Object> g() {
            if ((this.f1946m & 1024) != 0) {
                return f1936v;
            }
            List<Object> list = this.f1947n;
            return (list == null || list.size() == 0) ? f1936v : this.f1948o;
        }

        public boolean h(int i3) {
            return (i3 & this.f1946m) != 0;
        }

        public boolean i() {
            return (this.f1937d.getParent() == null || this.f1937d.getParent() == this.f1954u) ? false : true;
        }

        public boolean j() {
            return (this.f1946m & 1) != 0;
        }

        public boolean k() {
            return (this.f1946m & 4) != 0;
        }

        public final boolean l() {
            if ((this.f1946m & 16) == 0) {
                View view = this.f1937d;
                WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                if (!view.hasTransientState()) {
                    return true;
                }
            }
            return false;
        }

        public boolean m() {
            return (this.f1946m & 8) != 0;
        }

        public boolean n() {
            return this.f1950q != null;
        }

        public boolean o() {
            return (this.f1946m & 256) != 0;
        }

        public boolean p() {
            return (this.f1946m & 2) != 0;
        }

        public void q(int i3, boolean z3) {
            if (this.f1940g == -1) {
                this.f1940g = this.f1939f;
            }
            if (this.f1943j == -1) {
                this.f1943j = this.f1939f;
            }
            if (z3) {
                this.f1943j += i3;
            }
            this.f1939f += i3;
            if (this.f1937d.getLayoutParams() != null) {
                ((n) this.f1937d.getLayoutParams()).f1990c = true;
            }
        }

        public void r() {
            this.f1946m = 0;
            this.f1939f = -1;
            this.f1940g = -1;
            this.f1941h = -1L;
            this.f1943j = -1;
            this.f1949p = 0;
            this.f1944k = null;
            this.f1945l = null;
            List<Object> list = this.f1947n;
            if (list != null) {
                list.clear();
            }
            this.f1946m &= -1025;
            this.f1952s = 0;
            this.f1953t = -1;
            RecyclerView.k(this);
        }

        public void s(int i3, int i4) {
            this.f1946m = (i3 & i4) | (this.f1946m & (~i4));
        }

        public final void t(boolean z3) {
            int i3 = this.f1949p;
            int i4 = z3 ? i3 - 1 : i3 + 1;
            this.f1949p = i4;
            if (i4 < 0) {
                this.f1949p = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z3 && i4 == 1) {
                this.f1946m |= 16;
            } else if (z3 && i4 == 0) {
                this.f1946m &= -17;
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f1939f + " id=" + this.f1941h + ", oldPos=" + this.f1940g + ", pLpos:" + this.f1943j);
            if (n()) {
                sb.append(" scrap ");
                sb.append(this.f1951r ? "[changeScrap]" : "[attachedScrap]");
            }
            if (k()) {
                sb.append(" invalid");
            }
            if (!j()) {
                sb.append(" unbound");
            }
            boolean z3 = true;
            if ((this.f1946m & 2) != 0) {
                sb.append(" update");
            }
            if (m()) {
                sb.append(" removed");
            }
            if (u()) {
                sb.append(" ignored");
            }
            if (o()) {
                sb.append(" tmpDetached");
            }
            if (!l()) {
                StringBuilder sbA = android.support.v4.media.b.a(" not recyclable(");
                sbA.append(this.f1949p);
                sbA.append(")");
                sb.append(sbA.toString());
            }
            if ((this.f1946m & 512) == 0 && !k()) {
                z3 = false;
            }
            if (z3) {
                sb.append(" undefined adapter position");
            }
            if (this.f1937d.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        public boolean u() {
            return (this.f1946m & 128) != 0;
        }

        public boolean v() {
            return (this.f1946m & 32) != 0;
        }
    }

    public static class c implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f4) {
            float f5 = f4 - 1.0f;
            return (f5 * f5 * f5 * f5 * f5) + 1.0f;
        }
    }

    public class d implements e0.b {
        public d() {
        }

        public void a(b0 b0Var, j.c cVar, j.c cVar2) {
            boolean zI;
            int i3;
            int i4;
            RecyclerView recyclerView = RecyclerView.this;
            Objects.requireNonNull(recyclerView);
            b0Var.t(false);
            androidx.recyclerview.widget.b0 b0Var2 = (androidx.recyclerview.widget.b0) recyclerView.O;
            Objects.requireNonNull(b0Var2);
            if (cVar == null || ((i3 = cVar.f1964a) == (i4 = cVar2.f1964a) && cVar.f1965b == cVar2.f1965b)) {
                androidx.recyclerview.widget.l lVar = (androidx.recyclerview.widget.l) b0Var2;
                lVar.n(b0Var);
                b0Var.f1937d.setAlpha(0.0f);
                lVar.f2142i.add(b0Var);
                zI = true;
            } else {
                zI = b0Var2.i(b0Var, i3, cVar.f1965b, i4, cVar2.f1965b);
            }
            if (zI) {
                recyclerView.X();
            }
        }

        public void b(b0 b0Var, j.c cVar, j.c cVar2) {
            boolean zI;
            RecyclerView.this.f1883e.k(b0Var);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f(b0Var);
            b0Var.t(false);
            androidx.recyclerview.widget.b0 b0Var2 = (androidx.recyclerview.widget.b0) recyclerView.O;
            Objects.requireNonNull(b0Var2);
            int i3 = cVar.f1964a;
            int i4 = cVar.f1965b;
            View view = b0Var.f1937d;
            int left = cVar2 == null ? view.getLeft() : cVar2.f1964a;
            int top = cVar2 == null ? view.getTop() : cVar2.f1965b;
            if (b0Var.m() || (i3 == left && i4 == top)) {
                androidx.recyclerview.widget.l lVar = (androidx.recyclerview.widget.l) b0Var2;
                lVar.n(b0Var);
                lVar.f2141h.add(b0Var);
                zI = true;
            } else {
                view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                zI = b0Var2.i(b0Var, i3, i4, left, top);
            }
            if (zI) {
                recyclerView.X();
            }
        }
    }

    public static abstract class e<VH extends b0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f1956a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1957b = false;

        public abstract int c();

        public long d(int i3) {
            return -1L;
        }

        public int e(int i3) {
            return 0;
        }

        public void f(RecyclerView recyclerView) {
        }

        public abstract void g(VH vh, int i3);

        public abstract VH h(ViewGroup viewGroup, int i3);

        public void i(RecyclerView recyclerView) {
        }

        public boolean j(VH vh) {
            return false;
        }

        public void k(VH vh) {
        }

        public void l(VH vh) {
        }

        public void m(boolean z3) {
            if (this.f1956a.a()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.f1957b = z3;
        }
    }

    public static class f extends Observable<g> {
        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((g) ((Observable) this).mObservers.get(size)).a();
            }
        }

        public void c(int i3, int i4, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((g) ((Observable) this).mObservers.get(size)).c(i3, i4, obj);
            }
        }

        public void d(int i3, int i4) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((g) ((Observable) this).mObservers.get(size)).d(i3, i4);
            }
        }
    }

    public static abstract class g {
        public void a() {
        }

        public void b(int i3, int i4) {
        }

        public void c(int i3, int i4, Object obj) {
            b(i3, i4);
        }

        public void d(int i3, int i4) {
        }
    }

    public interface h {
        int a(int i3, int i4);
    }

    public static class i {
        public EdgeEffect a(RecyclerView recyclerView) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public static abstract class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b f1958a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<a> f1959b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f1960c = 120;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f1961d = 120;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f1962e = 250;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f1963f = 250;

        public interface a {
            void a();
        }

        public interface b {
        }

        public static class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1964a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f1965b;
        }

        public static int b(b0 b0Var) {
            int i3 = b0Var.f1946m & 14;
            if (b0Var.k()) {
                return 4;
            }
            if ((i3 & 4) != 0) {
                return i3;
            }
            int i4 = b0Var.f1940g;
            int iE = b0Var.e();
            return (i4 == -1 || iE == -1 || i4 == iE) ? i3 : i3 | 2048;
        }

        public abstract boolean a(b0 b0Var, b0 b0Var2, c cVar, c cVar2);

        public final void c(b0 b0Var) {
            b bVar = this.f1958a;
            if (bVar != null) {
                k kVar = (k) bVar;
                Objects.requireNonNull(kVar);
                boolean z3 = true;
                b0Var.t(true);
                if (b0Var.f1944k != null && b0Var.f1945l == null) {
                    b0Var.f1944k = null;
                }
                b0Var.f1945l = null;
                if ((b0Var.f1946m & 16) != 0) {
                    return;
                }
                RecyclerView recyclerView = RecyclerView.this;
                View view = b0Var.f1937d;
                recyclerView.k0();
                androidx.recyclerview.widget.c cVar = recyclerView.f1889h;
                int iIndexOfChild = ((androidx.recyclerview.widget.x) cVar.f2090a).f2237a.indexOfChild(view);
                if (iIndexOfChild == -1) {
                    cVar.l(view);
                } else if (cVar.f2091b.d(iIndexOfChild)) {
                    cVar.f2091b.f(iIndexOfChild);
                    cVar.l(view);
                    ((androidx.recyclerview.widget.x) cVar.f2090a).c(iIndexOfChild);
                } else {
                    z3 = false;
                }
                if (z3) {
                    b0 b0VarK = RecyclerView.K(view);
                    recyclerView.f1883e.k(b0VarK);
                    recyclerView.f1883e.h(b0VarK);
                }
                recyclerView.m0(!z3);
                if (z3 || !b0Var.o()) {
                    return;
                }
                RecyclerView.this.removeDetachedView(b0Var.f1937d, false);
            }
        }

        public final void d() {
            int size = this.f1959b.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.f1959b.get(i3).a();
            }
            this.f1959b.clear();
        }

        public abstract void e(b0 b0Var);

        public abstract void f();

        public abstract boolean g();

        public c h(b0 b0Var) {
            c cVar = new c();
            View view = b0Var.f1937d;
            cVar.f1964a = view.getLeft();
            cVar.f1965b = view.getTop();
            view.getRight();
            view.getBottom();
            return cVar;
        }
    }

    public class k implements j.b {
        public k() {
        }
    }

    public static abstract class l {
        public void d(Rect rect, View view, RecyclerView recyclerView, y yVar) {
            ((n) view.getLayoutParams()).a();
            rect.set(0, 0, 0, 0);
        }

        public void e(Canvas canvas, RecyclerView recyclerView, y yVar) {
        }

        public void f(Canvas canvas, RecyclerView recyclerView, y yVar) {
        }
    }

    public static abstract class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.recyclerview.widget.c f1967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView f1968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public d0 f1969c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public d0 f1970d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public x f1971e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f1972f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f1973g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f1974h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f1975i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1976j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f1977k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f1978l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f1979m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f1980n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f1981o;

        public class a implements d0.b {
            public a() {
            }

            @Override // androidx.recyclerview.widget.d0.b
            public int a() {
                m mVar = m.this;
                return mVar.f1980n - mVar.N();
            }

            @Override // androidx.recyclerview.widget.d0.b
            public int b() {
                return m.this.M();
            }

            @Override // androidx.recyclerview.widget.d0.b
            public int c(View view) {
                return m.this.E(view) + ((ViewGroup.MarginLayoutParams) ((n) view.getLayoutParams())).rightMargin;
            }

            @Override // androidx.recyclerview.widget.d0.b
            public int d(View view) {
                return m.this.B(view) - ((ViewGroup.MarginLayoutParams) ((n) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.d0.b
            public View e(int i3) {
                return m.this.w(i3);
            }
        }

        public class b implements d0.b {
            public b() {
            }

            @Override // androidx.recyclerview.widget.d0.b
            public int a() {
                m mVar = m.this;
                return mVar.f1981o - mVar.L();
            }

            @Override // androidx.recyclerview.widget.d0.b
            public int b() {
                return m.this.O();
            }

            @Override // androidx.recyclerview.widget.d0.b
            public int c(View view) {
                return m.this.A(view) + ((ViewGroup.MarginLayoutParams) ((n) view.getLayoutParams())).bottomMargin;
            }

            @Override // androidx.recyclerview.widget.d0.b
            public int d(View view) {
                return m.this.F(view) - ((ViewGroup.MarginLayoutParams) ((n) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.d0.b
            public View e(int i3) {
                return m.this.w(i3);
            }
        }

        public interface c {
        }

        public static class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1984a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f1985b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f1986c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f1987d;
        }

        public m() {
            a aVar = new a();
            b bVar = new b();
            this.f1969c = new d0(aVar);
            this.f1970d = new d0(bVar);
            this.f1972f = false;
            this.f1973g = false;
            this.f1974h = true;
            this.f1975i = true;
        }

        public static d Q(Context context, AttributeSet attributeSet, int i3, int i4) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, y0.a.f5242a, i3, i4);
            dVar.f1984a = typedArrayObtainStyledAttributes.getInt(0, 1);
            dVar.f1985b = typedArrayObtainStyledAttributes.getInt(10, 1);
            dVar.f1986c = typedArrayObtainStyledAttributes.getBoolean(9, false);
            dVar.f1987d = typedArrayObtainStyledAttributes.getBoolean(11, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        public static boolean U(int i3, int i4, int i5) {
            int mode = View.MeasureSpec.getMode(i4);
            int size = View.MeasureSpec.getSize(i4);
            if (i5 > 0 && i3 != i5) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i3;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i3;
            }
            return true;
        }

        public static int h(int i3, int i4, int i5) {
            int mode = View.MeasureSpec.getMode(i3);
            int size = View.MeasureSpec.getSize(i3);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i4, i5) : size;
            }
            return Math.min(size, Math.max(i4, i5));
        }

        /* JADX WARN: Code duplicated, block: B:12:0x001c  */
        /* JADX WARN: Code duplicated, block: B:14:0x0020  */
        /* JADX WARN: Code duplicated, block: B:21:0x002f  */
        public static int y(int i3, int i4, int i5, int i6, boolean z3) {
            int iMax = Math.max(0, i3 - i5);
            if (z3) {
                if (i6 >= 0) {
                    i4 = 1073741824;
                } else if (i6 != -1 || (i4 != Integer.MIN_VALUE && (i4 == 0 || i4 != 1073741824))) {
                    i4 = 0;
                    i6 = 0;
                } else {
                    i6 = iMax;
                }
            } else if (i6 >= 0) {
                i4 = 1073741824;
            } else if (i6 == -1) {
                i6 = iMax;
            } else if (i6 != -2) {
                i4 = 0;
                i6 = 0;
            } else if (i4 == Integer.MIN_VALUE || i4 == 1073741824) {
                i6 = iMax;
                i4 = Integer.MIN_VALUE;
            } else {
                i6 = iMax;
                i4 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i6, i4);
        }

        public int A(View view) {
            return view.getBottom() + ((n) view.getLayoutParams()).f1989b.bottom;
        }

        public void A0(int i3, int i4) {
            this.f1980n = View.MeasureSpec.getSize(i3);
            int mode = View.MeasureSpec.getMode(i3);
            this.f1978l = mode;
            if (mode == 0) {
                int[] iArr = RecyclerView.A0;
            }
            this.f1981o = View.MeasureSpec.getSize(i4);
            int mode2 = View.MeasureSpec.getMode(i4);
            this.f1979m = mode2;
            if (mode2 == 0) {
                int[] iArr2 = RecyclerView.A0;
            }
        }

        public int B(View view) {
            return view.getLeft() - ((n) view.getLayoutParams()).f1989b.left;
        }

        public void B0(Rect rect, int i3, int i4) {
            int iN = N() + M() + rect.width();
            int iL = L() + O() + rect.height();
            this.f1968b.setMeasuredDimension(h(i3, iN, K()), h(i4, iL, J()));
        }

        public int C(View view) {
            Rect rect = ((n) view.getLayoutParams()).f1989b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public void C0(int i3, int i4) {
            int iX = x();
            if (iX == 0) {
                this.f1968b.o(i3, i4);
                return;
            }
            int i5 = Integer.MIN_VALUE;
            int i6 = Integer.MAX_VALUE;
            int i7 = Integer.MAX_VALUE;
            int i8 = Integer.MIN_VALUE;
            for (int i9 = 0; i9 < iX; i9++) {
                View viewW = w(i9);
                Rect rect = this.f1968b.f1897l;
                RecyclerView.L(viewW, rect);
                int i10 = rect.left;
                if (i10 < i6) {
                    i6 = i10;
                }
                int i11 = rect.right;
                if (i11 > i5) {
                    i5 = i11;
                }
                int i12 = rect.top;
                if (i12 < i7) {
                    i7 = i12;
                }
                int i13 = rect.bottom;
                if (i13 > i8) {
                    i8 = i13;
                }
            }
            this.f1968b.f1897l.set(i6, i7, i5, i8);
            B0(this.f1968b.f1897l, i3, i4);
        }

        public int D(View view) {
            Rect rect = ((n) view.getLayoutParams()).f1989b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public void D0(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f1968b = null;
                this.f1967a = null;
                this.f1980n = 0;
                this.f1981o = 0;
            } else {
                this.f1968b = recyclerView;
                this.f1967a = recyclerView.f1889h;
                this.f1980n = recyclerView.getWidth();
                this.f1981o = recyclerView.getHeight();
            }
            this.f1978l = 1073741824;
            this.f1979m = 1073741824;
        }

        public int E(View view) {
            return view.getRight() + ((n) view.getLayoutParams()).f1989b.right;
        }

        public boolean E0(View view, int i3, int i4, n nVar) {
            return (!view.isLayoutRequested() && this.f1974h && U(view.getWidth(), i3, ((ViewGroup.MarginLayoutParams) nVar).width) && U(view.getHeight(), i4, ((ViewGroup.MarginLayoutParams) nVar).height)) ? false : true;
        }

        public int F(View view) {
            return view.getTop() - ((n) view.getLayoutParams()).f1989b.top;
        }

        public boolean F0() {
            return false;
        }

        public View G() {
            View focusedChild;
            RecyclerView recyclerView = this.f1968b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f1967a.f2092c.contains(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public boolean G0(View view, int i3, int i4, n nVar) {
            return (this.f1974h && U(view.getMeasuredWidth(), i3, ((ViewGroup.MarginLayoutParams) nVar).width) && U(view.getMeasuredHeight(), i4, ((ViewGroup.MarginLayoutParams) nVar).height)) ? false : true;
        }

        public int H() {
            RecyclerView recyclerView = this.f1968b;
            e adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.c();
            }
            return 0;
        }

        public void H0(RecyclerView recyclerView, y yVar, int i3) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public int I() {
            RecyclerView recyclerView = this.f1968b;
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            return recyclerView.getLayoutDirection();
        }

        public void I0(x xVar) {
            x xVar2 = this.f1971e;
            if (xVar2 != null && xVar != xVar2 && xVar2.f2012e) {
                xVar2.d();
            }
            this.f1971e = xVar;
            RecyclerView recyclerView = this.f1968b;
            recyclerView.f1888g0.c();
            if (xVar.f2015h) {
                StringBuilder sbA = android.support.v4.media.b.a("An instance of ");
                sbA.append(xVar.getClass().getSimpleName());
                sbA.append(" was started more than once. Each instance of");
                sbA.append(xVar.getClass().getSimpleName());
                sbA.append(" is intended to only be used once. You should create a new instance for each use.");
                Log.w("RecyclerView", sbA.toString());
            }
            xVar.f2009b = recyclerView;
            xVar.f2010c = this;
            int i3 = xVar.f2008a;
            if (i3 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f1894j0.f2023a = i3;
            xVar.f2012e = true;
            xVar.f2011d = true;
            xVar.f2013f = recyclerView.f1905p.s(i3);
            xVar.f2009b.f1888g0.a();
            xVar.f2015h = true;
        }

        public int J() {
            RecyclerView recyclerView = this.f1968b;
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            return recyclerView.getMinimumHeight();
        }

        public boolean J0() {
            return false;
        }

        public int K() {
            RecyclerView recyclerView = this.f1968b;
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            return recyclerView.getMinimumWidth();
        }

        public int L() {
            RecyclerView recyclerView = this.f1968b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int M() {
            RecyclerView recyclerView = this.f1968b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int N() {
            RecyclerView recyclerView = this.f1968b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public int O() {
            RecyclerView recyclerView = this.f1968b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int P(View view) {
            return ((n) view.getLayoutParams()).a();
        }

        public int R(t tVar, y yVar) {
            RecyclerView recyclerView = this.f1968b;
            if (recyclerView == null || recyclerView.f1903o == null || !f()) {
                return 1;
            }
            return this.f1968b.f1903o.c();
        }

        public void S(View view, boolean z3, Rect rect) {
            Matrix matrix;
            if (z3) {
                Rect rect2 = ((n) view.getLayoutParams()).f1989b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f1968b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f1968b.f1901n;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public boolean T() {
            return false;
        }

        public void V(View view, int i3, int i4, int i5, int i6) {
            n nVar = (n) view.getLayoutParams();
            Rect rect = nVar.f1989b;
            view.layout(i3 + rect.left + ((ViewGroup.MarginLayoutParams) nVar).leftMargin, i4 + rect.top + ((ViewGroup.MarginLayoutParams) nVar).topMargin, (i5 - rect.right) - ((ViewGroup.MarginLayoutParams) nVar).rightMargin, (i6 - rect.bottom) - ((ViewGroup.MarginLayoutParams) nVar).bottomMargin);
        }

        public void W(int i3) {
            RecyclerView recyclerView = this.f1968b;
            if (recyclerView != null) {
                int iE = recyclerView.f1889h.e();
                for (int i4 = 0; i4 < iE; i4++) {
                    recyclerView.f1889h.d(i4).offsetLeftAndRight(i3);
                }
            }
        }

        public void X(int i3) {
            RecyclerView recyclerView = this.f1968b;
            if (recyclerView != null) {
                int iE = recyclerView.f1889h.e();
                for (int i4 = 0; i4 < iE; i4++) {
                    recyclerView.f1889h.d(i4).offsetTopAndBottom(i3);
                }
            }
        }

        public void Y(RecyclerView recyclerView, t tVar) {
        }

        public View Z(View view, int i3, t tVar, y yVar) {
            return null;
        }

        public void a0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f1968b;
            t tVar = recyclerView.f1883e;
            y yVar = recyclerView.f1894j0;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z3 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f1968b.canScrollVertically(-1) && !this.f1968b.canScrollHorizontally(-1) && !this.f1968b.canScrollHorizontally(1)) {
                z3 = false;
            }
            accessibilityEvent.setScrollable(z3);
            e eVar = this.f1968b.f1903o;
            if (eVar != null) {
                accessibilityEvent.setItemCount(eVar.c());
            }
        }

        public void b(View view) {
            c(view, -1, false);
        }

        public void b0(t tVar, y yVar, j0.b bVar) {
            if (this.f1968b.canScrollVertically(-1) || this.f1968b.canScrollHorizontally(-1)) {
                bVar.f4163a.addAction(8192);
                bVar.f4163a.setScrollable(true);
            }
            if (this.f1968b.canScrollVertically(1) || this.f1968b.canScrollHorizontally(1)) {
                bVar.f4163a.addAction(4096);
                bVar.f4163a.setScrollable(true);
            }
            bVar.m(j0.b.C0057b.a(R(tVar, yVar), z(tVar, yVar), false, 0));
        }

        public final void c(View view, int i3, boolean z3) {
            b0 b0VarK = RecyclerView.K(view);
            if (z3 || b0VarK.m()) {
                this.f1968b.f1891i.a(b0VarK);
            } else {
                this.f1968b.f1891i.f(b0VarK);
            }
            n nVar = (n) view.getLayoutParams();
            if (b0VarK.v() || b0VarK.n()) {
                if (b0VarK.n()) {
                    b0VarK.f1950q.k(b0VarK);
                } else {
                    b0VarK.d();
                }
                this.f1967a.b(view, i3, view.getLayoutParams(), false);
            } else {
                if (view.getParent() == this.f1968b) {
                    int iJ = this.f1967a.j(view);
                    if (i3 == -1) {
                        i3 = this.f1967a.e();
                    }
                    if (iJ == -1) {
                        StringBuilder sbA = android.support.v4.media.b.a("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                        sbA.append(this.f1968b.indexOfChild(view));
                        throw new IllegalStateException(androidx.recyclerview.widget.b.a(this.f1968b, sbA));
                    }
                    if (iJ != i3) {
                        m mVar = this.f1968b.f1905p;
                        View viewW = mVar.w(iJ);
                        if (viewW == null) {
                            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iJ + mVar.f1968b.toString());
                        }
                        mVar.w(iJ);
                        mVar.f1967a.c(iJ);
                        n nVar2 = (n) viewW.getLayoutParams();
                        b0 b0VarK2 = RecyclerView.K(viewW);
                        if (b0VarK2.m()) {
                            mVar.f1968b.f1891i.a(b0VarK2);
                        } else {
                            mVar.f1968b.f1891i.f(b0VarK2);
                        }
                        mVar.f1967a.b(viewW, i3, nVar2, b0VarK2.m());
                    }
                } else {
                    this.f1967a.a(view, i3, false);
                    nVar.f1990c = true;
                    x xVar = this.f1971e;
                    if (xVar != null && xVar.f2012e) {
                        Objects.requireNonNull(xVar.f2009b);
                        b0 b0VarK3 = RecyclerView.K(view);
                        if ((b0VarK3 != null ? b0VarK3.f() : -1) == xVar.f2008a) {
                            xVar.f2013f = view;
                        }
                    }
                }
            }
            if (nVar.f1991d) {
                b0VarK.f1937d.invalidate();
                nVar.f1991d = false;
            }
        }

        public void c0(View view, j0.b bVar) {
            b0 b0VarK = RecyclerView.K(view);
            if (b0VarK == null || b0VarK.m() || this.f1967a.k(b0VarK.f1937d)) {
                return;
            }
            RecyclerView recyclerView = this.f1968b;
            d0(recyclerView.f1883e, recyclerView.f1894j0, view, bVar);
        }

        public void d(String str) {
            RecyclerView recyclerView = this.f1968b;
            if (recyclerView != null) {
                recyclerView.i(str);
            }
        }

        public void d0(t tVar, y yVar, View view, j0.b bVar) {
            bVar.n(j0.b.c.a(f() ? P(view) : 0, 1, e() ? P(view) : 0, 1, false, false));
        }

        public boolean e() {
            return false;
        }

        public void e0(RecyclerView recyclerView, int i3, int i4) {
        }

        public boolean f() {
            return false;
        }

        public void f0(RecyclerView recyclerView) {
        }

        public boolean g(n nVar) {
            return nVar != null;
        }

        public void g0(RecyclerView recyclerView, int i3, int i4, int i5) {
        }

        public void h0(RecyclerView recyclerView, int i3, int i4) {
        }

        public void i(int i3, int i4, y yVar, c cVar) {
        }

        public void i0(RecyclerView recyclerView, int i3, int i4, Object obj) {
        }

        public void j(int i3, c cVar) {
        }

        public void j0(t tVar, y yVar) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public int k(y yVar) {
            return 0;
        }

        public void k0(y yVar) {
        }

        public int l(y yVar) {
            return 0;
        }

        public void l0(Parcelable parcelable) {
        }

        public int m(y yVar) {
            return 0;
        }

        public Parcelable m0() {
            return null;
        }

        public int n(y yVar) {
            return 0;
        }

        public void n0(int i3) {
        }

        public int o(y yVar) {
            return 0;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0069 A[PHI: r8
          0x0069: PHI (r8v8 int) = (r8v4 int), (r8v12 int) binds: [B:22:0x0058, B:15:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
        public boolean o0(t tVar, y yVar, int i3, Bundle bundle) {
            int iO;
            int iM;
            int i4;
            int i5;
            RecyclerView recyclerView = this.f1968b;
            if (recyclerView == null) {
                return false;
            }
            if (i3 == 4096) {
                iO = recyclerView.canScrollVertically(1) ? (this.f1981o - O()) - L() : 0;
                if (this.f1968b.canScrollHorizontally(1)) {
                    iM = (this.f1980n - M()) - N();
                    i4 = iO;
                    i5 = iM;
                } else {
                    i4 = iO;
                    i5 = 0;
                }
            } else if (i3 != 8192) {
                i5 = 0;
                i4 = 0;
            } else {
                iO = recyclerView.canScrollVertically(-1) ? -((this.f1981o - O()) - L()) : 0;
                if (this.f1968b.canScrollHorizontally(-1)) {
                    iM = -((this.f1980n - M()) - N());
                    i4 = iO;
                    i5 = iM;
                } else {
                    i4 = iO;
                    i5 = 0;
                }
            }
            if (i4 == 0 && i5 == 0) {
                return false;
            }
            this.f1968b.i0(i5, i4, null, Integer.MIN_VALUE, true);
            return true;
        }

        public int p(y yVar) {
            return 0;
        }

        public void p0(t tVar) {
            for (int iX = x() - 1; iX >= 0; iX--) {
                if (!RecyclerView.K(w(iX)).u()) {
                    s0(iX, tVar);
                }
            }
        }

        public void q(t tVar) {
            int iX = x();
            while (true) {
                iX--;
                if (iX < 0) {
                    return;
                }
                View viewW = w(iX);
                b0 b0VarK = RecyclerView.K(viewW);
                if (!b0VarK.u()) {
                    if (!b0VarK.k() || b0VarK.m() || this.f1968b.f1903o.f1957b) {
                        w(iX);
                        this.f1967a.c(iX);
                        tVar.i(viewW);
                        this.f1968b.f1891i.f(b0VarK);
                    } else {
                        t0(iX);
                        tVar.h(b0VarK);
                    }
                }
            }
        }

        public void q0(t tVar) {
            int size = tVar.f1998a.size();
            for (int i3 = size - 1; i3 >= 0; i3--) {
                View view = tVar.f1998a.get(i3).f1937d;
                b0 b0VarK = RecyclerView.K(view);
                if (!b0VarK.u()) {
                    b0VarK.t(false);
                    if (b0VarK.o()) {
                        this.f1968b.removeDetachedView(view, false);
                    }
                    j jVar = this.f1968b.O;
                    if (jVar != null) {
                        jVar.e(b0VarK);
                    }
                    b0VarK.t(true);
                    b0 b0VarK2 = RecyclerView.K(view);
                    b0VarK2.f1950q = null;
                    b0VarK2.f1951r = false;
                    b0VarK2.d();
                    tVar.h(b0VarK2);
                }
            }
            tVar.f1998a.clear();
            ArrayList<b0> arrayList = tVar.f1999b;
            if (arrayList != null) {
                arrayList.clear();
            }
            if (size > 0) {
                this.f1968b.invalidate();
            }
        }

        public View r(View view) {
            View viewC;
            RecyclerView recyclerView = this.f1968b;
            if (recyclerView == null || (viewC = recyclerView.C(view)) == null || this.f1967a.f2092c.contains(viewC)) {
                return null;
            }
            return viewC;
        }

        public void r0(View view, t tVar) {
            androidx.recyclerview.widget.c cVar = this.f1967a;
            int iIndexOfChild = ((androidx.recyclerview.widget.x) cVar.f2090a).f2237a.indexOfChild(view);
            if (iIndexOfChild >= 0) {
                if (cVar.f2091b.f(iIndexOfChild)) {
                    cVar.l(view);
                }
                ((androidx.recyclerview.widget.x) cVar.f2090a).c(iIndexOfChild);
            }
            tVar.g(view);
        }

        public View s(int i3) {
            int iX = x();
            for (int i4 = 0; i4 < iX; i4++) {
                View viewW = w(i4);
                b0 b0VarK = RecyclerView.K(viewW);
                if (b0VarK != null && b0VarK.f() == i3 && !b0VarK.u() && (this.f1968b.f1894j0.f2029g || !b0VarK.m())) {
                    return viewW;
                }
            }
            return null;
        }

        public void s0(int i3, t tVar) {
            View viewW = w(i3);
            t0(i3);
            tVar.g(viewW);
        }

        public abstract n t();

        public void t0(int i3) {
            androidx.recyclerview.widget.c cVar;
            int iF;
            View viewA;
            if (w(i3) == null || (viewA = ((androidx.recyclerview.widget.x) cVar.f2090a).a((iF = (cVar = this.f1967a).f(i3)))) == null) {
                return;
            }
            if (cVar.f2091b.f(iF)) {
                cVar.l(viewA);
            }
            ((androidx.recyclerview.widget.x) cVar.f2090a).c(iF);
        }

        public n u(Context context, AttributeSet attributeSet) {
            return new n(context, attributeSet);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:31:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:36:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:37:0x00c8  */
        public boolean u0(RecyclerView recyclerView, View view, Rect rect, boolean z3, boolean z4) {
            boolean z5;
            int[] iArr = new int[2];
            int iM = M();
            int iO = O();
            int iN = this.f1980n - N();
            int iL = this.f1981o - L();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i3 = left - iM;
            int iMin = Math.min(0, i3);
            int i4 = top - iO;
            int iMin2 = Math.min(0, i4);
            int i5 = iWidth - iN;
            int iMax = Math.max(0, i5);
            int iMax2 = Math.max(0, iHeight - iL);
            if (I() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i3, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i5);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i4, iMax2);
            }
            iArr[0] = iMax;
            iArr[1] = iMin2;
            int i6 = iArr[0];
            int i7 = iArr[1];
            if (z4) {
                View focusedChild = recyclerView.getFocusedChild();
                if (focusedChild == null) {
                    z5 = false;
                } else {
                    int iM2 = M();
                    int iO2 = O();
                    int iN2 = this.f1980n - N();
                    int iL2 = this.f1981o - L();
                    Rect rect2 = this.f1968b.f1897l;
                    RecyclerView.L(focusedChild, rect2);
                    if (rect2.left - i6 >= iN2 || rect2.right - i6 <= iM2 || rect2.top - i7 >= iL2 || rect2.bottom - i7 <= iO2) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                }
                if (z5) {
                    if (i6 == 0) {
                    }
                    if (z3) {
                        recyclerView.scrollBy(i6, i7);
                    } else {
                        recyclerView.i0(i6, i7, null, Integer.MIN_VALUE, false);
                    }
                    return true;
                }
            } else if (i6 == 0 || i7 != 0) {
                if (z3) {
                    recyclerView.scrollBy(i6, i7);
                } else {
                    recyclerView.i0(i6, i7, null, Integer.MIN_VALUE, false);
                }
                return true;
            }
            return false;
        }

        public n v(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof n) {
                return new n((n) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new n((ViewGroup.MarginLayoutParams) layoutParams) : new n(layoutParams);
        }

        public void v0() {
            RecyclerView recyclerView = this.f1968b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public View w(int i3) {
            androidx.recyclerview.widget.c cVar = this.f1967a;
            if (cVar == null) {
                return null;
            }
            return ((androidx.recyclerview.widget.x) cVar.f2090a).a(cVar.f(i3));
        }

        public int w0(int i3, t tVar, y yVar) {
            return 0;
        }

        public int x() {
            androidx.recyclerview.widget.c cVar = this.f1967a;
            if (cVar != null) {
                return cVar.e();
            }
            return 0;
        }

        public void x0(int i3) {
        }

        public int y0(int i3, t tVar, y yVar) {
            return 0;
        }

        public int z(t tVar, y yVar) {
            RecyclerView recyclerView = this.f1968b;
            if (recyclerView == null || recyclerView.f1903o == null || !e()) {
                return 1;
            }
            return this.f1968b.f1903o.c();
        }

        public void z0(RecyclerView recyclerView) {
            A0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }
    }

    public interface o {
        void a(View view);

        void b(View view);
    }

    public static abstract class p {
    }

    public interface q {
        void a(boolean z3);

        boolean b(RecyclerView recyclerView, MotionEvent motionEvent);

        void c(RecyclerView recyclerView, MotionEvent motionEvent);
    }

    public static abstract class r {
        public void a(RecyclerView recyclerView, int i3) {
        }

        public void b(RecyclerView recyclerView, int i3, int i4) {
        }
    }

    public static class s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SparseArray<a> f1992a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1993b = 0;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ArrayList<b0> f1994a = new ArrayList<>();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f1995b = 5;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public long f1996c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public long f1997d = 0;
        }

        public final a a(int i3) {
            a aVar = this.f1992a.get(i3);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f1992a.put(i3, aVar2);
            return aVar2;
        }

        public long b(long j3, long j4) {
            if (j3 == 0) {
                return j4;
            }
            return (j4 / 4) + ((j3 / 4) * 3);
        }
    }

    public final class t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList<b0> f1998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<b0> f1999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList<b0> f2000c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<b0> f2001d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2002e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2003f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public s f2004g;

        public t() {
            ArrayList<b0> arrayList = new ArrayList<>();
            this.f1998a = arrayList;
            this.f1999b = null;
            this.f2000c = new ArrayList<>();
            this.f2001d = Collections.unmodifiableList(arrayList);
            this.f2002e = 2;
            this.f2003f = 2;
        }

        public void a(b0 b0Var, boolean z3) {
            RecyclerView.k(b0Var);
            View view = b0Var.f1937d;
            androidx.recyclerview.widget.z zVar = RecyclerView.this.f1908q0;
            if (zVar != null) {
                i0.a aVarJ = zVar.j();
                i0.o.p(view, aVarJ instanceof androidx.recyclerview.widget.z.a ? ((androidx.recyclerview.widget.z.a) aVarJ).f2242e.remove(view) : null);
            }
            if (z3) {
                u uVar = RecyclerView.this.f1907q;
                if (uVar != null) {
                    uVar.a(b0Var);
                }
                e eVar = RecyclerView.this.f1903o;
                if (eVar != null) {
                    eVar.l(b0Var);
                }
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f1894j0 != null) {
                    recyclerView.f1891i.g(b0Var);
                }
            }
            b0Var.f1954u = null;
            s sVarD = d();
            Objects.requireNonNull(sVarD);
            int i3 = b0Var.f1942i;
            ArrayList<b0> arrayList = sVarD.a(i3).f1994a;
            if (sVarD.f1992a.get(i3).f1995b <= arrayList.size()) {
                return;
            }
            b0Var.r();
            arrayList.add(b0Var);
        }

        public void b() {
            this.f1998a.clear();
            e();
        }

        public int c(int i3) {
            if (i3 >= 0 && i3 < RecyclerView.this.f1894j0.b()) {
                RecyclerView recyclerView = RecyclerView.this;
                return !recyclerView.f1894j0.f2029g ? i3 : recyclerView.f1887g.f(i3, 0);
            }
            StringBuilder sb = new StringBuilder();
            sb.append("invalid position ");
            sb.append(i3);
            sb.append(". State item count is ");
            sb.append(RecyclerView.this.f1894j0.b());
            throw new IndexOutOfBoundsException(androidx.recyclerview.widget.b.a(RecyclerView.this, sb));
        }

        public s d() {
            if (this.f2004g == null) {
                this.f2004g = new s();
            }
            return this.f2004g;
        }

        public void e() {
            for (int size = this.f2000c.size() - 1; size >= 0; size--) {
                f(size);
            }
            this.f2000c.clear();
            int[] iArr = RecyclerView.A0;
            androidx.recyclerview.widget.o.b bVar = RecyclerView.this.f1892i0;
            int[] iArr2 = bVar.f2206c;
            if (iArr2 != null) {
                Arrays.fill(iArr2, -1);
            }
            bVar.f2207d = 0;
        }

        public void f(int i3) {
            a(this.f2000c.get(i3), true);
            this.f2000c.remove(i3);
        }

        public void g(View view) {
            b0 b0VarK = RecyclerView.K(view);
            if (b0VarK.o()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (b0VarK.n()) {
                b0VarK.f1950q.k(b0VarK);
            } else if (b0VarK.v()) {
                b0VarK.d();
            }
            h(b0VarK);
            if (RecyclerView.this.O == null || b0VarK.l()) {
                return;
            }
            RecyclerView.this.O.e(b0VarK);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0030  */
        public void h(b0 b0Var) {
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6 = false;
            if (b0Var.n() || b0Var.f1937d.getParent() != null) {
                StringBuilder sbA = android.support.v4.media.b.a("Scrapped or attached views may not be recycled. isScrap:");
                sbA.append(b0Var.n());
                sbA.append(" isAttached:");
                sbA.append(b0Var.f1937d.getParent() != null);
                throw new IllegalArgumentException(androidx.recyclerview.widget.b.a(RecyclerView.this, sbA));
            }
            if (b0Var.o()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
                sb.append(b0Var);
                throw new IllegalArgumentException(androidx.recyclerview.widget.b.a(RecyclerView.this, sb));
            }
            if (b0Var.u()) {
                throw new IllegalArgumentException(androidx.recyclerview.widget.b.a(RecyclerView.this, android.support.v4.media.b.a("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
            }
            if ((b0Var.f1946m & 16) == 0) {
                View view = b0Var.f1937d;
                WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                if (view.hasTransientState()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            e eVar = RecyclerView.this.f1903o;
            if ((eVar != null && z3 && eVar.j(b0Var)) || b0Var.l()) {
                if (this.f2003f <= 0 || b0Var.h(526)) {
                    z4 = false;
                } else {
                    int size = this.f2000c.size();
                    if (size >= this.f2003f && size > 0) {
                        f(0);
                        size--;
                    }
                    int[] iArr = RecyclerView.A0;
                    if (size > 0 && !RecyclerView.this.f1892i0.c(b0Var.f1939f)) {
                        do {
                            size--;
                            if (size < 0) {
                                break;
                            }
                        } while (RecyclerView.this.f1892i0.c(this.f2000c.get(size).f1939f));
                        size++;
                    }
                    this.f2000c.add(size, b0Var);
                    z4 = true;
                }
                if (!z4) {
                    a(b0Var, true);
                    z6 = true;
                }
                z5 = z6;
                z6 = z4;
            } else {
                z5 = false;
            }
            RecyclerView.this.f1891i.g(b0Var);
            if (z6 || z5 || !z3) {
                return;
            }
            b0Var.f1954u = null;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0039  */
        /* JADX WARN: Code duplicated, block: B:24:0x003f  */
        public void i(View view) {
            boolean z3;
            boolean z4;
            b0 b0VarK = RecyclerView.K(view);
            if (!b0VarK.h(12) && b0VarK.p()) {
                j jVar = RecyclerView.this.O;
                if (jVar != null) {
                    androidx.recyclerview.widget.l lVar = (androidx.recyclerview.widget.l) jVar;
                    if (b0VarK.g().isEmpty()) {
                        if (!lVar.f2089g || b0VarK.k()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else {
                        z4 = true;
                    }
                    if (z4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = true;
                }
                if (!z3) {
                    if (this.f1999b == null) {
                        this.f1999b = new ArrayList<>();
                    }
                    b0VarK.f1950q = this;
                    b0VarK.f1951r = true;
                    this.f1999b.add(b0VarK);
                    return;
                }
            }
            if (b0VarK.k() && !b0VarK.m() && !RecyclerView.this.f1903o.f1957b) {
                throw new IllegalArgumentException(androidx.recyclerview.widget.b.a(RecyclerView.this, android.support.v4.media.b.a("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
            }
            b0VarK.f1950q = this;
            b0VarK.f1951r = false;
            this.f1998a.add(b0VarK);
        }

        /* JADX WARN: Code duplicated, block: B:101:0x01cd  */
        /* JADX WARN: Code duplicated, block: B:113:0x0201  */
        /* JADX WARN: Code duplicated, block: B:116:0x0206 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:117:0x0208  */
        /* JADX WARN: Code duplicated, block: B:119:0x0212  */
        /* JADX WARN: Code duplicated, block: B:120:0x021f  */
        /* JADX WARN: Code duplicated, block: B:122:0x0225  */
        /* JADX WARN: Code duplicated, block: B:125:0x022d  */
        /* JADX WARN: Code duplicated, block: B:130:0x024b  */
        /* JADX WARN: Code duplicated, block: B:218:0x0414  */
        /* JADX WARN: Code duplicated, block: B:224:0x0438  */
        /* JADX WARN: Code duplicated, block: B:226:0x043e  */
        /* JADX WARN: Code duplicated, block: B:228:0x0443  */
        /* JADX WARN: Code duplicated, block: B:229:0x0445  */
        /* JADX WARN: Code duplicated, block: B:231:0x0448  */
        /* JADX WARN: Code duplicated, block: B:233:0x044e  */
        /* JADX WARN: Code duplicated, block: B:235:0x0469  */
        /* JADX WARN: Code duplicated, block: B:237:0x0477  */
        /* JADX WARN: Code duplicated, block: B:241:0x047f  */
        /* JADX WARN: Code duplicated, block: B:243:0x0482  */
        /* JADX WARN: Code duplicated, block: B:246:0x0493  */
        /* JADX WARN: Code duplicated, block: B:249:0x04b0  */
        /* JADX WARN: Code duplicated, block: B:252:0x04c3  */
        /* JADX WARN: Code duplicated, block: B:255:0x04e8  */
        /* JADX WARN: Code duplicated, block: B:258:0x04f0  */
        /* JADX WARN: Code duplicated, block: B:260:0x04f3  */
        /* JADX WARN: Code duplicated, block: B:262:0x04fe  */
        /* JADX WARN: Code duplicated, block: B:266:0x0508  */
        /* JADX WARN: Code duplicated, block: B:268:0x0510  */
        /* JADX WARN: Code duplicated, block: B:270:0x051c A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:274:0x0528  */
        /* JADX WARN: Code duplicated, block: B:277:0x0531  */
        /* JADX WARN: Code duplicated, block: B:281:0x053c  */
        /* JADX WARN: Code duplicated, block: B:282:0x054a  */
        /* JADX WARN: Code duplicated, block: B:284:0x0552  */
        /* JADX WARN: Code duplicated, block: B:285:0x0560  */
        /* JADX WARN: Code duplicated, block: B:288:0x0566 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:301:0x00c9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:307:0x0101 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:311:0x01b9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:313:0x01b6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:35:0x0086 A[EDGE_INSN: B:35:0x0086->B:36:0x0087 BREAK  A[LOOP:0: B:14:0x0028->B:20:0x0042]] */
        /* JADX WARN: Code duplicated, block: B:42:0x0090  */
        /* JADX WARN: Code duplicated, block: B:44:0x0099  */
        /* JADX WARN: Code duplicated, block: B:57:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:59:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:69:0x0104  */
        /* JADX WARN: Code duplicated, block: B:71:0x0118  */
        /* JADX WARN: Code duplicated, block: B:73:0x0120  */
        /* JADX WARN: Code duplicated, block: B:75:0x0132 A[EDGE_INSN: B:75:0x0132->B:95:0x01ba BREAK  A[LOOP:1: B:43:0x0097->B:55:0x00c6]] */
        /* JADX WARN: Code duplicated, block: B:76:0x0143  */
        /* JADX WARN: Code duplicated, block: B:78:0x015c  */
        /* JADX WARN: Code duplicated, block: B:80:0x0173  */
        /* JADX WARN: Code duplicated, block: B:82:0x018a  */
        /* JADX WARN: Code duplicated, block: B:84:0x0193  */
        /* JADX WARN: Code duplicated, block: B:86:0x01a1  */
        /* JADX WARN: Code duplicated, block: B:96:0x01bc  */
        /* JADX WARN: Code duplicated, block: B:98:0x01c2  */
        /* JADX WARN: Code duplicated, block: B:99:0x01c9  */
        /* JADX WARN: Instruction removed from duplicated block: B:78:0x015c, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:80:0x0173, please report this as an issue */
        public b0 j(int i3, boolean z3, long j3) {
            b0 b0VarK;
            boolean z4;
            int iF;
            int i4;
            e eVar;
            List<Object> list;
            ViewGroup.LayoutParams layoutParams;
            AccessibilityManager accessibilityManager;
            boolean z5;
            boolean z6;
            boolean z7;
            View view;
            androidx.recyclerview.widget.z zVar;
            i0.a aVarJ;
            androidx.recyclerview.widget.z.a aVar;
            i0.a aVarE;
            long j4;
            boolean z8;
            boolean z9;
            ViewGroup.LayoutParams layoutParams2;
            n nVar;
            int iF2;
            b0 b0VarRemove;
            int size;
            int i5;
            int size2;
            int i6;
            b0 b0Var;
            androidx.recyclerview.widget.c cVar;
            int size3;
            int i7;
            View view2;
            androidx.recyclerview.widget.c cVar2;
            int iIndexOfChild;
            int iJ;
            b0 b0VarK2;
            int i8;
            boolean z10;
            int size4;
            int iF3;
            if (i3 < 0 || i3 >= RecyclerView.this.f1894j0.b()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Invalid item position ");
                sb.append(i3);
                sb.append("(");
                sb.append(i3);
                sb.append("). Item count:");
                sb.append(RecyclerView.this.f1894j0.b());
                throw new IndexOutOfBoundsException(androidx.recyclerview.widget.b.a(RecyclerView.this, sb));
            }
            boolean z11 = false;
            if (RecyclerView.this.f1894j0.f2029g) {
                ArrayList<b0> arrayList = this.f1999b;
                if (arrayList != null && (size4 = arrayList.size()) != 0) {
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size4) {
                            RecyclerView recyclerView = RecyclerView.this;
                            if (recyclerView.f1903o.f1957b && (iF3 = recyclerView.f1887g.f(i3, 0)) > 0 && iF3 < RecyclerView.this.f1903o.c()) {
                                long jD = RecyclerView.this.f1903o.d(iF3);
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= size4) {
                                        b0VarK = null;
                                        break;
                                    }
                                    b0 b0Var2 = this.f1999b.get(i10);
                                    if (!b0Var2.v() && b0Var2.f1941h == jD) {
                                        b0Var2.b(32);
                                        b0VarK = b0Var2;
                                        break;
                                    }
                                    i10++;
                                }
                            } else {
                                b0VarK = null;
                                break;
                            }
                        } else {
                            b0VarK = this.f1999b.get(i9);
                            if (!b0VarK.v() && b0VarK.f() == i3) {
                                b0VarK.b(32);
                                break;
                            }
                            i9++;
                        }
                    }
                } else {
                    b0VarK = null;
                    break;
                }
                if (b0VarK != null) {
                    z4 = true;
                }
                if (b0VarK == null) {
                    size = this.f1998a.size();
                    i5 = 0;
                    while (true) {
                        if (i5 >= size) {
                            if (z3) {
                                cVar = RecyclerView.this.f1889h;
                                size3 = cVar.f2092c.size();
                                i7 = 0;
                                while (true) {
                                    if (i7 < size3) {
                                        view2 = null;
                                        break;
                                    }
                                    view2 = cVar.f2092c.get(i7);
                                    Objects.requireNonNull((androidx.recyclerview.widget.x) cVar.f2090a);
                                    b0VarK2 = RecyclerView.K(view2);
                                    if (b0VarK2.f() != i3 && !b0VarK2.k() && !b0VarK2.m()) {
                                        break;
                                    }
                                    i7++;
                                }
                                if (view2 != null) {
                                    size2 = this.f2000c.size();
                                    i6 = 0;
                                    while (true) {
                                        if (i6 < size2) {
                                            b0VarK = null;
                                            break;
                                        }
                                        b0Var = this.f2000c.get(i6);
                                        if (!b0Var.k() || b0Var.f() != i3 || b0Var.i()) {
                                            i6++;
                                        } else if (!z3) {
                                            this.f2000c.remove(i6);
                                        }
                                    }
                                } else {
                                    b0VarK = RecyclerView.K(view2);
                                    cVar2 = RecyclerView.this.f1889h;
                                    iIndexOfChild = ((androidx.recyclerview.widget.x) cVar2.f2090a).f2237a.indexOfChild(view2);
                                    if (iIndexOfChild >= 0) {
                                        throw new IllegalArgumentException("view is not a child, cannot hide " + view2);
                                    }
                                    if (cVar2.f2091b.d(iIndexOfChild)) {
                                        throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                                    }
                                    cVar2.f2091b.a(iIndexOfChild);
                                    cVar2.l(view2);
                                    iJ = RecyclerView.this.f1889h.j(view2);
                                    if (iJ != -1) {
                                        RecyclerView.this.f1889h.c(iJ);
                                        i(view2);
                                        b0VarK.b(8224);
                                        break;
                                    }
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("layout index should not be -1 after unhiding a view:");
                                    sb2.append(b0VarK);
                                    throw new IllegalStateException(androidx.recyclerview.widget.b.a(RecyclerView.this, sb2));
                                }
                            } else {
                                size2 = this.f2000c.size();
                                i6 = 0;
                                while (true) {
                                    if (i6 < size2) {
                                        b0VarK = null;
                                        break;
                                    }
                                    b0Var = this.f2000c.get(i6);
                                    if (!b0Var.k()) {
                                    }
                                    i6++;
                                }
                            }
                        } else {
                            b0Var = this.f1998a.get(i5);
                            if (!b0Var.v() || b0Var.f() != i3 || b0Var.k() || (!RecyclerView.this.f1894j0.f2029g && b0Var.m())) {
                                i5++;
                            } else {
                                b0Var.b(32);
                            }
                        }
                        b0VarK = b0Var;
                        break;
                    }
                    if (b0VarK != null) {
                        if (b0VarK.m()) {
                            z10 = RecyclerView.this.f1894j0.f2029g;
                        } else {
                            i8 = b0VarK.f1939f;
                            if (i8 >= 0 || i8 >= RecyclerView.this.f1903o.c()) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append("Inconsistency detected. Invalid view holder adapter position");
                                sb3.append(b0VarK);
                                throw new IndexOutOfBoundsException(androidx.recyclerview.widget.b.a(RecyclerView.this, sb3));
                            }
                            RecyclerView recyclerView2 = RecyclerView.this;
                            if (recyclerView2.f1894j0.f2029g || recyclerView2.f1903o.e(b0VarK.f1939f) == b0VarK.f1942i) {
                                e eVar2 = RecyclerView.this.f1903o;
                                if (!eVar2.f1957b || b0VarK.f1941h == eVar2.d(b0VarK.f1939f)) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                            } else {
                                z10 = false;
                            }
                        }
                        if (z10) {
                            z4 = true;
                        } else {
                            if (!z3) {
                                b0VarK.b(4);
                                if (b0VarK.n()) {
                                    RecyclerView.this.removeDetachedView(b0VarK.f1937d, false);
                                    b0VarK.f1950q.k(b0VarK);
                                } else if (b0VarK.v()) {
                                    b0VarK.d();
                                }
                                h(b0VarK);
                            }
                            b0VarK = null;
                        }
                    }
                }
                if (b0VarK == null) {
                    iF2 = RecyclerView.this.f1887g.f(i3, 0);
                    if (iF2 >= 0 || iF2 >= RecyclerView.this.f1903o.c()) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("Inconsistency detected. Invalid item position ");
                        sb4.append(i3);
                        sb4.append("(offset:");
                        sb4.append(iF2);
                        sb4.append(").state:");
                        sb4.append(RecyclerView.this.f1894j0.b());
                        throw new IndexOutOfBoundsException(androidx.recyclerview.widget.b.a(RecyclerView.this, sb4));
                    }
                    int iE = RecyclerView.this.f1903o.e(iF2);
                    e eVar3 = RecyclerView.this.f1903o;
                    if (eVar3.f1957b) {
                        long jD2 = eVar3.d(iF2);
                        int size5 = this.f1998a.size() - 1;
                        while (true) {
                            if (size5 < 0) {
                                int size6 = this.f2000c.size() - 1;
                                while (true) {
                                    if (size6 >= 0) {
                                        b0VarK = this.f2000c.get(size6);
                                        if (b0VarK.f1941h == jD2 && !b0VarK.i()) {
                                            if (iE == b0VarK.f1942i) {
                                                if (!z3) {
                                                    this.f2000c.remove(size6);
                                                    break;
                                                }
                                                break;
                                            }
                                            if (!z3) {
                                                f(size6);
                                            }
                                        }
                                        size6--;
                                    }
                                    b0VarK = null;
                                    break;
                                }
                            }
                            b0 b0Var3 = this.f1998a.get(size5);
                            if (b0Var3.f1941h == jD2 && !b0Var3.v()) {
                                if (iE == b0Var3.f1942i) {
                                    b0Var3.b(32);
                                    if (b0Var3.m() && !RecyclerView.this.f1894j0.f2029g) {
                                        b0Var3.s(2, 14);
                                    }
                                    b0VarK = b0Var3;
                                    break;
                                }
                                if (!z3) {
                                    this.f1998a.remove(size5);
                                    RecyclerView.this.removeDetachedView(b0Var3.f1937d, false);
                                    b0 b0VarK3 = RecyclerView.K(b0Var3.f1937d);
                                    b0VarK3.f1950q = null;
                                    b0VarK3.f1951r = false;
                                    b0VarK3.d();
                                    h(b0VarK3);
                                }
                            }
                            size5--;
                        }
                        if (b0VarK != null) {
                            b0VarK.f1939f = iF2;
                            z4 = true;
                        }
                    }
                    if (b0VarK == null) {
                        s.a aVar2 = d().f1992a.get(iE);
                        if (aVar2 != null && !aVar2.f1994a.isEmpty()) {
                            ArrayList<b0> arrayList2 = aVar2.f1994a;
                            int size7 = arrayList2.size() - 1;
                            while (true) {
                                if (size7 < 0) {
                                    b0VarRemove = null;
                                    break;
                                }
                                if (!arrayList2.get(size7).i()) {
                                    b0VarRemove = arrayList2.remove(size7);
                                    break;
                                }
                                size7--;
                            }
                        } else {
                            b0VarRemove = null;
                            break;
                        }
                        if (b0VarRemove != null) {
                            b0VarRemove.r();
                            int[] iArr = RecyclerView.A0;
                        }
                        b0VarK = b0VarRemove;
                    }
                    if (b0VarK == null) {
                        long nanoTime = RecyclerView.this.getNanoTime();
                        if (j3 != Long.MAX_VALUE) {
                            long j5 = this.f2004g.a(iE).f1996c;
                            if (!(j5 == 0 || j5 + nanoTime < j3)) {
                                return null;
                            }
                        }
                        RecyclerView recyclerView3 = RecyclerView.this;
                        e eVar4 = recyclerView3.f1903o;
                        Objects.requireNonNull(eVar4);
                        try {
                            int i11 = e0.b.f3510a;
                            Trace.beginSection("RV CreateView");
                            b0 b0VarH = eVar4.h(recyclerView3, iE);
                            if (b0VarH.f1937d.getParent() != null) {
                                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                            }
                            b0VarH.f1942i = iE;
                            Trace.endSection();
                            int[] iArr2 = RecyclerView.A0;
                            RecyclerView recyclerViewF = RecyclerView.F(b0VarH.f1937d);
                            if (recyclerViewF != null) {
                                b0VarH.f1938e = new WeakReference<>(recyclerViewF);
                            }
                            long nanoTime2 = RecyclerView.this.getNanoTime();
                            s sVar = this.f2004g;
                            long j6 = nanoTime2 - nanoTime;
                            s.a aVarA = sVar.a(iE);
                            aVarA.f1996c = sVar.b(aVarA.f1996c, j6);
                            b0VarK = b0VarH;
                        } catch (Throwable th) {
                            int i12 = e0.b.f3510a;
                            Trace.endSection();
                            throw th;
                        }
                    }
                }
                if (z4 && !RecyclerView.this.f1894j0.f2029g && b0VarK.h(8192)) {
                    b0VarK.s(0, 8192);
                    if (RecyclerView.this.f1894j0.f2032j) {
                        j.b(b0VarK);
                        j jVar = RecyclerView.this.O;
                        b0VarK.g();
                        RecyclerView.this.a0(b0VarK, jVar.h(b0VarK));
                    }
                }
                if (RecyclerView.this.f1894j0.f2029g || !b0VarK.j()) {
                    if (b0VarK.j()) {
                        if ((b0VarK.f1946m & 2) != 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (z9 || b0VarK.k()) {
                            iF = RecyclerView.this.f1887g.f(i3, 0);
                            RecyclerView recyclerView4 = RecyclerView.this;
                            b0VarK.f1954u = recyclerView4;
                            i4 = b0VarK.f1942i;
                            long nanoTime3 = recyclerView4.getNanoTime();
                            if (j3 != Long.MAX_VALUE) {
                                j4 = this.f2004g.a(i4).f1997d;
                                if (j4 != 0) {
                                    z8 = true;
                                } else {
                                    z8 = true;
                                }
                                if (!z8) {
                                }
                            }
                            eVar = RecyclerView.this.f1903o;
                            Objects.requireNonNull(eVar);
                            b0VarK.f1939f = iF;
                            if (eVar.f1957b) {
                                b0VarK.f1941h = eVar.d(iF);
                            }
                            b0VarK.s(1, 519);
                            int i13 = e0.b.f3510a;
                            Trace.beginSection("RV OnBindView");
                            b0VarK.g();
                            eVar.g(b0VarK, iF);
                            list = b0VarK.f1947n;
                            if (list != null) {
                                list.clear();
                            }
                            b0VarK.f1946m &= -1025;
                            layoutParams = b0VarK.f1937d.getLayoutParams();
                            if (layoutParams instanceof n) {
                                ((n) layoutParams).f1990c = true;
                            }
                            Trace.endSection();
                            long nanoTime4 = RecyclerView.this.getNanoTime();
                            s sVar2 = this.f2004g;
                            long j7 = nanoTime4 - nanoTime3;
                            s.a aVarA2 = sVar2.a(b0VarK.f1942i);
                            aVarA2.f1997d = sVar2.b(aVarA2.f1997d, j7);
                            accessibilityManager = RecyclerView.this.D;
                            if (accessibilityManager == null) {
                                z5 = false;
                            } else {
                                z5 = false;
                            }
                            if (z5) {
                                view = b0VarK.f1937d;
                                WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                                if (view.getImportantForAccessibility() == 0) {
                                    view.setImportantForAccessibility(1);
                                }
                                zVar = RecyclerView.this.f1908q0;
                                if (zVar != null) {
                                    aVarJ = zVar.j();
                                    if (aVarJ instanceof androidx.recyclerview.widget.z.a) {
                                        aVar = (androidx.recyclerview.widget.z.a) aVarJ;
                                        Objects.requireNonNull(aVar);
                                        aVarE = i0.o.e(view);
                                        if (aVarE != null) {
                                            aVar.f2242e.put(view, aVarE);
                                        }
                                    }
                                    i0.o.p(view, aVarJ);
                                }
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            if (RecyclerView.this.f1894j0.f2029g) {
                                b0VarK.f1943j = i3;
                            }
                            z7 = z6;
                        }
                    } else {
                        iF = RecyclerView.this.f1887g.f(i3, 0);
                        RecyclerView recyclerView5 = RecyclerView.this;
                        b0VarK.f1954u = recyclerView5;
                        i4 = b0VarK.f1942i;
                        long nanoTime5 = recyclerView5.getNanoTime();
                        if (j3 != Long.MAX_VALUE) {
                            j4 = this.f2004g.a(i4).f1997d;
                            if (j4 != 0 || j4 + nanoTime5 < j3) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (!z8) {
                            }
                        }
                        eVar = RecyclerView.this.f1903o;
                        Objects.requireNonNull(eVar);
                        b0VarK.f1939f = iF;
                        if (eVar.f1957b) {
                            b0VarK.f1941h = eVar.d(iF);
                        }
                        b0VarK.s(1, 519);
                        int i14 = e0.b.f3510a;
                        Trace.beginSection("RV OnBindView");
                        b0VarK.g();
                        eVar.g(b0VarK, iF);
                        list = b0VarK.f1947n;
                        if (list != null) {
                            list.clear();
                        }
                        b0VarK.f1946m &= -1025;
                        layoutParams = b0VarK.f1937d.getLayoutParams();
                        if (layoutParams instanceof n) {
                            ((n) layoutParams).f1990c = true;
                        }
                        Trace.endSection();
                        long nanoTime6 = RecyclerView.this.getNanoTime();
                        s sVar3 = this.f2004g;
                        long j8 = nanoTime6 - nanoTime5;
                        s.a aVarA3 = sVar3.a(b0VarK.f1942i);
                        aVarA3.f1997d = sVar3.b(aVarA3.f1997d, j8);
                        accessibilityManager = RecyclerView.this.D;
                        if (accessibilityManager == null && accessibilityManager.isEnabled()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            view = b0VarK.f1937d;
                            WeakHashMap<View, i0.r> weakHashMap2 = i0.o.f4062a;
                            if (view.getImportantForAccessibility() == 0) {
                                view.setImportantForAccessibility(1);
                            }
                            zVar = RecyclerView.this.f1908q0;
                            if (zVar != null) {
                                aVarJ = zVar.j();
                                if (aVarJ instanceof androidx.recyclerview.widget.z.a) {
                                    aVar = (androidx.recyclerview.widget.z.a) aVarJ;
                                    Objects.requireNonNull(aVar);
                                    aVarE = i0.o.e(view);
                                    if (aVarE != null && aVarE != aVar) {
                                        aVar.f2242e.put(view, aVarE);
                                    }
                                }
                                i0.o.p(view, aVarJ);
                            }
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (RecyclerView.this.f1894j0.f2029g) {
                            b0VarK.f1943j = i3;
                        }
                        z7 = z6;
                    }
                    layoutParams2 = b0VarK.f1937d.getLayoutParams();
                    if (layoutParams2 == null) {
                        nVar = (n) RecyclerView.this.generateDefaultLayoutParams();
                        b0VarK.f1937d.setLayoutParams(nVar);
                    } else if (RecyclerView.this.checkLayoutParams(layoutParams2)) {
                        nVar = (n) layoutParams2;
                    } else {
                        nVar = (n) RecyclerView.this.generateLayoutParams(layoutParams2);
                        b0VarK.f1937d.setLayoutParams(nVar);
                    }
                    nVar.f1988a = b0VarK;
                    if (z4 && z6) {
                        z11 = z7;
                    }
                    nVar.f1991d = z11;
                    return b0VarK;
                }
                b0VarK.f1943j = i3;
                z7 = true;
                z6 = false;
                layoutParams2 = b0VarK.f1937d.getLayoutParams();
                if (layoutParams2 == null) {
                    nVar = (n) RecyclerView.this.generateDefaultLayoutParams();
                    b0VarK.f1937d.setLayoutParams(nVar);
                } else if (RecyclerView.this.checkLayoutParams(layoutParams2)) {
                    nVar = (n) RecyclerView.this.generateLayoutParams(layoutParams2);
                    b0VarK.f1937d.setLayoutParams(nVar);
                } else {
                    nVar = (n) layoutParams2;
                }
                nVar.f1988a = b0VarK;
                if (z4) {
                    z11 = z7;
                }
                nVar.f1991d = z11;
                return b0VarK;
            }
            b0VarK = null;
            z4 = false;
            if (b0VarK == null) {
                size = this.f1998a.size();
                i5 = 0;
                while (true) {
                    if (i5 >= size) {
                        b0Var = this.f1998a.get(i5);
                        if (b0Var.v()) {
                        }
                        i5++;
                    } else {
                        if (z3) {
                            size2 = this.f2000c.size();
                            i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    b0VarK = null;
                                    break;
                                }
                                b0Var = this.f2000c.get(i6);
                                if (!b0Var.k()) {
                                }
                                i6++;
                            }
                        } else {
                            cVar = RecyclerView.this.f1889h;
                            size3 = cVar.f2092c.size();
                            i7 = 0;
                            while (true) {
                                if (i7 < size3) {
                                    view2 = null;
                                    break;
                                }
                                view2 = cVar.f2092c.get(i7);
                                Objects.requireNonNull((androidx.recyclerview.widget.x) cVar.f2090a);
                                b0VarK2 = RecyclerView.K(view2);
                                if (b0VarK2.f() != i3) {
                                }
                                i7++;
                            }
                            if (view2 != null) {
                                size2 = this.f2000c.size();
                                i6 = 0;
                                while (true) {
                                    if (i6 < size2) {
                                        b0VarK = null;
                                        break;
                                    }
                                    b0Var = this.f2000c.get(i6);
                                    if (!b0Var.k()) {
                                    }
                                    i6++;
                                }
                            } else {
                                b0VarK = RecyclerView.K(view2);
                                cVar2 = RecyclerView.this.f1889h;
                                iIndexOfChild = ((androidx.recyclerview.widget.x) cVar2.f2090a).f2237a.indexOfChild(view2);
                                if (iIndexOfChild >= 0) {
                                    throw new IllegalArgumentException("view is not a child, cannot hide " + view2);
                                }
                                if (cVar2.f2091b.d(iIndexOfChild)) {
                                    throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                                }
                                cVar2.f2091b.a(iIndexOfChild);
                                cVar2.l(view2);
                                iJ = RecyclerView.this.f1889h.j(view2);
                                if (iJ != -1) {
                                    RecyclerView.this.f1889h.c(iJ);
                                    i(view2);
                                    b0VarK.b(8224);
                                    break;
                                }
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append("layout index should not be -1 after unhiding a view:");
                                sb5.append(b0VarK);
                                throw new IllegalStateException(androidx.recyclerview.widget.b.a(RecyclerView.this, sb5));
                            }
                        }
                        if (b0VarK != null) {
                            if (b0VarK.m()) {
                                i8 = b0VarK.f1939f;
                                if (i8 >= 0) {
                                }
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append("Inconsistency detected. Invalid view holder adapter position");
                                sb6.append(b0VarK);
                                throw new IndexOutOfBoundsException(androidx.recyclerview.widget.b.a(RecyclerView.this, sb6));
                            }
                            z10 = RecyclerView.this.f1894j0.f2029g;
                            if (z10) {
                                if (!z3) {
                                    b0VarK.b(4);
                                    if (b0VarK.n()) {
                                        RecyclerView.this.removeDetachedView(b0VarK.f1937d, false);
                                        b0VarK.f1950q.k(b0VarK);
                                    } else if (b0VarK.v()) {
                                        b0VarK.d();
                                    }
                                    h(b0VarK);
                                }
                                b0VarK = null;
                            } else {
                                z4 = true;
                            }
                        }
                    }
                    b0VarK = b0Var;
                    if (b0VarK != null) {
                        if (b0VarK.m()) {
                            i8 = b0VarK.f1939f;
                            if (i8 >= 0) {
                            }
                            StringBuilder sb7 = new StringBuilder();
                            sb7.append("Inconsistency detected. Invalid view holder adapter position");
                            sb7.append(b0VarK);
                            throw new IndexOutOfBoundsException(androidx.recyclerview.widget.b.a(RecyclerView.this, sb7));
                        }
                        z10 = RecyclerView.this.f1894j0.f2029g;
                        if (z10) {
                            if (!z3) {
                                b0VarK.b(4);
                                if (b0VarK.n()) {
                                    RecyclerView.this.removeDetachedView(b0VarK.f1937d, false);
                                    b0VarK.f1950q.k(b0VarK);
                                } else if (b0VarK.v()) {
                                    b0VarK.d();
                                }
                                h(b0VarK);
                            }
                            b0VarK = null;
                        } else {
                            z4 = true;
                        }
                    }
                }
            }
            if (b0VarK == null) {
                iF2 = RecyclerView.this.f1887g.f(i3, 0);
                if (iF2 >= 0) {
                }
                StringBuilder sb8 = new StringBuilder();
                sb8.append("Inconsistency detected. Invalid item position ");
                sb8.append(i3);
                sb8.append("(offset:");
                sb8.append(iF2);
                sb8.append(").state:");
                sb8.append(RecyclerView.this.f1894j0.b());
                throw new IndexOutOfBoundsException(androidx.recyclerview.widget.b.a(RecyclerView.this, sb8));
            }
            if (z4) {
                b0VarK.s(0, 8192);
                if (RecyclerView.this.f1894j0.f2032j) {
                    j.b(b0VarK);
                    j jVar2 = RecyclerView.this.O;
                    b0VarK.g();
                    RecyclerView.this.a0(b0VarK, jVar2.h(b0VarK));
                }
            }
            if (RecyclerView.this.f1894j0.f2029g) {
                if (b0VarK.j()) {
                    iF = RecyclerView.this.f1887g.f(i3, 0);
                    RecyclerView recyclerView6 = RecyclerView.this;
                    b0VarK.f1954u = recyclerView6;
                    i4 = b0VarK.f1942i;
                    long nanoTime7 = recyclerView6.getNanoTime();
                    if (j3 != Long.MAX_VALUE) {
                        j4 = this.f2004g.a(i4).f1997d;
                        if (j4 != 0) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (!z8) {
                            z7 = true;
                            z6 = false;
                        }
                    }
                    eVar = RecyclerView.this.f1903o;
                    Objects.requireNonNull(eVar);
                    b0VarK.f1939f = iF;
                    if (eVar.f1957b) {
                        b0VarK.f1941h = eVar.d(iF);
                    }
                    b0VarK.s(1, 519);
                    int i15 = e0.b.f3510a;
                    Trace.beginSection("RV OnBindView");
                    b0VarK.g();
                    eVar.g(b0VarK, iF);
                    list = b0VarK.f1947n;
                    if (list != null) {
                        list.clear();
                    }
                    b0VarK.f1946m &= -1025;
                    layoutParams = b0VarK.f1937d.getLayoutParams();
                    if (layoutParams instanceof n) {
                        ((n) layoutParams).f1990c = true;
                    }
                    Trace.endSection();
                    long nanoTime8 = RecyclerView.this.getNanoTime();
                    s sVar4 = this.f2004g;
                    long j9 = nanoTime8 - nanoTime7;
                    s.a aVarA4 = sVar4.a(b0VarK.f1942i);
                    aVarA4.f1997d = sVar4.b(aVarA4.f1997d, j9);
                    accessibilityManager = RecyclerView.this.D;
                    if (accessibilityManager == null) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        view = b0VarK.f1937d;
                        WeakHashMap<View, i0.r> weakHashMap3 = i0.o.f4062a;
                        if (view.getImportantForAccessibility() == 0) {
                            view.setImportantForAccessibility(1);
                        }
                        zVar = RecyclerView.this.f1908q0;
                        if (zVar != null) {
                            aVarJ = zVar.j();
                            if (aVarJ instanceof androidx.recyclerview.widget.z.a) {
                                aVar = (androidx.recyclerview.widget.z.a) aVarJ;
                                Objects.requireNonNull(aVar);
                                aVarE = i0.o.e(view);
                                if (aVarE != null) {
                                    aVar.f2242e.put(view, aVarE);
                                }
                            }
                            i0.o.p(view, aVarJ);
                        }
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (RecyclerView.this.f1894j0.f2029g) {
                        b0VarK.f1943j = i3;
                    }
                    z7 = z6;
                } else {
                    if ((b0VarK.f1946m & 2) != 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (z9) {
                        iF = RecyclerView.this.f1887g.f(i3, 0);
                        RecyclerView recyclerView7 = RecyclerView.this;
                        b0VarK.f1954u = recyclerView7;
                        i4 = b0VarK.f1942i;
                        long nanoTime9 = recyclerView7.getNanoTime();
                        if (j3 != Long.MAX_VALUE) {
                            j4 = this.f2004g.a(i4).f1997d;
                            if (j4 != 0) {
                                z8 = true;
                            } else {
                                z8 = true;
                            }
                            if (!z8) {
                                z7 = true;
                                z6 = false;
                            }
                        }
                        eVar = RecyclerView.this.f1903o;
                        Objects.requireNonNull(eVar);
                        b0VarK.f1939f = iF;
                        if (eVar.f1957b) {
                            b0VarK.f1941h = eVar.d(iF);
                        }
                        b0VarK.s(1, 519);
                        int i16 = e0.b.f3510a;
                        Trace.beginSection("RV OnBindView");
                        b0VarK.g();
                        eVar.g(b0VarK, iF);
                        list = b0VarK.f1947n;
                        if (list != null) {
                            list.clear();
                        }
                        b0VarK.f1946m &= -1025;
                        layoutParams = b0VarK.f1937d.getLayoutParams();
                        if (layoutParams instanceof n) {
                            ((n) layoutParams).f1990c = true;
                        }
                        Trace.endSection();
                        long nanoTime10 = RecyclerView.this.getNanoTime();
                        s sVar5 = this.f2004g;
                        long j10 = nanoTime10 - nanoTime9;
                        s.a aVarA5 = sVar5.a(b0VarK.f1942i);
                        aVarA5.f1997d = sVar5.b(aVarA5.f1997d, j10);
                        accessibilityManager = RecyclerView.this.D;
                        if (accessibilityManager == null) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            view = b0VarK.f1937d;
                            WeakHashMap<View, i0.r> weakHashMap4 = i0.o.f4062a;
                            if (view.getImportantForAccessibility() == 0) {
                                view.setImportantForAccessibility(1);
                            }
                            zVar = RecyclerView.this.f1908q0;
                            if (zVar != null) {
                                aVarJ = zVar.j();
                                if (aVarJ instanceof androidx.recyclerview.widget.z.a) {
                                    aVar = (androidx.recyclerview.widget.z.a) aVarJ;
                                    Objects.requireNonNull(aVar);
                                    aVarE = i0.o.e(view);
                                    if (aVarE != null) {
                                        aVar.f2242e.put(view, aVarE);
                                    }
                                }
                                i0.o.p(view, aVarJ);
                            }
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (RecyclerView.this.f1894j0.f2029g) {
                            b0VarK.f1943j = i3;
                        }
                        z7 = z6;
                    } else {
                        iF = RecyclerView.this.f1887g.f(i3, 0);
                        RecyclerView recyclerView8 = RecyclerView.this;
                        b0VarK.f1954u = recyclerView8;
                        i4 = b0VarK.f1942i;
                        long nanoTime11 = recyclerView8.getNanoTime();
                        if (j3 != Long.MAX_VALUE) {
                            j4 = this.f2004g.a(i4).f1997d;
                            if (j4 != 0) {
                                z8 = true;
                            } else {
                                z8 = true;
                            }
                            if (!z8) {
                                z7 = true;
                                z6 = false;
                            }
                        }
                        eVar = RecyclerView.this.f1903o;
                        Objects.requireNonNull(eVar);
                        b0VarK.f1939f = iF;
                        if (eVar.f1957b) {
                            b0VarK.f1941h = eVar.d(iF);
                        }
                        b0VarK.s(1, 519);
                        int i17 = e0.b.f3510a;
                        Trace.beginSection("RV OnBindView");
                        b0VarK.g();
                        eVar.g(b0VarK, iF);
                        list = b0VarK.f1947n;
                        if (list != null) {
                            list.clear();
                        }
                        b0VarK.f1946m &= -1025;
                        layoutParams = b0VarK.f1937d.getLayoutParams();
                        if (layoutParams instanceof n) {
                            ((n) layoutParams).f1990c = true;
                        }
                        Trace.endSection();
                        long nanoTime12 = RecyclerView.this.getNanoTime();
                        s sVar6 = this.f2004g;
                        long j11 = nanoTime12 - nanoTime11;
                        s.a aVarA6 = sVar6.a(b0VarK.f1942i);
                        aVarA6.f1997d = sVar6.b(aVarA6.f1997d, j11);
                        accessibilityManager = RecyclerView.this.D;
                        if (accessibilityManager == null) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            view = b0VarK.f1937d;
                            WeakHashMap<View, i0.r> weakHashMap5 = i0.o.f4062a;
                            if (view.getImportantForAccessibility() == 0) {
                                view.setImportantForAccessibility(1);
                            }
                            zVar = RecyclerView.this.f1908q0;
                            if (zVar != null) {
                                aVarJ = zVar.j();
                                if (aVarJ instanceof androidx.recyclerview.widget.z.a) {
                                    aVar = (androidx.recyclerview.widget.z.a) aVarJ;
                                    Objects.requireNonNull(aVar);
                                    aVarE = i0.o.e(view);
                                    if (aVarE != null) {
                                        aVar.f2242e.put(view, aVarE);
                                    }
                                }
                                i0.o.p(view, aVarJ);
                            }
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (RecyclerView.this.f1894j0.f2029g) {
                            b0VarK.f1943j = i3;
                        }
                        z7 = z6;
                    }
                }
            } else if (b0VarK.j()) {
                iF = RecyclerView.this.f1887g.f(i3, 0);
                RecyclerView recyclerView9 = RecyclerView.this;
                b0VarK.f1954u = recyclerView9;
                i4 = b0VarK.f1942i;
                long nanoTime13 = recyclerView9.getNanoTime();
                if (j3 != Long.MAX_VALUE) {
                    j4 = this.f2004g.a(i4).f1997d;
                    if (j4 != 0) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (!z8) {
                        z7 = true;
                        z6 = false;
                    }
                }
                eVar = RecyclerView.this.f1903o;
                Objects.requireNonNull(eVar);
                b0VarK.f1939f = iF;
                if (eVar.f1957b) {
                    b0VarK.f1941h = eVar.d(iF);
                }
                b0VarK.s(1, 519);
                int i18 = e0.b.f3510a;
                Trace.beginSection("RV OnBindView");
                b0VarK.g();
                eVar.g(b0VarK, iF);
                list = b0VarK.f1947n;
                if (list != null) {
                    list.clear();
                }
                b0VarK.f1946m &= -1025;
                layoutParams = b0VarK.f1937d.getLayoutParams();
                if (layoutParams instanceof n) {
                    ((n) layoutParams).f1990c = true;
                }
                Trace.endSection();
                long nanoTime14 = RecyclerView.this.getNanoTime();
                s sVar7 = this.f2004g;
                long j12 = nanoTime14 - nanoTime13;
                s.a aVarA7 = sVar7.a(b0VarK.f1942i);
                aVarA7.f1997d = sVar7.b(aVarA7.f1997d, j12);
                accessibilityManager = RecyclerView.this.D;
                if (accessibilityManager == null) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                if (z5) {
                    view = b0VarK.f1937d;
                    WeakHashMap<View, i0.r> weakHashMap6 = i0.o.f4062a;
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                    zVar = RecyclerView.this.f1908q0;
                    if (zVar != null) {
                        aVarJ = zVar.j();
                        if (aVarJ instanceof androidx.recyclerview.widget.z.a) {
                            aVar = (androidx.recyclerview.widget.z.a) aVarJ;
                            Objects.requireNonNull(aVar);
                            aVarE = i0.o.e(view);
                            if (aVarE != null) {
                                aVar.f2242e.put(view, aVarE);
                            }
                        }
                        i0.o.p(view, aVarJ);
                    }
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (RecyclerView.this.f1894j0.f2029g) {
                    b0VarK.f1943j = i3;
                }
                z7 = z6;
            } else {
                if ((b0VarK.f1946m & 2) != 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (z9) {
                    iF = RecyclerView.this.f1887g.f(i3, 0);
                    RecyclerView recyclerView10 = RecyclerView.this;
                    b0VarK.f1954u = recyclerView10;
                    i4 = b0VarK.f1942i;
                    long nanoTime15 = recyclerView10.getNanoTime();
                    if (j3 != Long.MAX_VALUE) {
                        j4 = this.f2004g.a(i4).f1997d;
                        if (j4 != 0) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (!z8) {
                            z7 = true;
                            z6 = false;
                        }
                    }
                    eVar = RecyclerView.this.f1903o;
                    Objects.requireNonNull(eVar);
                    b0VarK.f1939f = iF;
                    if (eVar.f1957b) {
                        b0VarK.f1941h = eVar.d(iF);
                    }
                    b0VarK.s(1, 519);
                    int i19 = e0.b.f3510a;
                    Trace.beginSection("RV OnBindView");
                    b0VarK.g();
                    eVar.g(b0VarK, iF);
                    list = b0VarK.f1947n;
                    if (list != null) {
                        list.clear();
                    }
                    b0VarK.f1946m &= -1025;
                    layoutParams = b0VarK.f1937d.getLayoutParams();
                    if (layoutParams instanceof n) {
                        ((n) layoutParams).f1990c = true;
                    }
                    Trace.endSection();
                    long nanoTime16 = RecyclerView.this.getNanoTime();
                    s sVar8 = this.f2004g;
                    long j13 = nanoTime16 - nanoTime15;
                    s.a aVarA8 = sVar8.a(b0VarK.f1942i);
                    aVarA8.f1997d = sVar8.b(aVarA8.f1997d, j13);
                    accessibilityManager = RecyclerView.this.D;
                    if (accessibilityManager == null) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        view = b0VarK.f1937d;
                        WeakHashMap<View, i0.r> weakHashMap7 = i0.o.f4062a;
                        if (view.getImportantForAccessibility() == 0) {
                            view.setImportantForAccessibility(1);
                        }
                        zVar = RecyclerView.this.f1908q0;
                        if (zVar != null) {
                            aVarJ = zVar.j();
                            if (aVarJ instanceof androidx.recyclerview.widget.z.a) {
                                aVar = (androidx.recyclerview.widget.z.a) aVarJ;
                                Objects.requireNonNull(aVar);
                                aVarE = i0.o.e(view);
                                if (aVarE != null) {
                                    aVar.f2242e.put(view, aVarE);
                                }
                            }
                            i0.o.p(view, aVarJ);
                        }
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (RecyclerView.this.f1894j0.f2029g) {
                        b0VarK.f1943j = i3;
                    }
                    z7 = z6;
                } else {
                    iF = RecyclerView.this.f1887g.f(i3, 0);
                    RecyclerView recyclerView11 = RecyclerView.this;
                    b0VarK.f1954u = recyclerView11;
                    i4 = b0VarK.f1942i;
                    long nanoTime17 = recyclerView11.getNanoTime();
                    if (j3 != Long.MAX_VALUE) {
                        j4 = this.f2004g.a(i4).f1997d;
                        if (j4 != 0) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (!z8) {
                            z7 = true;
                            z6 = false;
                        }
                    }
                    eVar = RecyclerView.this.f1903o;
                    Objects.requireNonNull(eVar);
                    b0VarK.f1939f = iF;
                    if (eVar.f1957b) {
                        b0VarK.f1941h = eVar.d(iF);
                    }
                    b0VarK.s(1, 519);
                    int i110 = e0.b.f3510a;
                    Trace.beginSection("RV OnBindView");
                    b0VarK.g();
                    eVar.g(b0VarK, iF);
                    list = b0VarK.f1947n;
                    if (list != null) {
                        list.clear();
                    }
                    b0VarK.f1946m &= -1025;
                    layoutParams = b0VarK.f1937d.getLayoutParams();
                    if (layoutParams instanceof n) {
                        ((n) layoutParams).f1990c = true;
                    }
                    Trace.endSection();
                    long nanoTime18 = RecyclerView.this.getNanoTime();
                    s sVar9 = this.f2004g;
                    long j14 = nanoTime18 - nanoTime17;
                    s.a aVarA9 = sVar9.a(b0VarK.f1942i);
                    aVarA9.f1997d = sVar9.b(aVarA9.f1997d, j14);
                    accessibilityManager = RecyclerView.this.D;
                    if (accessibilityManager == null) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        view = b0VarK.f1937d;
                        WeakHashMap<View, i0.r> weakHashMap8 = i0.o.f4062a;
                        if (view.getImportantForAccessibility() == 0) {
                            view.setImportantForAccessibility(1);
                        }
                        zVar = RecyclerView.this.f1908q0;
                        if (zVar != null) {
                            aVarJ = zVar.j();
                            if (aVarJ instanceof androidx.recyclerview.widget.z.a) {
                                aVar = (androidx.recyclerview.widget.z.a) aVarJ;
                                Objects.requireNonNull(aVar);
                                aVarE = i0.o.e(view);
                                if (aVarE != null) {
                                    aVar.f2242e.put(view, aVarE);
                                }
                            }
                            i0.o.p(view, aVarJ);
                        }
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (RecyclerView.this.f1894j0.f2029g) {
                        b0VarK.f1943j = i3;
                    }
                    z7 = z6;
                }
            }
            layoutParams2 = b0VarK.f1937d.getLayoutParams();
            if (layoutParams2 == null) {
                nVar = (n) RecyclerView.this.generateDefaultLayoutParams();
                b0VarK.f1937d.setLayoutParams(nVar);
            } else if (RecyclerView.this.checkLayoutParams(layoutParams2)) {
                nVar = (n) RecyclerView.this.generateLayoutParams(layoutParams2);
                b0VarK.f1937d.setLayoutParams(nVar);
            } else {
                nVar = (n) layoutParams2;
            }
            nVar.f1988a = b0VarK;
            if (z4) {
                z11 = z7;
            }
            nVar.f1991d = z11;
            return b0VarK;
        }

        public void k(b0 b0Var) {
            if (b0Var.f1951r) {
                this.f1999b.remove(b0Var);
            } else {
                this.f1998a.remove(b0Var);
            }
            b0Var.f1950q = null;
            b0Var.f1951r = false;
            b0Var.d();
        }

        public void l() {
            m mVar = RecyclerView.this.f1905p;
            this.f2003f = this.f2002e + (mVar != null ? mVar.f1976j : 0);
            for (int size = this.f2000c.size() - 1; size >= 0 && this.f2000c.size() > this.f2003f; size--) {
                f(size);
            }
        }
    }

    public interface u {
        void a(b0 b0Var);
    }

    public class v extends g {
        public v() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public void a() {
            RecyclerView.this.i(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f1894j0.f2028f = true;
            recyclerView.Z(true);
            if (RecyclerView.this.f1887g.g()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public void c(int i3, int i4, Object obj) {
            RecyclerView.this.i(null);
            androidx.recyclerview.widget.a aVar = RecyclerView.this.f1887g;
            Objects.requireNonNull(aVar);
            boolean z3 = false;
            if (i4 >= 1) {
                aVar.f2080b.add(aVar.h(4, i3, i4, obj));
                aVar.f2084f |= 4;
                if (aVar.f2080b.size() == 1) {
                    z3 = true;
                }
            }
            if (z3) {
                e();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public void d(int i3, int i4) {
            RecyclerView.this.i(null);
            androidx.recyclerview.widget.a aVar = RecyclerView.this.f1887g;
            Objects.requireNonNull(aVar);
            boolean z3 = false;
            if (i4 >= 1) {
                aVar.f2080b.add(aVar.h(2, i3, i4, null));
                aVar.f2084f |= 2;
                if (aVar.f2080b.size() == 1) {
                    z3 = true;
                }
            }
            if (z3) {
                e();
            }
        }

        public void e() {
            int[] iArr = RecyclerView.A0;
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f1917v || !recyclerView.f1915u) {
                recyclerView.C = true;
                recyclerView.requestLayout();
            } else {
                Runnable runnable = recyclerView.f1895k;
                WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                recyclerView.postOnAnimation(runnable);
            }
        }
    }

    public static abstract class x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView f2009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public m f2010c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f2011d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f2012e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public View f2013f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f2015h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2008a = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final a f2014g = new a(0, 0);

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f2016a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f2017b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f2019d = -1;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public boolean f2021f = false;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public int f2022g = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f2018c = Integer.MIN_VALUE;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public Interpolator f2020e = null;

            public a(int i3, int i4) {
                this.f2016a = i3;
                this.f2017b = i4;
            }

            public void a(RecyclerView recyclerView) {
                int i3 = this.f2019d;
                if (i3 >= 0) {
                    this.f2019d = -1;
                    recyclerView.R(i3);
                    this.f2021f = false;
                    return;
                }
                if (!this.f2021f) {
                    this.f2022g = 0;
                    return;
                }
                Interpolator interpolator = this.f2020e;
                if (interpolator != null && this.f2018c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                int i4 = this.f2018c;
                if (i4 < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
                recyclerView.f1888g0.b(this.f2016a, this.f2017b, i4, interpolator);
                int i5 = this.f2022g + 1;
                this.f2022g = i5;
                if (i5 > 10) {
                    Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                }
                this.f2021f = false;
            }

            public void b(int i3, int i4, int i5, Interpolator interpolator) {
                this.f2016a = i3;
                this.f2017b = i4;
                this.f2018c = i5;
                this.f2020e = interpolator;
                this.f2021f = true;
            }
        }

        public interface b {
            PointF a(int i3);
        }

        public PointF a(int i3) {
            Object obj = this.f2010c;
            if (obj instanceof b) {
                return ((b) obj).a(i3);
            }
            StringBuilder sbA = android.support.v4.media.b.a("You should override computeScrollVectorForPosition when the LayoutManager does not implement ");
            sbA.append(b.class.getCanonicalName());
            Log.w("RecyclerView", sbA.toString());
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:50:0x00f7  */
        public void b(int i3, int i4) {
            PointF pointFA;
            RecyclerView recyclerView = this.f2009b;
            if (this.f2008a == -1 || recyclerView == null) {
                d();
            }
            if (this.f2011d && this.f2013f == null && this.f2010c != null && (pointFA = a(this.f2008a)) != null) {
                float f4 = pointFA.x;
                if (f4 != 0.0f || pointFA.y != 0.0f) {
                    recyclerView.f0((int) Math.signum(f4), (int) Math.signum(pointFA.y), null);
                }
            }
            this.f2011d = false;
            View view = this.f2013f;
            if (view != null) {
                Objects.requireNonNull(this.f2009b);
                b0 b0VarK = RecyclerView.K(view);
                if ((b0VarK != null ? b0VarK.f() : -1) == this.f2008a) {
                    c(this.f2013f, recyclerView.f1894j0, this.f2014g);
                    this.f2014g.a(recyclerView);
                    d();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f2013f = null;
                }
            }
            if (this.f2012e) {
                y yVar = recyclerView.f1894j0;
                a aVar = this.f2014g;
                androidx.recyclerview.widget.q qVar = (androidx.recyclerview.widget.q) this;
                if (qVar.f2009b.f1905p.x() == 0) {
                    qVar.d();
                } else {
                    int i5 = qVar.f2228o;
                    int i6 = i5 - i3;
                    if (i5 * i6 <= 0) {
                        i6 = 0;
                    }
                    qVar.f2228o = i6;
                    int i7 = qVar.f2229p;
                    int i8 = i7 - i4;
                    if (i7 * i8 <= 0) {
                        i8 = 0;
                    }
                    qVar.f2229p = i8;
                    if (i6 == 0 && i8 == 0) {
                        PointF pointFA2 = qVar.a(qVar.f2008a);
                        if (pointFA2 != null) {
                            float f5 = pointFA2.x;
                            if (f5 == 0.0f && pointFA2.y == 0.0f) {
                                aVar.f2019d = qVar.f2008a;
                                qVar.d();
                            } else {
                                float f6 = pointFA2.y;
                                float fSqrt = (float) Math.sqrt((f6 * f6) + (f5 * f5));
                                float f7 = pointFA2.x / fSqrt;
                                pointFA2.x = f7;
                                float f8 = pointFA2.y / fSqrt;
                                pointFA2.y = f8;
                                qVar.f2224k = pointFA2;
                                qVar.f2228o = (int) (f7 * 10000.0f);
                                qVar.f2229p = (int) (f8 * 10000.0f);
                                aVar.b((int) (qVar.f2228o * 1.2f), (int) (qVar.f2229p * 1.2f), (int) (qVar.g(10000) * 1.2f), qVar.f2222i);
                            }
                        } else {
                            aVar.f2019d = qVar.f2008a;
                            qVar.d();
                        }
                    }
                }
                a aVar2 = this.f2014g;
                boolean z3 = aVar2.f2019d >= 0;
                aVar2.a(recyclerView);
                if (z3 && this.f2012e) {
                    this.f2011d = true;
                    recyclerView.f1888g0.a();
                }
            }
        }

        public abstract void c(View view, y yVar, a aVar);

        public final void d() {
            if (this.f2012e) {
                this.f2012e = false;
                androidx.recyclerview.widget.q qVar = (androidx.recyclerview.widget.q) this;
                qVar.f2229p = 0;
                qVar.f2228o = 0;
                qVar.f2224k = null;
                this.f2009b.f1894j0.f2023a = -1;
                this.f2013f = null;
                this.f2008a = -1;
                this.f2011d = false;
                m mVar = this.f2010c;
                if (mVar.f1971e == this) {
                    mVar.f1971e = null;
                }
                this.f2010c = null;
                this.f2009b = null;
            }
        }
    }

    public static class y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2023a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2024b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2025c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2026d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2027e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f2028f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f2029g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f2030h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f2031i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f2032j = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f2033k = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f2034l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f2035m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f2036n;

        public void a(int i3) {
            if ((this.f2026d & i3) != 0) {
                return;
            }
            StringBuilder sbA = android.support.v4.media.b.a("Layout state should be one of ");
            sbA.append(Integer.toBinaryString(i3));
            sbA.append(" but it is ");
            sbA.append(Integer.toBinaryString(this.f2026d));
            throw new IllegalStateException(sbA.toString());
        }

        public int b() {
            return this.f2029g ? this.f2024b - this.f2025c : this.f2027e;
        }

        public String toString() {
            StringBuilder sbA = android.support.v4.media.b.a("State{mTargetPosition=");
            sbA.append(this.f2023a);
            sbA.append(", mData=");
            sbA.append((Object) null);
            sbA.append(", mItemCount=");
            sbA.append(this.f2027e);
            sbA.append(", mIsMeasuring=");
            sbA.append(this.f2031i);
            sbA.append(", mPreviousLayoutItemCount=");
            sbA.append(this.f2024b);
            sbA.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
            sbA.append(this.f2025c);
            sbA.append(", mStructureChanged=");
            sbA.append(this.f2028f);
            sbA.append(", mInPreLayout=");
            sbA.append(this.f2029g);
            sbA.append(", mRunSimpleAnimations=");
            sbA.append(this.f2032j);
            sbA.append(", mRunPredictiveAnimations=");
            sbA.append(this.f2033k);
            sbA.append('}');
            return sbA.toString();
        }
    }

    public static abstract class z {
    }

    static {
        Class<?> cls = Integer.TYPE;
        B0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        C0 = new c();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, xyz.aethersx2.custom.R.attr.recyclerViewStyle);
    }

    public static RecyclerView F(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            RecyclerView recyclerViewF = F(viewGroup.getChildAt(i3));
            if (recyclerViewF != null) {
                return recyclerViewF;
            }
        }
        return null;
    }

    public static b0 K(View view) {
        if (view == null) {
            return null;
        }
        return ((n) view.getLayoutParams()).f1988a;
    }

    public static void L(View view, Rect rect) {
        n nVar = (n) view.getLayoutParams();
        Rect rect2 = nVar.f1989b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) nVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) nVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) nVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) nVar).bottomMargin);
    }

    private i0.g getScrollingChildHelper() {
        if (this.f1914t0 == null) {
            this.f1914t0 = new i0.g(this);
        }
        return this.f1914t0;
    }

    public static void k(b0 b0Var) {
        WeakReference<RecyclerView> weakReference = b0Var.f1938e;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == b0Var.f1937d) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            b0Var.f1938e = null;
        }
    }

    public String A() {
        StringBuilder sbA = android.support.v4.media.b.a(" ");
        sbA.append(super.toString());
        sbA.append(", adapter:");
        sbA.append(this.f1903o);
        sbA.append(", layout:");
        sbA.append(this.f1905p);
        sbA.append(", context:");
        sbA.append(getContext());
        return sbA.toString();
    }

    public final void B(y yVar) {
        if (getScrollState() != 2) {
            Objects.requireNonNull(yVar);
            return;
        }
        OverScroller overScroller = this.f1888g0.f1930f;
        overScroller.getFinalX();
        overScroller.getCurrX();
        Objects.requireNonNull(yVar);
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public View C(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final boolean D(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f1911s.size();
        for (int i3 = 0; i3 < size; i3++) {
            q qVar = this.f1911s.get(i3);
            if (qVar.b(this, motionEvent) && action != 3) {
                this.f1913t = qVar;
                return true;
            }
        }
        return false;
    }

    public final void E(int[] iArr) {
        int iE = this.f1889h.e();
        if (iE == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i3 = Integer.MAX_VALUE;
        int i4 = Integer.MIN_VALUE;
        for (int i5 = 0; i5 < iE; i5++) {
            b0 b0VarK = K(this.f1889h.d(i5));
            if (!b0VarK.u()) {
                int iF = b0VarK.f();
                if (iF < i3) {
                    i3 = iF;
                }
                if (iF > i4) {
                    i4 = iF;
                }
            }
        }
        iArr[0] = i3;
        iArr[1] = i4;
    }

    public b0 G(int i3) {
        b0 b0Var = null;
        if (this.F) {
            return null;
        }
        int iH = this.f1889h.h();
        for (int i4 = 0; i4 < iH; i4++) {
            b0 b0VarK = K(this.f1889h.g(i4));
            if (b0VarK != null && !b0VarK.m() && H(b0VarK) == i3) {
                if (!this.f1889h.k(b0VarK.f1937d)) {
                    return b0VarK;
                }
                b0Var = b0VarK;
            }
        }
        return b0Var;
    }

    public int H(b0 b0Var) {
        if (!b0Var.h(524) && b0Var.j()) {
            androidx.recyclerview.widget.a aVar = this.f1887g;
            int i3 = b0Var.f1939f;
            int size = aVar.f2080b.size();
            for (int i4 = 0; i4 < size; i4++) {
                androidx.recyclerview.widget.a.b bVar = aVar.f2080b.get(i4);
                int i5 = bVar.f2085a;
                if (i5 != 1) {
                    if (i5 == 2) {
                        int i6 = bVar.f2086b;
                        if (i6 <= i3) {
                            int i7 = bVar.f2088d;
                            if (i6 + i7 <= i3) {
                                i3 -= i7;
                            }
                        } else {
                            continue;
                        }
                    } else if (i5 == 8) {
                        int i8 = bVar.f2086b;
                        if (i8 == i3) {
                            i3 = bVar.f2088d;
                        } else {
                            if (i8 < i3) {
                                i3--;
                            }
                            if (bVar.f2088d <= i3) {
                                i3++;
                            }
                        }
                    }
                } else if (bVar.f2086b <= i3) {
                    i3 += bVar.f2088d;
                }
            }
            return i3;
        }
        return -1;
    }

    public long I(b0 b0Var) {
        return this.f1903o.f1957b ? b0Var.f1941h : b0Var.f1939f;
    }

    public b0 J(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return K(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public Rect M(View view) {
        n nVar = (n) view.getLayoutParams();
        if (!nVar.f1990c) {
            return nVar.f1989b;
        }
        if (this.f1894j0.f2029g && (nVar.b() || nVar.f1988a.k())) {
            return nVar.f1989b;
        }
        Rect rect = nVar.f1989b;
        rect.set(0, 0, 0, 0);
        int size = this.f1909r.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f1897l.set(0, 0, 0, 0);
            this.f1909r.get(i3).d(this.f1897l, view, this, this.f1894j0);
            int i4 = rect.left;
            Rect rect2 = this.f1897l;
            rect.left = i4 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        nVar.f1990c = false;
        return rect;
    }

    public boolean N() {
        return !this.f1919w || this.F || this.f1887g.g();
    }

    public void O() {
        this.N = null;
        this.L = null;
        this.M = null;
        this.K = null;
    }

    public void P() {
        if (this.f1909r.size() == 0) {
            return;
        }
        m mVar = this.f1905p;
        if (mVar != null) {
            mVar.d("Cannot invalidate item decorations during a scroll or layout");
        }
        S();
        requestLayout();
    }

    public boolean Q() {
        return this.H > 0;
    }

    public void R(int i3) {
        if (this.f1905p == null) {
            return;
        }
        setScrollState(2);
        this.f1905p.x0(i3);
        awakenScrollBars();
    }

    public void S() {
        int iH = this.f1889h.h();
        for (int i3 = 0; i3 < iH; i3++) {
            ((n) this.f1889h.g(i3).getLayoutParams()).f1990c = true;
        }
        t tVar = this.f1883e;
        int size = tVar.f2000c.size();
        for (int i4 = 0; i4 < size; i4++) {
            n nVar = (n) tVar.f2000c.get(i4).f1937d.getLayoutParams();
            if (nVar != null) {
                nVar.f1990c = true;
            }
        }
    }

    public void T(int i3, int i4, boolean z3) {
        int i5 = i3 + i4;
        int iH = this.f1889h.h();
        for (int i6 = 0; i6 < iH; i6++) {
            b0 b0VarK = K(this.f1889h.g(i6));
            if (b0VarK != null && !b0VarK.u()) {
                int i7 = b0VarK.f1939f;
                if (i7 >= i5) {
                    b0VarK.q(-i4, z3);
                    this.f1894j0.f2028f = true;
                } else if (i7 >= i3) {
                    b0VarK.b(8);
                    b0VarK.q(-i4, z3);
                    b0VarK.f1939f = i3 - 1;
                    this.f1894j0.f2028f = true;
                }
            }
        }
        t tVar = this.f1883e;
        int size = tVar.f2000c.size();
        while (true) {
            size--;
            if (size < 0) {
                requestLayout();
                return;
            }
            b0 b0Var = tVar.f2000c.get(size);
            if (b0Var != null) {
                int i8 = b0Var.f1939f;
                if (i8 >= i5) {
                    b0Var.q(-i4, z3);
                } else if (i8 >= i3) {
                    b0Var.b(8);
                    tVar.f(size);
                }
            }
        }
    }

    public void U() {
        this.H++;
    }

    public void V(boolean z3) {
        int i3;
        int i4 = this.H - 1;
        this.H = i4;
        if (i4 < 1) {
            this.H = 0;
            if (z3) {
                int i5 = this.B;
                this.B = 0;
                if (i5 != 0) {
                    AccessibilityManager accessibilityManager = this.D;
                    if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                        accessibilityEventObtain.setEventType(2048);
                        accessibilityEventObtain.setContentChangeTypes(i5);
                        sendAccessibilityEventUnchecked(accessibilityEventObtain);
                    }
                }
                for (int size = this.f1922x0.size() - 1; size >= 0; size--) {
                    b0 b0Var = this.f1922x0.get(size);
                    if (b0Var.f1937d.getParent() == this && !b0Var.u() && (i3 = b0Var.f1953t) != -1) {
                        View view = b0Var.f1937d;
                        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                        view.setImportantForAccessibility(i3);
                        b0Var.f1953t = -1;
                    }
                }
                this.f1922x0.clear();
            }
        }
    }

    public final void W(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.Q) {
            int i3 = actionIndex == 0 ? 1 : 0;
            this.Q = motionEvent.getPointerId(i3);
            int x3 = (int) (motionEvent.getX(i3) + 0.5f);
            this.U = x3;
            this.S = x3;
            int y3 = (int) (motionEvent.getY(i3) + 0.5f);
            this.V = y3;
            this.T = y3;
        }
    }

    public void X() {
        if (this.f1906p0 || !this.f1915u) {
            return;
        }
        Runnable runnable = this.f1924y0;
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        postOnAnimation(runnable);
        this.f1906p0 = true;
    }

    public final void Y() {
        boolean z3;
        boolean z4 = false;
        if (this.F) {
            androidx.recyclerview.widget.a aVar = this.f1887g;
            aVar.l(aVar.f2080b);
            aVar.l(aVar.f2081c);
            aVar.f2084f = 0;
            if (this.G) {
                this.f1905p.f0(this);
            }
        }
        if (this.O != null && this.f1905p.J0()) {
            this.f1887g.j();
        } else {
            this.f1887g.c();
        }
        boolean z5 = this.f1900m0 || this.f1902n0;
        y yVar = this.f1894j0;
        boolean z6 = this.f1919w && this.O != null && ((z3 = this.F) || z5 || this.f1905p.f1972f) && (!z3 || this.f1903o.f1957b);
        yVar.f2032j = z6;
        if (z6 && z5 && !this.F) {
            if (this.O != null && this.f1905p.J0()) {
                z4 = true;
            }
        }
        yVar.f2033k = z4;
    }

    public void Z(boolean z3) {
        this.G = z3 | this.G;
        this.F = true;
        int iH = this.f1889h.h();
        for (int i3 = 0; i3 < iH; i3++) {
            b0 b0VarK = K(this.f1889h.g(i3));
            if (b0VarK != null && !b0VarK.u()) {
                b0VarK.b(6);
            }
        }
        S();
        t tVar = this.f1883e;
        int size = tVar.f2000c.size();
        for (int i4 = 0; i4 < size; i4++) {
            b0 b0Var = tVar.f2000c.get(i4);
            if (b0Var != null) {
                b0Var.b(6);
                b0Var.a(null);
            }
        }
        e eVar = RecyclerView.this.f1903o;
        if (eVar == null || !eVar.f1957b) {
            tVar.e();
        }
    }

    public void a0(b0 b0Var, j.c cVar) {
        b0Var.s(0, 8192);
        if (this.f1894j0.f2030h && b0Var.p() && !b0Var.m() && !b0Var.u()) {
            this.f1891i.f2111b.i(I(b0Var), b0Var);
        }
        this.f1891i.c(b0Var, cVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i3, int i4) {
        m mVar = this.f1905p;
        if (mVar != null) {
            Objects.requireNonNull(mVar);
        }
        super.addFocusables(arrayList, i3, i4);
    }

    public void b0() {
        j jVar = this.O;
        if (jVar != null) {
            jVar.f();
        }
        m mVar = this.f1905p;
        if (mVar != null) {
            mVar.p0(this.f1883e);
            this.f1905p.q0(this.f1883e);
        }
        this.f1883e.b();
    }

    public final void c0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f1897l.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof n) {
            n nVar = (n) layoutParams;
            if (!nVar.f1990c) {
                Rect rect = nVar.f1989b;
                Rect rect2 = this.f1897l;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f1897l);
            offsetRectIntoDescendantCoords(view, this.f1897l);
        }
        this.f1905p.u0(this, view, this.f1897l, !this.f1919w, view2 == null);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof n) && this.f1905p.g((n) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        m mVar = this.f1905p;
        if (mVar != null && mVar.e()) {
            return this.f1905p.k(this.f1894j0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        m mVar = this.f1905p;
        if (mVar != null && mVar.e()) {
            return this.f1905p.l(this.f1894j0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        m mVar = this.f1905p;
        if (mVar != null && mVar.e()) {
            return this.f1905p.m(this.f1894j0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        m mVar = this.f1905p;
        if (mVar != null && mVar.f()) {
            return this.f1905p.n(this.f1894j0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        m mVar = this.f1905p;
        if (mVar != null && mVar.f()) {
            return this.f1905p.o(this.f1894j0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        m mVar = this.f1905p;
        if (mVar != null && mVar.f()) {
            return this.f1905p.p(this.f1894j0);
        }
        return 0;
    }

    public final void d0() {
        VelocityTracker velocityTracker = this.R;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        n0(0);
        EdgeEffect edgeEffect = this.K;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.K.isFinished();
        }
        EdgeEffect edgeEffect2 = this.L;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        EdgeEffect edgeEffect3 = this.M;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.M.isFinished();
        }
        EdgeEffect edgeEffect4 = this.N;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.N.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f4, float f5, boolean z3) {
        return getScrollingChildHelper().a(f4, f5, z3);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f4, float f5) {
        return getScrollingChildHelper().b(f4, f5);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i3, int i4, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i3, i4, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i3, int i4, int i5, int i6, int[] iArr) {
        return getScrollingChildHelper().e(i3, i4, i5, i6, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z3;
        super.draw(canvas);
        int size = this.f1909r.size();
        boolean z4 = false;
        for (int i3 = 0; i3 < size; i3++) {
            this.f1909r.get(i3).f(canvas, this, this.f1894j0);
        }
        EdgeEffect edgeEffect = this.K;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z3 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f1893j ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.K;
            z3 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.L;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f1893j) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.L;
            z3 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.M;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f1893j ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.M;
            z3 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.N;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f1893j) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.N;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z4 = true;
            }
            z3 |= z4;
            canvas.restoreToCount(iSave4);
        }
        if ((z3 || this.O == null || this.f1909r.size() <= 0 || !this.O.g()) ? z3 : true) {
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j3) {
        return super.drawChild(canvas, view, j3);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:39:0x0111 A[DONT_INVERT, PHI: r4
      0x0111: PHI (r4v12 boolean) = (r4v10 boolean), (r4v13 boolean) binds: [B:36:0x00f8, B:38:0x0110] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x0113  */
    /* JADX WARN: Code duplicated, block: B:44:0x011b  */
    public boolean e0(int i3, int i4, MotionEvent motionEvent) {
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z3;
        n();
        if (this.f1903o != null) {
            int[] iArr = this.f1920w0;
            iArr[0] = 0;
            iArr[1] = 0;
            f0(i3, i4, iArr);
            int[] iArr2 = this.f1920w0;
            int i9 = iArr2[0];
            int i10 = iArr2[1];
            i5 = i10;
            i6 = i9;
            i7 = i3 - i9;
            i8 = i4 - i10;
        } else {
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
        }
        if (!this.f1909r.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f1920w0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        u(i6, i5, i7, i8, this.f1916u0, 0, iArr3);
        int[] iArr4 = this.f1920w0;
        int i11 = i7 - iArr4[0];
        int i12 = i8 - iArr4[1];
        boolean z4 = (iArr4[0] == 0 && iArr4[1] == 0) ? false : true;
        int i13 = this.U;
        int[] iArr5 = this.f1916u0;
        this.U = i13 - iArr5[0];
        this.V -= iArr5[1];
        int[] iArr6 = this.f1918v0;
        iArr6[0] = iArr6[0] + iArr5[0];
        iArr6[1] = iArr6[1] + iArr5[1];
        if (getOverScrollMode() != 2) {
            if (motionEvent != null) {
                if (!((motionEvent.getSource() & 8194) == 8194)) {
                    float x3 = motionEvent.getX();
                    float f4 = i11;
                    float y3 = motionEvent.getY();
                    float f5 = i12;
                    if (f4 < 0.0f) {
                        x();
                        this.K.onPull((-f4) / getWidth(), 1.0f - (y3 / getHeight()));
                    } else {
                        if (f4 > 0.0f) {
                            y();
                            this.M.onPull(f4 / getWidth(), y3 / getHeight());
                        } else {
                            z3 = false;
                        }
                        if (f5 < 0.0f) {
                            z();
                            this.L.onPull((-f5) / getHeight(), x3 / getWidth());
                        } else if (f5 > 0.0f) {
                            w();
                            this.N.onPull(f5 / getHeight(), 1.0f - (x3 / getWidth()));
                        } else if (z3 || f4 != 0.0f || f5 != 0.0f) {
                            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                            postInvalidateOnAnimation();
                        }
                        z3 = true;
                        if (z3) {
                            WeakHashMap<View, i0.r> weakHashMap2 = i0.o.f4062a;
                            postInvalidateOnAnimation();
                        } else {
                            WeakHashMap<View, i0.r> weakHashMap3 = i0.o.f4062a;
                            postInvalidateOnAnimation();
                        }
                    }
                    z3 = true;
                    if (f5 < 0.0f) {
                        z();
                        this.L.onPull((-f5) / getHeight(), x3 / getWidth());
                    } else if (f5 > 0.0f) {
                        w();
                        this.N.onPull(f5 / getHeight(), 1.0f - (x3 / getWidth()));
                    } else if (z3) {
                        WeakHashMap<View, i0.r> weakHashMap4 = i0.o.f4062a;
                        postInvalidateOnAnimation();
                    } else {
                        WeakHashMap<View, i0.r> weakHashMap5 = i0.o.f4062a;
                        postInvalidateOnAnimation();
                    }
                    z3 = true;
                    if (z3) {
                        WeakHashMap<View, i0.r> weakHashMap6 = i0.o.f4062a;
                        postInvalidateOnAnimation();
                    } else {
                        WeakHashMap<View, i0.r> weakHashMap7 = i0.o.f4062a;
                        postInvalidateOnAnimation();
                    }
                }
            }
            m(i3, i4);
        }
        if (i6 != 0 || i5 != 0) {
            v(i6, i5);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z4 && i6 == 0 && i5 == 0) ? false : true;
    }

    public final void f(b0 b0Var) {
        View view = b0Var.f1937d;
        boolean z3 = view.getParent() == this;
        this.f1883e.k(J(view));
        if (b0Var.o()) {
            this.f1889h.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z3) {
            this.f1889h.a(view, -1, true);
            return;
        }
        androidx.recyclerview.widget.c cVar = this.f1889h;
        int iIndexOfChild = ((androidx.recyclerview.widget.x) cVar.f2090a).f2237a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            cVar.f2091b.h(iIndexOfChild);
            cVar.i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public void f0(int i3, int i4, int[] iArr) {
        b0 b0Var;
        k0();
        U();
        int i5 = e0.b.f3510a;
        Trace.beginSection("RV Scroll");
        B(this.f1894j0);
        int iW0 = i3 != 0 ? this.f1905p.w0(i3, this.f1883e, this.f1894j0) : 0;
        int iY0 = i4 != 0 ? this.f1905p.y0(i4, this.f1883e, this.f1894j0) : 0;
        Trace.endSection();
        int iE = this.f1889h.e();
        for (int i6 = 0; i6 < iE; i6++) {
            View viewD = this.f1889h.d(i6);
            b0 b0VarJ = J(viewD);
            if (b0VarJ != null && (b0Var = b0VarJ.f1945l) != null) {
                View view = b0Var.f1937d;
                int left = viewD.getLeft();
                int top = viewD.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        V(true);
        m0(false);
        if (iArr != null) {
            iArr[0] = iW0;
            iArr[1] = iY0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:135:0x0197  */
    /* JADX WARN: Code duplicated, block: B:24:0x0042  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i3) {
        View viewZ;
        int i4;
        byte b4;
        boolean z3;
        Objects.requireNonNull(this.f1905p);
        boolean z4 = true;
        boolean z5 = (this.f1903o == null || this.f1905p == null || Q() || this.f1925z) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z5 && (i3 == 2 || i3 == 1)) {
            if (this.f1905p.f()) {
                if (focusFinder.findNextFocus(this, view, i3 == 2 ? 130 : 33) == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            if (!z3 && this.f1905p.e()) {
                z3 = focusFinder.findNextFocus(this, view, (this.f1905p.I() == 1) ^ (i3 == 2) ? 66 : 17) == null;
            }
            if (z3) {
                n();
                if (C(view) == null) {
                    return null;
                }
                k0();
                this.f1905p.Z(view, i3, this.f1883e, this.f1894j0);
                m0(false);
            }
            viewZ = focusFinder.findNextFocus(this, view, i3);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i3);
            if (viewFindNextFocus == null && z5) {
                n();
                if (C(view) == null) {
                    return null;
                }
                k0();
                viewZ = this.f1905p.Z(view, i3, this.f1883e, this.f1894j0);
                m0(false);
            } else {
                viewZ = viewFindNextFocus;
            }
        }
        if (viewZ != null && !viewZ.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i3);
            }
            c0(viewZ, null);
            return view;
        }
        if (viewZ == null || viewZ == this) {
            z4 = false;
        } else if (C(viewZ) == null) {
            z4 = false;
        } else if (view != null && C(view) != null) {
            this.f1897l.set(0, 0, view.getWidth(), view.getHeight());
            this.f1899m.set(0, 0, viewZ.getWidth(), viewZ.getHeight());
            offsetDescendantRectToMyCoords(view, this.f1897l);
            offsetDescendantRectToMyCoords(viewZ, this.f1899m);
            int i5 = this.f1905p.I() == 1 ? -1 : 1;
            Rect rect = this.f1897l;
            int i6 = rect.left;
            Rect rect2 = this.f1899m;
            int i7 = rect2.left;
            if ((i6 < i7 || rect.right <= i7) && rect.right < rect2.right) {
                i4 = 1;
            } else {
                int i8 = rect.right;
                int i9 = rect2.right;
                i4 = ((i8 > i9 || i6 >= i9) && i6 > i7) ? -1 : 0;
            }
            int i10 = rect.top;
            int i11 = rect2.top;
            if ((i10 < i11 || rect.bottom <= i11) && rect.bottom < rect2.bottom) {
                b4 = 1;
            } else {
                int i12 = rect.bottom;
                int i13 = rect2.bottom;
                b4 = ((i12 > i13 || i10 >= i13) && i10 > i11) ? (byte) -1 : (byte) 0;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 17) {
                        if (i3 != 33) {
                            if (i3 != 66) {
                                if (i3 != 130) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("Invalid direction: ");
                                    sb.append(i3);
                                    throw new IllegalArgumentException(androidx.recyclerview.widget.b.a(this, sb));
                                }
                                if (b4 <= 0) {
                                    z4 = false;
                                }
                            } else if (i4 <= 0) {
                                z4 = false;
                            }
                        } else if (b4 >= 0) {
                            z4 = false;
                        }
                    } else if (i4 >= 0) {
                        z4 = false;
                    }
                } else if (b4 <= 0 && (b4 != 0 || i4 * i5 < 0)) {
                    z4 = false;
                }
            } else if (b4 >= 0 && (b4 != 0 || i4 * i5 > 0)) {
                z4 = false;
            }
        }
        return z4 ? viewZ : super.focusSearch(view, i3);
    }

    public void g(l lVar) {
        m mVar = this.f1905p;
        if (mVar != null) {
            mVar.d("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f1909r.isEmpty()) {
            setWillNotDraw(false);
        }
        this.f1909r.add(lVar);
        S();
        requestLayout();
    }

    public void g0(int i3) {
        if (this.f1925z) {
            return;
        }
        o0();
        m mVar = this.f1905p;
        if (mVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            mVar.x0(i3);
            awakenScrollBars();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        m mVar = this.f1905p;
        if (mVar != null) {
            return mVar.t();
        }
        throw new IllegalStateException(androidx.recyclerview.widget.b.a(this, android.support.v4.media.b.a("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        m mVar = this.f1905p;
        if (mVar != null) {
            return mVar.u(getContext(), attributeSet);
        }
        throw new IllegalStateException(androidx.recyclerview.widget.b.a(this, android.support.v4.media.b.a("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public e getAdapter() {
        return this.f1903o;
    }

    @Override // android.view.View
    public int getBaseline() {
        m mVar = this.f1905p;
        if (mVar == null) {
            return super.getBaseline();
        }
        Objects.requireNonNull(mVar);
        return -1;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i3, int i4) {
        h hVar = this.f1910r0;
        return hVar == null ? super.getChildDrawingOrder(i3, i4) : hVar.a(i3, i4);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f1893j;
    }

    public androidx.recyclerview.widget.z getCompatAccessibilityDelegate() {
        return this.f1908q0;
    }

    public i getEdgeEffectFactory() {
        return this.J;
    }

    public j getItemAnimator() {
        return this.O;
    }

    public int getItemDecorationCount() {
        return this.f1909r.size();
    }

    public m getLayoutManager() {
        return this.f1905p;
    }

    public int getMaxFlingVelocity() {
        return this.f1880c0;
    }

    public int getMinFlingVelocity() {
        return this.f1879b0;
    }

    long getNanoTime() {
        return System.nanoTime();
    }

    public p getOnFlingListener() {
        return this.f1878a0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f1886f0;
    }

    public s getRecycledViewPool() {
        return this.f1883e.d();
    }

    public int getScrollState() {
        return this.P;
    }

    public void h(r rVar) {
        if (this.f1898l0 == null) {
            this.f1898l0 = new ArrayList();
        }
        this.f1898l0.add(rVar);
    }

    public boolean h0(b0 b0Var, int i3) {
        if (Q()) {
            b0Var.f1953t = i3;
            this.f1922x0.add(b0Var);
            return false;
        }
        View view = b0Var.f1937d;
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        view.setImportantForAccessibility(i3);
        return true;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().h(0);
    }

    public void i(String str) {
        if (Q()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException(androidx.recyclerview.widget.b.a(this, android.support.v4.media.b.a("Cannot call this method while RecyclerView is computing a layout or scrolling")));
        }
        if (this.I > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(androidx.recyclerview.widget.b.a(this, android.support.v4.media.b.a(""))));
        }
    }

    public void i0(int i3, int i4, Interpolator interpolator, int i5, boolean z3) {
        m mVar = this.f1905p;
        if (mVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f1925z) {
            return;
        }
        if (!mVar.e()) {
            i3 = 0;
        }
        if (!this.f1905p.f()) {
            i4 = 0;
        }
        if (i3 == 0 && i4 == 0) {
            return;
        }
        if (!(i5 == Integer.MIN_VALUE || i5 > 0)) {
            scrollBy(i3, i4);
            return;
        }
        if (z3) {
            int i6 = i3 != 0 ? 1 : 0;
            if (i4 != 0) {
                i6 |= 2;
            }
            l0(i6, 1);
        }
        this.f1888g0.b(i3, i4, i5, interpolator);
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f1915u;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f1925z;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f4055d;
    }

    public final void j() {
        d0();
        setScrollState(0);
    }

    public void j0(int i3) {
        if (this.f1925z) {
            return;
        }
        m mVar = this.f1905p;
        if (mVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            mVar.H0(this, this.f1894j0, i3);
        }
    }

    public void k0() {
        int i3 = this.f1921x + 1;
        this.f1921x = i3;
        if (i3 != 1 || this.f1925z) {
            return;
        }
        this.f1923y = false;
    }

    public void l() {
        int iH = this.f1889h.h();
        for (int i3 = 0; i3 < iH; i3++) {
            b0 b0VarK = K(this.f1889h.g(i3));
            if (!b0VarK.u()) {
                b0VarK.c();
            }
        }
        t tVar = this.f1883e;
        int size = tVar.f2000c.size();
        for (int i4 = 0; i4 < size; i4++) {
            tVar.f2000c.get(i4).c();
        }
        int size2 = tVar.f1998a.size();
        for (int i5 = 0; i5 < size2; i5++) {
            tVar.f1998a.get(i5).c();
        }
        ArrayList<b0> arrayList = tVar.f1999b;
        if (arrayList != null) {
            int size3 = arrayList.size();
            for (int i6 = 0; i6 < size3; i6++) {
                tVar.f1999b.get(i6).c();
            }
        }
    }

    public boolean l0(int i3, int i4) {
        return getScrollingChildHelper().i(i3, i4);
    }

    public void m(int i3, int i4) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.K;
        if (edgeEffect == null || edgeEffect.isFinished() || i3 <= 0) {
            zIsFinished = false;
        } else {
            this.K.onRelease();
            zIsFinished = this.K.isFinished();
        }
        EdgeEffect edgeEffect2 = this.M;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i3 < 0) {
            this.M.onRelease();
            zIsFinished |= this.M.isFinished();
        }
        EdgeEffect edgeEffect3 = this.L;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i4 > 0) {
            this.L.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        EdgeEffect edgeEffect4 = this.N;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i4 < 0) {
            this.N.onRelease();
            zIsFinished |= this.N.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            postInvalidateOnAnimation();
        }
    }

    public void m0(boolean z3) {
        if (this.f1921x < 1) {
            this.f1921x = 1;
        }
        if (!z3 && !this.f1925z) {
            this.f1923y = false;
        }
        if (this.f1921x == 1) {
            if (z3 && this.f1923y && !this.f1925z && this.f1905p != null && this.f1903o != null) {
                q();
            }
            if (!this.f1925z) {
                this.f1923y = false;
            }
        }
        this.f1921x--;
    }

    public void n() {
        if (!this.f1919w || this.F) {
            int i3 = e0.b.f3510a;
            Trace.beginSection("RV FullInvalidate");
            q();
            Trace.endSection();
            return;
        }
        if (this.f1887g.g()) {
            androidx.recyclerview.widget.a aVar = this.f1887g;
            int i4 = aVar.f2084f;
            boolean z3 = false;
            if ((i4 & 4) != 0) {
                if (!((i4 & 11) != 0)) {
                    int i5 = e0.b.f3510a;
                    Trace.beginSection("RV PartialInvalidate");
                    k0();
                    U();
                    this.f1887g.j();
                    if (!this.f1923y) {
                        int iE = this.f1889h.e();
                        for (int i6 = 0; i6 < iE; i6++) {
                            b0 b0VarK = K(this.f1889h.d(i6));
                            if (b0VarK != null && !b0VarK.u() && b0VarK.p()) {
                                z3 = true;
                                break;
                            }
                        }
                        if (z3) {
                            q();
                        } else {
                            this.f1887g.b();
                        }
                    }
                    m0(true);
                    V(true);
                    Trace.endSection();
                    return;
                }
            }
            if (aVar.g()) {
                int i7 = e0.b.f3510a;
                Trace.beginSection("RV FullInvalidate");
                q();
                Trace.endSection();
            }
        }
    }

    public void n0(int i3) {
        getScrollingChildHelper().j(i3);
    }

    public void o(int i3, int i4) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        setMeasuredDimension(m.h(i3, paddingRight, getMinimumWidth()), m.h(i4, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public void o0() {
        x xVar;
        setScrollState(0);
        this.f1888g0.c();
        m mVar = this.f1905p;
        if (mVar == null || (xVar = mVar.f1971e) == null) {
            return;
        }
        xVar.d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.H = 0;
        this.f1915u = true;
        this.f1919w = this.f1919w && !isLayoutRequested();
        m mVar = this.f1905p;
        if (mVar != null) {
            mVar.f1973g = true;
        }
        this.f1906p0 = false;
        ThreadLocal<androidx.recyclerview.widget.o> threadLocal = androidx.recyclerview.widget.o.f2198h;
        androidx.recyclerview.widget.o oVar = threadLocal.get();
        this.f1890h0 = oVar;
        if (oVar == null) {
            this.f1890h0 = new androidx.recyclerview.widget.o();
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            Display display = getDisplay();
            float f4 = 60.0f;
            if (!isInEditMode() && display != null) {
                float refreshRate = display.getRefreshRate();
                if (refreshRate >= 30.0f) {
                    f4 = refreshRate;
                }
            }
            androidx.recyclerview.widget.o oVar2 = this.f1890h0;
            oVar2.f2202f = (long) (1.0E9f / f4);
            threadLocal.set(oVar2);
        }
        this.f1890h0.f2200d.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j jVar = this.O;
        if (jVar != null) {
            jVar.f();
        }
        o0();
        this.f1915u = false;
        m mVar = this.f1905p;
        if (mVar != null) {
            t tVar = this.f1883e;
            mVar.f1973g = false;
            mVar.Y(this, tVar);
        }
        this.f1922x0.clear();
        removeCallbacks(this.f1924y0);
        Objects.requireNonNull(this.f1891i);
        while (e0.a.f2112d.a() != null) {
        }
        androidx.recyclerview.widget.o oVar = this.f1890h0;
        if (oVar != null) {
            oVar.f2200d.remove(this);
            this.f1890h0 = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f1909r.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f1909r.get(i3).e(canvas, this, this.f1894j0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f4;
        float axisValue;
        if (this.f1905p != null && !this.f1925z && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f4 = this.f1905p.f() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.f1905p.e() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.f1905p.f()) {
                    f4 = -axisValue2;
                } else if (this.f1905p.e()) {
                    axisValue = axisValue2;
                    f4 = 0.0f;
                } else {
                    f4 = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f4 = 0.0f;
                axisValue = 0.0f;
            }
            if (f4 != 0.0f || axisValue != 0.0f) {
                e0((int) (axisValue * this.f1882d0), (int) (f4 * this.f1884e0), motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        if (this.f1925z) {
            return false;
        }
        this.f1913t = null;
        if (D(motionEvent)) {
            j();
            return true;
        }
        m mVar = this.f1905p;
        if (mVar == null) {
            return false;
        }
        boolean zE = mVar.e();
        boolean zF = this.f1905p.f();
        if (this.R == null) {
            this.R = VelocityTracker.obtain();
        }
        this.R.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.A) {
                this.A = false;
            }
            this.Q = motionEvent.getPointerId(0);
            int x3 = (int) (motionEvent.getX() + 0.5f);
            this.U = x3;
            this.S = x3;
            int y3 = (int) (motionEvent.getY() + 0.5f);
            this.V = y3;
            this.T = y3;
            if (this.P == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                n0(1);
            }
            int[] iArr = this.f1918v0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i3 = zE;
            if (zF) {
                i3 = (zE ? 1 : 0) | 2;
            }
            l0(i3, 0);
        } else if (actionMasked == 1) {
            this.R.clear();
            n0(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.Q);
            if (iFindPointerIndex < 0) {
                StringBuilder sbA = android.support.v4.media.b.a("Error processing scroll; pointer index for id ");
                sbA.append(this.Q);
                sbA.append(" not found. Did any MotionEvents get skipped?");
                Log.e("RecyclerView", sbA.toString());
                return false;
            }
            int x4 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y4 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.P != 1) {
                int i4 = x4 - this.S;
                int i5 = y4 - this.T;
                if (!zE || Math.abs(i4) <= this.W) {
                    z3 = false;
                } else {
                    this.U = x4;
                    z3 = true;
                }
                if (zF && Math.abs(i5) > this.W) {
                    this.V = y4;
                    z3 = true;
                }
                if (z3) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            j();
        } else if (actionMasked == 5) {
            this.Q = motionEvent.getPointerId(actionIndex);
            int x5 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.U = x5;
            this.S = x5;
            int y5 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.V = y5;
            this.T = y5;
        } else if (actionMasked == 6) {
            W(motionEvent);
        }
        return this.P == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        int i7 = e0.b.f3510a;
        Trace.beginSection("RV OnLayout");
        q();
        Trace.endSection();
        this.f1919w = true;
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        m mVar = this.f1905p;
        if (mVar == null) {
            o(i3, i4);
            return;
        }
        boolean z3 = false;
        if (mVar.T()) {
            int mode = View.MeasureSpec.getMode(i3);
            int mode2 = View.MeasureSpec.getMode(i4);
            this.f1905p.f1968b.o(i3, i4);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z3 = true;
            }
            if (z3 || this.f1903o == null) {
                return;
            }
            if (this.f1894j0.f2026d == 1) {
                r();
            }
            this.f1905p.A0(i3, i4);
            this.f1894j0.f2031i = true;
            s();
            this.f1905p.C0(i3, i4);
            if (this.f1905p.F0()) {
                this.f1905p.A0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.f1894j0.f2031i = true;
                s();
                this.f1905p.C0(i3, i4);
                return;
            }
            return;
        }
        if (this.f1917v) {
            this.f1905p.f1968b.o(i3, i4);
            return;
        }
        if (this.C) {
            k0();
            U();
            Y();
            V(true);
            y yVar = this.f1894j0;
            if (yVar.f2033k) {
                yVar.f2029g = true;
            } else {
                this.f1887g.c();
                this.f1894j0.f2029g = false;
            }
            this.C = false;
            m0(false);
        } else if (this.f1894j0.f2033k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        e eVar = this.f1903o;
        if (eVar != null) {
            this.f1894j0.f2027e = eVar.c();
        } else {
            this.f1894j0.f2027e = 0;
        }
        k0();
        this.f1905p.f1968b.o(i3, i4);
        m0(false);
        this.f1894j0.f2029g = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i3, Rect rect) {
        if (Q()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i3, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof w)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        w wVar = (w) parcelable;
        this.f1885f = wVar;
        super.onRestoreInstanceState(wVar.f4394d);
        m mVar = this.f1905p;
        if (mVar == null || (parcelable2 = this.f1885f.f2007f) == null) {
            return;
        }
        mVar.l0(parcelable2);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        w wVar = new w(super.onSaveInstanceState());
        w wVar2 = this.f1885f;
        if (wVar2 != null) {
            wVar.f2007f = wVar2.f2007f;
        } else {
            m mVar = this.f1905p;
            if (mVar != null) {
                wVar.f2007f = mVar.m0();
            } else {
                wVar.f2007f = null;
            }
        }
        return wVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        if (i3 == i5 && i4 == i6) {
            return;
        }
        O();
    }

    /* JADX WARN: Code duplicated, block: B:152:0x025f  */
    /* JADX WARN: Code duplicated, block: B:164:0x0287  */
    /* JADX WARN: Code duplicated, block: B:234:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:243:0x03db  */
    /* JADX WARN: Code duplicated, block: B:244:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f7 A[PHI: r8
      0x00f7: PHI (r8v20 int) = (r8v16 int), (r8v24 int) binds: [B:50:0x00e0, B:54:0x00f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v13 */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [int] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v8, types: [androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r8v8, types: [androidx.recyclerview.widget.c0, androidx.recyclerview.widget.w] */
    /* JADX WARN: Type inference failed for: r9v4, types: [androidx.recyclerview.widget.RecyclerView$m] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zD;
        ?? r3;
        ?? r5;
        int i3;
        MotionEvent motionEvent2;
        ?? r6;
        RecyclerView recyclerView;
        ?? r21;
        boolean z3;
        ?? r7;
        boolean z4;
        boolean z5;
        int iP;
        boolean z6;
        androidx.recyclerview.widget.u uVarG;
        PointF pointFA;
        boolean z7;
        boolean z8;
        int i4 = 0;
        if (this.f1925z || this.A) {
            return false;
        }
        q qVar = this.f1913t;
        boolean z9 = true;
        if (qVar == null) {
            zD = motionEvent.getAction() == 0 ? false : D(motionEvent);
        } else {
            qVar.c(this, motionEvent);
            int action = motionEvent.getAction();
            if (action == 3 || action == 1) {
                this.f1913t = null;
            }
            zD = true;
        }
        if (zD) {
            j();
            return true;
        }
        m mVar = this.f1905p;
        if (mVar == null) {
            return false;
        }
        boolean zE = mVar.e();
        boolean zF = this.f1905p.f();
        if (this.R == null) {
            this.R = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.f1918v0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.f1918v0;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.Q);
                    if (iFindPointerIndex < 0) {
                        StringBuilder sbA = android.support.v4.media.b.a("Error processing scroll; pointer index for id ");
                        sbA.append(this.Q);
                        sbA.append(" not found. Did any MotionEvents get skipped?");
                        Log.e("RecyclerView", sbA.toString());
                        return false;
                    }
                    int x3 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y3 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    int iMax = this.U - x3;
                    int iMax2 = this.V - y3;
                    if (this.P != 1) {
                        if (zE) {
                            iMax = iMax > 0 ? Math.max(0, iMax - this.W) : Math.min(0, iMax + this.W);
                            if (iMax != 0) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                        } else {
                            z8 = false;
                        }
                        if (zF) {
                            iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - this.W) : Math.min(0, iMax2 + this.W);
                            if (iMax2 != 0) {
                                z8 = true;
                            }
                        }
                        if (z8) {
                            setScrollState(1);
                        }
                    }
                    if (this.P == 1) {
                        int[] iArr3 = this.f1920w0;
                        iArr3[0] = 0;
                        iArr3[1] = 0;
                        if (getScrollingChildHelper().c(zE ? iMax : 0, zF ? iMax2 : 0, iArr3, this.f1916u0, 0)) {
                            int[] iArr4 = this.f1920w0;
                            iMax -= iArr4[0];
                            iMax2 -= iArr4[1];
                            int[] iArr5 = this.f1918v0;
                            int i5 = iArr5[0];
                            int[] iArr6 = this.f1916u0;
                            iArr5[0] = i5 + iArr6[0];
                            iArr5[1] = iArr5[1] + iArr6[1];
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        int[] iArr7 = this.f1916u0;
                        this.U = x3 - iArr7[0];
                        this.V = y3 - iArr7[1];
                        if (e0(zE ? iMax : 0, zF ? iMax2 : 0, motionEvent)) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        androidx.recyclerview.widget.o oVar = this.f1890h0;
                        if (oVar != null && (iMax != 0 || iMax2 != 0)) {
                            oVar.a(this, iMax, iMax2);
                        }
                    }
                } else if (actionMasked == 3) {
                    j();
                } else if (actionMasked == 5) {
                    this.Q = motionEvent.getPointerId(actionIndex);
                    int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.U = x4;
                    this.S = x4;
                    int y4 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.V = y4;
                    this.T = y4;
                } else if (actionMasked == 6) {
                    W(motionEvent);
                }
                r6 = this;
            } else {
                this.R.addMovement(motionEventObtain);
                this.R.computeCurrentVelocity(1000, this.f1880c0);
                float f4 = zE ? -this.R.getXVelocity(this.Q) : 0.0f;
                float f5 = zF ? -this.R.getYVelocity(this.Q) : 0.0f;
                if (f4 == 0.0f && f5 == 0.0f) {
                    r7 = this;
                    motionEventObtain = motionEventObtain;
                } else {
                    int i6 = (int) f4;
                    int i7 = (int) f5;
                    m mVar2 = this.f1905p;
                    if (mVar2 == null) {
                        Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                    } else {
                        if (!this.f1925z) {
                            boolean zE2 = mVar2.e();
                            boolean zF2 = this.f1905p.f();
                            if (!zE2 || Math.abs(i6) < this.f1879b0) {
                                i6 = 0;
                            }
                            if (!zF2 || Math.abs(i7) < this.f1879b0) {
                                i7 = 0;
                            }
                            if (i6 != 0 || i7 != 0) {
                                float f6 = i6;
                                float f7 = i7;
                                if (dispatchNestedPreFling(f6, f7)) {
                                    recyclerView = this;
                                    motionEventObtain = motionEventObtain;
                                } else {
                                    if (!zE2 && !zF2) {
                                        z9 = false;
                                    }
                                    dispatchNestedFling(f6, f7, z9);
                                    p pVar = this.f1878a0;
                                    if (pVar != null) {
                                        c0 c0Var = (c0) pVar;
                                        ?? layoutManager = c0Var.f2095a.getLayoutManager();
                                        if (layoutManager == 0 || c0Var.f2095a.getAdapter() == null) {
                                            r21 = zE2;
                                            z3 = zF2;
                                            motionEventObtain = motionEventObtain;
                                        } else {
                                            int minFlingVelocity = c0Var.f2095a.getMinFlingVelocity();
                                            if (Math.abs(i7) > minFlingVelocity || Math.abs(i6) > minFlingVelocity) {
                                                boolean z10 = layoutManager instanceof x.b;
                                                if (z10) {
                                                    ?? r8 = (androidx.recyclerview.widget.w) c0Var;
                                                    androidx.recyclerview.widget.v vVar = z10 ? new androidx.recyclerview.widget.v(r8, r8.f2095a.getContext()) : null;
                                                    if (vVar == null) {
                                                        z4 = zE2;
                                                        z3 = zF2;
                                                        motionEventObtain = motionEventObtain;
                                                    } else {
                                                        int iH = layoutManager.H();
                                                        if (iH != 0) {
                                                            if (layoutManager.f()) {
                                                                uVarG = r8.h(layoutManager);
                                                            } else {
                                                                uVarG = layoutManager.e() ? r8.g(layoutManager) : null;
                                                            }
                                                            if (uVarG == null) {
                                                                z5 = zE2;
                                                                z3 = zF2;
                                                                motionEventObtain = motionEventObtain;
                                                            } else {
                                                                int i8 = Integer.MIN_VALUE;
                                                                int i9 = Integer.MAX_VALUE;
                                                                int iX = layoutManager.x();
                                                                z5 = zE2;
                                                                View view = null;
                                                                int i10 = 0;
                                                                motionEventObtain = motionEventObtain;
                                                                View view2 = null;
                                                                while (i10 < iX) {
                                                                    int i11 = iX;
                                                                    View viewW = layoutManager.w(i10);
                                                                    if (viewW == null) {
                                                                        z7 = zF2;
                                                                    } else {
                                                                        z7 = zF2;
                                                                        int iE = r8.e(viewW, uVarG);
                                                                        if (iE <= 0 && iE > i8) {
                                                                            i8 = iE;
                                                                            view = viewW;
                                                                        }
                                                                        if (iE >= 0 && iE < i9) {
                                                                            i9 = iE;
                                                                            view2 = viewW;
                                                                        }
                                                                    }
                                                                    i10++;
                                                                    iX = i11;
                                                                    zF2 = z7;
                                                                }
                                                                z3 = zF2;
                                                                boolean z11 = !layoutManager.e() ? i7 <= 0 : i6 <= 0;
                                                                if (z11 && view2 != null) {
                                                                    iP = layoutManager.P(view2);
                                                                    z6 = z5;
                                                                } else if (z11 || view == null) {
                                                                    if (z11) {
                                                                        view2 = view;
                                                                    }
                                                                    if (view2 != null) {
                                                                        iP = layoutManager.P(view2) + ((z10 && (pointFA = ((x.b) layoutManager).a(layoutManager.H() + (-1))) != null && ((pointFA.x > 0.0f ? 1 : (pointFA.x == 0.0f ? 0 : -1)) < 0 || (pointFA.y > 0.0f ? 1 : (pointFA.y == 0.0f ? 0 : -1)) < 0)) == z11 ? -1 : 1);
                                                                        z6 = z5;
                                                                        if (iP < 0 || iP >= iH) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    iP = layoutManager.P(view);
                                                                    z6 = z5;
                                                                }
                                                            }
                                                            iP = -1;
                                                            z6 = z5;
                                                        } else {
                                                            z5 = zE2;
                                                            z3 = zF2;
                                                            motionEventObtain = motionEventObtain;
                                                            iP = -1;
                                                            z6 = z5;
                                                        }
                                                        if (iP == -1) {
                                                            i4 = 0;
                                                        } else {
                                                            vVar.f2008a = iP;
                                                            layoutManager.I0(vVar);
                                                            i4 = 1;
                                                        }
                                                    }
                                                } else {
                                                    z4 = zE2;
                                                    z3 = zF2;
                                                    motionEventObtain = motionEventObtain;
                                                }
                                                if (i4 != 0) {
                                                    z4 = z6;
                                                    i4 = 1;
                                                }
                                            } else {
                                                z4 = zE2;
                                                z3 = zF2;
                                                motionEventObtain = motionEventObtain;
                                            }
                                            z4 = z6;
                                            z4 = z6;
                                            i4 = 0;
                                            r21 = z4;
                                        }
                                        if (i4 != 0) {
                                            z4 = z6;
                                            r21 = z4;
                                            i4 = 1;
                                            r7 = this;
                                        }
                                    } else {
                                        r21 = zE2;
                                        z3 = zF2;
                                        motionEventObtain = motionEventObtain;
                                    }
                                    if (z9) {
                                        ?? r9 = this;
                                        r9.l0(z3 ? r21 | 2 : r21, 1);
                                        int i12 = r9.f1880c0;
                                        int iMax3 = Math.max(-i12, Math.min(i6, i12));
                                        int i13 = r9.f1880c0;
                                        int iMax4 = Math.max(-i13, Math.min(i7, i13));
                                        a0 a0Var = r9.f1888g0;
                                        RecyclerView.this.setScrollState(2);
                                        a0Var.f1929e = 0;
                                        a0Var.f1928d = 0;
                                        Interpolator interpolator = a0Var.f1931g;
                                        Interpolator interpolator2 = C0;
                                        if (interpolator != interpolator2) {
                                            a0Var.f1931g = interpolator2;
                                            a0Var.f1930f = new OverScroller(RecyclerView.this.getContext(), interpolator2);
                                        }
                                        a0Var.f1930f.fling(0, 0, iMax3, iMax4, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                        a0Var.a();
                                        i4 = 1;
                                        r7 = r9;
                                    } else {
                                        recyclerView = this;
                                    }
                                }
                                i4 = 0;
                                r7 = recyclerView;
                            }
                        }
                        if (i4 == 0) {
                            i4 = 0;
                            r7 = r7;
                        }
                        d0();
                        i3 = 1;
                        r5 = r7;
                    }
                    r7 = this;
                    motionEventObtain = motionEventObtain;
                    if (i4 == 0) {
                        i4 = 0;
                        r7 = r7;
                    }
                    d0();
                    i3 = 1;
                    r5 = r7;
                }
                r7.setScrollState(i4);
                d0();
                i3 = 1;
                r5 = r7;
            }
            if (i3 == 0) {
                motionEvent2 = motionEventObtain;
                r5.R.addMovement(motionEvent2);
            } else {
                motionEvent2 = motionEventObtain;
            }
            motionEvent2.recycle();
            return true;
        }
        ?? r10 = this;
        r10.Q = motionEvent.getPointerId(0);
        int x5 = (int) (motionEvent.getX() + 0.5f);
        r10.U = x5;
        r10.S = x5;
        int y5 = (int) (motionEvent.getY() + 0.5f);
        r10.V = y5;
        r10.T = y5;
        if (zF) {
            r3 = zE;
            r3 = (zE ? 1 : 0) | 2;
        }
        r3 = zE;
        i4 = 0;
        r10.l0(r3, 0);
        r6 = r10;
        i3 = i4;
        r5 = r6;
        if (i3 == 0) {
            motionEvent2 = motionEventObtain;
            r5.R.addMovement(motionEvent2);
        } else {
            motionEvent2 = motionEventObtain;
        }
        motionEvent2.recycle();
        return true;
    }

    public void p(View view) {
        b0 b0VarK = K(view);
        e eVar = this.f1903o;
        if (eVar != null && b0VarK != null) {
            Objects.requireNonNull(eVar);
        }
        List<o> list = this.E;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.E.get(size).a(view);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0331  */
    /* JADX WARN: Code duplicated, block: B:162:0x0375  */
    /* JADX WARN: Code duplicated, block: B:170:0x038e  */
    /* JADX WARN: Code duplicated, block: B:172:0x0396  */
    /* JADX WARN: Code duplicated, block: B:174:0x039d  */
    /* JADX WARN: Code duplicated, block: B:177:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:180:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:184:0x03b8 A[LOOP:3: B:176:0x03a3->B:184:0x03b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:188:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:195:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:228:0x03bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x03bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x03b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x03d5 A[ADDED_TO_REGION, EDGE_INSN: B:232:0x03d5->B:194:0x03d5 BREAK  A[LOOP:4: B:186:0x03bf->B:234:?], REMOVE, SYNTHETIC] */
    public void q() {
        long j3;
        b0 b0VarK;
        int i3;
        int iB;
        int i4;
        int iMin;
        b0 b0VarG;
        View view;
        b0 b0VarG2;
        int i5;
        View viewFindViewById;
        boolean z3;
        b0 b0Var;
        boolean zI;
        if (this.f1903o == null) {
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f1905p == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        y yVar = this.f1894j0;
        yVar.f2031i = false;
        if (yVar.f2026d == 1) {
            r();
            this.f1905p.z0(this);
            s();
        } else {
            androidx.recyclerview.widget.a aVar = this.f1887g;
            if (!((aVar.f2081c.isEmpty() || aVar.f2080b.isEmpty()) ? false : true) && this.f1905p.f1980n == getWidth() && this.f1905p.f1981o == getHeight()) {
                this.f1905p.z0(this);
            } else {
                this.f1905p.z0(this);
                s();
            }
        }
        int i6 = 4;
        this.f1894j0.a(4);
        k0();
        U();
        y yVar2 = this.f1894j0;
        yVar2.f2026d = 1;
        View view2 = null;
        if (yVar2.f2032j) {
            int iE = this.f1889h.e() - 1;
            while (iE >= 0) {
                b0 b0VarK2 = K(this.f1889h.d(iE));
                if (!b0VarK2.u()) {
                    long jI = I(b0VarK2);
                    Objects.requireNonNull(this.O);
                    j.c cVar = new j.c();
                    View view3 = b0VarK2.f1937d;
                    cVar.f1964a = view3.getLeft();
                    cVar.f1965b = view3.getTop();
                    view3.getRight();
                    view3.getBottom();
                    b0 b0VarF = this.f1891i.f2111b.f(jI, null);
                    if (b0VarF == null || b0VarF.u()) {
                        this.f1891i.b(b0VarK2, cVar);
                    } else {
                        boolean zD = this.f1891i.d(b0VarF);
                        boolean zD2 = this.f1891i.d(b0VarK2);
                        if (zD && b0VarF == b0VarK2) {
                            this.f1891i.b(b0VarK2, cVar);
                        } else {
                            j.c cVarE = this.f1891i.e(b0VarF, i6);
                            this.f1891i.b(b0VarK2, cVar);
                            j.c cVarE2 = this.f1891i.e(b0VarK2, 8);
                            if (cVarE == null) {
                                int iE2 = this.f1889h.e();
                                for (int i7 = 0; i7 < iE2; i7++) {
                                    b0 b0VarK3 = K(this.f1889h.d(i7));
                                    if (b0VarK3 != b0VarK2 && I(b0VarK3) == jI) {
                                        e eVar = this.f1903o;
                                        if (eVar == null || !eVar.f1957b) {
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                            sb.append(b0VarK3);
                                            sb.append(" \n View Holder 2:");
                                            sb.append(b0VarK2);
                                            throw new IllegalStateException(androidx.recyclerview.widget.b.a(this, sb));
                                        }
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                        sb2.append(b0VarK3);
                                        sb2.append(" \n View Holder 2:");
                                        sb2.append(b0VarK2);
                                        throw new IllegalStateException(androidx.recyclerview.widget.b.a(this, sb2));
                                    }
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + b0VarF + " cannot be found but it is necessary for " + b0VarK2 + A());
                            } else {
                                b0VarF.t(false);
                                if (zD) {
                                    f(b0VarF);
                                }
                                if (b0VarF != b0VarK2) {
                                    if (zD2) {
                                        f(b0VarK2);
                                    }
                                    b0VarF.f1944k = b0VarK2;
                                    f(b0VarF);
                                    this.f1883e.k(b0VarF);
                                    b0VarK2.t(false);
                                    b0VarK2.f1945l = b0VarF;
                                }
                                if (this.O.a(b0VarF, b0VarK2, cVarE, cVarE2)) {
                                    X();
                                }
                            }
                        }
                    }
                }
                iE--;
                i6 = 4;
            }
            e0 e0Var = this.f1891i;
            e0.b bVar = this.f1926z0;
            int i8 = e0Var.f2110a.f4451f;
            while (true) {
                i8--;
                if (i8 < 0) {
                    break;
                }
                b0 b0VarP = e0Var.f2110a.p(i8);
                e0.a aVarQ = e0Var.f2110a.q(i8);
                int i9 = aVarQ.f2113a;
                if ((i9 & 3) == 3) {
                    RecyclerView recyclerView = RecyclerView.this;
                    recyclerView.f1905p.r0(b0VarP.f1937d, recyclerView.f1883e);
                } else if ((i9 & 1) != 0) {
                    j.c cVar2 = aVarQ.f2114b;
                    if (cVar2 == null) {
                        RecyclerView recyclerView2 = RecyclerView.this;
                        recyclerView2.f1905p.r0(b0VarP.f1937d, recyclerView2.f1883e);
                    } else {
                        ((d) bVar).b(b0VarP, cVar2, aVarQ.f2115c);
                    }
                } else if ((i9 & 14) == 14) {
                    ((d) bVar).a(b0VarP, aVarQ.f2114b, aVarQ.f2115c);
                } else if ((i9 & 12) == 12) {
                    j.c cVar3 = aVarQ.f2114b;
                    j.c cVar4 = aVarQ.f2115c;
                    d dVar = (d) bVar;
                    Objects.requireNonNull(dVar);
                    b0VarP.t(false);
                    RecyclerView recyclerView3 = RecyclerView.this;
                    if (!recyclerView3.F) {
                        androidx.recyclerview.widget.b0 b0Var2 = (androidx.recyclerview.widget.b0) recyclerView3.O;
                        Objects.requireNonNull(b0Var2);
                        int i10 = cVar3.f1964a;
                        int i11 = cVar4.f1964a;
                        if (i10 == i11 && cVar3.f1965b == cVar4.f1965b) {
                            b0Var2.c(b0VarP);
                            zI = false;
                        } else {
                            zI = b0Var2.i(b0VarP, i10, cVar3.f1965b, i11, cVar4.f1965b);
                        }
                        if (zI) {
                            RecyclerView.this.X();
                        }
                    } else if (recyclerView3.O.a(b0VarP, b0VarP, cVar3, cVar4)) {
                        RecyclerView.this.X();
                    }
                } else if ((i9 & 4) != 0) {
                    ((d) bVar).b(b0VarP, aVarQ.f2114b, null);
                } else if ((i9 & 8) != 0) {
                    ((d) bVar).a(b0VarP, aVarQ.f2114b, aVarQ.f2115c);
                }
                e0.a.b(aVarQ);
            }
        }
        this.f1905p.q0(this.f1883e);
        y yVar3 = this.f1894j0;
        yVar3.f2024b = yVar3.f2027e;
        this.F = false;
        this.G = false;
        yVar3.f2032j = false;
        yVar3.f2033k = false;
        this.f1905p.f1972f = false;
        ArrayList<b0> arrayList = this.f1883e.f1999b;
        if (arrayList != null) {
            arrayList.clear();
        }
        m mVar = this.f1905p;
        if (mVar.f1977k) {
            mVar.f1976j = 0;
            mVar.f1977k = false;
            this.f1883e.l();
        }
        this.f1905p.k0(this.f1894j0);
        boolean z4 = true;
        V(true);
        m0(false);
        e0 e0Var2 = this.f1891i;
        e0Var2.f2110a.clear();
        e0Var2.f2111b.a();
        int[] iArr = this.f1912s0;
        int i12 = iArr[0];
        int i13 = iArr[1];
        E(iArr);
        int[] iArr2 = this.f1912s0;
        if (iArr2[0] == i12 && iArr2[1] == i13) {
            z4 = false;
        }
        if (z4) {
            v(0, 0);
        }
        if (this.f1886f0 && this.f1903o != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (isFocused()) {
                j3 = this.f1894j0.f2035m;
                if (j3 == -1) {
                    b0VarK = null;
                } else {
                    b0VarK = null;
                }
                if (b0VarK != null) {
                    if (this.f1889h.e() > 0) {
                        y yVar4 = this.f1894j0;
                        int i14 = yVar4.f2034l;
                        if (i14 != -1) {
                        }
                        iB = yVar4.b();
                        i4 = i3;
                        while (true) {
                            if (i4 < iB) {
                                b0VarG2 = G(i4);
                                if (b0VarG2 != null) {
                                    if (b0VarG2.f1937d.hasFocusable()) {
                                        view = b0VarG2.f1937d;
                                    } else {
                                        i4++;
                                    }
                                }
                                view2 = view;
                                break;
                            }
                            iMin = Math.min(iB, i3);
                            while (true) {
                                iMin--;
                                if (iMin < 0) {
                                    break;
                                }
                                break;
                                break;
                            }
                        }
                    }
                } else if (this.f1889h.e() > 0) {
                    y yVar5 = this.f1894j0;
                    int i15 = yVar5.f2034l;
                    if (i15 != -1) {
                    }
                    iB = yVar5.b();
                    i4 = i3;
                    while (true) {
                        if (i4 < iB) {
                            b0VarG2 = G(i4);
                            if (b0VarG2 != null) {
                                if (b0VarG2.f1937d.hasFocusable()) {
                                    view = b0VarG2.f1937d;
                                } else {
                                    i4++;
                                }
                            }
                            view2 = view;
                            break;
                        }
                        iMin = Math.min(iB, i3);
                        while (true) {
                            iMin--;
                            if (iMin < 0) {
                                break;
                                break;
                            } else {
                                break;
                                break;
                            }
                        }
                    }
                }
                if (view2 != null) {
                    i5 = this.f1894j0.f2036n;
                    if (i5 != -1) {
                        view2 = viewFindViewById;
                    }
                    view2.requestFocus();
                }
            } else if (this.f1889h.k(getFocusedChild())) {
                j3 = this.f1894j0.f2035m;
                if (j3 == -1 && (z3 = this.f1903o.f1957b)) {
                    if (z3) {
                        int iH = this.f1889h.h();
                        int i16 = 0;
                        b0Var = null;
                        while (true) {
                            if (i16 < iH) {
                                b0VarK = K(this.f1889h.g(i16));
                                if (b0VarK != null && !b0VarK.m() && b0VarK.f1941h == j3) {
                                    if (!this.f1889h.k(b0VarK.f1937d)) {
                                        break;
                                    } else {
                                        b0Var = b0VarK;
                                    }
                                }
                                i16++;
                            }
                        }
                    } else {
                        b0Var = null;
                    }
                    b0VarK = b0Var;
                    break;
                } else {
                    b0VarK = null;
                }
                if (b0VarK != null || this.f1889h.k(b0VarK.f1937d) || !b0VarK.f1937d.hasFocusable()) {
                    if (this.f1889h.e() > 0) {
                        y yVar6 = this.f1894j0;
                        int i17 = yVar6.f2034l;
                        i3 = i17 != -1 ? i17 : 0;
                        iB = yVar6.b();
                        i4 = i3;
                        while (true) {
                            if (i4 < iB) {
                                b0VarG2 = G(i4);
                                if (b0VarG2 != null) {
                                    if (b0VarG2.f1937d.hasFocusable()) {
                                        view = b0VarG2.f1937d;
                                    } else {
                                        i4++;
                                    }
                                }
                                view2 = view;
                                break;
                            }
                            iMin = Math.min(iB, i3);
                            while (true) {
                                iMin--;
                                if (iMin < 0 || (b0VarG = G(iMin)) == null) {
                                    break;
                                }
                                if (b0VarG.f1937d.hasFocusable()) {
                                    view = b0VarG.f1937d;
                                    view2 = view;
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    view2 = b0VarK.f1937d;
                }
                if (view2 != null) {
                    i5 = this.f1894j0.f2036n;
                    if (i5 != -1 && (viewFindViewById = view2.findViewById(i5)) != null && viewFindViewById.isFocusable()) {
                        view2 = viewFindViewById;
                    }
                    view2.requestFocus();
                }
            }
        }
        y yVar7 = this.f1894j0;
        yVar7.f2035m = -1L;
        yVar7.f2034l = -1;
        yVar7.f2036n = -1;
    }

    public final void r() {
        View viewC;
        this.f1894j0.a(1);
        B(this.f1894j0);
        this.f1894j0.f2031i = false;
        k0();
        e0 e0Var = this.f1891i;
        e0Var.f2110a.clear();
        e0Var.f2111b.a();
        U();
        Y();
        View focusedChild = (this.f1886f0 && hasFocus() && this.f1903o != null) ? getFocusedChild() : null;
        b0 b0VarJ = (focusedChild == null || (viewC = C(focusedChild)) == null) ? null : J(viewC);
        if (b0VarJ == null) {
            y yVar = this.f1894j0;
            yVar.f2035m = -1L;
            yVar.f2034l = -1;
            yVar.f2036n = -1;
        } else {
            y yVar2 = this.f1894j0;
            yVar2.f2035m = this.f1903o.f1957b ? b0VarJ.f1941h : -1L;
            yVar2.f2034l = this.F ? -1 : b0VarJ.m() ? b0VarJ.f1940g : b0VarJ.e();
            y yVar3 = this.f1894j0;
            View focusedChild2 = b0VarJ.f1937d;
            int id = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id = focusedChild2.getId();
                }
            }
            yVar3.f2036n = id;
        }
        y yVar4 = this.f1894j0;
        yVar4.f2030h = yVar4.f2032j && this.f1902n0;
        this.f1902n0 = false;
        this.f1900m0 = false;
        yVar4.f2029g = yVar4.f2033k;
        yVar4.f2027e = this.f1903o.c();
        E(this.f1912s0);
        if (this.f1894j0.f2032j) {
            int iE = this.f1889h.e();
            for (int i3 = 0; i3 < iE; i3++) {
                b0 b0VarK = K(this.f1889h.d(i3));
                if (!b0VarK.u() && (!b0VarK.k() || this.f1903o.f1957b)) {
                    j jVar = this.O;
                    j.b(b0VarK);
                    b0VarK.g();
                    this.f1891i.c(b0VarK, jVar.h(b0VarK));
                    if (this.f1894j0.f2030h && b0VarK.p() && !b0VarK.m() && !b0VarK.u() && !b0VarK.k()) {
                        this.f1891i.f2111b.i(I(b0VarK), b0VarK);
                    }
                }
            }
        }
        if (this.f1894j0.f2033k) {
            int iH = this.f1889h.h();
            for (int i4 = 0; i4 < iH; i4++) {
                b0 b0VarK2 = K(this.f1889h.g(i4));
                if (!b0VarK2.u() && b0VarK2.f1940g == -1) {
                    b0VarK2.f1940g = b0VarK2.f1939f;
                }
            }
            y yVar5 = this.f1894j0;
            boolean z3 = yVar5.f2028f;
            yVar5.f2028f = false;
            this.f1905p.j0(this.f1883e, yVar5);
            this.f1894j0.f2028f = z3;
            for (int i5 = 0; i5 < this.f1889h.e(); i5++) {
                b0 b0VarK3 = K(this.f1889h.d(i5));
                if (!b0VarK3.u()) {
                    e0.a orDefault = this.f1891i.f2110a.getOrDefault(b0VarK3, null);
                    if (!((orDefault == null || (orDefault.f2113a & 4) == 0) ? false : true)) {
                        j.b(b0VarK3);
                        boolean zH = b0VarK3.h(8192);
                        j jVar2 = this.O;
                        b0VarK3.g();
                        j.c cVarH = jVar2.h(b0VarK3);
                        if (zH) {
                            a0(b0VarK3, cVarH);
                        } else {
                            e0 e0Var2 = this.f1891i;
                            e0.a orDefault2 = e0Var2.f2110a.getOrDefault(b0VarK3, null);
                            if (orDefault2 == null) {
                                orDefault2 = e0.a.a();
                                e0Var2.f2110a.put(b0VarK3, orDefault2);
                            }
                            orDefault2.f2113a |= 2;
                            orDefault2.f2114b = cVarH;
                        }
                    }
                }
            }
            l();
        } else {
            l();
        }
        V(true);
        m0(false);
        this.f1894j0.f2026d = 2;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z3) {
        b0 b0VarK = K(view);
        if (b0VarK != null) {
            if (b0VarK.o()) {
                b0VarK.f1946m &= -257;
            } else if (!b0VarK.u()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(b0VarK);
                throw new IllegalArgumentException(androidx.recyclerview.widget.b.a(this, sb));
            }
        }
        view.clearAnimation();
        p(view);
        super.removeDetachedView(view, z3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        x xVar = this.f1905p.f1971e;
        boolean z3 = true;
        if (!(xVar != null && xVar.f2012e) && !Q()) {
            z3 = false;
        }
        if (!z3 && view2 != null) {
            c0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z3) {
        return this.f1905p.u0(this, view, rect, z3, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z3) {
        int size = this.f1911s.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f1911s.get(i3).a(z3);
        }
        super.requestDisallowInterceptTouchEvent(z3);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f1921x != 0 || this.f1925z) {
            this.f1923y = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s() {
        k0();
        U();
        this.f1894j0.a(6);
        this.f1887g.c();
        this.f1894j0.f2027e = this.f1903o.c();
        y yVar = this.f1894j0;
        yVar.f2025c = 0;
        yVar.f2029g = false;
        this.f1905p.j0(this.f1883e, yVar);
        y yVar2 = this.f1894j0;
        yVar2.f2028f = false;
        this.f1885f = null;
        yVar2.f2032j = yVar2.f2032j && this.O != null;
        yVar2.f2026d = 4;
        V(true);
        m0(false);
    }

    @Override // android.view.View
    public void scrollBy(int i3, int i4) {
        m mVar = this.f1905p;
        if (mVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f1925z) {
            return;
        }
        boolean zE = mVar.e();
        boolean zF = this.f1905p.f();
        if (zE || zF) {
            if (!zE) {
                i3 = 0;
            }
            if (!zF) {
                i4 = 0;
            }
            e0(i3, i4, null);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i3, int i4) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        int i3 = 0;
        if (Q()) {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.B |= contentChangeTypes != 0 ? contentChangeTypes : 0;
            i3 = 1;
        }
        if (i3 != 0) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.z zVar) {
        this.f1908q0 = zVar;
        i0.o.p(this, zVar);
    }

    public void setAdapter(e eVar) {
        setLayoutFrozen(false);
        e eVar2 = this.f1903o;
        if (eVar2 != null) {
            eVar2.f1956a.unregisterObserver(this.f1881d);
            this.f1903o.i(this);
        }
        b0();
        androidx.recyclerview.widget.a aVar = this.f1887g;
        aVar.l(aVar.f2080b);
        aVar.l(aVar.f2081c);
        aVar.f2084f = 0;
        e eVar3 = this.f1903o;
        this.f1903o = eVar;
        if (eVar != null) {
            eVar.f1956a.registerObserver(this.f1881d);
            eVar.f(this);
        }
        t tVar = this.f1883e;
        e eVar4 = this.f1903o;
        tVar.b();
        s sVarD = tVar.d();
        Objects.requireNonNull(sVarD);
        if (eVar3 != null) {
            sVarD.f1993b--;
        }
        if (sVarD.f1993b == 0) {
            for (int i3 = 0; i3 < sVarD.f1992a.size(); i3++) {
                sVarD.f1992a.valueAt(i3).f1994a.clear();
            }
        }
        if (eVar4 != null) {
            sVarD.f1993b++;
        }
        this.f1894j0.f2028f = true;
        Z(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(h hVar) {
        if (hVar == this.f1910r0) {
            return;
        }
        this.f1910r0 = hVar;
        setChildrenDrawingOrderEnabled(hVar != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z3) {
        if (z3 != this.f1893j) {
            O();
        }
        this.f1893j = z3;
        super.setClipToPadding(z3);
        if (this.f1919w) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(i iVar) {
        Objects.requireNonNull(iVar);
        this.J = iVar;
        O();
    }

    public void setHasFixedSize(boolean z3) {
        this.f1917v = z3;
    }

    public void setItemAnimator(j jVar) {
        j jVar2 = this.O;
        if (jVar2 != null) {
            jVar2.f();
            this.O.f1958a = null;
        }
        this.O = jVar;
        if (jVar != null) {
            jVar.f1958a = this.f1904o0;
        }
    }

    public void setItemViewCacheSize(int i3) {
        t tVar = this.f1883e;
        tVar.f2002e = i3;
        tVar.l();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z3) {
        suppressLayout(z3);
    }

    public void setLayoutManager(m mVar) {
        if (mVar == this.f1905p) {
            return;
        }
        o0();
        if (this.f1905p != null) {
            j jVar = this.O;
            if (jVar != null) {
                jVar.f();
            }
            this.f1905p.p0(this.f1883e);
            this.f1905p.q0(this.f1883e);
            this.f1883e.b();
            if (this.f1915u) {
                m mVar2 = this.f1905p;
                t tVar = this.f1883e;
                mVar2.f1973g = false;
                mVar2.Y(this, tVar);
            }
            this.f1905p.D0(null);
            this.f1905p = null;
        } else {
            this.f1883e.b();
        }
        androidx.recyclerview.widget.c cVar = this.f1889h;
        androidx.recyclerview.widget.c.a aVar = cVar.f2091b;
        aVar.f2093a = 0L;
        androidx.recyclerview.widget.c.a aVar2 = aVar.f2094b;
        if (aVar2 != null) {
            aVar2.g();
        }
        int size = cVar.f2092c.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            androidx.recyclerview.widget.c.b bVar = cVar.f2090a;
            View view = cVar.f2092c.get(size);
            androidx.recyclerview.widget.x xVar = (androidx.recyclerview.widget.x) bVar;
            Objects.requireNonNull(xVar);
            b0 b0VarK = K(view);
            if (b0VarK != null) {
                xVar.f2237a.h0(b0VarK, b0VarK.f1952s);
                b0VarK.f1952s = 0;
            }
            cVar.f2092c.remove(size);
        }
        androidx.recyclerview.widget.x xVar2 = (androidx.recyclerview.widget.x) cVar.f2090a;
        int iB = xVar2.b();
        for (int i3 = 0; i3 < iB; i3++) {
            View viewA = xVar2.a(i3);
            xVar2.f2237a.p(viewA);
            viewA.clearAnimation();
        }
        xVar2.f2237a.removeAllViews();
        this.f1905p = mVar;
        if (mVar != null) {
            if (mVar.f1968b != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("LayoutManager ");
                sb.append(mVar);
                sb.append(" is already attached to a RecyclerView:");
                throw new IllegalArgumentException(androidx.recyclerview.widget.b.a(mVar.f1968b, sb));
            }
            mVar.D0(this);
            if (this.f1915u) {
                this.f1905p.f1973g = true;
            }
        }
        this.f1883e.l();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z3) {
        i0.g scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f4055d) {
            View view = scrollingChildHelper.f4054c;
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            view.stopNestedScroll();
        }
        scrollingChildHelper.f4055d = z3;
    }

    public void setOnFlingListener(p pVar) {
        this.f1878a0 = pVar;
    }

    @Deprecated
    public void setOnScrollListener(r rVar) {
        this.f1896k0 = rVar;
    }

    public void setPreserveFocusAfterLayout(boolean z3) {
        this.f1886f0 = z3;
    }

    public void setRecycledViewPool(s sVar) {
        t tVar = this.f1883e;
        s sVar2 = tVar.f2004g;
        if (sVar2 != null) {
            sVar2.f1993b--;
        }
        tVar.f2004g = sVar;
        if (sVar == null || RecyclerView.this.getAdapter() == null) {
            return;
        }
        tVar.f2004g.f1993b++;
    }

    public void setRecyclerListener(u uVar) {
        this.f1907q = uVar;
    }

    void setScrollState(int i3) {
        x xVar;
        if (i3 == this.P) {
            return;
        }
        this.P = i3;
        if (i3 != 2) {
            this.f1888g0.c();
            m mVar = this.f1905p;
            if (mVar != null && (xVar = mVar.f1971e) != null) {
                xVar.d();
            }
        }
        m mVar2 = this.f1905p;
        if (mVar2 != null) {
            mVar2.n0(i3);
        }
        r rVar = this.f1896k0;
        if (rVar != null) {
            rVar.a(this, i3);
        }
        List<r> list = this.f1898l0;
        if (list == null) {
            return;
        }
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                this.f1898l0.get(size).a(this, i3);
            }
        }
    }

    public void setScrollingTouchSlop(int i3) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i3 != 0) {
            if (i3 == 1) {
                this.W = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i3 + "; using default value");
        }
        this.W = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(z zVar) {
        Objects.requireNonNull(this.f1883e);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i3) {
        return getScrollingChildHelper().i(i3, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().j(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z3) {
        if (z3 != this.f1925z) {
            i("Do not suppressLayout in layout or scroll");
            if (z3) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f1925z = true;
                this.A = true;
                o0();
                return;
            }
            this.f1925z = false;
            if (this.f1923y && this.f1905p != null && this.f1903o != null) {
                requestLayout();
            }
            this.f1923y = false;
        }
    }

    public boolean t(int i3, int i4, int[] iArr, int[] iArr2, int i5) {
        return getScrollingChildHelper().c(i3, i4, iArr, null, i5);
    }

    public final void u(int i3, int i4, int i5, int i6, int[] iArr, int i7, int[] iArr2) {
        getScrollingChildHelper().f(i3, i4, i5, i6, iArr, i7, iArr2);
    }

    public void v(int i3, int i4) {
        this.I++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i3, scrollY - i4);
        r rVar = this.f1896k0;
        if (rVar != null) {
            rVar.b(this, i3, i4);
        }
        List<r> list = this.f1898l0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f1898l0.get(size).b(this, i3, i4);
            }
        }
        this.I--;
    }

    public void w() {
        if (this.N != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.J.a(this);
        this.N = edgeEffectA;
        if (this.f1893j) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void x() {
        if (this.K != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.J.a(this);
        this.K = edgeEffectA;
        if (this.f1893j) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void y() {
        if (this.M != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.J.a(this);
        this.M = edgeEffectA;
        if (this.f1893j) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void z() {
        if (this.L != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.J.a(this);
        this.L = edgeEffectA;
        if (this.f1893j) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i3) {
        Constructor constructor;
        super(context, attributeSet, i3);
        this.f1881d = new v();
        this.f1883e = new t();
        this.f1891i = new e0();
        this.f1895k = new a();
        this.f1897l = new Rect();
        this.f1899m = new Rect();
        this.f1901n = new RectF();
        this.f1909r = new ArrayList<>();
        this.f1911s = new ArrayList<>();
        this.f1921x = 0;
        this.F = false;
        this.G = false;
        this.H = 0;
        this.I = 0;
        this.J = new i();
        this.O = new androidx.recyclerview.widget.l();
        this.P = 0;
        this.Q = -1;
        this.f1882d0 = Float.MIN_VALUE;
        this.f1884e0 = Float.MIN_VALUE;
        this.f1886f0 = true;
        this.f1888g0 = new a0();
        this.f1892i0 = new androidx.recyclerview.widget.o.b();
        this.f1894j0 = new y();
        this.f1900m0 = false;
        this.f1902n0 = false;
        this.f1904o0 = new k();
        this.f1906p0 = false;
        char c4 = 2;
        this.f1912s0 = new int[2];
        this.f1916u0 = new int[2];
        this.f1918v0 = new int[2];
        this.f1920w0 = new int[2];
        this.f1922x0 = new ArrayList();
        this.f1924y0 = new b();
        this.f1926z0 = new d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.W = viewConfiguration.getScaledTouchSlop();
        this.f1882d0 = viewConfiguration.getScaledHorizontalScrollFactor();
        this.f1884e0 = viewConfiguration.getScaledVerticalScrollFactor();
        this.f1879b0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f1880c0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.O.f1958a = this.f1904o0;
        this.f1887g = new androidx.recyclerview.widget.a(new androidx.recyclerview.widget.y(this));
        this.f1889h = new androidx.recyclerview.widget.c(new androidx.recyclerview.widget.x(this));
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        if (getImportantForAutofill() == 0) {
            setImportantForAutofill(8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.D = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.z(this));
        int[] iArr = y0.a.f5242a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i3, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i3, 0);
        }
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f1893j = typedArrayObtainStyledAttributes.getBoolean(1, true);
        int i4 = 4;
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                throw new IllegalArgumentException(androidx.recyclerview.widget.b.a(this, android.support.v4.media.b.a("Trying to set fast scroller without both required drawables.")));
            }
            Resources resources = getContext().getResources();
            new androidx.recyclerview.widget.n(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(xyz.aethersx2.custom.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(xyz.aethersx2.custom.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(xyz.aethersx2.custom.R.dimen.fastscroll_margin));
            i4 = 4;
            c4 = 2;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                }
                String str = strTrim;
                try {
                    Class<? extends U> clsAsSubclass = Class.forName(str, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(m.class);
                    Object[] objArr = null;
                    try {
                        constructor = clsAsSubclass.getConstructor(B0);
                        Object[] objArr2 = new Object[i4];
                        objArr2[0] = context;
                        objArr2[1] = attributeSet;
                        objArr2[c4] = Integer.valueOf(i3);
                        objArr2[3] = 0;
                        objArr = objArr2;
                    } catch (NoSuchMethodException e4) {
                        try {
                            constructor = clsAsSubclass.getConstructor(new Class[0]);
                        } catch (NoSuchMethodException e5) {
                            e5.initCause(e4);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e5);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((m) constructor.newInstance(objArr));
                } catch (ClassCastException e6) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e6);
                } catch (ClassNotFoundException e7) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e7);
                } catch (IllegalAccessException e8) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e8);
                } catch (InstantiationException e9) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e9);
                } catch (InvocationTargetException e10) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e10);
                }
            }
        }
        int i5 = Build.VERSION.SDK_INT;
        int[] iArr2 = A0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i3, 0);
        if (i5 >= 29) {
            saveAttributeDataForStyleable(context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i3, 0);
        }
        boolean z3 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z3);
    }

    public static class n extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b0 f1988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f1989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1990c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1991d;

        public n(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1989b = new Rect();
            this.f1990c = true;
            this.f1991d = false;
        }

        public int a() {
            return this.f1988a.f();
        }

        public boolean b() {
            return this.f1988a.p();
        }

        public boolean c() {
            return this.f1988a.m();
        }

        public n(int i3, int i4) {
            super(i3, i4);
            this.f1989b = new Rect();
            this.f1990c = true;
            this.f1991d = false;
        }

        public n(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1989b = new Rect();
            this.f1990c = true;
            this.f1991d = false;
        }

        public n(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1989b = new Rect();
            this.f1990c = true;
            this.f1991d = false;
        }

        public n(n nVar) {
            super((ViewGroup.LayoutParams) nVar);
            this.f1989b = new Rect();
            this.f1990c = true;
            this.f1991d = false;
        }
    }

    public static class w extends n0.a {
        public static final Parcelable.Creator<w> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Parcelable f2007f;

        public static class a implements Parcelable.ClassLoaderCreator<w> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public w createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new w(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new w[i3];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new w(parcel, null);
            }
        }

        public w(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2007f = parcel.readParcelable(classLoader == null ? m.class.getClassLoader() : classLoader);
        }

        @Override // n0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f4394d, i3);
            parcel.writeParcelable(this.f2007f, 0);
        }

        public w(Parcelable parcelable) {
            super(parcelable);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        m mVar = this.f1905p;
        if (mVar != null) {
            return mVar.v(layoutParams);
        }
        throw new IllegalStateException(androidx.recyclerview.widget.b.a(this, android.support.v4.media.b.a("RecyclerView has no LayoutManager")));
    }
}

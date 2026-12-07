package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import g2.i;
import i0.o;
import i0.r;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;
import z1.s;
import z1.t;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {
    public int A;
    public float B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public o0.c G;
    public boolean H;
    public int I;
    public boolean J;
    public int K;
    public int L;
    public int M;
    public WeakReference<V> N;
    public WeakReference<View> O;
    public final ArrayList<d> P;
    public VelocityTracker Q;
    public int R;
    public int S;
    public boolean T;
    public Map<View, Integer> U;
    public int V;
    public final o0.c.AbstractC0070c W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2715g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2716h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g2.f f2717i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2718j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2719k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2720l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2721m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2722n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f2723o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2724p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2725q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2726r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public i f2727s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2728t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public BottomSheetBehavior<V>.f f2729u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ValueAnimator f2730v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2731w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2732x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f2733y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f2734z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ View f2735d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ViewGroup.LayoutParams f2736e;

        public a(BottomSheetBehavior bottomSheetBehavior, View view, ViewGroup.LayoutParams layoutParams) {
            this.f2735d = view;
            this.f2736e = layoutParams;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2735d.setLayoutParams(this.f2736e);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ View f2737d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f2738e;

        public b(View view, int i3) {
            this.f2737d = view;
            this.f2738e = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.C(this.f2737d, this.f2738e);
        }
    }

    public class c extends o0.c.AbstractC0070c {
        public c() {
        }

        @Override // o0.c.AbstractC0070c
        public int a(View view, int i3, int i4) {
            return view.getLeft();
        }

        @Override // o0.c.AbstractC0070c
        public int b(View view, int i3, int i4) {
            int iX = BottomSheetBehavior.this.x();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return d.a.e(i3, iX, bottomSheetBehavior.C ? bottomSheetBehavior.M : bottomSheetBehavior.A);
        }

        @Override // o0.c.AbstractC0070c
        public int d(View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.C ? bottomSheetBehavior.M : bottomSheetBehavior.A;
        }

        @Override // o0.c.AbstractC0070c
        public void h(int i3) {
            if (i3 == 1) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.E) {
                    bottomSheetBehavior.B(1);
                }
            }
        }

        @Override // o0.c.AbstractC0070c
        public void i(View view, int i3, int i4, int i5, int i6) {
            BottomSheetBehavior.this.v(i4);
        }

        @Override // o0.c.AbstractC0070c
        public void j(View view, float f4, float f5) {
            int iX;
            int i3 = 4;
            if (f5 < 0.0f) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f2710b) {
                    iX = bottomSheetBehavior.f2732x;
                } else {
                    int top = view.getTop();
                    BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                    int i4 = bottomSheetBehavior2.f2733y;
                    if (top > i4) {
                        iX = i4;
                        i3 = 6;
                    } else {
                        iX = bottomSheetBehavior2.x();
                    }
                }
                i3 = 3;
            } else {
                BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                if (bottomSheetBehavior3.C && bottomSheetBehavior3.E(view, f5)) {
                    if (Math.abs(f4) >= Math.abs(f5) || f5 <= 500.0f) {
                        int top2 = view.getTop();
                        BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
                        if (!(top2 > (bottomSheetBehavior4.x() + bottomSheetBehavior4.M) / 2)) {
                            BottomSheetBehavior bottomSheetBehavior5 = BottomSheetBehavior.this;
                            if (bottomSheetBehavior5.f2710b) {
                                iX = bottomSheetBehavior5.f2732x;
                            } else if (Math.abs(view.getTop() - BottomSheetBehavior.this.x()) < Math.abs(view.getTop() - BottomSheetBehavior.this.f2733y)) {
                                iX = BottomSheetBehavior.this.x();
                            } else {
                                iX = BottomSheetBehavior.this.f2733y;
                                i3 = 6;
                            }
                            i3 = 3;
                        }
                    }
                    iX = BottomSheetBehavior.this.M;
                    i3 = 5;
                } else if (f5 == 0.0f || Math.abs(f4) > Math.abs(f5)) {
                    int top3 = view.getTop();
                    BottomSheetBehavior bottomSheetBehavior6 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior6.f2710b) {
                        int i5 = bottomSheetBehavior6.f2733y;
                        if (top3 < i5) {
                            if (top3 < Math.abs(top3 - bottomSheetBehavior6.A)) {
                                iX = BottomSheetBehavior.this.x();
                                i3 = 3;
                            } else {
                                iX = BottomSheetBehavior.this.f2733y;
                            }
                        } else if (Math.abs(top3 - i5) < Math.abs(top3 - BottomSheetBehavior.this.A)) {
                            iX = BottomSheetBehavior.this.f2733y;
                        } else {
                            iX = BottomSheetBehavior.this.A;
                        }
                        i3 = 6;
                    } else if (Math.abs(top3 - bottomSheetBehavior6.f2732x) < Math.abs(top3 - BottomSheetBehavior.this.A)) {
                        iX = BottomSheetBehavior.this.f2732x;
                        i3 = 3;
                    } else {
                        iX = BottomSheetBehavior.this.A;
                    }
                } else {
                    BottomSheetBehavior bottomSheetBehavior7 = BottomSheetBehavior.this;
                    if (bottomSheetBehavior7.f2710b) {
                        iX = bottomSheetBehavior7.A;
                    } else {
                        int top4 = view.getTop();
                        if (Math.abs(top4 - BottomSheetBehavior.this.f2733y) < Math.abs(top4 - BottomSheetBehavior.this.A)) {
                            iX = BottomSheetBehavior.this.f2733y;
                            i3 = 6;
                        } else {
                            iX = BottomSheetBehavior.this.A;
                        }
                    }
                }
            }
            BottomSheetBehavior.this.F(view, i3, iX, true);
        }

        @Override // o0.c.AbstractC0070c
        public boolean k(View view, int i3) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i4 = bottomSheetBehavior.F;
            if (i4 == 1 || bottomSheetBehavior.T) {
                return false;
            }
            if (i4 == 3 && bottomSheetBehavior.R == i3) {
                WeakReference<View> weakReference = bottomSheetBehavior.O;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.N;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    public static abstract class d {
        public abstract void a(View view, float f4);

        public abstract void b(View view, int i3);
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final View f2746d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f2747e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2748f;

        public f(View view, int i3) {
            this.f2746d = view;
            this.f2748f = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0.c cVar = BottomSheetBehavior.this.G;
            if (cVar == null || !cVar.i(true)) {
                BottomSheetBehavior.this.B(this.f2748f);
            } else {
                View view = this.f2746d;
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                view.postOnAnimation(this);
            }
            this.f2747e = false;
        }
    }

    public BottomSheetBehavior() {
        this.f2709a = 0;
        this.f2710b = true;
        this.f2718j = -1;
        this.f2729u = null;
        this.f2734z = 0.5f;
        this.B = -1.0f;
        this.E = true;
        this.F = 4;
        this.P = new ArrayList<>();
        this.V = -1;
        this.W = new c();
    }

    public void A(int i3) {
        if (i3 == this.F) {
            return;
        }
        if (this.N != null) {
            D(i3);
            return;
        }
        if (i3 == 4 || i3 == 3 || i3 == 6 || (this.C && i3 == 5)) {
            this.F = i3;
        }
    }

    public void B(int i3) {
        V v3;
        if (this.F == i3) {
            return;
        }
        this.F = i3;
        WeakReference<V> weakReference = this.N;
        if (weakReference == null || (v3 = weakReference.get()) == null) {
            return;
        }
        if (i3 == 3) {
            I(true);
        } else if (i3 == 6 || i3 == 5 || i3 == 4) {
            I(false);
        }
        H(i3);
        for (int i4 = 0; i4 < this.P.size(); i4++) {
            this.P.get(i4).b(v3, i3);
        }
        G();
    }

    public void C(View view, int i3) {
        int iX;
        int i4;
        if (i3 == 4) {
            iX = this.A;
        } else if (i3 == 6) {
            int i5 = this.f2733y;
            if (!this.f2710b || i5 > (i4 = this.f2732x)) {
                iX = i5;
            } else {
                i3 = 3;
                iX = i4;
            }
        } else if (i3 == 3) {
            iX = x();
        } else {
            if (!this.C || i3 != 5) {
                throw new IllegalArgumentException("Illegal state argument: " + i3);
            }
            iX = this.M;
        }
        F(view, i3, iX, false);
    }

    public final void D(int i3) {
        V v3 = this.N.get();
        if (v3 == null) {
            return;
        }
        ViewParent parent = v3.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            if (v3.isAttachedToWindow()) {
                v3.post(new b(v3, i3));
                return;
            }
        }
        C(v3, i3);
    }

    public boolean E(View view, float f4) {
        if (this.D) {
            return true;
        }
        if (view.getTop() < this.A) {
            return false;
        }
        return Math.abs(((f4 * 0.1f) + ((float) view.getTop())) - ((float) this.A)) / ((float) t()) > 0.5f;
    }

    public void F(View view, int i3, int i4, boolean z3) {
        o0.c cVar = this.G;
        if (!(cVar != null && (!z3 ? !cVar.x(view, view.getLeft(), i4) : !cVar.v(view.getLeft(), i4)))) {
            B(i3);
            return;
        }
        B(2);
        H(i3);
        if (this.f2729u == null) {
            this.f2729u = new f(view, i3);
        }
        BottomSheetBehavior<V>.f fVar = this.f2729u;
        if (fVar.f2747e) {
            fVar.f2748f = i3;
            return;
        }
        fVar.f2748f = i3;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        view.postOnAnimation(fVar);
        this.f2729u.f2747e = true;
    }

    public final void G() {
        V v3;
        WeakReference<V> weakReference = this.N;
        if (weakReference == null || (v3 = weakReference.get()) == null) {
            return;
        }
        o.m(524288, v3);
        o.i(v3, 0);
        o.m(262144, v3);
        o.i(v3, 0);
        o.m(1048576, v3);
        o.i(v3, 0);
        int i3 = this.V;
        if (i3 != -1) {
            o.m(i3, v3);
            o.i(v3, 0);
        }
        if (!this.f2710b && this.F != 6) {
            String string = v3.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            n1.c cVar = new n1.c(this, 6);
            List<j0.b.a> listH = o.h(v3);
            int i4 = 0;
            int i5 = -1;
            while (true) {
                int[] iArr = o.f4065d;
                if (i4 >= iArr.length || i5 != -1) {
                    break;
                }
                int i6 = iArr[i4];
                boolean z3 = true;
                for (int i7 = 0; i7 < listH.size(); i7++) {
                    z3 &= listH.get(i7).a() != i6;
                }
                if (z3) {
                    i5 = i6;
                }
                i4++;
            }
            if (i5 != -1) {
                o.a(v3, new j0.b.a(null, i5, string, cVar, null));
            }
            this.V = i5;
        }
        if (this.C && this.F != 5) {
            y(v3, j0.b.a.f4173l, 5);
        }
        int i8 = this.F;
        if (i8 == 3) {
            y(v3, j0.b.a.f4172k, this.f2710b ? 4 : 6);
            return;
        }
        if (i8 == 4) {
            y(v3, j0.b.a.f4171j, this.f2710b ? 3 : 6);
        } else {
            if (i8 != 6) {
                return;
            }
            y(v3, j0.b.a.f4172k, 4);
            y(v3, j0.b.a.f4171j, 3);
        }
    }

    public final void H(int i3) {
        ValueAnimator valueAnimator;
        if (i3 == 2) {
            return;
        }
        boolean z3 = i3 == 3;
        if (this.f2728t != z3) {
            this.f2728t = z3;
            if (this.f2717i == null || (valueAnimator = this.f2730v) == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                this.f2730v.reverse();
                return;
            }
            float f4 = z3 ? 0.0f : 1.0f;
            this.f2730v.setFloatValues(1.0f - f4, f4);
            this.f2730v.start();
        }
    }

    public final void I(boolean z3) {
        WeakReference<V> weakReference = this.N;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z3) {
                if (this.U != null) {
                    return;
                } else {
                    this.U = new HashMap(childCount);
                }
            }
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = coordinatorLayout.getChildAt(i3);
                if (childAt != this.N.get() && z3) {
                    this.U.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z3) {
                return;
            }
            this.U = null;
        }
    }

    public final void J(boolean z3) {
        V v3;
        if (this.N != null) {
            s();
            if (this.F != 4 || (v3 = this.N.get()) == null) {
                return;
            }
            if (z3) {
                D(this.F);
            } else {
                v3.requestLayout();
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void c(CoordinatorLayout.f fVar) {
        this.N = null;
        this.G = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void f() {
        this.N = null;
        this.G = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean g(CoordinatorLayout coordinatorLayout, V v3, MotionEvent motionEvent) {
        o0.c cVar;
        if (!v3.isShown() || !this.E) {
            this.H = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.R = -1;
            VelocityTracker velocityTracker = this.Q;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.Q = null;
            }
        }
        if (this.Q == null) {
            this.Q = VelocityTracker.obtain();
        }
        this.Q.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x3 = (int) motionEvent.getX();
            this.S = (int) motionEvent.getY();
            if (this.F != 2) {
                WeakReference<View> weakReference = this.O;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.q(view, x3, this.S)) {
                    this.R = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.T = true;
                }
            }
            this.H = this.R == -1 && !coordinatorLayout.q(v3, x3, this.S);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.T = false;
            this.R = -1;
            if (this.H) {
                this.H = false;
                return false;
            }
        }
        if (!this.H && (cVar = this.G) != null && cVar.w(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.O;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.H || this.F == 1 || coordinatorLayout.q(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.G == null || Math.abs(((float) this.S) - motionEvent.getY()) <= ((float) this.G.f4477b)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, V v3, int i3) {
        g2.f fVar;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        if (coordinatorLayout.getFitsSystemWindows() && !v3.getFitsSystemWindows()) {
            v3.setFitsSystemWindows(true);
        }
        if (this.N == null) {
            this.f2714f = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            boolean z3 = (Build.VERSION.SDK_INT < 29 || this.f2720l || this.f2713e) ? false : true;
            if (this.f2721m || this.f2722n || this.f2723o || z3) {
                o.c.c(v3, new z1.r(new n1.b(this, z3), new t.b(v3.getPaddingStart(), v3.getPaddingTop(), v3.getPaddingEnd(), v3.getPaddingBottom())));
                if (v3.isAttachedToWindow()) {
                    v3.requestApplyInsets();
                } else {
                    v3.addOnAttachStateChangeListener(new s());
                }
            }
            this.N = new WeakReference<>(v3);
            if (this.f2716h && (fVar = this.f2717i) != null) {
                v3.setBackground(fVar);
            }
            g2.f fVar2 = this.f2717i;
            if (fVar2 != null) {
                float elevation = this.B;
                if (elevation == -1.0f) {
                    elevation = v3.getElevation();
                }
                fVar2.o(elevation);
                boolean z4 = this.F == 3;
                this.f2728t = z4;
                this.f2717i.q(z4 ? 0.0f : 1.0f);
            }
            G();
            if (v3.getImportantForAccessibility() == 0) {
                v3.setImportantForAccessibility(1);
            }
            int measuredWidth = v3.getMeasuredWidth();
            int i4 = this.f2718j;
            if (measuredWidth > i4 && i4 != -1) {
                ViewGroup.LayoutParams layoutParams = v3.getLayoutParams();
                layoutParams.width = this.f2718j;
                v3.post(new a(this, v3, layoutParams));
            }
        }
        if (this.G == null) {
            this.G = new o0.c(coordinatorLayout.getContext(), coordinatorLayout, this.W);
        }
        int top = v3.getTop();
        coordinatorLayout.s(v3, i3);
        this.L = coordinatorLayout.getWidth();
        this.M = coordinatorLayout.getHeight();
        int height = v3.getHeight();
        this.K = height;
        int i5 = this.M;
        int i6 = i5 - height;
        int i7 = this.f2726r;
        if (i6 < i7) {
            if (this.f2724p) {
                this.K = i5;
            } else {
                this.K = i5 - i7;
            }
        }
        this.f2732x = Math.max(0, i5 - this.K);
        this.f2733y = (int) ((1.0f - this.f2734z) * this.M);
        s();
        int i8 = this.F;
        if (i8 == 3) {
            v3.offsetTopAndBottom(x());
        } else if (i8 == 6) {
            v3.offsetTopAndBottom(this.f2733y);
        } else if (this.C && i8 == 5) {
            v3.offsetTopAndBottom(this.M);
        } else if (i8 == 4) {
            v3.offsetTopAndBottom(this.A);
        } else if (i8 == 1 || i8 == 2) {
            v3.offsetTopAndBottom(top - v3.getTop());
        }
        this.O = new WeakReference<>(w(v3));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean j(CoordinatorLayout coordinatorLayout, V v3, View view, float f4, float f5) {
        WeakReference<View> weakReference = this.O;
        return (weakReference == null || view != weakReference.get() || this.F == 3) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void k(CoordinatorLayout coordinatorLayout, V v3, View view, int i3, int i4, int[] iArr, int i5) {
        if (i5 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.O;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v3.getTop();
        int i6 = top - i4;
        if (i4 > 0) {
            if (i6 < x()) {
                iArr[1] = top - x();
                int i7 = -iArr[1];
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                v3.offsetTopAndBottom(i7);
                B(3);
            } else {
                if (!this.E) {
                    return;
                }
                iArr[1] = i4;
                WeakHashMap<View, r> weakHashMap2 = o.f4062a;
                v3.offsetTopAndBottom(-i4);
                B(1);
            }
        } else if (i4 < 0 && !view.canScrollVertically(-1)) {
            int i8 = this.A;
            if (i6 > i8 && !this.C) {
                iArr[1] = top - i8;
                int i9 = -iArr[1];
                WeakHashMap<View, r> weakHashMap3 = o.f4062a;
                v3.offsetTopAndBottom(i9);
                B(4);
            } else {
                if (!this.E) {
                    return;
                }
                iArr[1] = i4;
                WeakHashMap<View, r> weakHashMap4 = o.f4062a;
                v3.offsetTopAndBottom(-i4);
                B(1);
            }
        }
        v(v3.getTop());
        this.I = i4;
        this.J = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void l(CoordinatorLayout coordinatorLayout, V v3, View view, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void n(CoordinatorLayout coordinatorLayout, V v3, Parcelable parcelable) {
        e eVar = (e) parcelable;
        int i3 = this.f2709a;
        if (i3 != 0) {
            if (i3 == -1 || (i3 & 1) == 1) {
                this.f2712d = eVar.f2742g;
            }
            if (i3 == -1 || (i3 & 2) == 2) {
                this.f2710b = eVar.f2743h;
            }
            if (i3 == -1 || (i3 & 4) == 4) {
                this.C = eVar.f2744i;
            }
            if (i3 == -1 || (i3 & 8) == 8) {
                this.D = eVar.f2745j;
            }
        }
        int i4 = eVar.f2741f;
        if (i4 == 1 || i4 == 2) {
            this.F = 4;
        } else {
            this.F = i4;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable o(CoordinatorLayout coordinatorLayout, V v3) {
        return new e((Parcelable) View.BaseSavedState.EMPTY_STATE, (BottomSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean p(CoordinatorLayout coordinatorLayout, V v3, View view, View view2, int i3, int i4) {
        this.I = 0;
        this.J = false;
        return (i3 & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0082  */
    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093  */
    /* JADX WARN: Code duplicated, block: B:44:0x0098  */
    /* JADX WARN: Code duplicated, block: B:45:0x009b  */
    /* JADX WARN: Code duplicated, block: B:47:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d0  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void q(CoordinatorLayout coordinatorLayout, V v3, View view, int i3) {
        int top;
        int iX;
        int top2;
        int i4;
        float yVelocity;
        int i5 = 3;
        if (v3.getTop() == x()) {
            B(3);
            return;
        }
        WeakReference<View> weakReference = this.O;
        if (weakReference != null && view == weakReference.get() && this.J) {
            if (this.I > 0) {
                if (this.f2710b) {
                    iX = this.f2732x;
                } else {
                    int top3 = v3.getTop();
                    int i6 = this.f2733y;
                    if (top3 > i6) {
                        iX = i6;
                        i5 = 6;
                    } else {
                        iX = x();
                    }
                }
            } else if (this.C) {
                VelocityTracker velocityTracker = this.Q;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.f2711c);
                    yVelocity = this.Q.getYVelocity(this.R);
                }
                if (E(v3, yVelocity)) {
                    iX = this.M;
                    i5 = 5;
                } else if (this.I == 0) {
                    top2 = v3.getTop();
                    if (this.f2710b) {
                        i4 = this.f2733y;
                        if (top2 < i4) {
                            if (top2 < Math.abs(top2 - this.A)) {
                                iX = x();
                            } else {
                                iX = this.f2733y;
                            }
                        } else if (Math.abs(top2 - i4) < Math.abs(top2 - this.A)) {
                            iX = this.f2733y;
                        } else {
                            iX = this.A;
                            i5 = 4;
                        }
                        i5 = 6;
                    } else if (Math.abs(top2 - this.f2732x) < Math.abs(top2 - this.A)) {
                        iX = this.f2732x;
                    } else {
                        iX = this.A;
                        i5 = 4;
                    }
                } else {
                    if (this.f2710b) {
                        iX = this.A;
                    } else {
                        top = v3.getTop();
                        if (Math.abs(top - this.f2733y) < Math.abs(top - this.A)) {
                            iX = this.f2733y;
                            i5 = 6;
                        } else {
                            iX = this.A;
                        }
                    }
                    i5 = 4;
                }
            } else if (this.I == 0) {
                top2 = v3.getTop();
                if (this.f2710b) {
                    i4 = this.f2733y;
                    if (top2 < i4) {
                        if (top2 < Math.abs(top2 - this.A)) {
                            iX = x();
                        } else {
                            iX = this.f2733y;
                        }
                    } else if (Math.abs(top2 - i4) < Math.abs(top2 - this.A)) {
                        iX = this.f2733y;
                    } else {
                        iX = this.A;
                        i5 = 4;
                    }
                    i5 = 6;
                } else if (Math.abs(top2 - this.f2732x) < Math.abs(top2 - this.A)) {
                    iX = this.f2732x;
                } else {
                    iX = this.A;
                    i5 = 4;
                }
            } else {
                if (this.f2710b) {
                    iX = this.A;
                } else {
                    top = v3.getTop();
                    if (Math.abs(top - this.f2733y) < Math.abs(top - this.A)) {
                        iX = this.f2733y;
                        i5 = 6;
                    } else {
                        iX = this.A;
                    }
                }
                i5 = 4;
            }
            F(v3, i5, iX, false);
            this.J = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean r(CoordinatorLayout coordinatorLayout, V v3, MotionEvent motionEvent) {
        if (!v3.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.F == 1 && actionMasked == 0) {
            return true;
        }
        o0.c cVar = this.G;
        if (cVar != null) {
            cVar.p(motionEvent);
        }
        if (actionMasked == 0) {
            this.R = -1;
            VelocityTracker velocityTracker = this.Q;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.Q = null;
            }
        }
        if (this.Q == null) {
            this.Q = VelocityTracker.obtain();
        }
        this.Q.addMovement(motionEvent);
        if (this.G != null && actionMasked == 2 && !this.H) {
            float fAbs = Math.abs(this.S - motionEvent.getY());
            o0.c cVar2 = this.G;
            if (fAbs > cVar2.f4477b) {
                cVar2.b(v3, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.H;
    }

    public final void s() {
        int iT = t();
        if (this.f2710b) {
            this.A = Math.max(this.M - iT, this.f2732x);
        } else {
            this.A = this.M - iT;
        }
    }

    public final int t() {
        int i3;
        if (this.f2713e) {
            return Math.min(Math.max(this.f2714f, this.M - ((this.L * 9) / 16)), this.K) + this.f2725q;
        }
        return (this.f2720l || this.f2721m || (i3 = this.f2719k) <= 0) ? this.f2712d + this.f2725q : Math.max(this.f2712d, i3 + this.f2715g);
    }

    public final void u(Context context, AttributeSet attributeSet, boolean z3, ColorStateList colorStateList) {
        if (this.f2716h) {
            this.f2727s = i.b(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal, new g2.a(0)).a();
            g2.f fVar = new g2.f(this.f2727s);
            this.f2717i = fVar;
            fVar.f3819d.f3843b = new w1.a(context);
            fVar.w();
            if (z3 && colorStateList != null) {
                this.f2717i.p(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
            this.f2717i.setTint(typedValue.data);
        }
    }

    public void v(int i3) {
        float f4;
        float fX;
        V v3 = this.N.get();
        if (v3 == null || this.P.isEmpty()) {
            return;
        }
        int i4 = this.A;
        if (i3 > i4 || i4 == x()) {
            int i5 = this.A;
            f4 = i5 - i3;
            fX = this.M - i5;
        } else {
            int i6 = this.A;
            f4 = i6 - i3;
            fX = i6 - x();
        }
        float f5 = f4 / fX;
        for (int i7 = 0; i7 < this.P.size(); i7++) {
            this.P.get(i7).a(v3, f5);
        }
    }

    public View w(View view) {
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewW = w(viewGroup.getChildAt(i3));
            if (viewW != null) {
                return viewW;
            }
        }
        return null;
    }

    public int x() {
        if (this.f2710b) {
            return this.f2732x;
        }
        return Math.max(this.f2731w, this.f2724p ? 0 : this.f2726r);
    }

    public final void y(V v3, j0.b.a aVar, int i3) {
        o.n(v3, aVar, null, new n1.c(this, i3));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    public void z(int i3) {
        boolean z3 = true;
        if (i3 == -1) {
            if (this.f2713e) {
                z3 = false;
            } else {
                this.f2713e = true;
            }
        } else if (this.f2713e || this.f2712d != i3) {
            this.f2713e = false;
            this.f2712d = Math.max(0, i3);
        } else {
            z3 = false;
        }
        if (z3) {
            J(false);
        }
    }

    public static class e extends n0.a {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f2741f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f2742g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f2743h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f2744i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f2745j;

        public static class a implements Parcelable.ClassLoaderCreator<e> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new e(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new e[i3];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new e(parcel, (ClassLoader) null);
            }
        }

        public e(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2741f = parcel.readInt();
            this.f2742g = parcel.readInt();
            this.f2743h = parcel.readInt() == 1;
            this.f2744i = parcel.readInt() == 1;
            this.f2745j = parcel.readInt() == 1;
        }

        @Override // n0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f4394d, i3);
            parcel.writeInt(this.f2741f);
            parcel.writeInt(this.f2742g);
            parcel.writeInt(this.f2743h ? 1 : 0);
            parcel.writeInt(this.f2744i ? 1 : 0);
            parcel.writeInt(this.f2745j ? 1 : 0);
        }

        public e(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f2741f = bottomSheetBehavior.F;
            this.f2742g = bottomSheetBehavior.f2712d;
            this.f2743h = bottomSheetBehavior.f2710b;
            this.f2744i = bottomSheetBehavior.C;
            this.f2745j = bottomSheetBehavior.D;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i3;
        super(context, attributeSet);
        this.f2709a = 0;
        this.f2710b = true;
        this.f2718j = -1;
        this.f2729u = null;
        this.f2734z = 0.5f;
        this.B = -1.0f;
        this.E = true;
        this.F = 4;
        this.P = new ArrayList<>();
        this.V = -1;
        this.W = new c();
        this.f2715g = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h1.a.f3934e);
        this.f2716h = typedArrayObtainStyledAttributes.hasValue(16);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(2);
        if (zHasValue) {
            u(context, attributeSet, zHasValue, d2.c.a(context, typedArrayObtainStyledAttributes, 2));
        } else {
            u(context, attributeSet, zHasValue, null);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f2730v = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f2730v.addUpdateListener(new n1.a(this));
        this.B = typedArrayObtainStyledAttributes.getDimension(1, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.f2718j = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(8);
        if (typedValuePeekValue != null && (i3 = typedValuePeekValue.data) == -1) {
            z(i3);
        } else {
            z(typedArrayObtainStyledAttributes.getDimensionPixelSize(8, -1));
        }
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(7, false);
        if (this.C != z3) {
            this.C = z3;
            if (!z3 && this.F == 5) {
                A(4);
            }
            G();
        }
        this.f2720l = typedArrayObtainStyledAttributes.getBoolean(11, false);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(5, true);
        if (this.f2710b != z4) {
            this.f2710b = z4;
            if (this.N != null) {
                s();
            }
            B((this.f2710b && this.F == 6) ? 3 : this.F);
            G();
        }
        this.D = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.E = typedArrayObtainStyledAttributes.getBoolean(3, true);
        this.f2709a = typedArrayObtainStyledAttributes.getInt(9, 0);
        float f4 = typedArrayObtainStyledAttributes.getFloat(6, 0.5f);
        if (f4 > 0.0f && f4 < 1.0f) {
            this.f2734z = f4;
            if (this.N != null) {
                this.f2733y = (int) ((1.0f - f4) * this.M);
            }
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(4);
            if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
                int i4 = typedValuePeekValue2.data;
                if (i4 >= 0) {
                    this.f2731w = i4;
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            } else {
                int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, 0);
                if (dimensionPixelOffset >= 0) {
                    this.f2731w = dimensionPixelOffset;
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            }
            this.f2721m = typedArrayObtainStyledAttributes.getBoolean(12, false);
            this.f2722n = typedArrayObtainStyledAttributes.getBoolean(13, false);
            this.f2723o = typedArrayObtainStyledAttributes.getBoolean(14, false);
            this.f2724p = typedArrayObtainStyledAttributes.getBoolean(15, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f2711c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }
}

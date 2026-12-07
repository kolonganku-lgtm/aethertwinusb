package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import i0.o;
import i0.r;
import java.util.Objects;
import java.util.WeakHashMap;
import o0.c;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f2684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2686c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f2687d = 0.5f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2688e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f2689f = 0.5f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c.AbstractC0070c f2690g = new a();

    public class a extends c.AbstractC0070c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2692b = -1;

        public a() {
        }

        @Override // o0.c.AbstractC0070c
        public int a(View view, int i3, int i4) {
            int width;
            int width2;
            int width3;
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            boolean z3 = view.getLayoutDirection() == 1;
            int i5 = SwipeDismissBehavior.this.f2686c;
            if (i5 == 0) {
                if (z3) {
                    width = this.f2691a - view.getWidth();
                    width2 = this.f2691a;
                } else {
                    width = this.f2691a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i5 != 1) {
                width = this.f2691a - view.getWidth();
                width2 = view.getWidth() + this.f2691a;
            } else if (z3) {
                width = this.f2691a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f2691a - view.getWidth();
                width2 = this.f2691a;
            }
            return Math.min(Math.max(width, i3), width2);
        }

        @Override // o0.c.AbstractC0070c
        public int b(View view, int i3, int i4) {
            return view.getTop();
        }

        @Override // o0.c.AbstractC0070c
        public int c(View view) {
            return view.getWidth();
        }

        @Override // o0.c.AbstractC0070c
        public void g(View view, int i3) {
            this.f2692b = i3;
            this.f2691a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // o0.c.AbstractC0070c
        public void h(int i3) {
            Objects.requireNonNull(SwipeDismissBehavior.this);
        }

        @Override // o0.c.AbstractC0070c
        public void i(View view, int i3, int i4, int i5, int i6) {
            float width = (view.getWidth() * SwipeDismissBehavior.this.f2688e) + this.f2691a;
            float width2 = (view.getWidth() * SwipeDismissBehavior.this.f2689f) + this.f2691a;
            float f4 = i3;
            if (f4 <= width) {
                view.setAlpha(1.0f);
            } else if (f4 >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.t(0.0f, 1.0f - ((f4 - width) / (width2 - width)), 1.0f));
            }
        }

        /* JADX WARN: Code duplicated, block: B:17:0x002c  */
        /* JADX WARN: Code duplicated, block: B:18:0x002e  */
        @Override // o0.c.AbstractC0070c
        public void j(View view, float f4, float f5) {
            boolean z3;
            int i3;
            this.f2692b = -1;
            int width = view.getWidth();
            boolean z4 = true;
            if (f4 != 0.0f) {
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                boolean z5 = view.getLayoutDirection() == 1;
                int i4 = SwipeDismissBehavior.this.f2686c;
                if (i4 != 2 && (i4 != 0 ? i4 != 1 || (!z5 ? f4 < 0.0f : f4 > 0.0f) : !z5 ? f4 > 0.0f : f4 < 0.0f)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
            } else {
                if (Math.abs(view.getLeft() - this.f2691a) >= Math.round(view.getWidth() * SwipeDismissBehavior.this.f2687d)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            if (z3) {
                int left = view.getLeft();
                int i5 = this.f2691a;
                i3 = left < i5 ? i5 - width : i5 + width;
            } else {
                i3 = this.f2691a;
                z4 = false;
            }
            if (SwipeDismissBehavior.this.f2684a.v(i3, view.getTop())) {
                b bVar = new b(view, z4);
                WeakHashMap<View, r> weakHashMap2 = o.f4062a;
                view.postOnAnimation(bVar);
            } else if (z4) {
                Objects.requireNonNull(SwipeDismissBehavior.this);
            }
        }

        @Override // o0.c.AbstractC0070c
        public boolean k(View view, int i3) {
            int i4 = this.f2692b;
            return (i4 == -1 || i4 == i3) && SwipeDismissBehavior.this.s(view);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final View f2694d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f2695e;

        public b(View view, boolean z3) {
            this.f2694d = view;
            this.f2695e = z3;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = SwipeDismissBehavior.this.f2684a;
            if (cVar == null || !cVar.i(true)) {
                if (this.f2695e) {
                    Objects.requireNonNull(SwipeDismissBehavior.this);
                }
            } else {
                View view = this.f2694d;
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                view.postOnAnimation(this);
            }
        }
    }

    public static float t(float f4, float f5, float f6) {
        return Math.min(Math.max(f4, f5), f6);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean g(CoordinatorLayout coordinatorLayout, V v3, MotionEvent motionEvent) {
        boolean zQ = this.f2685b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zQ = coordinatorLayout.q(v3, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f2685b = zQ;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f2685b = false;
        }
        if (!zQ) {
            return false;
        }
        if (this.f2684a == null) {
            this.f2684a = new c(coordinatorLayout.getContext(), coordinatorLayout, this.f2690g);
        }
        return this.f2684a.w(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, V v3, int i3) {
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        if (v3.getImportantForAccessibility() == 0) {
            v3.setImportantForAccessibility(1);
            o.m(1048576, v3);
            o.i(v3, 0);
            if (s(v3)) {
                o.n(v3, j0.b.a.f4173l, null, new l1.a(this));
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean r(CoordinatorLayout coordinatorLayout, V v3, MotionEvent motionEvent) {
        c cVar = this.f2684a;
        if (cVar == null) {
            return false;
        }
        cVar.p(motionEvent);
        return true;
    }

    public boolean s(View view) {
        return true;
    }
}

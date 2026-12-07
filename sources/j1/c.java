package j1;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import i0.o;
import i0.r;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<V extends View> extends e<V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f4186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public OverScroller f4187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public VelocityTracker f4192i;

    public class a implements Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final CoordinatorLayout f4193d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final V f4194e;

        public a(CoordinatorLayout coordinatorLayout, V v3) {
            this.f4193d = coordinatorLayout;
            this.f4194e = v3;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f4194e == null || (overScroller = c.this.f4187d) == null) {
                return;
            }
            if (overScroller.computeScrollOffset()) {
                c cVar = c.this;
                cVar.x(this.f4193d, this.f4194e, cVar.f4187d.getCurrY());
                this.f4194e.postOnAnimation(this);
                return;
            }
            c cVar2 = c.this;
            CoordinatorLayout coordinatorLayout = this.f4193d;
            V v3 = this.f4194e;
            AppBarLayout.BaseBehavior baseBehavior = (AppBarLayout.BaseBehavior) cVar2;
            Objects.requireNonNull(baseBehavior);
            AppBarLayout appBarLayout = (AppBarLayout) v3;
            baseBehavior.D(coordinatorLayout, appBarLayout);
            if (appBarLayout.f2651m) {
                appBarLayout.c(appBarLayout.d(baseBehavior.B(coordinatorLayout)));
            }
        }
    }

    public c() {
        this.f4189f = -1;
        this.f4191h = -1;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean g(CoordinatorLayout coordinatorLayout, V v3, MotionEvent motionEvent) {
        View view;
        int iFindPointerIndex;
        if (this.f4191h < 0) {
            this.f4191h = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f4188e) {
            int i3 = this.f4189f;
            if (i3 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i3)) == -1) {
                return false;
            }
            int y3 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y3 - this.f4190g) > this.f4191h) {
                this.f4190g = y3;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f4189f = -1;
            int x3 = (int) motionEvent.getX();
            int y4 = (int) motionEvent.getY();
            WeakReference<View> weakReference = ((AppBarLayout.BaseBehavior) this).f2663p;
            boolean z3 = (weakReference == null || ((view = weakReference.get()) != null && view.isShown() && !view.canScrollVertically(-1))) && coordinatorLayout.q(v3, x3, y4);
            this.f4188e = z3;
            if (z3) {
                this.f4190g = y4;
                this.f4189f = motionEvent.getPointerId(0);
                if (this.f4192i == null) {
                    this.f4192i = VelocityTracker.obtain();
                }
                OverScroller overScroller = this.f4187d;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f4187d.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f4192i;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:49:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean r(CoordinatorLayout coordinatorLayout, V v3, MotionEvent motionEvent) {
        boolean z3;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f4189f);
                if (iFindPointerIndex == -1) {
                    return false;
                }
                int y3 = (int) motionEvent.getY(iFindPointerIndex);
                int i3 = this.f4190g - y3;
                this.f4190g = y3;
                w(coordinatorLayout, v3, i3, -((AppBarLayout) v3).getDownNestedScrollRange(), 0);
            } else if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i4 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.f4189f = motionEvent.getPointerId(i4);
                    this.f4190g = (int) (motionEvent.getY(i4) + 0.5f);
                }
            }
            z3 = false;
            velocityTracker2 = this.f4192i;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return !this.f4188e || z3;
        }
        VelocityTracker velocityTracker3 = this.f4192i;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.f4192i.computeCurrentVelocity(1000);
            float yVelocity = this.f4192i.getYVelocity(this.f4189f);
            AppBarLayout appBarLayout = (AppBarLayout) v3;
            int i5 = -appBarLayout.getTotalScrollRange();
            Runnable runnable = this.f4186c;
            if (runnable != null) {
                v3.removeCallbacks(runnable);
                this.f4186c = null;
            }
            if (this.f4187d == null) {
                this.f4187d = new OverScroller(v3.getContext());
            }
            this.f4187d.fling(0, s(), 0, Math.round(yVelocity), 0, 0, i5, 0);
            if (this.f4187d.computeScrollOffset()) {
                a aVar = new a(coordinatorLayout, v3);
                this.f4186c = aVar;
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                v3.postOnAnimation(aVar);
            } else {
                AppBarLayout.BaseBehavior baseBehavior = (AppBarLayout.BaseBehavior) this;
                baseBehavior.D(coordinatorLayout, appBarLayout);
                if (appBarLayout.f2651m) {
                    appBarLayout.c(appBarLayout.d(baseBehavior.B(coordinatorLayout)));
                }
            }
            z3 = true;
        }
        this.f4188e = false;
        this.f4189f = -1;
        velocityTracker = this.f4192i;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f4192i = null;
        }
        velocityTracker2 = this.f4192i;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f4188e) {
            return true;
        }
        z3 = false;
        this.f4188e = false;
        this.f4189f = -1;
        velocityTracker = this.f4192i;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f4192i = null;
        }
        velocityTracker2 = this.f4192i;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f4188e) {
            return true;
        }
    }

    public abstract int v();

    public final int w(CoordinatorLayout coordinatorLayout, V v3, int i3, int i4, int i5) {
        return y(coordinatorLayout, v3, v() - i3, i4, i5);
    }

    public int x(CoordinatorLayout coordinatorLayout, V v3, int i3) {
        return y(coordinatorLayout, v3, i3, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public abstract int y(CoordinatorLayout coordinatorLayout, V v3, int i3, int i4, int i5);

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4189f = -1;
        this.f4191h = -1;
    }
}

package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public abstract class i0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f688g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f689h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f690i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f691j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f692k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int[] f693l = new int[2];

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = i0.this.f688g.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i0 i0Var = i0.this;
            i0Var.a();
            View view = i0Var.f688g;
            if (view.isEnabled() && !view.isLongClickable() && i0Var.c()) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                i0Var.f691j = true;
            }
        }
    }

    public i0(View view) {
        this.f688g = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f685d = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f686e = tapTimeout;
        this.f687f = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        Runnable runnable = this.f690i;
        if (runnable != null) {
            this.f688g.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f689h;
        if (runnable2 != null) {
            this.f688g.removeCallbacks(runnable2);
        }
    }

    public abstract j.f b();

    public abstract boolean c();

    public boolean d() {
        j.f fVarB = b();
        if (fVarB == null || !fVarB.a()) {
            return true;
        }
        fVarB.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d4  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z3;
        boolean z4;
        boolean z5;
        g0 g0Var;
        boolean z6 = this.f691j;
        if (z6) {
            View view2 = this.f688g;
            j.f fVarB = b();
            if (fVarB == null || !fVarB.a() || (g0Var = (g0) fVarB.e()) == null || !g0Var.isShown()) {
                z5 = false;
            } else {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f693l;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                int[] iArr2 = this.f693l;
                g0Var.getLocationOnScreen(iArr2);
                motionEventObtainNoHistory.offsetLocation(-iArr2[0], -iArr2[1]);
                boolean zB = g0Var.b(motionEventObtainNoHistory, this.f692k);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z7 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z7) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
            z4 = z5 || !d();
        } else {
            View view3 = this.f688g;
            if (view3.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.f692k = motionEvent.getPointerId(0);
                    if (this.f689h == null) {
                        this.f689h = new a();
                    }
                    view3.postDelayed(this.f689h, this.f686e);
                    if (this.f690i == null) {
                        this.f690i = new b();
                    }
                    view3.postDelayed(this.f690i, this.f687f);
                } else if (actionMasked2 == 1) {
                    a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f692k);
                    if (iFindPointerIndex >= 0) {
                        float x3 = motionEvent.getX(iFindPointerIndex);
                        float y3 = motionEvent.getY(iFindPointerIndex);
                        float f4 = this.f685d;
                        float f5 = -f4;
                        if (!(x3 >= f5 && y3 >= f5 && x3 < ((float) (view3.getRight() - view3.getLeft())) + f4 && y3 < ((float) (view3.getBottom() - view3.getTop())) + f4)) {
                            a();
                            view3.getParent().requestDisallowInterceptTouchEvent(true);
                            z3 = true;
                        }
                    }
                } else if (actionMasked2 == 3) {
                    a();
                }
                z3 = false;
            } else {
                z3 = false;
            }
            z4 = z3 && c();
            if (z4) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f688g.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f691j = z4;
        return z4 || z6;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f691j = false;
        this.f692k = -1;
        Runnable runnable = this.f689h;
        if (runnable != null) {
            this.f688g.removeCallbacks(runnable);
        }
    }
}

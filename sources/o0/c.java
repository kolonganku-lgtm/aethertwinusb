package o0;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import i0.o;
import i0.r;
import java.util.Arrays;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Interpolator f4475x = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4477b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f4479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f4480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f4481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f4482g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f4483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f4484i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f4485j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4486k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f4487l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4488m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f4489n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4490o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f4491p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4492q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public OverScroller f4493r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AbstractC0070c f4494s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public View f4495t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4496u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ViewGroup f4497v;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4478c = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Runnable f4498w = new b();

    public class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f4) {
            float f5 = f4 - 1.0f;
            return (f5 * f5 * f5 * f5 * f5) + 1.0f;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.u(0);
        }
    }

    /* JADX INFO: renamed from: o0.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0070c {
        public abstract int a(View view, int i3, int i4);

        public abstract int b(View view, int i3, int i4);

        public int c(View view) {
            return 0;
        }

        public int d(View view) {
            return 0;
        }

        public void e(int i3, int i4) {
        }

        public void f(int i3, int i4) {
        }

        public void g(View view, int i3) {
        }

        public abstract void h(int i3);

        public abstract void i(View view, int i3, int i4, int i5, int i6);

        public abstract void j(View view, float f4, float f5);

        public abstract boolean k(View view, int i3);
    }

    public c(Context context, ViewGroup viewGroup, AbstractC0070c abstractC0070c) {
        if (abstractC0070c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f4497v = viewGroup;
        this.f4494s = abstractC0070c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i3 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f4491p = i3;
        this.f4490o = i3;
        this.f4477b = viewConfiguration.getScaledTouchSlop();
        this.f4488m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f4489n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f4493r = new OverScroller(context, f4475x);
    }

    public static c j(ViewGroup viewGroup, float f4, AbstractC0070c abstractC0070c) {
        c cVar = new c(viewGroup.getContext(), viewGroup, abstractC0070c);
        cVar.f4477b = (int) ((1.0f / f4) * cVar.f4477b);
        return cVar;
    }

    public void a() {
        this.f4478c = -1;
        float[] fArr = this.f4479d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f4480e, 0.0f);
            Arrays.fill(this.f4481f, 0.0f);
            Arrays.fill(this.f4482g, 0.0f);
            Arrays.fill(this.f4483h, 0);
            Arrays.fill(this.f4484i, 0);
            Arrays.fill(this.f4485j, 0);
            this.f4486k = 0;
        }
        VelocityTracker velocityTracker = this.f4487l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f4487l = null;
        }
    }

    public void b(View view, int i3) {
        if (view.getParent() != this.f4497v) {
            StringBuilder sbA = android.support.v4.media.b.a("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (");
            sbA.append(this.f4497v);
            sbA.append(")");
            throw new IllegalArgumentException(sbA.toString());
        }
        this.f4495t = view;
        this.f4478c = i3;
        this.f4494s.g(view, i3);
        u(1);
    }

    public final boolean c(float f4, float f5, int i3, int i4) {
        float fAbs = Math.abs(f4);
        float fAbs2 = Math.abs(f5);
        if ((this.f4483h[i3] & i4) != i4 || (this.f4492q & i4) == 0 || (this.f4485j[i3] & i4) == i4 || (this.f4484i[i3] & i4) == i4) {
            return false;
        }
        int i5 = this.f4477b;
        if (fAbs <= i5 && fAbs2 <= i5) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            Objects.requireNonNull(this.f4494s);
        }
        return (this.f4484i[i3] & i4) == 0 && fAbs > ((float) this.f4477b);
    }

    public final boolean d(View view, float f4, float f5) {
        if (view == null) {
            return false;
        }
        boolean z3 = this.f4494s.c(view) > 0;
        boolean z4 = this.f4494s.d(view) > 0;
        if (z3 && z4) {
            float f6 = (f5 * f5) + (f4 * f4);
            int i3 = this.f4477b;
            return f6 > ((float) (i3 * i3));
        }
        if (z3) {
            return Math.abs(f4) > ((float) this.f4477b);
        }
        return z4 && Math.abs(f5) > ((float) this.f4477b);
    }

    public final float e(float f4, float f5, float f6) {
        float fAbs = Math.abs(f4);
        if (fAbs < f5) {
            return 0.0f;
        }
        if (fAbs > f6) {
            return f4 > 0.0f ? f6 : -f6;
        }
        return f4;
    }

    public final int f(int i3, int i4, int i5) {
        int iAbs = Math.abs(i3);
        if (iAbs < i4) {
            return 0;
        }
        if (iAbs > i5) {
            return i3 > 0 ? i5 : -i5;
        }
        return i3;
    }

    public final void g(int i3) {
        if (this.f4479d == null || !n(i3)) {
            return;
        }
        this.f4479d[i3] = 0.0f;
        this.f4480e[i3] = 0.0f;
        this.f4481f[i3] = 0.0f;
        this.f4482g[i3] = 0.0f;
        this.f4483h[i3] = 0;
        this.f4484i[i3] = 0;
        this.f4485j[i3] = 0;
        this.f4486k = (~(1 << i3)) & this.f4486k;
    }

    public final int h(int i3, int i4, int i5) {
        if (i3 == 0) {
            return 0;
        }
        int width = this.f4497v.getWidth();
        float f4 = width / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i3) / width) - 0.5f) * 0.47123894f)) * f4) + f4;
        int iAbs = Math.abs(i4);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i3) / i5) + 1.0f) * 256.0f), 600);
    }

    public boolean i(boolean z3) {
        if (this.f4476a == 2) {
            boolean zComputeScrollOffset = this.f4493r.computeScrollOffset();
            int currX = this.f4493r.getCurrX();
            int currY = this.f4493r.getCurrY();
            int left = currX - this.f4495t.getLeft();
            int top = currY - this.f4495t.getTop();
            if (left != 0) {
                View view = this.f4495t;
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f4495t;
                WeakHashMap<View, r> weakHashMap2 = o.f4062a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f4494s.i(this.f4495t, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f4493r.getFinalX() && currY == this.f4493r.getFinalY()) {
                this.f4493r.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z3) {
                    this.f4497v.post(this.f4498w);
                } else {
                    u(0);
                }
            }
        }
        return this.f4476a == 2;
    }

    public final void k(float f4, float f5) {
        this.f4496u = true;
        this.f4494s.j(this.f4495t, f4, f5);
        this.f4496u = false;
        if (this.f4476a == 1) {
            u(0);
        }
    }

    public View l(int i3, int i4) {
        for (int childCount = this.f4497v.getChildCount() - 1; childCount >= 0; childCount--) {
            ViewGroup viewGroup = this.f4497v;
            Objects.requireNonNull(this.f4494s);
            View childAt = viewGroup.getChildAt(childCount);
            if (i3 >= childAt.getLeft() && i3 < childAt.getRight() && i4 >= childAt.getTop() && i4 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean m(int i3, int i4, int i5, int i6) {
        float f4;
        float f5;
        float f6;
        float f7;
        int left = this.f4495t.getLeft();
        int top = this.f4495t.getTop();
        int i7 = i3 - left;
        int i8 = i4 - top;
        if (i7 == 0 && i8 == 0) {
            this.f4493r.abortAnimation();
            u(0);
            return false;
        }
        View view = this.f4495t;
        int iF = f(i5, (int) this.f4489n, (int) this.f4488m);
        int iF2 = f(i6, (int) this.f4489n, (int) this.f4488m);
        int iAbs = Math.abs(i7);
        int iAbs2 = Math.abs(i8);
        int iAbs3 = Math.abs(iF);
        int iAbs4 = Math.abs(iF2);
        int i9 = iAbs3 + iAbs4;
        int i10 = iAbs + iAbs2;
        if (iF != 0) {
            f4 = iAbs3;
            f5 = i9;
        } else {
            f4 = iAbs;
            f5 = i10;
        }
        float f8 = f4 / f5;
        if (iF2 != 0) {
            f6 = iAbs4;
            f7 = i9;
        } else {
            f6 = iAbs2;
            f7 = i10;
        }
        int iH = h(i7, iF, this.f4494s.c(view));
        this.f4493r.startScroll(left, top, i7, i8, (int) ((h(i8, iF2, this.f4494s.d(view)) * (f6 / f7)) + (iH * f8)));
        u(2);
        return true;
    }

    public boolean n(int i3) {
        return ((1 << i3) & this.f4486k) != 0;
    }

    public final boolean o(int i3) {
        if (n(i3)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i3 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public void p(MotionEvent motionEvent) {
        int i3;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f4487l == null) {
            this.f4487l = VelocityTracker.obtain();
        }
        this.f4487l.addMovement(motionEvent);
        int i4 = 0;
        if (actionMasked == 0) {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewL = l((int) x3, (int) y3);
            s(x3, y3, pointerId);
            y(viewL, pointerId);
            int i5 = this.f4483h[pointerId];
            int i6 = this.f4492q;
            if ((i5 & i6) != 0) {
                this.f4494s.f(i5 & i6, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f4476a == 1) {
                q();
            }
            a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f4476a != 1) {
                int pointerCount = motionEvent.getPointerCount();
                while (i4 < pointerCount) {
                    int pointerId2 = motionEvent.getPointerId(i4);
                    if (o(pointerId2)) {
                        float x4 = motionEvent.getX(i4);
                        float y4 = motionEvent.getY(i4);
                        float f4 = x4 - this.f4479d[pointerId2];
                        float f5 = y4 - this.f4480e[pointerId2];
                        r(f4, f5, pointerId2);
                        if (this.f4476a != 1) {
                            View viewL2 = l((int) x4, (int) y4);
                            if (d(viewL2, f4, f5) && y(viewL2, pointerId2)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    i4++;
                }
                t(motionEvent);
                return;
            }
            if (o(this.f4478c)) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f4478c);
                float x5 = motionEvent.getX(iFindPointerIndex);
                float y5 = motionEvent.getY(iFindPointerIndex);
                float[] fArr = this.f4481f;
                int i7 = this.f4478c;
                int i8 = (int) (x5 - fArr[i7]);
                int i9 = (int) (y5 - this.f4482g[i7]);
                int left = this.f4495t.getLeft() + i8;
                int top = this.f4495t.getTop() + i9;
                int left2 = this.f4495t.getLeft();
                int top2 = this.f4495t.getTop();
                if (i8 != 0) {
                    left = this.f4494s.a(this.f4495t, left, i8);
                    WeakHashMap<View, r> weakHashMap = o.f4062a;
                    this.f4495t.offsetLeftAndRight(left - left2);
                }
                int i10 = left;
                if (i9 != 0) {
                    top = this.f4494s.b(this.f4495t, top, i9);
                    WeakHashMap<View, r> weakHashMap2 = o.f4062a;
                    this.f4495t.offsetTopAndBottom(top - top2);
                }
                int i11 = top;
                if (i8 != 0 || i9 != 0) {
                    this.f4494s.i(this.f4495t, i10, i11, i10 - left2, i11 - top2);
                }
                t(motionEvent);
                return;
            }
            return;
        }
        if (actionMasked == 3) {
            if (this.f4476a == 1) {
                k(0.0f, 0.0f);
            }
            a();
            return;
        }
        if (actionMasked != 5) {
            if (actionMasked != 6) {
                return;
            }
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            if (this.f4476a == 1 && pointerId3 == this.f4478c) {
                int pointerCount2 = motionEvent.getPointerCount();
                while (true) {
                    if (i4 >= pointerCount2) {
                        i3 = -1;
                        break;
                    }
                    int pointerId4 = motionEvent.getPointerId(i4);
                    if (pointerId4 != this.f4478c) {
                        View viewL3 = l((int) motionEvent.getX(i4), (int) motionEvent.getY(i4));
                        View view = this.f4495t;
                        if (viewL3 == view && y(view, pointerId4)) {
                            i3 = this.f4478c;
                            break;
                        }
                    }
                    i4++;
                }
                if (i3 == -1) {
                    q();
                }
            }
            g(pointerId3);
            return;
        }
        int pointerId5 = motionEvent.getPointerId(actionIndex);
        float x6 = motionEvent.getX(actionIndex);
        float y6 = motionEvent.getY(actionIndex);
        s(x6, y6, pointerId5);
        if (this.f4476a == 0) {
            y(l((int) x6, (int) y6), pointerId5);
            int i12 = this.f4483h[pointerId5];
            int i13 = this.f4492q;
            if ((i12 & i13) != 0) {
                this.f4494s.f(i12 & i13, pointerId5);
                return;
            }
            return;
        }
        int i14 = (int) x6;
        int i15 = (int) y6;
        View view2 = this.f4495t;
        if (view2 != null && i14 >= view2.getLeft() && i14 < view2.getRight() && i15 >= view2.getTop() && i15 < view2.getBottom()) {
            i4 = 1;
        }
        if (i4 != 0) {
            y(this.f4495t, pointerId5);
        }
    }

    public final void q() {
        this.f4487l.computeCurrentVelocity(1000, this.f4488m);
        k(e(this.f4487l.getXVelocity(this.f4478c), this.f4489n, this.f4488m), e(this.f4487l.getYVelocity(this.f4478c), this.f4489n, this.f4488m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [o0.c$c] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void r(float f4, float f5, int i3) {
        int i4;
        boolean zC = c(f4, f5, i3, 1);
        ?? r3 = zC;
        if (c(f5, f4, i3, 4)) {
            r3 = (zC ? 1 : 0) | 4;
        }
        ?? r4 = r3;
        if (c(f4, f5, i3, 2)) {
            r4 = (r3 == true ? 1 : 0) | 2;
        }
        ?? r5 = r4;
        if (c(f5, f4, i3, 8)) {
            i4 = (r4 == true ? 1 : 0) | 8;
        }
        if (r5 == 0) {
            r5 = i4;
            return;
        }
        r5 = i4;
        int[] iArr = this.f4484i;
        iArr[i3] = (iArr[i3] | r5) == true ? 1 : 0;
        this.f4494s.e(r5, i3);
    }

    public final void s(float f4, float f5, int i3) {
        float[] fArr = this.f4479d;
        if (fArr == null || fArr.length <= i3) {
            int i4 = i3 + 1;
            float[] fArr2 = new float[i4];
            float[] fArr3 = new float[i4];
            float[] fArr4 = new float[i4];
            float[] fArr5 = new float[i4];
            int[] iArr = new int[i4];
            int[] iArr2 = new int[i4];
            int[] iArr3 = new int[i4];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f4480e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f4481f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f4482g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f4483h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f4484i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f4485j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f4479d = fArr2;
            this.f4480e = fArr3;
            this.f4481f = fArr4;
            this.f4482g = fArr5;
            this.f4483h = iArr;
            this.f4484i = iArr2;
            this.f4485j = iArr3;
        }
        float[] fArr9 = this.f4479d;
        this.f4481f[i3] = f4;
        fArr9[i3] = f4;
        float[] fArr10 = this.f4480e;
        this.f4482g[i3] = f5;
        fArr10[i3] = f5;
        int[] iArr7 = this.f4483h;
        int i5 = (int) f4;
        int i6 = (int) f5;
        int i7 = i5 < this.f4497v.getLeft() + this.f4490o ? 1 : 0;
        if (i6 < this.f4497v.getTop() + this.f4490o) {
            i7 |= 4;
        }
        if (i5 > this.f4497v.getRight() - this.f4490o) {
            i7 |= 2;
        }
        if (i6 > this.f4497v.getBottom() - this.f4490o) {
            i7 |= 8;
        }
        iArr7[i3] = i7;
        this.f4486k |= 1 << i3;
    }

    public final void t(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i3 = 0; i3 < pointerCount; i3++) {
            int pointerId = motionEvent.getPointerId(i3);
            if (o(pointerId)) {
                float x3 = motionEvent.getX(i3);
                float y3 = motionEvent.getY(i3);
                this.f4481f[pointerId] = x3;
                this.f4482g[pointerId] = y3;
            }
        }
    }

    public void u(int i3) {
        this.f4497v.removeCallbacks(this.f4498w);
        if (this.f4476a != i3) {
            this.f4476a = i3;
            this.f4494s.h(i3);
            if (this.f4476a == 0) {
                this.f4495t = null;
            }
        }
    }

    public boolean v(int i3, int i4) {
        if (this.f4496u) {
            return m(i3, i4, (int) this.f4487l.getXVelocity(this.f4478c), (int) this.f4487l.getYVelocity(this.f4478c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ff  */
    public boolean w(MotionEvent motionEvent) {
        boolean z3;
        View viewL;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f4487l == null) {
            this.f4487l = VelocityTracker.obtain();
        }
        this.f4487l.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                a();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    a();
                } else if (actionMasked == 5) {
                    int pointerId = motionEvent.getPointerId(actionIndex);
                    float x3 = motionEvent.getX(actionIndex);
                    float y3 = motionEvent.getY(actionIndex);
                    s(x3, y3, pointerId);
                    int i3 = this.f4476a;
                    if (i3 == 0) {
                        int i4 = this.f4483h[pointerId] & this.f4492q;
                        if (i4 != 0) {
                            this.f4494s.f(i4, pointerId);
                        }
                    } else if (i3 == 2 && (viewL = l((int) x3, (int) y3)) == this.f4495t) {
                        y(viewL, pointerId);
                    }
                } else if (actionMasked == 6) {
                    g(motionEvent.getPointerId(actionIndex));
                }
            } else if (this.f4479d != null && this.f4480e != null) {
                int pointerCount = motionEvent.getPointerCount();
                for (int i5 = 0; i5 < pointerCount; i5++) {
                    int pointerId2 = motionEvent.getPointerId(i5);
                    if (o(pointerId2)) {
                        float x4 = motionEvent.getX(i5);
                        float y4 = motionEvent.getY(i5);
                        float f4 = x4 - this.f4479d[pointerId2];
                        float f5 = y4 - this.f4480e[pointerId2];
                        View viewL2 = l((int) x4, (int) y4);
                        boolean z4 = viewL2 != null && d(viewL2, f4, f5);
                        if (!z4) {
                            r(f4, f5, pointerId2);
                            if (this.f4476a != 1) {
                                break;
                            }
                        } else {
                            int left = viewL2.getLeft();
                            int i6 = (int) f4;
                            int iA = this.f4494s.a(viewL2, left + i6, i6);
                            int top = viewL2.getTop();
                            int i7 = (int) f5;
                            int iB = this.f4494s.b(viewL2, top + i7, i7);
                            int iC = this.f4494s.c(viewL2);
                            int iD = this.f4494s.d(viewL2);
                            if ((iC == 0 || (iC > 0 && iA == left)) && (iD == 0 || (iD > 0 && iB == top))) {
                                break;
                            }
                            r(f4, f5, pointerId2);
                            if (this.f4476a != 1 || (z4 && y(viewL2, pointerId2))) {
                                break;
                            }
                        }
                    }
                }
                t(motionEvent);
            }
            z3 = false;
        } else {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            z3 = false;
            int pointerId3 = motionEvent.getPointerId(0);
            s(x5, y5, pointerId3);
            View viewL3 = l((int) x5, (int) y5);
            if (viewL3 == this.f4495t && this.f4476a == 2) {
                y(viewL3, pointerId3);
            }
            int i8 = this.f4483h[pointerId3] & this.f4492q;
            if (i8 != 0) {
                this.f4494s.f(i8, pointerId3);
            }
        }
        if (this.f4476a == 1) {
            return true;
        }
        return z3;
    }

    public boolean x(View view, int i3, int i4) {
        this.f4495t = view;
        this.f4478c = -1;
        boolean zM = m(i3, i4, 0, 0);
        if (!zM && this.f4476a == 0 && this.f4495t != null) {
            this.f4495t = null;
        }
        return zM;
    }

    public boolean y(View view, int i3) {
        if (view == this.f4495t && this.f4478c == i3) {
            return true;
        }
        if (view == null || !this.f4494s.k(view, i3)) {
            return false;
        }
        this.f4478c = i3;
        b(view, i3);
        return true;
    }
}

package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import e3.k0;
import e3.s;
import i0.j;
import i0.o;
import i0.r;
import java.util.Objects;
import java.util.WeakHashMap;
import xyz.aethersx2.android.SaveStateManagerActivity;

/* JADX INFO: loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements i0.f {
    public static final int[] M = {R.attr.enabled};
    public int A;
    public z0.d B;
    public Animation C;
    public Animation D;
    public Animation E;
    public Animation F;
    public boolean G;
    public int H;
    public g I;
    public Animation.AnimationListener J;
    public final Animation K;
    public final Animation L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f2253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f2254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2258i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j f2259j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i0.g f2260k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int[] f2261l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int[] f2262m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2263n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2264o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2265p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f2266q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f2267r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2268s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2269t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final DecelerateInterpolator f2270u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public z0.a f2271v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2272w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2273x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f2274y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f2275z;

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            h hVar;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f2255f) {
                swipeRefreshLayout.h();
                return;
            }
            swipeRefreshLayout.B.setAlpha(255);
            SwipeRefreshLayout.this.B.start();
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            if (swipeRefreshLayout2.G && (hVar = swipeRefreshLayout2.f2254e) != null) {
                s sVar = (s) hVar;
                switch (sVar.f3689a) {
                    case 1:
                        xyz.aethersx2.android.c cVar = (xyz.aethersx2.android.c) sVar.f3690b;
                        xyz.aethersx2.android.d dVar = cVar.X.f5043u;
                        cVar.j();
                        dVar.c(false);
                        cVar.Y.post(new k0(cVar));
                        break;
                    case 2:
                        xyz.aethersx2.android.e eVar = (xyz.aethersx2.android.e) sVar.f3690b;
                        xyz.aethersx2.android.d dVar2 = eVar.X.f5043u;
                        eVar.j();
                        dVar2.c(false);
                        eVar.Y.post(new k0(eVar));
                        break;
                    default:
                        SaveStateManagerActivity saveStateManagerActivity = (SaveStateManagerActivity) sVar.f3690b;
                        int i3 = SaveStateManagerActivity.f5056s;
                        saveStateManagerActivity.u();
                        break;
                }
            }
            SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
            swipeRefreshLayout3.f2265p = swipeRefreshLayout3.f2271v.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public class b extends Animation {
        public b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f4, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f4);
        }
    }

    public class c extends Animation {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f2278d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f2279e;

        public c(int i3, int i4) {
            this.f2278d = i3;
            this.f2279e = i4;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f4, Transformation transformation) {
            z0.d dVar = SwipeRefreshLayout.this.B;
            int i3 = this.f2278d;
            dVar.setAlpha((int) (((this.f2279e - i3) * f4) + i3));
        }
    }

    public class d implements Animation.AnimationListener {
        public d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            Objects.requireNonNull(SwipeRefreshLayout.this);
            SwipeRefreshLayout.this.l(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public class e extends Animation {
        public e() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f4, Transformation transformation) {
            Objects.requireNonNull(SwipeRefreshLayout.this);
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int iAbs = swipeRefreshLayout.f2275z - Math.abs(swipeRefreshLayout.f2274y);
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            int i3 = swipeRefreshLayout2.f2273x;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((i3 + ((int) ((iAbs - i3) * f4))) - swipeRefreshLayout2.f2271v.getTop());
            z0.d dVar = SwipeRefreshLayout.this.B;
            float f5 = 1.0f - f4;
            z0.d.a aVar = dVar.f5294d;
            if (f5 != aVar.f5315p) {
                aVar.f5315p = f5;
            }
            dVar.invalidateSelf();
        }
    }

    public class f extends Animation {
        public f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f4, Transformation transformation) {
            SwipeRefreshLayout.this.f(f4);
        }
    }

    public interface g {
        boolean a(SwipeRefreshLayout swipeRefreshLayout, View view);
    }

    public interface h {
    }

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2255f = false;
        this.f2257h = -1.0f;
        this.f2261l = new int[2];
        this.f2262m = new int[2];
        this.f2269t = -1;
        this.f2272w = -1;
        this.J = new a();
        this.K = new e();
        this.L = new f();
        this.f2256g = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f2264o = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f2270u = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.H = (int) (displayMetrics.density * 40.0f);
        this.f2271v = new z0.a(getContext(), -328966);
        z0.d dVar = new z0.d(getContext());
        this.B = dVar;
        dVar.c(1);
        this.f2271v.setImageDrawable(this.B);
        this.f2271v.setVisibility(8);
        addView(this.f2271v);
        setChildrenDrawingOrderEnabled(true);
        int i3 = (int) (displayMetrics.density * 64.0f);
        this.f2275z = i3;
        this.f2257h = i3;
        this.f2259j = new j();
        this.f2260k = new i0.g(this);
        setNestedScrollingEnabled(true);
        int i4 = -this.H;
        this.f2265p = i4;
        this.f2274y = i4;
        f(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, M);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setColorViewAlpha(int i3) {
        this.f2271v.getBackground().setAlpha(i3);
        z0.d dVar = this.B;
        dVar.f5294d.f5319t = i3;
        dVar.invalidateSelf();
    }

    public boolean a() {
        g gVar = this.I;
        if (gVar != null) {
            return gVar.a(this, this.f2253d);
        }
        View view = this.f2253d;
        return view instanceof ListView ? ((ListView) view).canScrollList(-1) : view.canScrollVertically(-1);
    }

    public final void b() {
        if (this.f2253d == null) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (!childAt.equals(this.f2271v)) {
                    this.f2253d = childAt;
                    return;
                }
            }
        }
    }

    public final void c(float f4) {
        if (f4 > this.f2257h) {
            i(true, true);
            return;
        }
        this.f2255f = false;
        z0.d dVar = this.B;
        z0.d.a aVar = dVar.f5294d;
        aVar.f5304e = 0.0f;
        aVar.f5305f = 0.0f;
        dVar.invalidateSelf();
        d dVar2 = new d();
        this.f2273x = this.f2265p;
        this.L.reset();
        this.L.setDuration(200L);
        this.L.setInterpolator(this.f2270u);
        z0.a aVar2 = this.f2271v;
        aVar2.f5285d = dVar2;
        aVar2.clearAnimation();
        this.f2271v.startAnimation(this.L);
        z0.d dVar3 = this.B;
        z0.d.a aVar3 = dVar3.f5294d;
        if (aVar3.f5313n) {
            aVar3.f5313n = false;
        }
        dVar3.invalidateSelf();
    }

    public final boolean d(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f4, float f5, boolean z3) {
        return this.f2260k.a(f4, f5, z3);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f4, float f5) {
        return this.f2260k.b(f4, f5);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i3, int i4, int[] iArr, int[] iArr2) {
        return this.f2260k.c(i3, i4, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i3, int i4, int i5, int i6, int[] iArr) {
        return this.f2260k.e(i3, i4, i5, i6, iArr);
    }

    public final void e(float f4) {
        z0.d dVar = this.B;
        z0.d.a aVar = dVar.f5294d;
        if (!aVar.f5313n) {
            aVar.f5313n = true;
        }
        dVar.invalidateSelf();
        float fMin = Math.min(1.0f, Math.abs(f4 / this.f2257h));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f4) - this.f2257h;
        int i3 = this.A;
        if (i3 <= 0) {
            i3 = this.f2275z;
        }
        float f5 = i3;
        double dMax = Math.max(0.0f, Math.min(fAbs, f5 * 2.0f) / f5) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i4 = this.f2274y + ((int) ((f5 * fMin) + (f5 * fPow * 2.0f)));
        if (this.f2271v.getVisibility() != 0) {
            this.f2271v.setVisibility(0);
        }
        this.f2271v.setScaleX(1.0f);
        this.f2271v.setScaleY(1.0f);
        if (f4 < this.f2257h) {
            if (this.B.f5294d.f5319t > 76 && !d(this.E)) {
                this.E = j(this.B.f5294d.f5319t, 76);
            }
        } else if (this.B.f5294d.f5319t < 255 && !d(this.F)) {
            this.F = j(this.B.f5294d.f5319t, 255);
        }
        z0.d dVar2 = this.B;
        float fMin2 = Math.min(0.8f, fMax * 0.8f);
        z0.d.a aVar2 = dVar2.f5294d;
        aVar2.f5304e = 0.0f;
        aVar2.f5305f = fMin2;
        dVar2.invalidateSelf();
        z0.d dVar3 = this.B;
        float fMin3 = Math.min(1.0f, fMax);
        z0.d.a aVar3 = dVar3.f5294d;
        if (fMin3 != aVar3.f5315p) {
            aVar3.f5315p = fMin3;
        }
        dVar3.invalidateSelf();
        z0.d dVar4 = this.B;
        dVar4.f5294d.f5306g = ((fPow * 2.0f) + ((fMax * 0.4f) - 0.25f)) * 0.5f;
        dVar4.invalidateSelf();
        setTargetOffsetTopAndBottom(i4 - this.f2265p);
    }

    public void f(float f4) {
        int i3 = this.f2273x;
        setTargetOffsetTopAndBottom((i3 + ((int) ((this.f2274y - i3) * f4))) - this.f2271v.getTop());
    }

    public final void g(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f2269t) {
            this.f2269t = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i3, int i4) {
        int i5 = this.f2272w;
        if (i5 < 0) {
            return i4;
        }
        if (i4 == i3 - 1) {
            return i5;
        }
        return i4 >= i5 ? i4 + 1 : i4;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f2259j.a();
    }

    public int getProgressCircleDiameter() {
        return this.H;
    }

    public int getProgressViewEndOffset() {
        return this.f2275z;
    }

    public int getProgressViewStartOffset() {
        return this.f2274y;
    }

    public void h() {
        this.f2271v.clearAnimation();
        this.B.stop();
        this.f2271v.setVisibility(8);
        setColorViewAlpha(255);
        setTargetOffsetTopAndBottom(this.f2274y - this.f2265p);
        this.f2265p = this.f2271v.getTop();
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f2260k.h(0);
    }

    public final void i(boolean z3, boolean z4) {
        if (this.f2255f != z3) {
            this.G = z4;
            b();
            this.f2255f = z3;
            if (!z3) {
                l(this.J);
                return;
            }
            int i3 = this.f2265p;
            Animation.AnimationListener animationListener = this.J;
            this.f2273x = i3;
            this.K.reset();
            this.K.setDuration(200L);
            this.K.setInterpolator(this.f2270u);
            if (animationListener != null) {
                this.f2271v.f5285d = animationListener;
            }
            this.f2271v.clearAnimation();
            this.f2271v.startAnimation(this.K);
        }
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f2260k.f4055d;
    }

    public final Animation j(int i3, int i4) {
        c cVar = new c(i3, i4);
        cVar.setDuration(300L);
        z0.a aVar = this.f2271v;
        aVar.f5285d = null;
        aVar.clearAnimation();
        this.f2271v.startAnimation(cVar);
        return cVar;
    }

    public final void k(float f4) {
        float f5 = this.f2267r;
        float f6 = f4 - f5;
        int i3 = this.f2256g;
        if (f6 <= i3 || this.f2268s) {
            return;
        }
        this.f2266q = f5 + i3;
        this.f2268s = true;
        this.B.setAlpha(76);
    }

    public void l(Animation.AnimationListener animationListener) {
        b bVar = new b();
        this.D = bVar;
        bVar.setDuration(150L);
        z0.a aVar = this.f2271v;
        aVar.f5285d = animationListener;
        aVar.clearAnimation();
        this.f2271v.startAnimation(this.D);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        b();
        int actionMasked = motionEvent.getActionMasked();
        if (!isEnabled() || a() || this.f2255f || this.f2263n) {
            return false;
        }
        if (actionMasked == 0) {
            setTargetOffsetTopAndBottom(this.f2274y - this.f2271v.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f2269t = pointerId;
            this.f2268s = false;
            int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex < 0) {
                return false;
            }
            this.f2267r = motionEvent.getY(iFindPointerIndex);
        } else if (actionMasked == 1) {
            this.f2268s = false;
            this.f2269t = -1;
        } else if (actionMasked == 2) {
            int i3 = this.f2269t;
            if (i3 == -1) {
                Log.e("SwipeRefreshLayout", "Got ACTION_MOVE event but don't have an active pointer id.");
                return false;
            }
            int iFindPointerIndex2 = motionEvent.findPointerIndex(i3);
            if (iFindPointerIndex2 < 0) {
                return false;
            }
            k(motionEvent.getY(iFindPointerIndex2));
        } else if (actionMasked == 3) {
            this.f2268s = false;
            this.f2269t = -1;
        } else if (actionMasked == 6) {
            g(motionEvent);
        }
        return this.f2268s;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f2253d == null) {
            b();
        }
        View view = this.f2253d;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f2271v.getMeasuredWidth();
        int measuredHeight2 = this.f2271v.getMeasuredHeight();
        int i7 = measuredWidth / 2;
        int i8 = measuredWidth2 / 2;
        int i9 = this.f2265p;
        this.f2271v.layout(i7 - i8, i9, i7 + i8, measuredHeight2 + i9);
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (this.f2253d == null) {
            b();
        }
        View view = this.f2253d;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.f2271v.measure(View.MeasureSpec.makeMeasureSpec(this.H, 1073741824), View.MeasureSpec.makeMeasureSpec(this.H, 1073741824));
        this.f2272w = -1;
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            if (getChildAt(i5) == this.f2271v) {
                this.f2272w = i5;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f4, float f5, boolean z3) {
        return dispatchNestedFling(f4, f5, z3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f4, float f5) {
        return dispatchNestedPreFling(f4, f5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i3, int i4, int[] iArr) {
        if (i4 > 0) {
            float f4 = this.f2258i;
            if (f4 > 0.0f) {
                float f5 = i4;
                if (f5 > f4) {
                    iArr[1] = i4 - ((int) f4);
                    this.f2258i = 0.0f;
                } else {
                    this.f2258i = f4 - f5;
                    iArr[1] = i4;
                }
                e(this.f2258i);
            }
        }
        int[] iArr2 = this.f2261l;
        if (dispatchNestedPreScroll(i3 - iArr[0], i4 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i3, int i4, int i5, int i6) {
        dispatchNestedScroll(i3, i4, i5, i6, this.f2262m);
        int i7 = i6 + this.f2262m[1];
        if (i7 >= 0 || a()) {
            return;
        }
        float fAbs = this.f2258i + Math.abs(i7);
        this.f2258i = fAbs;
        e(fAbs);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i3) {
        this.f2259j.f4057a = i3;
        startNestedScroll(i3 & 2);
        this.f2258i = 0.0f;
        this.f2263n = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i3) {
        return (!isEnabled() || this.f2255f || (i3 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f2259j.b(0);
        this.f2263n = false;
        float f4 = this.f2258i;
        if (f4 > 0.0f) {
            c(f4);
            this.f2258i = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (!isEnabled() || a() || this.f2255f || this.f2263n) {
            return false;
        }
        if (actionMasked == 0) {
            this.f2269t = motionEvent.getPointerId(0);
            this.f2268s = false;
        } else {
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f2269t);
                if (iFindPointerIndex < 0) {
                    Log.e("SwipeRefreshLayout", "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f2268s) {
                    float y3 = (motionEvent.getY(iFindPointerIndex) - this.f2266q) * 0.5f;
                    this.f2268s = false;
                    c(y3);
                }
                this.f2269t = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f2269t);
                if (iFindPointerIndex2 < 0) {
                    Log.e("SwipeRefreshLayout", "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y4 = motionEvent.getY(iFindPointerIndex2);
                k(y4);
                if (this.f2268s) {
                    float f4 = (y4 - this.f2266q) * 0.5f;
                    if (f4 <= 0.0f) {
                        return false;
                    }
                    e(f4);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        Log.e("SwipeRefreshLayout", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.f2269t = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    g(motionEvent);
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z3) {
        View view = this.f2253d;
        if (view != null) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            if (!view.isNestedScrollingEnabled()) {
                return;
            }
        }
        super.requestDisallowInterceptTouchEvent(z3);
    }

    public void setAnimationProgress(float f4) {
        this.f2271v.setScaleX(f4);
        this.f2271v.setScaleY(f4);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        b();
        z0.d dVar = this.B;
        z0.d.a aVar = dVar.f5294d;
        aVar.f5308i = iArr;
        aVar.a(0);
        dVar.f5294d.a(0);
        dVar.invalidateSelf();
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            Object obj = z.a.f5284a;
            iArr2[i3] = context.getColor(i4);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i3) {
        this.f2257h = i3;
    }

    @Override // android.view.View
    public void setEnabled(boolean z3) {
        super.setEnabled(z3);
        if (z3) {
            return;
        }
        h();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z3) {
        i0.g gVar = this.f2260k;
        if (gVar.f4055d) {
            View view = gVar.f4054c;
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            view.stopNestedScroll();
        }
        gVar.f4055d = z3;
    }

    public void setOnChildScrollUpCallback(g gVar) {
        this.I = gVar;
    }

    public void setOnRefreshListener(h hVar) {
        this.f2254e = hVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i3) {
        setProgressBackgroundColorSchemeResource(i3);
    }

    public void setProgressBackgroundColorSchemeColor(int i3) {
        this.f2271v.setBackgroundColor(i3);
    }

    public void setProgressBackgroundColorSchemeResource(int i3) {
        Context context = getContext();
        Object obj = z.a.f5284a;
        setProgressBackgroundColorSchemeColor(context.getColor(i3));
    }

    public void setRefreshing(boolean z3) {
        if (!z3 || this.f2255f == z3) {
            i(z3, false);
            return;
        }
        this.f2255f = z3;
        setTargetOffsetTopAndBottom((this.f2275z + this.f2274y) - this.f2265p);
        this.G = false;
        Animation.AnimationListener animationListener = this.J;
        this.f2271v.setVisibility(0);
        this.B.setAlpha(255);
        z0.e eVar = new z0.e(this);
        this.C = eVar;
        eVar.setDuration(this.f2264o);
        if (animationListener != null) {
            this.f2271v.f5285d = animationListener;
        }
        this.f2271v.clearAnimation();
        this.f2271v.startAnimation(this.C);
    }

    public void setSize(int i3) {
        if (i3 == 0 || i3 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i3 == 0) {
                this.H = (int) (displayMetrics.density * 56.0f);
            } else {
                this.H = (int) (displayMetrics.density * 40.0f);
            }
            this.f2271v.setImageDrawable(null);
            this.B.c(i3);
            this.f2271v.setImageDrawable(this.B);
        }
    }

    public void setSlingshotDistance(int i3) {
        this.A = i3;
    }

    public void setTargetOffsetTopAndBottom(int i3) {
        this.f2271v.bringToFront();
        z0.a aVar = this.f2271v;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        aVar.offsetTopAndBottom(i3);
        this.f2265p = this.f2271v.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i3) {
        return this.f2260k.i(i3, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f2260k.j(0);
    }
}

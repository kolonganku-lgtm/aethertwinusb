package b2;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import b2.c;
import i0.r;
import java.util.Arrays;
import java.util.Objects;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;
import z1.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<S extends b2.c> extends ProgressBar {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public S f2489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b2.a f2494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2495j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2496k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Runnable f2497l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Runnable f2498m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final c1.a f2499n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final c1.a f2500o;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = b.this;
            if (bVar.f2493h > 0) {
                SystemClock.uptimeMillis();
            }
            bVar.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: b2.b$b, reason: collision with other inner class name */
    public class RunnableC0029b implements Runnable {
        public RunnableC0029b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = b.this;
            boolean z3 = false;
            ((g) bVar.getCurrentDrawable()).h(false, false, true);
            if ((bVar.getProgressDrawable() == null || !bVar.getProgressDrawable().isVisible()) && (bVar.getIndeterminateDrawable() == null || !bVar.getIndeterminateDrawable().isVisible())) {
                z3 = true;
            }
            if (z3) {
                bVar.setVisibility(4);
            }
            Objects.requireNonNull(b.this);
        }
    }

    public class c extends c1.a {
        public c() {
        }

        @Override // c1.a
        public void a(Drawable drawable) {
            b.this.setIndeterminate(false);
            b.this.b(0, false);
            b bVar = b.this;
            bVar.b(bVar.f2490e, bVar.f2491f);
        }
    }

    public class d extends c1.a {
        public d() {
        }

        @Override // c1.a
        public void a(Drawable drawable) {
            b bVar = b.this;
            if (bVar.f2495j) {
                return;
            }
            bVar.setVisibility(bVar.f2496k);
        }
    }

    public b(Context context, AttributeSet attributeSet, int i3, int i4) {
        super(l2.a.a(context, attributeSet, i3, R.style.Widget_MaterialComponents_ProgressIndicator), attributeSet, i3);
        this.f2495j = false;
        this.f2496k = 4;
        this.f2497l = new a();
        this.f2498m = new RunnableC0029b();
        this.f2499n = new c();
        this.f2500o = new d();
        Context context2 = getContext();
        this.f2489d = new o(context2, attributeSet);
        int[] iArr = h1.a.f3933d;
        p.a(context2, attributeSet, i3, i4);
        p.b(context2, attributeSet, iArr, i3, i4, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i3, i4);
        typedArrayObtainStyledAttributes.getInt(5, -1);
        this.f2493h = Math.min(typedArrayObtainStyledAttributes.getInt(3, -1), 1000);
        typedArrayObtainStyledAttributes.recycle();
        this.f2494i = new b2.a();
        this.f2492g = true;
    }

    private h<S> getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().f2532o;
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().f2512o;
    }

    public void a(boolean z3) {
        if (this.f2492g) {
            ((g) getCurrentDrawable()).h(c(), false, z3);
        }
    }

    public void b(int i3, boolean z3) {
        if (!isIndeterminate()) {
            super.setProgress(i3);
            if (getProgressDrawable() == null || z3) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.f2490e = i3;
            this.f2491f = z3;
            this.f2495j = true;
            if (!getIndeterminateDrawable().isVisible() || this.f2494i.a(getContext().getContentResolver()) == 0.0f) {
                this.f2499n.a(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().f2533p.h();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    public boolean c() {
        boolean z3;
        WeakHashMap<View, r> weakHashMap = i0.o.f4062a;
        if (isAttachedToWindow() && getWindowVisibility() == 0) {
            View view = this;
            while (true) {
                if (view.getVisibility() == 0) {
                    Object parent = view.getParent();
                    if (parent == null) {
                        if (getWindowVisibility() == 0) {
                        }
                        if (z3) {
                            return true;
                        }
                    } else if (parent instanceof View) {
                        view = (View) parent;
                    }
                    z3 = true;
                    if (z3) {
                        return true;
                    }
                }
                z3 = false;
                if (z3) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f2489d.f2510f;
    }

    public int[] getIndicatorColor() {
        return this.f2489d.f2507c;
    }

    public int getShowAnimationBehavior() {
        return this.f2489d.f2509e;
    }

    public int getTrackColor() {
        return this.f2489d.f2508d;
    }

    public int getTrackCornerRadius() {
        return this.f2489d.f2506b;
    }

    public int getTrackThickness() {
        return this.f2489d.f2505a;
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f2533p.g(this.f2499n);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().g(this.f2500o);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().g(this.f2500o);
        }
        if (c()) {
            if (this.f2493h > 0) {
                SystemClock.uptimeMillis();
            }
            setVisibility(0);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f2498m);
        removeCallbacks(this.f2497l);
        ((g) getCurrentDrawable()).d();
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().j(this.f2500o);
            getIndeterminateDrawable().f2533p.j();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().j(this.f2500o);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        int iSave = canvas.save();
        if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
            canvas.translate(getPaddingLeft(), getPaddingTop());
        }
        if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
            canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
        }
        getCurrentDrawable().draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        h<S> currentDrawingDelegate = getCurrentDrawingDelegate();
        if (currentDrawingDelegate == null) {
            return;
        }
        int iC = currentDrawingDelegate.c();
        setMeasuredDimension(getMeasuredWidth(), iC < 0 ? getMeasuredHeight() : iC + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        a(i3 == 0);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
        a(false);
    }

    public void setAnimatorDurationScaleProvider(b2.a aVar) {
        this.f2494i = aVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f2522f = aVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f2522f = aVar;
        }
    }

    public void setHideAnimationBehavior(int i3) {
        this.f2489d.f2510f = i3;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z3) {
        if (z3 == isIndeterminate()) {
            return;
        }
        if (c() && z3) {
            throw new IllegalStateException("Cannot switch to indeterminate mode while the progress indicator is visible.");
        }
        g gVar = (g) getCurrentDrawable();
        if (gVar != null) {
            gVar.d();
        }
        super.setIndeterminate(z3);
        g gVar2 = (g) getCurrentDrawable();
        if (gVar2 != null) {
            gVar2.h(c(), false, false);
        }
        this.f2495j = false;
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof i)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((g) drawable).d();
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{u0.a.c(getContext(), R.attr.colorPrimary, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f2489d.f2507c = iArr;
        getIndeterminateDrawable().f2533p.f();
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i3) {
        if (isIndeterminate()) {
            return;
        }
        b(i3, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof b2.d)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            b2.d dVar = (b2.d) drawable;
            dVar.d();
            super.setProgressDrawable(dVar);
            dVar.setLevel((int) ((getProgress() / getMax()) * 10000.0f));
        }
    }

    public void setShowAnimationBehavior(int i3) {
        this.f2489d.f2509e = i3;
        invalidate();
    }

    public void setTrackColor(int i3) {
        S s3 = this.f2489d;
        if (s3.f2508d != i3) {
            s3.f2508d = i3;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i3) {
        S s3 = this.f2489d;
        if (s3.f2506b != i3) {
            s3.f2506b = Math.min(i3, s3.f2505a / 2);
        }
    }

    public void setTrackThickness(int i3) {
        S s3 = this.f2489d;
        if (s3.f2505a != i3) {
            s3.f2505a = i3;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i3) {
        if (i3 != 0 && i3 != 4 && i3 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.f2496k = i3;
    }

    @Override // android.widget.ProgressBar
    public i<S> getIndeterminateDrawable() {
        return (i) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    public b2.d<S> getProgressDrawable() {
        return (b2.d) super.getProgressDrawable();
    }
}

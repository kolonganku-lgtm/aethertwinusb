package b2;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import java.util.Arrays;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final class n extends j.b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f2546l = {533, 567, 850, 750};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f2547m = {1267, 1000, 333, 0};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Property<n, Float> f2548n = new a(Float.class, "animationFraction");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObjectAnimator f2549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Interpolator[] f2550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f2551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2552g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2553h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2554i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2555j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c1.a f2556k;

    public static class a extends Property<n, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(n nVar) {
            return Float.valueOf(nVar.f2554i);
        }

        @Override // android.util.Property
        public void set(n nVar, Float f4) {
            n nVar2 = nVar;
            float fFloatValue = f4.floatValue();
            nVar2.f2554i = fFloatValue;
            int i3 = (int) (fFloatValue * 1800.0f);
            for (int i4 = 0; i4 < 4; i4++) {
                ((float[]) nVar2.f4145b)[i4] = Math.max(0.0f, Math.min(1.0f, nVar2.f2550e[i4].getInterpolation((i3 - n.f2547m[i4]) / n.f2546l[i4])));
            }
            if (nVar2.f2553h) {
                Arrays.fill((int[]) nVar2.f4146c, u0.a.a(nVar2.f2551f.f2507c[nVar2.f2552g], ((i) nVar2.f4144a).f2529m));
                nVar2.f2553h = false;
            }
            ((i) nVar2.f4144a).invalidateSelf();
        }
    }

    public n(Context context, o oVar) {
        super(2);
        this.f2552g = 0;
        this.f2556k = null;
        this.f2551f = oVar;
        this.f2550e = new Interpolator[]{AnimationUtils.loadInterpolator(context, R.animator.linear_indeterminate_line1_head_interpolator), AnimationUtils.loadInterpolator(context, R.animator.linear_indeterminate_line1_tail_interpolator), AnimationUtils.loadInterpolator(context, R.animator.linear_indeterminate_line2_head_interpolator), AnimationUtils.loadInterpolator(context, R.animator.linear_indeterminate_line2_tail_interpolator)};
    }

    @Override // j.b
    public void c() {
        ObjectAnimator objectAnimator = this.f2549d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // j.b
    public void f() {
        k();
    }

    @Override // j.b
    public void g(c1.a aVar) {
        this.f2556k = aVar;
    }

    @Override // j.b
    public void h() {
        if (((i) this.f4144a).isVisible()) {
            this.f2555j = true;
            this.f2549d.setRepeatCount(0);
        } else {
            ObjectAnimator objectAnimator = this.f2549d;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
        }
    }

    @Override // j.b
    public void i() {
        if (this.f2549d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f2548n, 0.0f, 1.0f);
            this.f2549d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.f2549d.setInterpolator(null);
            this.f2549d.setRepeatCount(-1);
            this.f2549d.addListener(new m(this));
        }
        k();
        this.f2549d.start();
    }

    @Override // j.b
    public void j() {
        this.f2556k = null;
    }

    public void k() {
        this.f2552g = 0;
        int iA = u0.a.a(this.f2551f.f2507c[0], ((i) this.f4144a).f2529m);
        Object obj = this.f4146c;
        ((int[]) obj)[0] = iA;
        ((int[]) obj)[1] = iA;
    }
}

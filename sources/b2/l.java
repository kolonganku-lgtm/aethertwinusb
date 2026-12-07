package b2;

import android.animation.ObjectAnimator;
import android.util.Property;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class l extends j.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Property<l, Float> f2538j = new a(Float.class, "animationFraction");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObjectAnimator f2539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t0.b f2540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f2541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2544i;

    public static class a extends Property<l, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(l lVar) {
            return Float.valueOf(lVar.f2544i);
        }

        @Override // android.util.Property
        public void set(l lVar, Float f4) {
            l lVar2 = lVar;
            float fFloatValue = f4.floatValue();
            lVar2.f2544i = fFloatValue;
            float[] fArr = (float[]) lVar2.f4145b;
            fArr[0] = 0.0f;
            float f5 = (((int) (fFloatValue * 333.0f)) - 0) / 667;
            float interpolation = lVar2.f2540e.getInterpolation(f5);
            fArr[2] = interpolation;
            fArr[1] = interpolation;
            float[] fArr2 = (float[]) lVar2.f4145b;
            float interpolation2 = lVar2.f2540e.getInterpolation(f5 + 0.49925038f);
            fArr2[4] = interpolation2;
            fArr2[3] = interpolation2;
            float[] fArr3 = (float[]) lVar2.f4145b;
            fArr3[5] = 1.0f;
            if (lVar2.f2543h && fArr3[3] < 1.0f) {
                int[] iArr = (int[]) lVar2.f4146c;
                iArr[2] = iArr[1];
                iArr[1] = iArr[0];
                iArr[0] = u0.a.a(lVar2.f2541f.f2507c[lVar2.f2542g], ((i) lVar2.f4144a).f2529m);
                lVar2.f2543h = false;
            }
            ((i) lVar2.f4144a).invalidateSelf();
        }
    }

    public l(o oVar) {
        super(3);
        this.f2542g = 1;
        this.f2541f = oVar;
        this.f2540e = new t0.b();
    }

    @Override // j.b
    public void c() {
        ObjectAnimator objectAnimator = this.f2539d;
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
    }

    @Override // j.b
    public void h() {
    }

    @Override // j.b
    public void i() {
        if (this.f2539d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f2538j, 0.0f, 1.0f);
            this.f2539d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.f2539d.setInterpolator(null);
            this.f2539d.setRepeatCount(-1);
            this.f2539d.addListener(new k(this));
        }
        k();
        this.f2539d.start();
    }

    @Override // j.b
    public void j() {
    }

    public void k() {
        this.f2543h = true;
        this.f2542g = 1;
        Arrays.fill((int[]) this.f4146c, u0.a.a(this.f2541f.f2507c[0], ((i) this.f4144a).f2529m));
    }
}

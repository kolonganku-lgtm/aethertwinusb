package t0;

import android.view.animation.Interpolator;
import s.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f4852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4853b;

    public d(float[] fArr) {
        this.f4852a = fArr;
        this.f4853b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f4) {
        if (f4 >= 1.0f) {
            return 1.0f;
        }
        if (f4 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f4852a;
        int iMin = Math.min((int) ((fArr.length - 1) * f4), fArr.length - 2);
        float f5 = this.f4853b;
        float f6 = (f4 - (iMin * f5)) / f5;
        float[] fArr2 = this.f4852a;
        return e.a(fArr2[iMin + 1], fArr2[iMin], f6, fArr2[iMin]);
    }
}

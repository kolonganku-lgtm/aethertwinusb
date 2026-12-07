package z0;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.a f5287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f5288b;

    public b(d dVar, d.a aVar) {
        this.f5288b = dVar;
        this.f5287a = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f5288b.d(fFloatValue, this.f5287a);
        this.f5288b.a(fFloatValue, this.f5287a, false);
        this.f5288b.invalidateSelf();
    }
}

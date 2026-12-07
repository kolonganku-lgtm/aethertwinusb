package k2;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public class g implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.b f4251a;

    public g(com.google.android.material.textfield.b bVar) {
        this.f4251a = bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f4251a.f4258c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}

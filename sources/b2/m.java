package b2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public class m extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f2545a;

    public m(n nVar) {
        this.f2545a = nVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        n nVar = this.f2545a;
        if (nVar.f2555j) {
            nVar.f2549d.setRepeatCount(-1);
            n nVar2 = this.f2545a;
            nVar2.f2556k.a((i) nVar2.f4144a);
            this.f2545a.f2555j = false;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        n nVar = this.f2545a;
        nVar.f2552g = (nVar.f2552g + 1) % nVar.f2551f.f2507c.length;
        nVar.f2553h = true;
    }
}

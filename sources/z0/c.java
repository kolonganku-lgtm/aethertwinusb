package z0;

import android.animation.Animator;

/* JADX INFO: loaded from: classes.dex */
public class c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.a f5289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f5290b;

    public c(d dVar, d.a aVar) {
        this.f5290b = dVar;
        this.f5289a = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        this.f5290b.a(1.0f, this.f5289a, true);
        d.a aVar = this.f5289a;
        aVar.f5310k = aVar.f5304e;
        aVar.f5311l = aVar.f5305f;
        aVar.f5312m = aVar.f5306g;
        aVar.a((aVar.f5309j + 1) % aVar.f5308i.length);
        d dVar = this.f5290b;
        if (!dVar.f5299i) {
            dVar.f5298h += 1.0f;
            return;
        }
        dVar.f5299i = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        this.f5289a.b(false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f5290b.f5298h = 0.0f;
    }
}

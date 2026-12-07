package k2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public class j extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.b f4255a;

    public j(com.google.android.material.textfield.b bVar) {
        this.f4255a = bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        com.google.android.material.textfield.b bVar = this.f4255a;
        bVar.f4258c.setChecked(bVar.f3193j);
        this.f4255a.f3199p.start();
    }
}

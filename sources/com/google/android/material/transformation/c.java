package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import s1.d;

/* JADX INFO: loaded from: classes.dex */
public class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f3281a;

    public c(FabTransformationBehavior fabTransformationBehavior, d dVar) {
        this.f3281a = dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        d.e revealInfo = this.f3281a.getRevealInfo();
        revealInfo.f4826c = Float.MAX_VALUE;
        this.f3281a.setRevealInfo(revealInfo);
    }
}

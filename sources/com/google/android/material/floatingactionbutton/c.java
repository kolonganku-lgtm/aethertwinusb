package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f2979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d.f f2980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f2981c;

    public c(d dVar, boolean z3, d.f fVar) {
        this.f2981c = dVar;
        this.f2979a = z3;
        this.f2980b = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        d dVar = this.f2981c;
        dVar.f3002u = 0;
        dVar.f2996o = null;
        d.f fVar = this.f2980b;
        if (fVar != null) {
            a aVar = (a) fVar;
            aVar.f2973a.b(aVar.f2974b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f2981c.f3006y.b(0, this.f2979a);
        d dVar = this.f2981c;
        dVar.f3002u = 2;
        dVar.f2996o = animator;
    }
}

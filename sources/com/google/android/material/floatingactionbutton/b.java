package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d.f f2977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f2978d;

    public b(d dVar, boolean z3, d.f fVar) {
        this.f2978d = dVar;
        this.f2976b = z3;
        this.f2977c = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f2975a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        d dVar = this.f2978d;
        dVar.f3002u = 0;
        dVar.f2996o = null;
        if (this.f2975a) {
            return;
        }
        FloatingActionButton floatingActionButton = dVar.f3006y;
        boolean z3 = this.f2976b;
        floatingActionButton.b(z3 ? 8 : 4, z3);
        d.f fVar = this.f2977c;
        if (fVar != null) {
            a aVar = (a) fVar;
            aVar.f2973a.a(aVar.f2974b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f2978d.f3006y.b(0, this.f2976b);
        d dVar = this.f2978d;
        dVar.f3002u = 1;
        dVar.f2996o = animator;
        this.f2975a = false;
    }
}

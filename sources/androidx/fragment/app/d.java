package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f1296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0.d f1297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c.b f1298e;

    public d(c cVar, ViewGroup viewGroup, View view, boolean z3, x0.d dVar, c.b bVar) {
        this.f1294a = viewGroup;
        this.f1295b = view;
        this.f1296c = z3;
        this.f1297d = dVar;
        this.f1298e = bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1294a.endViewTransition(this.f1295b);
        if (this.f1296c) {
            this.f1297d.f1546a.a(this.f1295b);
        }
        this.f1298e.a();
    }
}

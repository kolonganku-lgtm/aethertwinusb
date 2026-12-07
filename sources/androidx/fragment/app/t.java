package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class t extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f1515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0.a f1516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0.a f1517e;

    public t(ViewGroup viewGroup, View view, n nVar, q0.a aVar, e0.a aVar2) {
        this.f1513a = viewGroup;
        this.f1514b = view;
        this.f1515c = nVar;
        this.f1516d = aVar;
        this.f1517e = aVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1513a.endViewTransition(this.f1514b);
        n nVar = this.f1515c;
        n.b bVar = nVar.K;
        Animator animator2 = bVar == null ? null : bVar.f1429b;
        nVar.j0(null);
        if (animator2 == null || this.f1513a.indexOfChild(this.f1514b) >= 0) {
            return;
        }
        ((b0.d) this.f1516d).a(this.f1515c, this.f1517e);
    }
}

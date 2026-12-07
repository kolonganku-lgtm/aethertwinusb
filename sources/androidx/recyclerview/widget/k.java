package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class k extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l.a f2136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f2137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f2138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f2139d;

    public k(l lVar, l.a aVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f2139d = lVar;
        this.f2136a = aVar;
        this.f2137b = viewPropertyAnimator;
        this.f2138c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f2137b.setListener(null);
        this.f2138c.setAlpha(1.0f);
        this.f2138c.setTranslationX(0.0f);
        this.f2138c.setTranslationY(0.0f);
        this.f2139d.c(this.f2136a.f2153b);
        this.f2139d.f2151r.remove(this.f2136a.f2153b);
        this.f2139d.k();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        l lVar = this.f2139d;
        RecyclerView.b0 b0Var = this.f2136a.f2153b;
        Objects.requireNonNull(lVar);
    }
}

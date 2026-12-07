package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class j extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l.a f2132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f2133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f2134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f2135d;

    public j(l lVar, l.a aVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f2135d = lVar;
        this.f2132a = aVar;
        this.f2133b = viewPropertyAnimator;
        this.f2134c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f2133b.setListener(null);
        this.f2134c.setAlpha(1.0f);
        this.f2134c.setTranslationX(0.0f);
        this.f2134c.setTranslationY(0.0f);
        this.f2135d.c(this.f2132a.f2152a);
        this.f2135d.f2151r.remove(this.f2132a.f2152a);
        this.f2135d.k();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        l lVar = this.f2135d;
        RecyclerView.b0 b0Var = this.f2132a.f2152a;
        Objects.requireNonNull(lVar);
    }
}

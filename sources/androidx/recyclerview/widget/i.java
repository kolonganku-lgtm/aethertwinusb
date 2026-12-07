package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class i extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.b0 f2126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f2128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f2130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f2131f;

    public i(l lVar, RecyclerView.b0 b0Var, int i3, View view, int i4, ViewPropertyAnimator viewPropertyAnimator) {
        this.f2131f = lVar;
        this.f2126a = b0Var;
        this.f2127b = i3;
        this.f2128c = view;
        this.f2129d = i4;
        this.f2130e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        if (this.f2127b != 0) {
            this.f2128c.setTranslationX(0.0f);
        }
        if (this.f2129d != 0) {
            this.f2128c.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f2130e.setListener(null);
        this.f2131f.c(this.f2126a);
        this.f2131f.f2149p.remove(this.f2126a);
        this.f2131f.k();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        Objects.requireNonNull(this.f2131f);
    }
}

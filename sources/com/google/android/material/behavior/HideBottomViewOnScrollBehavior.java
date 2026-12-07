package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewPropertyAnimator f2682d;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f2682d = null;
        }
    }

    public HideBottomViewOnScrollBehavior() {
        this.f2679a = 0;
        this.f2680b = 2;
        this.f2681c = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, V v3, int i3) {
        this.f2679a = v3.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v3.getLayoutParams()).bottomMargin;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void l(CoordinatorLayout coordinatorLayout, V v3, View view, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
        if (i4 > 0) {
            if (this.f2680b == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f2682d;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                v3.clearAnimation();
            }
            this.f2680b = 1;
            s(v3, this.f2679a + this.f2681c, 175L, i1.a.f4110c);
            return;
        }
        if (i4 >= 0 || this.f2680b == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.f2682d;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            v3.clearAnimation();
        }
        this.f2680b = 2;
        s(v3, 0, 225L, i1.a.f4111d);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean p(CoordinatorLayout coordinatorLayout, V v3, View view, View view2, int i3, int i4) {
        return i3 == 2;
    }

    public final void s(V v3, int i3, long j3, TimeInterpolator timeInterpolator) {
        this.f2682d = v3.animate().translationY(i3).setInterpolator(timeInterpolator).setDuration(j3).setListener(new a());
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2679a = 0;
        this.f2680b = 2;
        this.f2681c = 0;
    }
}

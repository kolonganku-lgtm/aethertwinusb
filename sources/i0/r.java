package i0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<View> f4078a;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f4079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f4080b;

        public a(r rVar, s sVar, View view) {
            this.f4079a = sVar;
            this.f4080b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f4079a.c(this.f4080b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4079a.a(this.f4080b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f4079a.b(this.f4080b);
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ u f4081a;

        public b(r rVar, u uVar, View view) {
            this.f4081a = uVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ((View) e.s.this.f3477d.getParent()).invalidate();
        }
    }

    public r(View view) {
        this.f4078a = new WeakReference<>(view);
    }

    public r a(float f4) {
        View view = this.f4078a.get();
        if (view != null) {
            view.animate().alpha(f4);
        }
        return this;
    }

    public void b() {
        View view = this.f4078a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public r c(long j3) {
        View view = this.f4078a.get();
        if (view != null) {
            view.animate().setDuration(j3);
        }
        return this;
    }

    public r d(s sVar) {
        View view = this.f4078a.get();
        if (view != null) {
            e(view, sVar);
        }
        return this;
    }

    public final void e(View view, s sVar) {
        if (sVar != null) {
            view.animate().setListener(new a(this, sVar, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public r f(u uVar) {
        View view = this.f4078a.get();
        if (view != null) {
            view.animate().setUpdateListener(uVar != null ? new b(this, uVar, view) : null);
        }
        return this;
    }

    public r g(float f4) {
        View view = this.f4078a.get();
        if (view != null) {
            view.animate().translationY(f4);
        }
        return this;
    }
}

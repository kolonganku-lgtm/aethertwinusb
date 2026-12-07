package b1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class c extends x {

    public class a extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f2402a;

        public a(c cVar, View view) {
            this.f2402a = view;
        }

        @Override // b1.g.d
        public void d(g gVar) {
            View view = this.f2402a;
            v vVar = p.f2463a;
            vVar.e(view, 1.0f);
            vVar.a(this.f2402a);
            gVar.w(this);
        }
    }

    public static class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f2403a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f2404b = false;

        public b(View view) {
            this.f2403a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            p.f2463a.e(this.f2403a, 1.0f);
            if (this.f2404b) {
                this.f2403a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            View view = this.f2403a;
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            if (view.hasOverlappingRendering() && this.f2403a.getLayerType() == 0) {
                this.f2404b = true;
                this.f2403a.setLayerType(2, null);
            }
        }
    }

    public c(int i3) {
        if ((i3 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.A = i3;
    }

    @Override // b1.x
    public Animator K(ViewGroup viewGroup, View view, n nVar, n nVar2) {
        p.f2463a.c(view);
        Float f4 = (Float) nVar.f2459a.get("android:fade:transitionAlpha");
        return L(view, f4 != null ? f4.floatValue() : 1.0f, 0.0f);
    }

    public final Animator L(View view, float f4, float f5) {
        if (f4 == f5) {
            return null;
        }
        p.f2463a.e(view, f4);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, p.f2464b, f5);
        objectAnimatorOfFloat.addListener(new b(view));
        a(new a(this, view));
        return objectAnimatorOfFloat;
    }

    @Override // b1.g
    public void h(n nVar) {
        I(nVar);
        nVar.f2459a.put("android:fade:transitionAlpha", Float.valueOf(p.a(nVar.f2460b)));
    }
}

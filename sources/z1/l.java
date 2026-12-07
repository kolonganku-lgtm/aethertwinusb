package z1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<b> f5399a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f5400b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ValueAnimator f5401c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Animator.AnimatorListener f5402d = new a();

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            l lVar = l.this;
            if (lVar.f5401c == animator) {
                lVar.f5401c = null;
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f5404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ValueAnimator f5405b;

        public b(int[] iArr, ValueAnimator valueAnimator) {
            this.f5404a = iArr;
            this.f5405b = valueAnimator;
        }
    }

    public void a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f5402d);
        this.f5399a.add(bVar);
    }
}

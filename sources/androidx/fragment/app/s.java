package androidx.fragment.app;

import android.view.ViewGroup;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes.dex */
public class s implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f1504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q0.a f1505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0.a f1506d;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (s.this.f1504b.k() != null) {
                s.this.f1504b.h0(null);
                s sVar = s.this;
                ((b0.d) sVar.f1505c).a(sVar.f1504b, sVar.f1506d);
            }
        }
    }

    public s(ViewGroup viewGroup, n nVar, q0.a aVar, e0.a aVar2) {
        this.f1503a = viewGroup;
        this.f1504b = nVar;
        this.f1505c = aVar;
        this.f1506d = aVar2;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f1503a.post(new a());
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}

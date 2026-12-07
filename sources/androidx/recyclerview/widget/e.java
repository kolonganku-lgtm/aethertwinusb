package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class e implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f2109e;

    public e(l lVar, ArrayList arrayList) {
        this.f2109e = lVar;
        this.f2108d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (l.a aVar : this.f2108d) {
            l lVar = this.f2109e;
            Objects.requireNonNull(lVar);
            RecyclerView.b0 b0Var = aVar.f2152a;
            View view = b0Var == null ? null : b0Var.f1937d;
            RecyclerView.b0 b0Var2 = aVar.f2153b;
            View view2 = b0Var2 != null ? b0Var2.f1937d : null;
            if (view != null) {
                ViewPropertyAnimator duration = view.animate().setDuration(lVar.f1963f);
                lVar.f2151r.add(aVar.f2152a);
                duration.translationX(aVar.f2156e - aVar.f2154c);
                duration.translationY(aVar.f2157f - aVar.f2155d);
                duration.alpha(0.0f).setListener(new j(lVar, aVar, duration, view)).start();
            }
            if (view2 != null) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                lVar.f2151r.add(aVar.f2153b);
                viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(lVar.f1963f).alpha(1.0f).setListener(new k(lVar, aVar, viewPropertyAnimatorAnimate, view2)).start();
            }
        }
        this.f2108d.clear();
        this.f2109e.f2147n.remove(this.f2108d);
    }
}

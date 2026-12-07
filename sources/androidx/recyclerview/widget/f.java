package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class f implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f2117e;

    public f(l lVar, ArrayList arrayList) {
        this.f2117e = lVar;
        this.f2116d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (RecyclerView.b0 b0Var : this.f2116d) {
            l lVar = this.f2117e;
            Objects.requireNonNull(lVar);
            View view = b0Var.f1937d;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            lVar.f2148o.add(b0Var);
            viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(lVar.f1960c).setListener(new h(lVar, b0Var, view, viewPropertyAnimatorAnimate)).start();
        }
        this.f2116d.clear();
        this.f2117e.f2145l.remove(this.f2116d);
    }
}

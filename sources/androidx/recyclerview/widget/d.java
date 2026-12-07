package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class d implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f2100e;

    public d(l lVar, ArrayList arrayList) {
        this.f2100e = lVar;
        this.f2099d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (l.b bVar : this.f2099d) {
            l lVar = this.f2100e;
            RecyclerView.b0 b0Var = bVar.f2158a;
            int i3 = bVar.f2159b;
            int i4 = bVar.f2160c;
            int i5 = bVar.f2161d;
            int i6 = bVar.f2162e;
            Objects.requireNonNull(lVar);
            View view = b0Var.f1937d;
            int i7 = i5 - i3;
            int i8 = i6 - i4;
            if (i7 != 0) {
                view.animate().translationX(0.0f);
            }
            if (i8 != 0) {
                view.animate().translationY(0.0f);
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            lVar.f2149p.add(b0Var);
            viewPropertyAnimatorAnimate.setDuration(lVar.f1962e).setListener(new i(lVar, b0Var, i7, view, i8, viewPropertyAnimatorAnimate)).start();
        }
        this.f2099d.clear();
        this.f2100e.f2146m.remove(this.f2099d);
    }
}

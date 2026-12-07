package b1;

import android.view.View;
import android.view.ViewGroup;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class w extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f2472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f2473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f2474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f2475d;

    public w(x xVar, ViewGroup viewGroup, View view, View view2) {
        this.f2475d = xVar;
        this.f2472a = viewGroup;
        this.f2473b = view;
        this.f2474c = view2;
    }

    @Override // b1.j, b1.g.d
    public void c(g gVar) {
        if (this.f2473b.getParent() == null) {
            this.f2472a.getOverlay().add(this.f2473b);
        } else {
            this.f2475d.d();
        }
    }

    @Override // b1.g.d
    public void d(g gVar) {
        this.f2474c.setTag(R.id.save_overlay_view, null);
        this.f2472a.getOverlay().remove(this.f2473b);
        gVar.w(this);
    }

    @Override // b1.j, b1.g.d
    public void e(g gVar) {
        this.f2472a.getOverlay().remove(this.f2473b);
    }
}

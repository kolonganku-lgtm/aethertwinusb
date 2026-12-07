package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class g implements e0.a.InterfaceC0048a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f1319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c.b f1321c;

    public g(c cVar, View view, ViewGroup viewGroup, c.b bVar) {
        this.f1319a = view;
        this.f1320b = viewGroup;
        this.f1321c = bVar;
    }

    @Override // e0.a.InterfaceC0048a
    public void a() {
        this.f1319a.clearAnimation();
        this.f1320b.endViewTransition(this.f1319a);
        this.f1321c.a();
    }
}

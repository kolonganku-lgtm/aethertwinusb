package androidx.fragment.app;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class r implements e0.a.InterfaceC0048a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f1490a;

    public r(n nVar) {
        this.f1490a = nVar;
    }

    @Override // e0.a.InterfaceC0048a
    public void a() {
        if (this.f1490a.k() != null) {
            View viewK = this.f1490a.k();
            this.f1490a.h0(null);
            viewK.clearAnimation();
        }
        this.f1490a.j0(null);
    }
}

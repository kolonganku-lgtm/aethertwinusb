package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class o0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f1455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f1456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f1457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o.a f1458g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f1459h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ s0 f1460i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Rect f1461j;

    public o0(n nVar, n nVar2, boolean z3, o.a aVar, View view, s0 s0Var, Rect rect) {
        this.f1455d = nVar;
        this.f1456e = nVar2;
        this.f1457f = z3;
        this.f1458g = aVar;
        this.f1459h = view;
        this.f1460i = s0Var;
        this.f1461j = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        q0.c(this.f1455d, this.f1456e, this.f1457f, this.f1458g, false);
        View view = this.f1459h;
        if (view != null) {
            this.f1460i.j(view, this.f1461j);
        }
    }
}

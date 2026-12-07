package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class p0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f1463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o.a f1464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q0.b f1466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f1468i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ n f1469j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ n f1470k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f1471l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1472m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f1473n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Rect f1474o;

    public p0(s0 s0Var, o.a aVar, Object obj, q0.b bVar, ArrayList arrayList, View view, n nVar, n nVar2, boolean z3, ArrayList arrayList2, Object obj2, Rect rect) {
        this.f1463d = s0Var;
        this.f1464e = aVar;
        this.f1465f = obj;
        this.f1466g = bVar;
        this.f1467h = arrayList;
        this.f1468i = view;
        this.f1469j = nVar;
        this.f1470k = nVar2;
        this.f1471l = z3;
        this.f1472m = arrayList2;
        this.f1473n = obj2;
        this.f1474o = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        o.a<String, View> aVarE = q0.e(this.f1463d, this.f1464e, this.f1465f, this.f1466g);
        if (aVarE != null) {
            this.f1467h.addAll(aVarE.values());
            this.f1467h.add(this.f1468i);
        }
        q0.c(this.f1469j, this.f1470k, this.f1471l, aVarE, false);
        Object obj = this.f1465f;
        if (obj != null) {
            this.f1463d.x(obj, this.f1472m, this.f1467h);
            View viewK = q0.k(aVarE, this.f1466g, this.f1473n, this.f1471l);
            if (viewK != null) {
                this.f1463d.j(viewK, this.f1474o);
            }
        }
    }
}

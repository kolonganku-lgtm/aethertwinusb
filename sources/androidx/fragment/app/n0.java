package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class n0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f1447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f1448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n f1449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1450h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1451i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1452j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f1453k;

    public n0(Object obj, s0 s0Var, View view, n nVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
        this.f1446d = obj;
        this.f1447e = s0Var;
        this.f1448f = view;
        this.f1449g = nVar;
        this.f1450h = arrayList;
        this.f1451i = arrayList2;
        this.f1452j = arrayList3;
        this.f1453k = obj2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj = this.f1446d;
        if (obj != null) {
            this.f1447e.o(obj, this.f1448f);
            this.f1451i.addAll(q0.h(this.f1447e, this.f1446d, this.f1449g, this.f1450h, this.f1448f));
        }
        if (this.f1452j != null) {
            if (this.f1453k != null) {
                ArrayList<View> arrayList = new ArrayList<>();
                arrayList.add(this.f1448f);
                this.f1447e.p(this.f1453k, this.f1452j, arrayList);
            }
            this.f1452j.clear();
            this.f1452j.add(this.f1448f);
        }
    }
}

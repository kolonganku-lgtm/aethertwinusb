package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
class CompositeGeneratedAdaptersObserver implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c[] f1570a;

    public CompositeGeneratedAdaptersObserver(c[] cVarArr) {
        this.f1570a = cVarArr;
    }

    @Override // androidx.lifecycle.e
    public void g(g gVar, d.b bVar) {
        e.o oVar = new e.o(1);
        for (c cVar : this.f1570a) {
            cVar.a(gVar, bVar, false, oVar);
        }
        for (c cVar2 : this.f1570a) {
            cVar2.a(gVar, bVar, true, oVar);
        }
    }
}

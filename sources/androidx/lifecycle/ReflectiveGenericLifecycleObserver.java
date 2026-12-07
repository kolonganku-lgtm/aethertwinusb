package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a.C0014a f1591b;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f1590a = obj;
        this.f1591b = a.f1596c.b(obj.getClass());
    }

    @Override // androidx.lifecycle.e
    public void g(g gVar, d.b bVar) {
        a.C0014a c0014a = this.f1591b;
        Object obj = this.f1590a;
        a.C0014a.a(c0014a.f1599a.get(bVar), gVar, bVar, obj);
        a.C0014a.a(c0014a.f1599a.get(d.b.ON_ANY), gVar, bVar, obj);
    }
}

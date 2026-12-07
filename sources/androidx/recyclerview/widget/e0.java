package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o.h<RecyclerView.b0, a> f2110a = new o.h<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o.e<RecyclerView.b0> f2111b = new o.e<>();

    public static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static p.e<a> f2112d = new p.e<>(20, 1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.j.c f2114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public RecyclerView.j.c f2115c;

        public static a a() {
            a aVar = (a) f2112d.a();
            return aVar == null ? new a() : aVar;
        }

        public static void b(a aVar) {
            aVar.f2113a = 0;
            aVar.f2114b = null;
            aVar.f2115c = null;
            f2112d.c(aVar);
        }
    }

    public interface b {
    }

    public void a(RecyclerView.b0 b0Var) {
        a orDefault = this.f2110a.getOrDefault(b0Var, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.f2110a.put(b0Var, orDefault);
        }
        orDefault.f2113a |= 1;
    }

    public void b(RecyclerView.b0 b0Var, RecyclerView.j.c cVar) {
        a orDefault = this.f2110a.getOrDefault(b0Var, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.f2110a.put(b0Var, orDefault);
        }
        orDefault.f2115c = cVar;
        orDefault.f2113a |= 8;
    }

    public void c(RecyclerView.b0 b0Var, RecyclerView.j.c cVar) {
        a orDefault = this.f2110a.getOrDefault(b0Var, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.f2110a.put(b0Var, orDefault);
        }
        orDefault.f2114b = cVar;
        orDefault.f2113a |= 4;
    }

    public boolean d(RecyclerView.b0 b0Var) {
        a orDefault = this.f2110a.getOrDefault(b0Var, null);
        return (orDefault == null || (orDefault.f2113a & 1) == 0) ? false : true;
    }

    public final RecyclerView.j.c e(RecyclerView.b0 b0Var, int i3) {
        a aVarS;
        RecyclerView.j.c cVar;
        int iM = this.f2110a.m(b0Var);
        if (iM >= 0 && (aVarS = this.f2110a.s(iM)) != null) {
            int i4 = aVarS.f2113a;
            if ((i4 & i3) != 0) {
                int i5 = (~i3) & i4;
                aVarS.f2113a = i5;
                if (i3 == 4) {
                    cVar = aVarS.f2114b;
                } else {
                    if (i3 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVarS.f2115c;
                }
                if ((i5 & 12) == 0) {
                    this.f2110a.q(iM);
                    a.b(aVarS);
                }
                return cVar;
            }
        }
        return null;
    }

    public void f(RecyclerView.b0 b0Var) {
        a orDefault = this.f2110a.getOrDefault(b0Var, null);
        if (orDefault == null) {
            return;
        }
        orDefault.f2113a &= -2;
    }

    public void g(RecyclerView.b0 b0Var) {
        for (int iK = this.f2111b.k() - 1; iK >= 0; iK--) {
            if (b0Var == this.f2111b.l(iK)) {
                o.e<RecyclerView.b0> eVar = this.f2111b;
                Object[] objArr = eVar.f4421f;
                Object obj = objArr[iK];
                Object obj2 = o.e.f4418h;
                if (obj == obj2) {
                    break;
                }
                objArr[iK] = obj2;
                eVar.f4419d = true;
                break;
            }
        }
        a aVarRemove = this.f2110a.remove(b0Var);
        if (aVarRemove != null) {
            a.b(aVarRemove);
        }
    }
}

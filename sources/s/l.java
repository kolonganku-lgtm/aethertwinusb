package s;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class l extends q {
    public l(r.e eVar) {
        super(eVar);
    }

    @Override // s.q, s.d
    public void a(d dVar) {
        r.a aVar = (r.a) this.f4808b;
        int i3 = aVar.f4600s0;
        int i4 = 0;
        Iterator<g> it = this.f4814h.f4781l.iterator();
        int i5 = -1;
        while (it.hasNext()) {
            int i6 = it.next().f4776g;
            if (i5 == -1 || i6 < i5) {
                i5 = i6;
            }
            if (i4 < i6) {
                i4 = i6;
            }
        }
        if (i3 == 0 || i3 == 2) {
            this.f4814h.c(i5 + aVar.f4602u0);
        } else {
            this.f4814h.c(i4 + aVar.f4602u0);
        }
    }

    @Override // s.q
    public void d() {
        r.e eVar = this.f4808b;
        if (eVar instanceof r.a) {
            g gVar = this.f4814h;
            gVar.f4771b = true;
            r.a aVar = (r.a) eVar;
            int i3 = aVar.f4600s0;
            boolean z3 = aVar.f4601t0;
            int i4 = 0;
            if (i3 == 0) {
                gVar.f4774e = g.a.LEFT;
                while (i4 < aVar.f4700r0) {
                    r.e eVar2 = aVar.f4699q0[i4];
                    if (z3 || eVar2.f4657h0 != 8) {
                        g gVar2 = eVar2.f4648d.f4814h;
                        gVar2.f4780k.add(this.f4814h);
                        this.f4814h.f4781l.add(gVar2);
                    }
                    i4++;
                }
                m(this.f4808b.f4648d.f4814h);
                m(this.f4808b.f4648d.f4815i);
                return;
            }
            if (i3 == 1) {
                gVar.f4774e = g.a.RIGHT;
                while (i4 < aVar.f4700r0) {
                    r.e eVar3 = aVar.f4699q0[i4];
                    if (z3 || eVar3.f4657h0 != 8) {
                        g gVar3 = eVar3.f4648d.f4815i;
                        gVar3.f4780k.add(this.f4814h);
                        this.f4814h.f4781l.add(gVar3);
                    }
                    i4++;
                }
                m(this.f4808b.f4648d.f4814h);
                m(this.f4808b.f4648d.f4815i);
                return;
            }
            if (i3 == 2) {
                gVar.f4774e = g.a.TOP;
                while (i4 < aVar.f4700r0) {
                    r.e eVar4 = aVar.f4699q0[i4];
                    if (z3 || eVar4.f4657h0 != 8) {
                        g gVar4 = eVar4.f4650e.f4814h;
                        gVar4.f4780k.add(this.f4814h);
                        this.f4814h.f4781l.add(gVar4);
                    }
                    i4++;
                }
                m(this.f4808b.f4650e.f4814h);
                m(this.f4808b.f4650e.f4815i);
                return;
            }
            if (i3 != 3) {
                return;
            }
            gVar.f4774e = g.a.BOTTOM;
            while (i4 < aVar.f4700r0) {
                r.e eVar5 = aVar.f4699q0[i4];
                if (z3 || eVar5.f4657h0 != 8) {
                    g gVar5 = eVar5.f4650e.f4815i;
                    gVar5.f4780k.add(this.f4814h);
                    this.f4814h.f4781l.add(gVar5);
                }
                i4++;
            }
            m(this.f4808b.f4650e.f4814h);
            m(this.f4808b.f4650e.f4815i);
        }
    }

    @Override // s.q
    public void e() {
        r.e eVar = this.f4808b;
        if (eVar instanceof r.a) {
            int i3 = ((r.a) eVar).f4600s0;
            if (i3 == 0 || i3 == 1) {
                eVar.Z = this.f4814h.f4776g;
            } else {
                eVar.f4643a0 = this.f4814h.f4776g;
            }
        }
    }

    @Override // s.q
    public void f() {
        this.f4809c = null;
        this.f4814h.b();
    }

    @Override // s.q
    public boolean k() {
        return false;
    }

    public final void m(g gVar) {
        this.f4814h.f4780k.add(gVar);
        gVar.f4781l.add(this.f4814h);
    }
}

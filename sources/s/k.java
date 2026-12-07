package s;

/* JADX INFO: loaded from: classes.dex */
public class k extends q {
    public k(r.e eVar) {
        super(eVar);
        eVar.f4648d.f();
        eVar.f4650e.f();
        this.f4812f = ((r.g) eVar).f4697u0;
    }

    @Override // s.q, s.d
    public void a(d dVar) {
        g gVar = this.f4814h;
        if (gVar.f4772c && !gVar.f4779j) {
            this.f4814h.c((int) ((gVar.f4781l.get(0).f4776g * ((r.g) this.f4808b).f4693q0) + 0.5f));
        }
    }

    @Override // s.q
    public void d() {
        r.e eVar = this.f4808b;
        r.g gVar = (r.g) eVar;
        int i3 = gVar.f4694r0;
        int i4 = gVar.f4695s0;
        if (gVar.f4697u0 == 1) {
            if (i3 != -1) {
                this.f4814h.f4781l.add(eVar.U.f4648d.f4814h);
                this.f4808b.U.f4648d.f4814h.f4780k.add(this.f4814h);
                this.f4814h.f4775f = i3;
            } else if (i4 != -1) {
                this.f4814h.f4781l.add(eVar.U.f4648d.f4815i);
                this.f4808b.U.f4648d.f4815i.f4780k.add(this.f4814h);
                this.f4814h.f4775f = -i4;
            } else {
                g gVar2 = this.f4814h;
                gVar2.f4771b = true;
                gVar2.f4781l.add(eVar.U.f4648d.f4815i);
                this.f4808b.U.f4648d.f4815i.f4780k.add(this.f4814h);
            }
            m(this.f4808b.f4648d.f4814h);
            m(this.f4808b.f4648d.f4815i);
            return;
        }
        if (i3 != -1) {
            this.f4814h.f4781l.add(eVar.U.f4650e.f4814h);
            this.f4808b.U.f4650e.f4814h.f4780k.add(this.f4814h);
            this.f4814h.f4775f = i3;
        } else if (i4 != -1) {
            this.f4814h.f4781l.add(eVar.U.f4650e.f4815i);
            this.f4808b.U.f4650e.f4815i.f4780k.add(this.f4814h);
            this.f4814h.f4775f = -i4;
        } else {
            g gVar3 = this.f4814h;
            gVar3.f4771b = true;
            gVar3.f4781l.add(eVar.U.f4650e.f4815i);
            this.f4808b.U.f4650e.f4815i.f4780k.add(this.f4814h);
        }
        m(this.f4808b.f4650e.f4814h);
        m(this.f4808b.f4650e.f4815i);
    }

    @Override // s.q
    public void e() {
        r.e eVar = this.f4808b;
        if (((r.g) eVar).f4697u0 == 1) {
            eVar.Z = this.f4814h.f4776g;
        } else {
            eVar.f4643a0 = this.f4814h.f4776g;
        }
    }

    @Override // s.q
    public void f() {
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

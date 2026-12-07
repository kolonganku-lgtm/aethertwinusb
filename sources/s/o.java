package s;

/* JADX INFO: loaded from: classes.dex */
public class o extends q {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g f4799k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public h f4800l;

    public o(r.e eVar) {
        super(eVar);
        g gVar = new g(this);
        this.f4799k = gVar;
        this.f4800l = null;
        this.f4814h.f4774e = g.a.TOP;
        this.f4815i.f4774e = g.a.BOTTOM;
        gVar.f4774e = g.a.BASELINE;
        this.f4812f = 1;
    }

    @Override // s.q, s.d
    public void a(d dVar) {
        float f4;
        float f5;
        float f6;
        int i3;
        if (p.g.a(this.f4816j) == 3) {
            r.e eVar = this.f4808b;
            l(eVar.J, eVar.L, 1);
            return;
        }
        h hVar = this.f4811e;
        if (hVar.f4772c && !hVar.f4779j && this.f4810d == 3) {
            r.e eVar2 = this.f4808b;
            int i4 = eVar2.f4675r;
            if (i4 == 2) {
                r.e eVar3 = eVar2.U;
                if (eVar3 != null) {
                    h hVar2 = eVar3.f4650e.f4811e;
                    if (hVar2.f4779j) {
                        hVar.c((int) ((hVar2.f4776g * eVar2.f4682y) + 0.5f));
                    }
                }
            } else if (i4 == 3) {
                h hVar3 = eVar2.f4648d.f4811e;
                if (hVar3.f4779j) {
                    int i5 = eVar2.Y;
                    if (i5 != -1) {
                        if (i5 == 0) {
                            f6 = hVar3.f4776g * eVar2.X;
                            i3 = (int) (f6 + 0.5f);
                        } else if (i5 != 1) {
                            i3 = 0;
                        } else {
                            f4 = hVar3.f4776g;
                            f5 = eVar2.X;
                        }
                        hVar.c(i3);
                    } else {
                        f4 = hVar3.f4776g;
                        f5 = eVar2.X;
                    }
                    f6 = f4 / f5;
                    i3 = (int) (f6 + 0.5f);
                    hVar.c(i3);
                }
            }
        }
        g gVar = this.f4814h;
        if (gVar.f4772c) {
            g gVar2 = this.f4815i;
            if (gVar2.f4772c) {
                if (gVar.f4779j && gVar2.f4779j && this.f4811e.f4779j) {
                    return;
                }
                if (!this.f4811e.f4779j && this.f4810d == 3) {
                    r.e eVar4 = this.f4808b;
                    if (eVar4.f4674q == 0 && !eVar4.y()) {
                        g gVar3 = this.f4814h.f4781l.get(0);
                        g gVar4 = this.f4815i.f4781l.get(0);
                        int i6 = gVar3.f4776g;
                        g gVar5 = this.f4814h;
                        int i7 = i6 + gVar5.f4775f;
                        int i8 = gVar4.f4776g + this.f4815i.f4775f;
                        gVar5.c(i7);
                        this.f4815i.c(i8);
                        this.f4811e.c(i8 - i7);
                        return;
                    }
                }
                if (!this.f4811e.f4779j && this.f4810d == 3 && this.f4807a == 1 && this.f4814h.f4781l.size() > 0 && this.f4815i.f4781l.size() > 0) {
                    g gVar6 = this.f4814h.f4781l.get(0);
                    int i9 = (this.f4815i.f4781l.get(0).f4776g + this.f4815i.f4775f) - (gVar6.f4776g + this.f4814h.f4775f);
                    h hVar4 = this.f4811e;
                    int i10 = hVar4.f4791m;
                    if (i9 < i10) {
                        hVar4.c(i9);
                    } else {
                        hVar4.c(i10);
                    }
                }
                if (this.f4811e.f4779j && this.f4814h.f4781l.size() > 0 && this.f4815i.f4781l.size() > 0) {
                    g gVar7 = this.f4814h.f4781l.get(0);
                    g gVar8 = this.f4815i.f4781l.get(0);
                    int i11 = gVar7.f4776g;
                    g gVar9 = this.f4814h;
                    int i12 = gVar9.f4775f + i11;
                    int i13 = gVar8.f4776g;
                    int i14 = this.f4815i.f4775f + i13;
                    float f7 = this.f4808b.f4653f0;
                    if (gVar7 == gVar8) {
                        f7 = 0.5f;
                    } else {
                        i11 = i12;
                        i13 = i14;
                    }
                    gVar9.c((int) ((((i13 - i11) - this.f4811e.f4776g) * f7) + i11 + 0.5f));
                    this.f4815i.c(this.f4814h.f4776g + this.f4811e.f4776g);
                }
            }
        }
    }

    @Override // s.q
    public void d() {
        r.e eVar;
        r.e eVar2;
        r.e eVar3;
        r.e eVar4 = this.f4808b;
        if (eVar4.f4642a) {
            this.f4811e.c(eVar4.l());
        }
        if (!this.f4811e.f4779j) {
            this.f4810d = this.f4808b.q();
            if (this.f4808b.D) {
                this.f4800l = new a(this);
            }
            int i3 = this.f4810d;
            if (i3 != 3) {
                if (i3 == 4 && (eVar3 = this.f4808b.U) != null && eVar3.q() == 1) {
                    int iL = (eVar3.l() - this.f4808b.J.d()) - this.f4808b.L.d();
                    b(this.f4814h, eVar3.f4650e.f4814h, this.f4808b.J.d());
                    b(this.f4815i, eVar3.f4650e.f4815i, -this.f4808b.L.d());
                    this.f4811e.c(iL);
                    return;
                }
                if (this.f4810d == 1) {
                    this.f4811e.c(this.f4808b.l());
                }
            }
        } else if (this.f4810d == 4 && (eVar = this.f4808b.U) != null && eVar.q() == 1) {
            b(this.f4814h, eVar.f4650e.f4814h, this.f4808b.J.d());
            b(this.f4815i, eVar.f4650e.f4815i, -this.f4808b.L.d());
            return;
        }
        h hVar = this.f4811e;
        boolean z3 = hVar.f4779j;
        if (z3) {
            r.e eVar5 = this.f4808b;
            if (eVar5.f4642a) {
                r.d[] dVarArr = eVar5.Q;
                if (dVarArr[2].f4629f != null && dVarArr[3].f4629f != null) {
                    if (eVar5.y()) {
                        this.f4814h.f4775f = this.f4808b.Q[2].d();
                        this.f4815i.f4775f = -this.f4808b.Q[3].d();
                    } else {
                        g gVarH = h(this.f4808b.Q[2]);
                        if (gVarH != null) {
                            g gVar = this.f4814h;
                            int iD = this.f4808b.Q[2].d();
                            gVar.f4781l.add(gVarH);
                            gVar.f4775f = iD;
                            gVarH.f4780k.add(gVar);
                        }
                        g gVarH2 = h(this.f4808b.Q[3]);
                        if (gVarH2 != null) {
                            g gVar2 = this.f4815i;
                            int i4 = -this.f4808b.Q[3].d();
                            gVar2.f4781l.add(gVarH2);
                            gVar2.f4775f = i4;
                            gVarH2.f4780k.add(gVar2);
                        }
                        this.f4814h.f4771b = true;
                        this.f4815i.f4771b = true;
                    }
                    r.e eVar6 = this.f4808b;
                    if (eVar6.D) {
                        b(this.f4799k, this.f4814h, eVar6.f4645b0);
                        return;
                    }
                    return;
                }
                if (dVarArr[2].f4629f != null) {
                    g gVarH3 = h(dVarArr[2]);
                    if (gVarH3 != null) {
                        g gVar3 = this.f4814h;
                        int iD2 = this.f4808b.Q[2].d();
                        gVar3.f4781l.add(gVarH3);
                        gVar3.f4775f = iD2;
                        gVarH3.f4780k.add(gVar3);
                        b(this.f4815i, this.f4814h, this.f4811e.f4776g);
                        r.e eVar7 = this.f4808b;
                        if (eVar7.D) {
                            b(this.f4799k, this.f4814h, eVar7.f4645b0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (dVarArr[3].f4629f != null) {
                    g gVarH4 = h(dVarArr[3]);
                    if (gVarH4 != null) {
                        g gVar4 = this.f4815i;
                        int i5 = -this.f4808b.Q[3].d();
                        gVar4.f4781l.add(gVarH4);
                        gVar4.f4775f = i5;
                        gVarH4.f4780k.add(gVar4);
                        b(this.f4814h, this.f4815i, -this.f4811e.f4776g);
                    }
                    r.e eVar8 = this.f4808b;
                    if (eVar8.D) {
                        b(this.f4799k, this.f4814h, eVar8.f4645b0);
                        return;
                    }
                    return;
                }
                if (dVarArr[4].f4629f != null) {
                    g gVarH5 = h(dVarArr[4]);
                    if (gVarH5 != null) {
                        g gVar5 = this.f4799k;
                        gVar5.f4781l.add(gVarH5);
                        gVar5.f4775f = 0;
                        gVarH5.f4780k.add(gVar5);
                        b(this.f4814h, this.f4799k, -this.f4808b.f4645b0);
                        b(this.f4815i, this.f4814h, this.f4811e.f4776g);
                        return;
                    }
                    return;
                }
                if ((eVar5 instanceof r.h) || eVar5.U == null || eVar5.i(r.d.a.CENTER).f4629f != null) {
                    return;
                }
                r.e eVar9 = this.f4808b;
                b(this.f4814h, eVar9.U.f4650e.f4814h, eVar9.t());
                b(this.f4815i, this.f4814h, this.f4811e.f4776g);
                r.e eVar10 = this.f4808b;
                if (eVar10.D) {
                    b(this.f4799k, this.f4814h, eVar10.f4645b0);
                    return;
                }
                return;
            }
        }
        if (z3 || this.f4810d != 3) {
            hVar.f4780k.add(this);
            if (hVar.f4779j) {
                a(this);
            }
        } else {
            r.e eVar11 = this.f4808b;
            int i6 = eVar11.f4675r;
            if (i6 == 2) {
                r.e eVar12 = eVar11.U;
                if (eVar12 != null) {
                    h hVar2 = eVar12.f4650e.f4811e;
                    hVar.f4781l.add(hVar2);
                    hVar2.f4780k.add(this.f4811e);
                    h hVar3 = this.f4811e;
                    hVar3.f4771b = true;
                    hVar3.f4780k.add(this.f4814h);
                    this.f4811e.f4780k.add(this.f4815i);
                }
            } else if (i6 == 3 && !eVar11.y()) {
                r.e eVar13 = this.f4808b;
                if (eVar13.f4674q != 3) {
                    h hVar4 = eVar13.f4648d.f4811e;
                    this.f4811e.f4781l.add(hVar4);
                    hVar4.f4780k.add(this.f4811e);
                    h hVar5 = this.f4811e;
                    hVar5.f4771b = true;
                    hVar5.f4780k.add(this.f4814h);
                    this.f4811e.f4780k.add(this.f4815i);
                }
            }
        }
        r.e eVar14 = this.f4808b;
        r.d[] dVarArr2 = eVar14.Q;
        if (dVarArr2[2].f4629f != null && dVarArr2[3].f4629f != null) {
            if (eVar14.y()) {
                this.f4814h.f4775f = this.f4808b.Q[2].d();
                this.f4815i.f4775f = -this.f4808b.Q[3].d();
            } else {
                g gVarH6 = h(this.f4808b.Q[2]);
                g gVarH7 = h(this.f4808b.Q[3]);
                if (gVarH6 != null) {
                    gVarH6.f4780k.add(this);
                    if (gVarH6.f4779j) {
                        a(this);
                    }
                }
                if (gVarH7 != null) {
                    gVarH7.f4780k.add(this);
                    if (gVarH7.f4779j) {
                        a(this);
                    }
                }
                this.f4816j = 4;
            }
            if (this.f4808b.D) {
                c(this.f4799k, this.f4814h, 1, this.f4800l);
            }
        } else if (dVarArr2[2].f4629f != null) {
            g gVarH8 = h(dVarArr2[2]);
            if (gVarH8 != null) {
                g gVar6 = this.f4814h;
                int iD3 = this.f4808b.Q[2].d();
                gVar6.f4781l.add(gVarH8);
                gVar6.f4775f = iD3;
                gVarH8.f4780k.add(gVar6);
                c(this.f4815i, this.f4814h, 1, this.f4811e);
                if (this.f4808b.D) {
                    c(this.f4799k, this.f4814h, 1, this.f4800l);
                }
                if (this.f4810d == 3) {
                    r.e eVar15 = this.f4808b;
                    if (eVar15.X > 0.0f) {
                        m mVar = eVar15.f4648d;
                        if (mVar.f4810d == 3) {
                            mVar.f4811e.f4780k.add(this.f4811e);
                            this.f4811e.f4781l.add(this.f4808b.f4648d.f4811e);
                            this.f4811e.f4770a = this;
                        }
                    }
                }
            }
        } else if (dVarArr2[3].f4629f != null) {
            g gVarH9 = h(dVarArr2[3]);
            if (gVarH9 != null) {
                g gVar7 = this.f4815i;
                int i7 = -this.f4808b.Q[3].d();
                gVar7.f4781l.add(gVarH9);
                gVar7.f4775f = i7;
                gVarH9.f4780k.add(gVar7);
                c(this.f4814h, this.f4815i, -1, this.f4811e);
                if (this.f4808b.D) {
                    c(this.f4799k, this.f4814h, 1, this.f4800l);
                }
            }
        } else if (dVarArr2[4].f4629f != null) {
            g gVarH10 = h(dVarArr2[4]);
            if (gVarH10 != null) {
                g gVar8 = this.f4799k;
                gVar8.f4781l.add(gVarH10);
                gVar8.f4775f = 0;
                gVarH10.f4780k.add(gVar8);
                c(this.f4814h, this.f4799k, -1, this.f4800l);
                c(this.f4815i, this.f4814h, 1, this.f4811e);
            }
        } else if (!(eVar14 instanceof r.h) && (eVar2 = eVar14.U) != null) {
            b(this.f4814h, eVar2.f4650e.f4814h, eVar14.t());
            c(this.f4815i, this.f4814h, 1, this.f4811e);
            if (this.f4808b.D) {
                c(this.f4799k, this.f4814h, 1, this.f4800l);
            }
            if (this.f4810d == 3) {
                r.e eVar16 = this.f4808b;
                if (eVar16.X > 0.0f) {
                    m mVar2 = eVar16.f4648d;
                    if (mVar2.f4810d == 3) {
                        mVar2.f4811e.f4780k.add(this.f4811e);
                        this.f4811e.f4781l.add(this.f4808b.f4648d.f4811e);
                        this.f4811e.f4770a = this;
                    }
                }
            }
        }
        if (this.f4811e.f4781l.size() == 0) {
            this.f4811e.f4772c = true;
        }
    }

    @Override // s.q
    public void e() {
        g gVar = this.f4814h;
        if (gVar.f4779j) {
            this.f4808b.f4643a0 = gVar.f4776g;
        }
    }

    @Override // s.q
    public void f() {
        this.f4809c = null;
        this.f4814h.b();
        this.f4815i.b();
        this.f4799k.b();
        this.f4811e.b();
        this.f4813g = false;
    }

    @Override // s.q
    public boolean k() {
        return this.f4810d != 3 || this.f4808b.f4675r == 0;
    }

    public void m() {
        this.f4813g = false;
        this.f4814h.b();
        this.f4814h.f4779j = false;
        this.f4815i.b();
        this.f4815i.f4779j = false;
        this.f4799k.b();
        this.f4799k.f4779j = false;
        this.f4811e.f4779j = false;
    }

    public String toString() {
        StringBuilder sbA = android.support.v4.media.b.a("VerticalRun ");
        sbA.append(this.f4808b.f4659i0);
        return sbA.toString();
    }
}

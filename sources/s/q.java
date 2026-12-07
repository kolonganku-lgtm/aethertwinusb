package s;

/* JADX INFO: loaded from: classes.dex */
public abstract class q implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r.e f4808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f4809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f4811e = new h(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4812f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4813g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g f4814h = new g(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f4815i = new g(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4816j = 1;

    public q(r.e eVar) {
        this.f4808b = eVar;
    }

    @Override // s.d
    public void a(d dVar) {
    }

    public final void b(g gVar, g gVar2, int i3) {
        gVar.f4781l.add(gVar2);
        gVar.f4775f = i3;
        gVar2.f4780k.add(gVar);
    }

    public final void c(g gVar, g gVar2, int i3, h hVar) {
        gVar.f4781l.add(gVar2);
        gVar.f4781l.add(this.f4811e);
        gVar.f4777h = i3;
        gVar.f4778i = hVar;
        gVar2.f4780k.add(gVar);
        hVar.f4780k.add(gVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i3, int i4) {
        int iMax;
        if (i4 == 0) {
            r.e eVar = this.f4808b;
            int i5 = eVar.f4678u;
            iMax = Math.max(eVar.f4677t, i3);
            if (i5 > 0) {
                iMax = Math.min(i5, i3);
            }
            if (iMax == i3) {
                return i3;
            }
        } else {
            r.e eVar2 = this.f4808b;
            int i6 = eVar2.f4681x;
            iMax = Math.max(eVar2.f4680w, i3);
            if (i6 > 0) {
                iMax = Math.min(i6, i3);
            }
            if (iMax == i3) {
                return i3;
            }
        }
        return iMax;
    }

    public final g h(r.d dVar) {
        r.d dVar2 = dVar.f4629f;
        if (dVar2 == null) {
            return null;
        }
        r.e eVar = dVar2.f4627d;
        int iOrdinal = dVar2.f4628e.ordinal();
        if (iOrdinal == 1) {
            return eVar.f4648d.f4814h;
        }
        if (iOrdinal == 2) {
            return eVar.f4650e.f4814h;
        }
        if (iOrdinal == 3) {
            return eVar.f4648d.f4815i;
        }
        if (iOrdinal == 4) {
            return eVar.f4650e.f4815i;
        }
        if (iOrdinal != 5) {
            return null;
        }
        return eVar.f4650e.f4799k;
    }

    public final g i(r.d dVar, int i3) {
        r.d dVar2 = dVar.f4629f;
        if (dVar2 == null) {
            return null;
        }
        r.e eVar = dVar2.f4627d;
        q qVar = i3 == 0 ? eVar.f4648d : eVar.f4650e;
        int iOrdinal = dVar2.f4628e.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            return qVar.f4814h;
        }
        if (iOrdinal == 3 || iOrdinal == 4) {
            return qVar.f4815i;
        }
        return null;
    }

    public long j() {
        h hVar = this.f4811e;
        if (hVar.f4779j) {
            return hVar.f4776g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code duplicated, block: B:28:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    public void l(r.d dVar, r.d dVar2, int i3) {
        h hVar;
        float f4;
        int i4;
        g gVarH = h(dVar);
        g gVarH2 = h(dVar2);
        if (gVarH.f4779j && gVarH2.f4779j) {
            int iD = dVar.d() + gVarH.f4776g;
            int iD2 = gVarH2.f4776g - dVar2.d();
            int i5 = iD2 - iD;
            h hVar2 = this.f4811e;
            if (!hVar2.f4779j && this.f4810d == 3) {
                int i6 = this.f4807a;
                if (i6 == 0) {
                    hVar2.c(g(i5, i3));
                } else if (i6 == 1) {
                    this.f4811e.c(Math.min(g(hVar2.f4791m, i3), i5));
                } else if (i6 == 2) {
                    r.e eVar = this.f4808b;
                    r.e eVar2 = eVar.U;
                    if (eVar2 != null) {
                        h hVar3 = (i3 == 0 ? eVar2.f4648d : eVar2.f4650e).f4811e;
                        if (hVar3.f4779j) {
                            hVar2.c(g((int) ((hVar3.f4776g * (i3 == 0 ? eVar.f4679v : eVar.f4682y)) + 0.5f), i3));
                        }
                    }
                } else if (i6 == 3) {
                    r.e eVar3 = this.f4808b;
                    q qVar = eVar3.f4648d;
                    if (qVar.f4810d == 3 && qVar.f4807a == 3) {
                        o oVar = eVar3.f4650e;
                        if (oVar.f4810d != 3 || oVar.f4807a != 3) {
                            if (i3 == 0) {
                                qVar = eVar3.f4650e;
                            }
                            hVar = qVar.f4811e;
                            if (hVar.f4779j) {
                                f4 = eVar3.X;
                                if (i3 == 1) {
                                    i4 = (int) ((hVar.f4776g / f4) + 0.5f);
                                } else {
                                    i4 = (int) ((f4 * hVar.f4776g) + 0.5f);
                                }
                                hVar2.c(i4);
                            }
                        }
                    } else {
                        if (i3 == 0) {
                            qVar = eVar3.f4650e;
                        }
                        hVar = qVar.f4811e;
                        if (hVar.f4779j) {
                            f4 = eVar3.X;
                            if (i3 == 1) {
                                i4 = (int) ((hVar.f4776g / f4) + 0.5f);
                            } else {
                                i4 = (int) ((f4 * hVar.f4776g) + 0.5f);
                            }
                            hVar2.c(i4);
                        }
                    }
                }
            }
            h hVar4 = this.f4811e;
            if (hVar4.f4779j) {
                int i7 = hVar4.f4776g;
                if (i7 == i5) {
                    this.f4814h.c(iD);
                    this.f4815i.c(iD2);
                    return;
                }
                r.e eVar4 = this.f4808b;
                float f5 = i3 == 0 ? eVar4.f4651e0 : eVar4.f4653f0;
                if (gVarH == gVarH2) {
                    iD = gVarH.f4776g;
                    iD2 = gVarH2.f4776g;
                    f5 = 0.5f;
                }
                this.f4814h.c((int) ((((iD2 - iD) - i7) * f5) + iD + 0.5f));
                this.f4815i.c(this.f4814h.f4776g + this.f4811e.f4776g);
            }
        }
    }
}

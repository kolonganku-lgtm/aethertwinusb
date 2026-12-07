package s;

/* JADX INFO: loaded from: classes.dex */
public class m extends q {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int[] f4795k = new int[2];

    public m(r.e eVar) {
        super(eVar);
        this.f4814h.f4774e = g.a.LEFT;
        this.f4815i.f4774e = g.a.RIGHT;
        this.f4812f = 0;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0298  */
    /* JADX WARN: Code duplicated, block: B:121:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:70:0x014f  */
    @Override // s.q, s.d
    public void a(d dVar) {
        int iG;
        int i3;
        int iG2;
        float f4;
        float f5;
        float f6;
        int i4;
        if (p.g.a(this.f4816j) == 3) {
            r.e eVar = this.f4808b;
            l(eVar.I, eVar.K, 0);
            return;
        }
        h hVar = this.f4811e;
        if (!hVar.f4779j && this.f4810d == 3) {
            r.e eVar2 = this.f4808b;
            int i5 = eVar2.f4674q;
            if (i5 == 2) {
                r.e eVar3 = eVar2.U;
                if (eVar3 != null) {
                    h hVar2 = eVar3.f4648d.f4811e;
                    if (hVar2.f4779j) {
                        hVar.c((int) ((hVar2.f4776g * eVar2.f4679v) + 0.5f));
                    }
                }
            } else if (i5 == 3) {
                int i6 = eVar2.f4675r;
                if (i6 == 0 || i6 == 3) {
                    o oVar = eVar2.f4650e;
                    g gVar = oVar.f4814h;
                    g gVar2 = oVar.f4815i;
                    boolean z3 = eVar2.I.f4629f != null;
                    boolean z4 = eVar2.J.f4629f != null;
                    boolean z5 = eVar2.K.f4629f != null;
                    boolean z6 = eVar2.L.f4629f != null;
                    int i7 = eVar2.Y;
                    if (z3 && z4 && z5 && z6) {
                        float f7 = eVar2.X;
                        if (gVar.f4779j && gVar2.f4779j) {
                            g gVar3 = this.f4814h;
                            if (gVar3.f4772c && this.f4815i.f4772c) {
                                int i8 = gVar3.f4781l.get(0).f4776g + this.f4814h.f4775f;
                                int i9 = this.f4815i.f4781l.get(0).f4776g - this.f4815i.f4775f;
                                int i10 = gVar.f4776g + gVar.f4775f;
                                int i11 = gVar2.f4776g - gVar2.f4775f;
                                int[] iArr = f4795k;
                                m(iArr, i8, i9, i10, i11, f7, i7);
                                this.f4811e.c(iArr[0]);
                                this.f4808b.f4650e.f4811e.c(iArr[1]);
                                return;
                            }
                            return;
                        }
                        g gVar4 = this.f4814h;
                        if (gVar4.f4779j) {
                            g gVar5 = this.f4815i;
                            if (gVar5.f4779j) {
                                if (!gVar.f4772c || !gVar2.f4772c) {
                                    return;
                                }
                                int i12 = gVar4.f4776g + gVar4.f4775f;
                                int i13 = gVar5.f4776g - gVar5.f4775f;
                                int i14 = gVar.f4781l.get(0).f4776g + gVar.f4775f;
                                int i15 = gVar2.f4781l.get(0).f4776g - gVar2.f4775f;
                                int[] iArr2 = f4795k;
                                m(iArr2, i12, i13, i14, i15, f7, i7);
                                this.f4811e.c(iArr2[0]);
                                this.f4808b.f4650e.f4811e.c(iArr2[1]);
                            }
                        }
                        g gVar6 = this.f4814h;
                        if (!gVar6.f4772c || !this.f4815i.f4772c || !gVar.f4772c || !gVar2.f4772c) {
                            return;
                        }
                        int i16 = gVar6.f4781l.get(0).f4776g + this.f4814h.f4775f;
                        int i17 = this.f4815i.f4781l.get(0).f4776g - this.f4815i.f4775f;
                        int i18 = gVar.f4781l.get(0).f4776g + gVar.f4775f;
                        int i19 = gVar2.f4781l.get(0).f4776g - gVar2.f4775f;
                        int[] iArr3 = f4795k;
                        m(iArr3, i16, i17, i18, i19, f7, i7);
                        this.f4811e.c(iArr3[0]);
                        this.f4808b.f4650e.f4811e.c(iArr3[1]);
                    } else if (z3 && z5) {
                        g gVar7 = this.f4814h;
                        if (!gVar7.f4772c || !this.f4815i.f4772c) {
                            return;
                        }
                        float f8 = eVar2.X;
                        int i20 = gVar7.f4781l.get(0).f4776g + this.f4814h.f4775f;
                        int i21 = this.f4815i.f4781l.get(0).f4776g - this.f4815i.f4775f;
                        if (i7 == -1 || i7 == 0) {
                            int iG3 = g(i21 - i20, 0);
                            int i22 = (int) ((iG3 * f8) + 0.5f);
                            int iG4 = g(i22, 1);
                            if (i22 != iG4) {
                                iG3 = (int) ((iG4 / f8) + 0.5f);
                            }
                            this.f4811e.c(iG3);
                            this.f4808b.f4650e.f4811e.c(iG4);
                        } else if (i7 == 1) {
                            int iG5 = g(i21 - i20, 0);
                            int i23 = (int) ((iG5 / f8) + 0.5f);
                            int iG6 = g(i23, 1);
                            if (i23 != iG6) {
                                iG5 = (int) ((iG6 * f8) + 0.5f);
                            }
                            this.f4811e.c(iG5);
                            this.f4808b.f4650e.f4811e.c(iG6);
                        }
                    } else if (z4 && z6) {
                        if (!gVar.f4772c || !gVar2.f4772c) {
                            return;
                        }
                        float f9 = eVar2.X;
                        int i24 = gVar.f4781l.get(0).f4776g + gVar.f4775f;
                        int i25 = gVar2.f4781l.get(0).f4776g - gVar2.f4775f;
                        if (i7 == -1) {
                            iG = g(i25 - i24, 1);
                            i3 = (int) ((iG / f9) + 0.5f);
                            iG2 = g(i3, 0);
                            if (i3 != iG2) {
                                iG = (int) ((iG2 * f9) + 0.5f);
                            }
                            this.f4811e.c(iG2);
                            this.f4808b.f4650e.f4811e.c(iG);
                        } else if (i7 == 0) {
                            int iG7 = g(i25 - i24, 1);
                            int i26 = (int) ((iG7 * f9) + 0.5f);
                            int iG8 = g(i26, 0);
                            if (i26 != iG8) {
                                iG7 = (int) ((iG8 / f9) + 0.5f);
                            }
                            this.f4811e.c(iG8);
                            this.f4808b.f4650e.f4811e.c(iG7);
                        } else if (i7 == 1) {
                            iG = g(i25 - i24, 1);
                            i3 = (int) ((iG / f9) + 0.5f);
                            iG2 = g(i3, 0);
                            if (i3 != iG2) {
                                iG = (int) ((iG2 * f9) + 0.5f);
                            }
                            this.f4811e.c(iG2);
                            this.f4808b.f4650e.f4811e.c(iG);
                        }
                    }
                } else {
                    int i27 = eVar2.Y;
                    if (i27 != -1) {
                        if (i27 == 0) {
                            f6 = eVar2.f4650e.f4811e.f4776g / eVar2.X;
                            i4 = (int) (f6 + 0.5f);
                        } else if (i27 != 1) {
                            i4 = 0;
                        } else {
                            f4 = eVar2.f4650e.f4811e.f4776g;
                            f5 = eVar2.X;
                        }
                        hVar.c(i4);
                    } else {
                        f4 = eVar2.f4650e.f4811e.f4776g;
                        f5 = eVar2.X;
                    }
                    f6 = f4 * f5;
                    i4 = (int) (f6 + 0.5f);
                    hVar.c(i4);
                }
            }
        }
        g gVar8 = this.f4814h;
        if (gVar8.f4772c) {
            g gVar9 = this.f4815i;
            if (gVar9.f4772c) {
                if (gVar8.f4779j && gVar9.f4779j && this.f4811e.f4779j) {
                    return;
                }
                if (!this.f4811e.f4779j && this.f4810d == 3) {
                    r.e eVar4 = this.f4808b;
                    if (eVar4.f4674q == 0 && !eVar4.x()) {
                        g gVar10 = this.f4814h.f4781l.get(0);
                        g gVar11 = this.f4815i.f4781l.get(0);
                        int i28 = gVar10.f4776g;
                        g gVar12 = this.f4814h;
                        int i29 = i28 + gVar12.f4775f;
                        int i30 = gVar11.f4776g + this.f4815i.f4775f;
                        gVar12.c(i29);
                        this.f4815i.c(i30);
                        this.f4811e.c(i30 - i29);
                        return;
                    }
                }
                if (!this.f4811e.f4779j && this.f4810d == 3 && this.f4807a == 1 && this.f4814h.f4781l.size() > 0 && this.f4815i.f4781l.size() > 0) {
                    int iMin = Math.min((this.f4815i.f4781l.get(0).f4776g + this.f4815i.f4775f) - (this.f4814h.f4781l.get(0).f4776g + this.f4814h.f4775f), this.f4811e.f4791m);
                    r.e eVar5 = this.f4808b;
                    int i31 = eVar5.f4678u;
                    int iMax = Math.max(eVar5.f4677t, iMin);
                    if (i31 > 0) {
                        iMax = Math.min(i31, iMax);
                    }
                    this.f4811e.c(iMax);
                }
                if (this.f4811e.f4779j) {
                    g gVar13 = this.f4814h.f4781l.get(0);
                    g gVar14 = this.f4815i.f4781l.get(0);
                    int i32 = gVar13.f4776g;
                    g gVar15 = this.f4814h;
                    int i33 = gVar15.f4775f + i32;
                    int i34 = gVar14.f4776g;
                    int i35 = this.f4815i.f4775f + i34;
                    float f10 = this.f4808b.f4651e0;
                    if (gVar13 == gVar14) {
                        f10 = 0.5f;
                    } else {
                        i32 = i33;
                        i34 = i35;
                    }
                    gVar15.c((int) ((((i34 - i32) - this.f4811e.f4776g) * f10) + i32 + 0.5f));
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
            this.f4811e.c(eVar4.r());
        }
        if (!this.f4811e.f4779j) {
            int iM = this.f4808b.m();
            this.f4810d = iM;
            if (iM != 3) {
                if (iM == 4 && (eVar3 = this.f4808b.U) != null && (eVar3.m() == 1 || eVar3.m() == 4)) {
                    int iR = (eVar3.r() - this.f4808b.I.d()) - this.f4808b.K.d();
                    b(this.f4814h, eVar3.f4648d.f4814h, this.f4808b.I.d());
                    b(this.f4815i, eVar3.f4648d.f4815i, -this.f4808b.K.d());
                    this.f4811e.c(iR);
                    return;
                }
                if (this.f4810d == 1) {
                    this.f4811e.c(this.f4808b.r());
                }
            }
        } else if (this.f4810d == 4 && (eVar = this.f4808b.U) != null && (eVar.m() == 1 || eVar.m() == 4)) {
            b(this.f4814h, eVar.f4648d.f4814h, this.f4808b.I.d());
            b(this.f4815i, eVar.f4648d.f4815i, -this.f4808b.K.d());
            return;
        }
        h hVar = this.f4811e;
        if (hVar.f4779j) {
            r.e eVar5 = this.f4808b;
            if (eVar5.f4642a) {
                r.d[] dVarArr = eVar5.Q;
                if (dVarArr[0].f4629f != null && dVarArr[1].f4629f != null) {
                    if (eVar5.x()) {
                        this.f4814h.f4775f = this.f4808b.Q[0].d();
                        this.f4815i.f4775f = -this.f4808b.Q[1].d();
                        return;
                    }
                    g gVarH = h(this.f4808b.Q[0]);
                    if (gVarH != null) {
                        g gVar = this.f4814h;
                        int iD = this.f4808b.Q[0].d();
                        gVar.f4781l.add(gVarH);
                        gVar.f4775f = iD;
                        gVarH.f4780k.add(gVar);
                    }
                    g gVarH2 = h(this.f4808b.Q[1]);
                    if (gVarH2 != null) {
                        g gVar2 = this.f4815i;
                        int i3 = -this.f4808b.Q[1].d();
                        gVar2.f4781l.add(gVarH2);
                        gVar2.f4775f = i3;
                        gVarH2.f4780k.add(gVar2);
                    }
                    this.f4814h.f4771b = true;
                    this.f4815i.f4771b = true;
                    return;
                }
                if (dVarArr[0].f4629f != null) {
                    g gVarH3 = h(dVarArr[0]);
                    if (gVarH3 != null) {
                        g gVar3 = this.f4814h;
                        int iD2 = this.f4808b.Q[0].d();
                        gVar3.f4781l.add(gVarH3);
                        gVar3.f4775f = iD2;
                        gVarH3.f4780k.add(gVar3);
                        b(this.f4815i, this.f4814h, this.f4811e.f4776g);
                        return;
                    }
                    return;
                }
                if (dVarArr[1].f4629f == null) {
                    if ((eVar5 instanceof r.h) || eVar5.U == null || eVar5.i(r.d.a.CENTER).f4629f != null) {
                        return;
                    }
                    r.e eVar6 = this.f4808b;
                    b(this.f4814h, eVar6.U.f4648d.f4814h, eVar6.s());
                    b(this.f4815i, this.f4814h, this.f4811e.f4776g);
                    return;
                }
                g gVarH4 = h(dVarArr[1]);
                if (gVarH4 != null) {
                    g gVar4 = this.f4815i;
                    int i4 = -this.f4808b.Q[1].d();
                    gVar4.f4781l.add(gVarH4);
                    gVar4.f4775f = i4;
                    gVarH4.f4780k.add(gVar4);
                    b(this.f4814h, this.f4815i, -this.f4811e.f4776g);
                    return;
                }
                return;
            }
        }
        if (this.f4810d == 3) {
            r.e eVar7 = this.f4808b;
            int i5 = eVar7.f4674q;
            if (i5 == 2) {
                r.e eVar8 = eVar7.U;
                if (eVar8 != null) {
                    h hVar2 = eVar8.f4650e.f4811e;
                    hVar.f4781l.add(hVar2);
                    hVar2.f4780k.add(this.f4811e);
                    h hVar3 = this.f4811e;
                    hVar3.f4771b = true;
                    hVar3.f4780k.add(this.f4814h);
                    this.f4811e.f4780k.add(this.f4815i);
                }
            } else if (i5 == 3) {
                if (eVar7.f4675r == 3) {
                    this.f4814h.f4770a = this;
                    this.f4815i.f4770a = this;
                    o oVar = eVar7.f4650e;
                    oVar.f4814h.f4770a = this;
                    oVar.f4815i.f4770a = this;
                    hVar.f4770a = this;
                    if (eVar7.y()) {
                        this.f4811e.f4781l.add(this.f4808b.f4650e.f4811e);
                        this.f4808b.f4650e.f4811e.f4780k.add(this.f4811e);
                        o oVar2 = this.f4808b.f4650e;
                        oVar2.f4811e.f4770a = this;
                        this.f4811e.f4781l.add(oVar2.f4814h);
                        this.f4811e.f4781l.add(this.f4808b.f4650e.f4815i);
                        this.f4808b.f4650e.f4814h.f4780k.add(this.f4811e);
                        this.f4808b.f4650e.f4815i.f4780k.add(this.f4811e);
                    } else if (this.f4808b.x()) {
                        this.f4808b.f4650e.f4811e.f4781l.add(this.f4811e);
                        this.f4811e.f4780k.add(this.f4808b.f4650e.f4811e);
                    } else {
                        this.f4808b.f4650e.f4811e.f4781l.add(this.f4811e);
                    }
                } else {
                    h hVar4 = eVar7.f4650e.f4811e;
                    hVar.f4781l.add(hVar4);
                    hVar4.f4780k.add(this.f4811e);
                    this.f4808b.f4650e.f4814h.f4780k.add(this.f4811e);
                    this.f4808b.f4650e.f4815i.f4780k.add(this.f4811e);
                    h hVar5 = this.f4811e;
                    hVar5.f4771b = true;
                    hVar5.f4780k.add(this.f4814h);
                    this.f4811e.f4780k.add(this.f4815i);
                    this.f4814h.f4781l.add(this.f4811e);
                    this.f4815i.f4781l.add(this.f4811e);
                }
            }
        }
        r.e eVar9 = this.f4808b;
        r.d[] dVarArr2 = eVar9.Q;
        if (dVarArr2[0].f4629f != null && dVarArr2[1].f4629f != null) {
            if (eVar9.x()) {
                this.f4814h.f4775f = this.f4808b.Q[0].d();
                this.f4815i.f4775f = -this.f4808b.Q[1].d();
                return;
            }
            g gVarH5 = h(this.f4808b.Q[0]);
            g gVarH6 = h(this.f4808b.Q[1]);
            if (gVarH5 != null) {
                gVarH5.f4780k.add(this);
                if (gVarH5.f4779j) {
                    a(this);
                }
            }
            if (gVarH6 != null) {
                gVarH6.f4780k.add(this);
                if (gVarH6.f4779j) {
                    a(this);
                }
            }
            this.f4816j = 4;
            return;
        }
        if (dVarArr2[0].f4629f != null) {
            g gVarH7 = h(dVarArr2[0]);
            if (gVarH7 != null) {
                g gVar5 = this.f4814h;
                int iD3 = this.f4808b.Q[0].d();
                gVar5.f4781l.add(gVarH7);
                gVar5.f4775f = iD3;
                gVarH7.f4780k.add(gVar5);
                c(this.f4815i, this.f4814h, 1, this.f4811e);
                return;
            }
            return;
        }
        if (dVarArr2[1].f4629f == null) {
            if ((eVar9 instanceof r.h) || (eVar2 = eVar9.U) == null) {
                return;
            }
            b(this.f4814h, eVar2.f4648d.f4814h, eVar9.s());
            c(this.f4815i, this.f4814h, 1, this.f4811e);
            return;
        }
        g gVarH8 = h(dVarArr2[1]);
        if (gVarH8 != null) {
            g gVar6 = this.f4815i;
            int i6 = -this.f4808b.Q[1].d();
            gVar6.f4781l.add(gVarH8);
            gVar6.f4775f = i6;
            gVarH8.f4780k.add(gVar6);
            c(this.f4814h, this.f4815i, -1, this.f4811e);
        }
    }

    @Override // s.q
    public void e() {
        g gVar = this.f4814h;
        if (gVar.f4779j) {
            this.f4808b.Z = gVar.f4776g;
        }
    }

    @Override // s.q
    public void f() {
        this.f4809c = null;
        this.f4814h.b();
        this.f4815i.b();
        this.f4811e.b();
        this.f4813g = false;
    }

    @Override // s.q
    public boolean k() {
        return this.f4810d != 3 || this.f4808b.f4674q == 0;
    }

    public final void m(int[] iArr, int i3, int i4, int i5, int i6, float f4, int i7) {
        int i8 = i4 - i3;
        int i9 = i6 - i5;
        if (i7 != -1) {
            if (i7 == 0) {
                iArr[0] = (int) ((i9 * f4) + 0.5f);
                iArr[1] = i9;
                return;
            } else {
                if (i7 != 1) {
                    return;
                }
                iArr[0] = i8;
                iArr[1] = (int) ((i8 * f4) + 0.5f);
                return;
            }
        }
        int i10 = (int) ((i9 * f4) + 0.5f);
        int i11 = (int) ((i8 / f4) + 0.5f);
        if (i10 <= i8) {
            iArr[0] = i10;
            iArr[1] = i9;
        } else if (i11 <= i9) {
            iArr[0] = i8;
            iArr[1] = i11;
        }
    }

    public void n() {
        this.f4813g = false;
        this.f4814h.b();
        this.f4814h.f4779j = false;
        this.f4815i.b();
        this.f4815i.f4779j = false;
        this.f4811e.f4779j = false;
    }

    public String toString() {
        StringBuilder sbA = android.support.v4.media.b.a("HorizontalRun ");
        sbA.append(this.f4808b.f4659i0);
        return sbA.toString();
    }
}

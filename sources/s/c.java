package s;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class c extends q {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<q> f4760k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4761l;

    public c(r.e eVar, int i3) {
        r.e eVar2;
        super(eVar);
        this.f4760k = new ArrayList<>();
        this.f4812f = i3;
        r.e eVar3 = this.f4808b;
        r.e eVarO = eVar3.o(i3);
        while (true) {
            r.e eVar4 = eVarO;
            eVar2 = eVar3;
            eVar3 = eVar4;
            if (eVar3 == null) {
                break;
            } else {
                eVarO = eVar3.o(this.f4812f);
            }
        }
        this.f4808b = eVar2;
        ArrayList<q> arrayList = this.f4760k;
        int i4 = this.f4812f;
        arrayList.add(i4 == 0 ? eVar2.f4648d : i4 == 1 ? eVar2.f4650e : null);
        r.e eVarN = eVar2.n(this.f4812f);
        while (eVarN != null) {
            ArrayList<q> arrayList2 = this.f4760k;
            int i5 = this.f4812f;
            arrayList2.add(i5 == 0 ? eVarN.f4648d : i5 == 1 ? eVarN.f4650e : null);
            eVarN = eVarN.n(this.f4812f);
        }
        for (q qVar : this.f4760k) {
            int i6 = this.f4812f;
            if (i6 == 0) {
                qVar.f4808b.f4644b = this;
            } else if (i6 == 1) {
                qVar.f4808b.f4646c = this;
            }
        }
        if ((this.f4812f == 0 && ((r.f) this.f4808b.U).f4688v0) && this.f4760k.size() > 1) {
            ArrayList<q> arrayList3 = this.f4760k;
            this.f4808b = arrayList3.get(arrayList3.size() - 1).f4808b;
        }
        this.f4761l = this.f4812f == 0 ? this.f4808b.f4661j0 : this.f4808b.f4663k0;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0194  */
    /* JADX WARN: Code duplicated, block: B:294:0x00e0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d8 A[ADDED_TO_REGION] */
    @Override // s.q, s.d
    public void a(d dVar) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f4;
        boolean z3;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f5;
        g gVar = this.f4814h;
        if (gVar.f4779j) {
            g gVar2 = this.f4815i;
            if (gVar2.f4779j) {
                r.e eVar = this.f4808b.U;
                boolean z4 = eVar instanceof r.f ? ((r.f) eVar).f4688v0 : false;
                int i16 = gVar2.f4776g - gVar.f4776g;
                int size = this.f4760k.size();
                int i17 = 0;
                while (true) {
                    i3 = -1;
                    i4 = 8;
                    if (i17 >= size) {
                        i17 = -1;
                        break;
                    } else if (this.f4760k.get(i17).f4808b.f4657h0 != 8) {
                        break;
                    } else {
                        i17++;
                    }
                }
                int i18 = size - 1;
                for (int i19 = i18; i19 >= 0; i19--) {
                    if (this.f4760k.get(i19).f4808b.f4657h0 != 8) {
                        i3 = i19;
                        break;
                    }
                }
                int i20 = 0;
                while (true) {
                    int i21 = 3;
                    if (i20 >= 2) {
                        i5 = 0;
                        i6 = 0;
                        i7 = 0;
                        f4 = 0.0f;
                        break;
                    }
                    int i22 = 0;
                    i7 = 0;
                    int i23 = 0;
                    int i24 = 0;
                    f4 = 0.0f;
                    while (i22 < size) {
                        q qVar = this.f4760k.get(i22);
                        r.e eVar2 = qVar.f4808b;
                        if (eVar2.f4657h0 != i4) {
                            i24++;
                            if (i22 > 0 && i22 >= i17) {
                                i7 += qVar.f4814h.f4775f;
                            }
                            h hVar = qVar.f4811e;
                            int i25 = hVar.f4776g;
                            boolean z5 = qVar.f4810d != i21;
                            if (z5) {
                                int i26 = this.f4812f;
                                if (i26 == 0 && !eVar2.f4648d.f4811e.f4779j) {
                                    return;
                                }
                                if (i26 == 1 && !eVar2.f4650e.f4811e.f4779j) {
                                    return;
                                } else {
                                    i14 = i25;
                                }
                            } else {
                                i14 = i25;
                                if (qVar.f4807a == 1 && i20 == 0) {
                                    i15 = hVar.f4791m;
                                    i23++;
                                } else {
                                    if (hVar.f4779j) {
                                        i15 = i14;
                                    }
                                    if (z5) {
                                        i7 += i15;
                                    } else {
                                        i23++;
                                        f5 = eVar2.f4665l0[this.f4812f];
                                        if (f5 >= 0.0f) {
                                            f4 += f5;
                                        }
                                    }
                                    if (i22 >= i18 && i22 < i3) {
                                        i7 += -qVar.f4815i.f4775f;
                                    }
                                }
                                z5 = true;
                                if (z5) {
                                    i23++;
                                    f5 = eVar2.f4665l0[this.f4812f];
                                    if (f5 >= 0.0f) {
                                        f4 += f5;
                                    }
                                } else {
                                    i7 += i15;
                                }
                                if (i22 >= i18) {
                                }
                            }
                            i15 = i14;
                            if (z5) {
                                i23++;
                                f5 = eVar2.f4665l0[this.f4812f];
                                if (f5 >= 0.0f) {
                                    f4 += f5;
                                }
                            } else {
                                i7 += i15;
                            }
                            if (i22 >= i18) {
                            }
                        }
                        i22++;
                        i4 = 8;
                        i21 = 3;
                    }
                    if (i7 < i16 || i23 == 0) {
                        i5 = i23;
                        i6 = i24;
                        break;
                    } else {
                        i20++;
                        i4 = 8;
                    }
                }
                int i27 = this.f4814h.f4776g;
                if (z4) {
                    i27 = this.f4815i.f4776g;
                }
                if (i7 > i16) {
                    int i28 = (int) (((i7 - i16) / 2.0f) + 0.5f);
                    i27 = z4 ? i27 + i28 : i27 - i28;
                }
                if (i5 > 0) {
                    float f6 = i16 - i7;
                    int i29 = (int) ((f6 / i5) + 0.5f);
                    int i30 = 0;
                    int i31 = 0;
                    while (i30 < size) {
                        q qVar2 = this.f4760k.get(i30);
                        int i32 = i29;
                        r.e eVar3 = qVar2.f4808b;
                        int i33 = i7;
                        int i34 = i27;
                        if (eVar3.f4657h0 != 8 && qVar2.f4810d == 3) {
                            h hVar2 = qVar2.f4811e;
                            if (hVar2.f4779j) {
                                z4 = z4;
                            } else {
                                int i35 = f4 > 0.0f ? (int) (((eVar3.f4665l0[this.f4812f] * f6) / f4) + 0.5f) : i32;
                                if (this.f4812f == 0) {
                                    i12 = eVar3.f4678u;
                                    i13 = eVar3.f4677t;
                                } else {
                                    i12 = eVar3.f4681x;
                                    i13 = eVar3.f4680w;
                                }
                                int iMax = Math.max(i13, qVar2.f4807a == 1 ? Math.min(i35, hVar2.f4791m) : i35);
                                if (i12 > 0) {
                                    iMax = Math.min(i12, iMax);
                                }
                                if (iMax != i35) {
                                    i31++;
                                    i35 = iMax;
                                }
                                qVar2.f4811e.c(i35);
                            }
                        } else {
                            z4 = z4;
                        }
                        i30++;
                        i29 = i32;
                        i7 = i33;
                        i27 = i34;
                        z4 = z4;
                        f6 = f6;
                        i6 = i6;
                    }
                    z3 = z4;
                    i8 = i6;
                    i9 = i27;
                    int i36 = i7;
                    if (i31 > 0) {
                        i5 -= i31;
                        int i37 = 0;
                        for (int i38 = 0; i38 < size; i38++) {
                            q qVar3 = this.f4760k.get(i38);
                            if (qVar3.f4808b.f4657h0 != 8) {
                                if (i38 > 0 && i38 >= i17) {
                                    i37 += qVar3.f4814h.f4775f;
                                }
                                i37 += qVar3.f4811e.f4776g;
                                if (i38 < i18 && i38 < i3) {
                                    i37 += -qVar3.f4815i.f4775f;
                                }
                            }
                        }
                        i7 = i37;
                    } else {
                        i7 = i36;
                    }
                    i11 = 2;
                    if (this.f4761l == 2 && i31 == 0) {
                        i10 = 0;
                        this.f4761l = 0;
                    } else {
                        i10 = 0;
                    }
                } else {
                    z3 = z4;
                    i8 = i6;
                    i9 = i27;
                    i10 = 0;
                    i11 = 2;
                }
                if (i7 > i16) {
                    this.f4761l = i11;
                }
                if (i8 > 0 && i5 == 0 && i17 == i3) {
                    this.f4761l = i11;
                }
                int i39 = this.f4761l;
                if (i39 == 1) {
                    int i40 = i8;
                    int i41 = i40 > 1 ? (i16 - i7) / (i40 - 1) : i40 == 1 ? (i16 - i7) / 2 : i10;
                    if (i5 > 0) {
                        i41 = i10;
                    }
                    int i42 = i9;
                    for (int i43 = i10; i43 < size; i43++) {
                        q qVar4 = this.f4760k.get(z3 ? size - (i43 + 1) : i43);
                        if (qVar4.f4808b.f4657h0 == 8) {
                            qVar4.f4814h.c(i42);
                            qVar4.f4815i.c(i42);
                        } else {
                            if (i43 > 0) {
                                i42 = z3 ? i42 - i41 : i42 + i41;
                            }
                            if (i43 > 0 && i43 >= i17) {
                                i42 = z3 ? i42 - qVar4.f4814h.f4775f : i42 + qVar4.f4814h.f4775f;
                            }
                            if (z3) {
                                qVar4.f4815i.c(i42);
                            } else {
                                qVar4.f4814h.c(i42);
                            }
                            h hVar3 = qVar4.f4811e;
                            int i44 = hVar3.f4776g;
                            if (qVar4.f4810d == 3 && qVar4.f4807a == 1) {
                                i44 = hVar3.f4791m;
                            }
                            i42 = z3 ? i42 - i44 : i42 + i44;
                            if (z3) {
                                qVar4.f4814h.c(i42);
                            } else {
                                qVar4.f4815i.c(i42);
                            }
                            qVar4.f4813g = true;
                            if (i43 < i18 && i43 < i3) {
                                i42 = z3 ? i42 - (-qVar4.f4815i.f4775f) : i42 + (-qVar4.f4815i.f4775f);
                            }
                        }
                    }
                    return;
                }
                int i45 = i8;
                if (i39 == 0) {
                    int i46 = (i16 - i7) / (i45 + 1);
                    if (i5 > 0) {
                        i46 = i10;
                    }
                    int i47 = i9;
                    for (int i48 = i10; i48 < size; i48++) {
                        q qVar5 = this.f4760k.get(z3 ? size - (i48 + 1) : i48);
                        if (qVar5.f4808b.f4657h0 == 8) {
                            qVar5.f4814h.c(i47);
                            qVar5.f4815i.c(i47);
                        } else {
                            int i49 = z3 ? i47 - i46 : i47 + i46;
                            if (i48 > 0 && i48 >= i17) {
                                i49 = z3 ? i49 - qVar5.f4814h.f4775f : i49 + qVar5.f4814h.f4775f;
                            }
                            if (z3) {
                                qVar5.f4815i.c(i49);
                            } else {
                                qVar5.f4814h.c(i49);
                            }
                            h hVar4 = qVar5.f4811e;
                            int iMin = hVar4.f4776g;
                            if (qVar5.f4810d == 3 && qVar5.f4807a == 1) {
                                iMin = Math.min(iMin, hVar4.f4791m);
                            }
                            i47 = z3 ? i49 - iMin : i49 + iMin;
                            if (z3) {
                                qVar5.f4814h.c(i47);
                            } else {
                                qVar5.f4815i.c(i47);
                            }
                            if (i48 < i18 && i48 < i3) {
                                i47 = z3 ? i47 - (-qVar5.f4815i.f4775f) : i47 + (-qVar5.f4815i.f4775f);
                            }
                        }
                    }
                    return;
                }
                if (i39 == 2) {
                    float f7 = this.f4812f == 0 ? this.f4808b.f4651e0 : this.f4808b.f4653f0;
                    if (z3) {
                        f7 = 1.0f - f7;
                    }
                    int i50 = (int) (((i16 - i7) * f7) + 0.5f);
                    if (i50 < 0 || i5 > 0) {
                        i50 = i10;
                    }
                    int i51 = z3 ? i9 - i50 : i9 + i50;
                    for (int i52 = i10; i52 < size; i52++) {
                        q qVar6 = this.f4760k.get(z3 ? size - (i52 + 1) : i52);
                        if (qVar6.f4808b.f4657h0 == 8) {
                            qVar6.f4814h.c(i51);
                            qVar6.f4815i.c(i51);
                        } else {
                            if (i52 > 0 && i52 >= i17) {
                                i51 = z3 ? i51 - qVar6.f4814h.f4775f : i51 + qVar6.f4814h.f4775f;
                            }
                            if (z3) {
                                qVar6.f4815i.c(i51);
                            } else {
                                qVar6.f4814h.c(i51);
                            }
                            h hVar5 = qVar6.f4811e;
                            int i53 = hVar5.f4776g;
                            if (qVar6.f4810d == 3 && qVar6.f4807a == 1) {
                                i53 = hVar5.f4791m;
                            }
                            i51 = z3 ? i51 - i53 : i51 + i53;
                            if (z3) {
                                qVar6.f4814h.c(i51);
                            } else {
                                qVar6.f4815i.c(i51);
                            }
                            if (i52 < i18 && i52 < i3) {
                                i51 = z3 ? i51 - (-qVar6.f4815i.f4775f) : i51 + (-qVar6.f4815i.f4775f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // s.q
    public void d() {
        Iterator<q> it = this.f4760k.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        int size = this.f4760k.size();
        if (size < 1) {
            return;
        }
        r.e eVar = this.f4760k.get(0).f4808b;
        r.e eVar2 = this.f4760k.get(size - 1).f4808b;
        if (this.f4812f == 0) {
            r.d dVar = eVar.I;
            r.d dVar2 = eVar2.K;
            g gVarI = i(dVar, 0);
            int iD = dVar.d();
            r.e eVarM = m();
            if (eVarM != null) {
                iD = eVarM.I.d();
            }
            if (gVarI != null) {
                g gVar = this.f4814h;
                gVar.f4781l.add(gVarI);
                gVar.f4775f = iD;
                gVarI.f4780k.add(gVar);
            }
            g gVarI2 = i(dVar2, 0);
            int iD2 = dVar2.d();
            r.e eVarN = n();
            if (eVarN != null) {
                iD2 = eVarN.K.d();
            }
            if (gVarI2 != null) {
                g gVar2 = this.f4815i;
                gVar2.f4781l.add(gVarI2);
                gVar2.f4775f = -iD2;
                gVarI2.f4780k.add(gVar2);
            }
        } else {
            r.d dVar3 = eVar.J;
            r.d dVar4 = eVar2.L;
            g gVarI3 = i(dVar3, 1);
            int iD3 = dVar3.d();
            r.e eVarM2 = m();
            if (eVarM2 != null) {
                iD3 = eVarM2.J.d();
            }
            if (gVarI3 != null) {
                g gVar3 = this.f4814h;
                gVar3.f4781l.add(gVarI3);
                gVar3.f4775f = iD3;
                gVarI3.f4780k.add(gVar3);
            }
            g gVarI4 = i(dVar4, 1);
            int iD4 = dVar4.d();
            r.e eVarN2 = n();
            if (eVarN2 != null) {
                iD4 = eVarN2.L.d();
            }
            if (gVarI4 != null) {
                g gVar4 = this.f4815i;
                gVar4.f4781l.add(gVarI4);
                gVar4.f4775f = -iD4;
                gVarI4.f4780k.add(gVar4);
            }
        }
        this.f4814h.f4770a = this;
        this.f4815i.f4770a = this;
    }

    @Override // s.q
    public void e() {
        for (int i3 = 0; i3 < this.f4760k.size(); i3++) {
            this.f4760k.get(i3).e();
        }
    }

    @Override // s.q
    public void f() {
        this.f4809c = null;
        Iterator<q> it = this.f4760k.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // s.q
    public long j() {
        int size = this.f4760k.size();
        long j3 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            q qVar = this.f4760k.get(i3);
            j3 = ((long) qVar.f4815i.f4775f) + qVar.j() + j3 + ((long) qVar.f4814h.f4775f);
        }
        return j3;
    }

    @Override // s.q
    public boolean k() {
        int size = this.f4760k.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!this.f4760k.get(i3).k()) {
                return false;
            }
        }
        return true;
    }

    public final r.e m() {
        for (int i3 = 0; i3 < this.f4760k.size(); i3++) {
            r.e eVar = this.f4760k.get(i3).f4808b;
            if (eVar.f4657h0 != 8) {
                return eVar;
            }
        }
        return null;
    }

    public final r.e n() {
        for (int size = this.f4760k.size() - 1; size >= 0; size--) {
            r.e eVar = this.f4760k.get(size).f4808b;
            if (eVar.f4657h0 != 8) {
                return eVar;
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f4812f == 0 ? "horizontal : " : "vertical : ");
        for (q qVar : this.f4760k) {
            sb.append("<");
            sb.append(qVar);
            sb.append("> ");
        }
        return sb.toString();
    }
}

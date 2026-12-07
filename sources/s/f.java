package s;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r.f f4762a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r.f f4765d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b.InterfaceC0077b f4767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b.a f4768g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<n> f4769h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4763b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4764c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<q> f4766e = new ArrayList<>();

    public f(r.f fVar) {
        new ArrayList();
        this.f4767f = null;
        this.f4768g = new b.a();
        this.f4769h = new ArrayList<>();
        this.f4762a = fVar;
        this.f4765d = fVar;
    }

    public final void a(g gVar, int i3, int i4, g gVar2, ArrayList<n> arrayList, n nVar) {
        q qVar = gVar.f4773d;
        if (qVar.f4809c == null) {
            r.f fVar = this.f4762a;
            if (qVar == fVar.f4648d || qVar == fVar.f4650e) {
                return;
            }
            if (nVar == null) {
                nVar = new n(qVar, i4);
                arrayList.add(nVar);
            }
            qVar.f4809c = nVar;
            nVar.f4798b.add(qVar);
            for (d dVar : qVar.f4814h.f4780k) {
                if (dVar instanceof g) {
                    a((g) dVar, i3, 0, gVar2, arrayList, nVar);
                }
            }
            for (d dVar2 : qVar.f4815i.f4780k) {
                if (dVar2 instanceof g) {
                    a((g) dVar2, i3, 1, gVar2, arrayList, nVar);
                }
            }
            if (i3 == 1 && (qVar instanceof o)) {
                for (d dVar3 : ((o) qVar).f4799k.f4780k) {
                    if (dVar3 instanceof g) {
                        a((g) dVar3, i3, 2, gVar2, arrayList, nVar);
                    }
                }
            }
            Iterator<g> it = qVar.f4814h.f4781l.iterator();
            while (it.hasNext()) {
                a(it.next(), i3, 0, gVar2, arrayList, nVar);
            }
            Iterator<g> it2 = qVar.f4815i.f4781l.iterator();
            while (it2.hasNext()) {
                a(it2.next(), i3, 1, gVar2, arrayList, nVar);
            }
            if (i3 == 1 && (qVar instanceof o)) {
                Iterator<g> it3 = ((o) qVar).f4799k.f4781l.iterator();
                while (it3.hasNext()) {
                    a(it3.next(), i3, 2, gVar2, arrayList, nVar);
                }
            }
        }
    }

    public final boolean b(r.f fVar) {
        int iR;
        int i3;
        int iL;
        int i4;
        for (r.e eVar : fVar.f4702q0) {
            int[] iArr = eVar.T;
            int i5 = iArr[0];
            int i6 = iArr[1];
            if (eVar.f4657h0 == 8) {
                eVar.f4642a = true;
            } else {
                float f4 = eVar.f4679v;
                if (f4 < 1.0f && i5 == 3) {
                    eVar.f4674q = 2;
                }
                float f5 = eVar.f4682y;
                if (f5 < 1.0f && i6 == 3) {
                    eVar.f4675r = 2;
                }
                if (eVar.X > 0.0f) {
                    if (i5 == 3 && (i6 == 2 || i6 == 1)) {
                        eVar.f4674q = 3;
                    } else if (i6 == 3 && (i5 == 2 || i5 == 1)) {
                        eVar.f4675r = 3;
                    } else if (i5 == 3 && i6 == 3) {
                        if (eVar.f4674q == 0) {
                            eVar.f4674q = 3;
                        }
                        if (eVar.f4675r == 0) {
                            eVar.f4675r = 3;
                        }
                    }
                }
                int i7 = (i5 == 3 && eVar.f4674q == 1 && (eVar.I.f4629f == null || eVar.K.f4629f == null)) ? 2 : i5;
                int i8 = (i6 == 3 && eVar.f4675r == 1 && (eVar.J.f4629f == null || eVar.L.f4629f == null)) ? 2 : i6;
                m mVar = eVar.f4648d;
                mVar.f4810d = i7;
                int i9 = eVar.f4674q;
                mVar.f4807a = i9;
                o oVar = eVar.f4650e;
                oVar.f4810d = i8;
                int i10 = eVar.f4675r;
                oVar.f4807a = i10;
                if ((i7 == 4 || i7 == 1 || i7 == 2) && (i8 == 4 || i8 == 1 || i8 == 2)) {
                    int iR2 = eVar.r();
                    if (i7 == 4) {
                        iR = (fVar.r() - eVar.I.f4630g) - eVar.K.f4630g;
                        i3 = 1;
                    } else {
                        iR = iR2;
                        i3 = i7;
                    }
                    int iL2 = eVar.l();
                    if (i8 == 4) {
                        iL = (fVar.l() - eVar.J.f4630g) - eVar.L.f4630g;
                        i4 = 1;
                    } else {
                        iL = iL2;
                        i4 = i8;
                    }
                    f(eVar, i3, iR, i4, iL);
                    eVar.f4648d.f4811e.c(eVar.r());
                    eVar.f4650e.f4811e.c(eVar.l());
                    eVar.f4642a = true;
                } else {
                    if (i7 == 3 && (i8 == 2 || i8 == 1)) {
                        if (i9 == 3) {
                            if (i8 == 2) {
                                f(eVar, 2, 0, 2, 0);
                            }
                            int iL3 = eVar.l();
                            f(eVar, 1, (int) ((iL3 * eVar.X) + 0.5f), 1, iL3);
                            eVar.f4648d.f4811e.c(eVar.r());
                            eVar.f4650e.f4811e.c(eVar.l());
                            eVar.f4642a = true;
                        } else if (i9 == 1) {
                            f(eVar, 2, 0, i8, 0);
                            eVar.f4648d.f4811e.f4791m = eVar.r();
                        } else if (i9 == 2) {
                            int[] iArr2 = fVar.T;
                            if (iArr2[0] == 1 || iArr2[0] == 4) {
                                f(eVar, 1, (int) ((f4 * fVar.r()) + 0.5f), i8, eVar.l());
                                eVar.f4648d.f4811e.c(eVar.r());
                                eVar.f4650e.f4811e.c(eVar.l());
                                eVar.f4642a = true;
                            }
                        } else {
                            r.d[] dVarArr = eVar.Q;
                            if (dVarArr[0].f4629f == null || dVarArr[1].f4629f == null) {
                                f(eVar, 2, 0, i8, 0);
                                eVar.f4648d.f4811e.c(eVar.r());
                                eVar.f4650e.f4811e.c(eVar.l());
                                eVar.f4642a = true;
                            }
                        }
                    }
                    if (i8 == 3 && (i7 == 2 || i7 == 1)) {
                        if (i10 == 3) {
                            if (i7 == 2) {
                                f(eVar, 2, 0, 2, 0);
                            }
                            int iR3 = eVar.r();
                            float f6 = eVar.X;
                            if (eVar.Y == -1) {
                                f6 = 1.0f / f6;
                            }
                            f(eVar, 1, iR3, 1, (int) ((iR3 * f6) + 0.5f));
                            eVar.f4648d.f4811e.c(eVar.r());
                            eVar.f4650e.f4811e.c(eVar.l());
                            eVar.f4642a = true;
                        } else if (i10 == 1) {
                            f(eVar, i7, 0, 2, 0);
                            eVar.f4650e.f4811e.f4791m = eVar.l();
                        } else if (i10 == 2) {
                            int[] iArr3 = fVar.T;
                            if (iArr3[1] == 1 || iArr3[1] == 4) {
                                f(eVar, i7, eVar.r(), 1, (int) ((f5 * fVar.l()) + 0.5f));
                                eVar.f4648d.f4811e.c(eVar.r());
                                eVar.f4650e.f4811e.c(eVar.l());
                                eVar.f4642a = true;
                            }
                        } else {
                            r.d[] dVarArr2 = eVar.Q;
                            if (dVarArr2[2].f4629f == null || dVarArr2[3].f4629f == null) {
                                f(eVar, 2, 0, i8, 0);
                                eVar.f4648d.f4811e.c(eVar.r());
                                eVar.f4650e.f4811e.c(eVar.l());
                                eVar.f4642a = true;
                            }
                        }
                    }
                    if (i7 == 3 && i8 == 3) {
                        if (i9 == 1 || i10 == 1) {
                            f(eVar, 2, 0, 2, 0);
                            eVar.f4648d.f4811e.f4791m = eVar.r();
                            eVar.f4650e.f4811e.f4791m = eVar.l();
                        } else if (i10 == 2 && i9 == 2) {
                            int[] iArr4 = fVar.T;
                            if (iArr4[0] == 1 && iArr4[1] == 1) {
                                f(eVar, 1, (int) ((f4 * fVar.r()) + 0.5f), 1, (int) ((f5 * fVar.l()) + 0.5f));
                                eVar.f4648d.f4811e.c(eVar.r());
                                eVar.f4650e.f4811e.c(eVar.l());
                                eVar.f4642a = true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public void c() {
        ArrayList<q> arrayList = this.f4766e;
        arrayList.clear();
        this.f4765d.f4648d.f();
        this.f4765d.f4650e.f();
        arrayList.add(this.f4765d.f4648d);
        arrayList.add(this.f4765d.f4650e);
        HashSet hashSet = null;
        for (r.e eVar : this.f4765d.f4702q0) {
            if (eVar instanceof r.g) {
                arrayList.add(new k(eVar));
            } else {
                if (eVar.x()) {
                    if (eVar.f4644b == null) {
                        eVar.f4644b = new c(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f4644b);
                } else {
                    arrayList.add(eVar.f4648d);
                }
                if (eVar.y()) {
                    if (eVar.f4646c == null) {
                        eVar.f4646c = new c(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f4646c);
                } else {
                    arrayList.add(eVar.f4650e);
                }
                if (eVar instanceof r.i) {
                    arrayList.add(new l(eVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<q> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
        for (q qVar : arrayList) {
            if (qVar.f4808b != this.f4765d) {
                qVar.d();
            }
        }
        this.f4769h.clear();
        n.f4796c = 0;
        e(this.f4762a.f4648d, 0, this.f4769h);
        e(this.f4762a.f4650e, 1, this.f4769h);
        this.f4763b = false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x0064 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:48:0x0109  */
    public final int d(r.f fVar, int i3) {
        q qVar;
        q qVar2;
        boolean zContains;
        boolean zContains2;
        long j3;
        float f4;
        long j4;
        f fVar2 = this;
        int size = fVar2.f4769h.size();
        long jMax = 0;
        int i4 = 0;
        long j5 = 0;
        while (i4 < size) {
            n nVar = fVar2.f4769h.get(i4);
            q qVar3 = nVar.f4797a;
            if (qVar3 instanceof c) {
                if (((c) qVar3).f4812f == i3) {
                    if (i3 == 0) {
                        qVar = fVar.f4648d;
                    } else {
                        qVar = fVar.f4650e;
                    }
                    g gVar = qVar.f4814h;
                    if (i3 == 0) {
                        qVar2 = fVar.f4648d;
                    } else {
                        qVar2 = fVar.f4650e;
                    }
                    g gVar2 = qVar2.f4815i;
                    zContains = qVar3.f4814h.f4781l.contains(gVar);
                    zContains2 = nVar.f4797a.f4815i.f4781l.contains(gVar2);
                    j3 = nVar.f4797a.j();
                    if (!zContains && zContains2) {
                        long jB = nVar.b(nVar.f4797a.f4814h, j5);
                        long jA = nVar.a(nVar.f4797a.f4815i, j5);
                        long j6 = jB - j3;
                        q qVar4 = nVar.f4797a;
                        int i5 = qVar4.f4815i.f4775f;
                        if (j6 >= (-i5)) {
                            j6 += (long) i5;
                        }
                        long j7 = (-jA) - j3;
                        long j8 = qVar4.f4814h.f4775f;
                        long j9 = j7 - j8;
                        if (j9 >= j8) {
                            j9 -= j8;
                        }
                        r.e eVar = qVar4.f4808b;
                        Objects.requireNonNull(eVar);
                        if (i3 == 0) {
                            f4 = eVar.f4651e0;
                        } else {
                            f4 = i3 == 1 ? eVar.f4653f0 : -1.0f;
                        }
                        if (f4 > 0.0f) {
                            j4 = (long) ((j6 / (1.0f - f4)) + (j9 / f4));
                        } else {
                            j4 = 0;
                        }
                        float f5 = j4;
                        long jA2 = ((long) ((f5 * f4) + 0.5f)) + j3 + ((long) e.a(1.0f, f4, f5, 0.5f));
                        q qVar5 = nVar.f4797a;
                        j5 = (((long) qVar5.f4814h.f4775f) + jA2) - ((long) qVar5.f4815i.f4775f);
                    } else if (zContains) {
                        g gVar3 = nVar.f4797a.f4814h;
                        j5 = Math.max(nVar.b(gVar3, gVar3.f4775f), ((long) nVar.f4797a.f4814h.f4775f) + j3);
                    } else if (zContains2) {
                        g gVar4 = nVar.f4797a.f4815i;
                        j5 = Math.max(-nVar.a(gVar4, gVar4.f4775f), ((long) (-nVar.f4797a.f4815i.f4775f)) + j3);
                    } else {
                        q qVar6 = nVar.f4797a;
                        j5 = (qVar6.j() + ((long) qVar6.f4814h.f4775f)) - ((long) nVar.f4797a.f4815i.f4775f);
                    }
                }
            } else if (i3 == 0) {
                if (qVar3 instanceof m) {
                    if (i3 == 0) {
                        qVar = fVar.f4648d;
                    } else {
                        qVar = fVar.f4650e;
                    }
                    g gVar5 = qVar.f4814h;
                    if (i3 == 0) {
                        qVar2 = fVar.f4648d;
                    } else {
                        qVar2 = fVar.f4650e;
                    }
                    g gVar6 = qVar2.f4815i;
                    zContains = qVar3.f4814h.f4781l.contains(gVar5);
                    zContains2 = nVar.f4797a.f4815i.f4781l.contains(gVar6);
                    j3 = nVar.f4797a.j();
                    if (!zContains) {
                        if (zContains) {
                            g gVar7 = nVar.f4797a.f4814h;
                            j5 = Math.max(nVar.b(gVar7, gVar7.f4775f), ((long) nVar.f4797a.f4814h.f4775f) + j3);
                        } else if (zContains2) {
                            g gVar8 = nVar.f4797a.f4815i;
                            j5 = Math.max(-nVar.a(gVar8, gVar8.f4775f), ((long) (-nVar.f4797a.f4815i.f4775f)) + j3);
                        } else {
                            q qVar7 = nVar.f4797a;
                            j5 = (qVar7.j() + ((long) qVar7.f4814h.f4775f)) - ((long) nVar.f4797a.f4815i.f4775f);
                        }
                    } else if (zContains) {
                        g gVar9 = nVar.f4797a.f4814h;
                        j5 = Math.max(nVar.b(gVar9, gVar9.f4775f), ((long) nVar.f4797a.f4814h.f4775f) + j3);
                    } else if (zContains2) {
                        g gVar10 = nVar.f4797a.f4815i;
                        j5 = Math.max(-nVar.a(gVar10, gVar10.f4775f), ((long) (-nVar.f4797a.f4815i.f4775f)) + j3);
                    } else {
                        q qVar8 = nVar.f4797a;
                        j5 = (qVar8.j() + ((long) qVar8.f4814h.f4775f)) - ((long) nVar.f4797a.f4815i.f4775f);
                    }
                }
            } else if (qVar3 instanceof o) {
                if (i3 == 0) {
                    qVar = fVar.f4648d;
                } else {
                    qVar = fVar.f4650e;
                }
                g gVar11 = qVar.f4814h;
                if (i3 == 0) {
                    qVar2 = fVar.f4648d;
                } else {
                    qVar2 = fVar.f4650e;
                }
                g gVar12 = qVar2.f4815i;
                zContains = qVar3.f4814h.f4781l.contains(gVar11);
                zContains2 = nVar.f4797a.f4815i.f4781l.contains(gVar12);
                j3 = nVar.f4797a.j();
                if (!zContains) {
                    if (zContains) {
                        g gVar13 = nVar.f4797a.f4814h;
                        j5 = Math.max(nVar.b(gVar13, gVar13.f4775f), ((long) nVar.f4797a.f4814h.f4775f) + j3);
                    } else if (zContains2) {
                        g gVar14 = nVar.f4797a.f4815i;
                        j5 = Math.max(-nVar.a(gVar14, gVar14.f4775f), ((long) (-nVar.f4797a.f4815i.f4775f)) + j3);
                    } else {
                        q qVar9 = nVar.f4797a;
                        j5 = (qVar9.j() + ((long) qVar9.f4814h.f4775f)) - ((long) nVar.f4797a.f4815i.f4775f);
                    }
                } else if (zContains) {
                    g gVar15 = nVar.f4797a.f4814h;
                    j5 = Math.max(nVar.b(gVar15, gVar15.f4775f), ((long) nVar.f4797a.f4814h.f4775f) + j3);
                } else if (zContains2) {
                    g gVar16 = nVar.f4797a.f4815i;
                    j5 = Math.max(-nVar.a(gVar16, gVar16.f4775f), ((long) (-nVar.f4797a.f4815i.f4775f)) + j3);
                } else {
                    q qVar10 = nVar.f4797a;
                    j5 = (qVar10.j() + ((long) qVar10.f4814h.f4775f)) - ((long) nVar.f4797a.f4815i.f4775f);
                }
            }
            jMax = Math.max(jMax, j5);
            i4++;
            j5 = 0;
            fVar2 = this;
        }
        return (int) jMax;
    }

    public final void e(q qVar, int i3, ArrayList<n> arrayList) {
        for (d dVar : qVar.f4814h.f4780k) {
            if (dVar instanceof g) {
                a((g) dVar, i3, 0, qVar.f4815i, arrayList, null);
            } else if (dVar instanceof q) {
                a(((q) dVar).f4814h, i3, 0, qVar.f4815i, arrayList, null);
            }
        }
        for (d dVar2 : qVar.f4815i.f4780k) {
            if (dVar2 instanceof g) {
                a((g) dVar2, i3, 1, qVar.f4814h, arrayList, null);
            } else if (dVar2 instanceof q) {
                a(((q) dVar2).f4815i, i3, 1, qVar.f4814h, arrayList, null);
            }
        }
        if (i3 == 1) {
            for (d dVar3 : ((o) qVar).f4799k.f4780k) {
                if (dVar3 instanceof g) {
                    a((g) dVar3, i3, 2, null, arrayList, null);
                }
            }
        }
    }

    public final void f(r.e eVar, int i3, int i4, int i5, int i6) {
        b.a aVar = this.f4768g;
        aVar.f4750a = i3;
        aVar.f4751b = i5;
        aVar.f4752c = i4;
        aVar.f4753d = i6;
        ((ConstraintLayout.b) this.f4767f).b(eVar, aVar);
        eVar.N(this.f4768g.f4754e);
        eVar.I(this.f4768g.f4755f);
        b.a aVar2 = this.f4768g;
        eVar.D = aVar2.f4757h;
        eVar.F(aVar2.f4756g);
    }

    public void g() {
        h hVar;
        for (r.e eVar : this.f4762a.f4702q0) {
            if (!eVar.f4642a) {
                int[] iArr = eVar.T;
                boolean z3 = false;
                int i3 = iArr[0];
                int i4 = iArr[1];
                int i5 = eVar.f4674q;
                int i6 = eVar.f4675r;
                boolean z4 = i3 == 2 || (i3 == 3 && i5 == 1);
                if (i4 == 2 || (i4 == 3 && i6 == 1)) {
                    z3 = true;
                }
                h hVar2 = eVar.f4648d.f4811e;
                boolean z5 = hVar2.f4779j;
                h hVar3 = eVar.f4650e.f4811e;
                boolean z6 = hVar3.f4779j;
                if (z5 && z6) {
                    f(eVar, 1, hVar2.f4776g, 1, hVar3.f4776g);
                    eVar.f4642a = true;
                } else if (z5 && z3) {
                    f(eVar, 1, hVar2.f4776g, 2, hVar3.f4776g);
                    if (i4 == 3) {
                        eVar.f4650e.f4811e.f4791m = eVar.l();
                    } else {
                        eVar.f4650e.f4811e.c(eVar.l());
                        eVar.f4642a = true;
                    }
                } else if (z6 && z4) {
                    f(eVar, 2, hVar2.f4776g, 1, hVar3.f4776g);
                    if (i3 == 3) {
                        eVar.f4648d.f4811e.f4791m = eVar.r();
                    } else {
                        eVar.f4648d.f4811e.c(eVar.r());
                        eVar.f4642a = true;
                    }
                }
                if (eVar.f4642a && (hVar = eVar.f4650e.f4800l) != null) {
                    hVar.c(eVar.f4645b0);
                }
            }
        }
    }
}

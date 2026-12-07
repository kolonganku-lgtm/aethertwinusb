package s;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b.a f4792a = new b.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f4793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f4794c;

    public static boolean a(r.e eVar) {
        int iM = eVar.m();
        int iQ = eVar.q();
        r.e eVar2 = eVar.U;
        r.f fVar = eVar2 != null ? (r.f) eVar2 : null;
        if (fVar != null) {
            fVar.m();
        }
        if (fVar != null) {
            fVar.q();
        }
        boolean z3 = iM == 1 || eVar.A() || iM == 2 || (iM == 3 && eVar.f4674q == 0 && eVar.X == 0.0f && eVar.u(0)) || (iM == 3 && eVar.f4674q == 1 && eVar.v(0, eVar.r()));
        boolean z4 = iQ == 1 || eVar.B() || iQ == 2 || (iQ == 3 && eVar.f4675r == 0 && eVar.X == 0.0f && eVar.u(1)) || (iM == 3 && eVar.f4675r == 1 && eVar.v(1, eVar.l()));
        if (eVar.X <= 0.0f || !(z3 || z4)) {
            return z3 && z4;
        }
        return true;
    }

    public static void b(int i3, r.e eVar, b.InterfaceC0077b interfaceC0077b, boolean z3) {
        r.d dVar;
        r.d dVar2;
        r.d dVar3;
        r.d dVar4;
        r.d dVar5;
        if (eVar.f4664l) {
            return;
        }
        f4793b++;
        if (!(eVar instanceof r.f) && eVar.z() && a(eVar)) {
            r.f.Z(eVar, interfaceC0077b, new b.a(), 0);
        }
        r.d dVarI = eVar.i(r.d.a.LEFT);
        r.d dVarI2 = eVar.i(r.d.a.RIGHT);
        int iC = dVarI.c();
        int iC2 = dVarI2.c();
        HashSet<r.d> hashSet = dVarI.f4624a;
        float f4 = 0.0f;
        if (hashSet != null && dVarI.f4626c) {
            Iterator<r.d> it = hashSet.iterator();
            while (it.hasNext()) {
                r.d next = it.next();
                r.e eVar2 = next.f4627d;
                int i4 = i3 + 1;
                boolean zA = a(eVar2);
                if (eVar2.z() && zA) {
                    r.f.Z(eVar2, interfaceC0077b, new b.a(), 0);
                }
                if (eVar2.m() != 3 || zA) {
                    if (!eVar2.z()) {
                        r.d dVar6 = eVar2.I;
                        if (next == dVar6 && eVar2.K.f4629f == null) {
                            int iD = dVar6.d() + iC;
                            eVar2.G(iD, eVar2.r() + iD);
                            b(i4, eVar2, interfaceC0077b, z3);
                        } else {
                            r.d dVar7 = eVar2.K;
                            if (next == dVar7 && dVar6.f4629f == null) {
                                int iD2 = iC - dVar7.d();
                                eVar2.G(iD2 - eVar2.r(), iD2);
                                b(i4, eVar2, interfaceC0077b, z3);
                            } else if (next == dVar6 && (dVar3 = dVar7.f4629f) != null && dVar3.f4626c && !eVar2.x()) {
                                c(i4, interfaceC0077b, eVar2, z3);
                            }
                        }
                    }
                } else if (eVar2.m() == 3 && eVar2.f4678u >= 0 && eVar2.f4677t >= 0 && ((eVar2.f4657h0 == 8 || (eVar2.f4674q == 0 && eVar2.X == f4)) && !eVar2.x() && !eVar2.F)) {
                    r.d dVar8 = eVar2.I;
                    if (((next == dVar8 && (dVar5 = eVar2.K.f4629f) != null && dVar5.f4626c) || (next == eVar2.K && (dVar4 = dVar8.f4629f) != null && dVar4.f4626c)) && !eVar2.x()) {
                        d(i4, eVar, interfaceC0077b, eVar2, z3);
                    }
                }
                f4 = 0.0f;
            }
        }
        if (eVar instanceof r.g) {
            return;
        }
        HashSet<r.d> hashSet2 = dVarI2.f4624a;
        if (hashSet2 != null && dVarI2.f4626c) {
            Iterator<r.d> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                r.d next2 = it2.next();
                r.e eVar3 = next2.f4627d;
                int i5 = i3 + 1;
                boolean zA2 = a(eVar3);
                if (eVar3.z() && zA2) {
                    r.f.Z(eVar3, interfaceC0077b, new b.a(), 0);
                }
                r.d dVar9 = eVar3.I;
                boolean z4 = (next2 == dVar9 && (dVar2 = eVar3.K.f4629f) != null && dVar2.f4626c) || (next2 == eVar3.K && (dVar = dVar9.f4629f) != null && dVar.f4626c);
                if (eVar3.m() != 3 || zA2) {
                    if (!eVar3.z()) {
                        r.d dVar10 = eVar3.I;
                        if (next2 == dVar10 && eVar3.K.f4629f == null) {
                            int iD3 = dVar10.d() + iC2;
                            eVar3.G(iD3, eVar3.r() + iD3);
                            b(i5, eVar3, interfaceC0077b, z3);
                        } else {
                            r.d dVar11 = eVar3.K;
                            if (next2 == dVar11 && dVar10.f4629f == null) {
                                int iD4 = iC2 - dVar11.d();
                                eVar3.G(iD4 - eVar3.r(), iD4);
                                b(i5, eVar3, interfaceC0077b, z3);
                            } else if (z4 && !eVar3.x()) {
                                c(i5, interfaceC0077b, eVar3, z3);
                            }
                        }
                    }
                } else if (eVar3.m() == 3 && eVar3.f4678u >= 0 && eVar3.f4677t >= 0) {
                    if (eVar3.f4657h0 != 8) {
                        if (eVar3.f4674q == 0) {
                            if (eVar3.X == 0.0f) {
                            }
                        }
                    }
                    if (!eVar3.x() && !eVar3.F && z4 && !eVar3.x()) {
                        d(i5, eVar, interfaceC0077b, eVar3, z3);
                    }
                }
            }
        }
        eVar.f4664l = true;
    }

    public static void c(int i3, b.InterfaceC0077b interfaceC0077b, r.e eVar, boolean z3) {
        float f4 = eVar.f4651e0;
        int iC = eVar.I.f4629f.c();
        int iC2 = eVar.K.f4629f.c();
        int iD = eVar.I.d() + iC;
        int iD2 = iC2 - eVar.K.d();
        if (iC == iC2) {
            f4 = 0.5f;
        } else {
            iC = iD;
            iC2 = iD2;
        }
        int iR = eVar.r();
        int i4 = (iC2 - iC) - iR;
        if (iC > iC2) {
            i4 = (iC - iC2) - iR;
        }
        int i5 = ((int) (i4 > 0 ? (f4 * i4) + 0.5f : f4 * i4)) + iC;
        int i6 = i5 + iR;
        if (iC > iC2) {
            i6 = i5 - iR;
        }
        eVar.G(i5, i6);
        b(i3 + 1, eVar, interfaceC0077b, z3);
    }

    public static void d(int i3, r.e eVar, b.InterfaceC0077b interfaceC0077b, r.e eVar2, boolean z3) {
        float f4 = eVar2.f4651e0;
        int iD = eVar2.I.d() + eVar2.I.f4629f.c();
        int iC = eVar2.K.f4629f.c() - eVar2.K.d();
        if (iC >= iD) {
            int iR = eVar2.r();
            if (eVar2.f4657h0 != 8) {
                int i4 = eVar2.f4674q;
                if (i4 == 2) {
                    iR = (int) (eVar2.f4651e0 * 0.5f * (eVar instanceof r.f ? eVar.r() : eVar.U.r()));
                } else if (i4 == 0) {
                    iR = iC - iD;
                }
                iR = Math.max(eVar2.f4677t, iR);
                int i5 = eVar2.f4678u;
                if (i5 > 0) {
                    iR = Math.min(i5, iR);
                }
            }
            int i6 = iD + ((int) ((f4 * ((iC - iD) - iR)) + 0.5f));
            eVar2.G(i6, iR + i6);
            b(i3 + 1, eVar2, interfaceC0077b, z3);
        }
    }

    public static void e(int i3, b.InterfaceC0077b interfaceC0077b, r.e eVar) {
        float f4 = eVar.f4653f0;
        int iC = eVar.J.f4629f.c();
        int iC2 = eVar.L.f4629f.c();
        int iD = eVar.J.d() + iC;
        int iD2 = iC2 - eVar.L.d();
        if (iC == iC2) {
            f4 = 0.5f;
        } else {
            iC = iD;
            iC2 = iD2;
        }
        int iL = eVar.l();
        int i4 = (iC2 - iC) - iL;
        if (iC > iC2) {
            i4 = (iC - iC2) - iL;
        }
        int i5 = (int) (i4 > 0 ? (f4 * i4) + 0.5f : f4 * i4);
        int i6 = iC + i5;
        int i7 = i6 + iL;
        if (iC > iC2) {
            i6 = iC - i5;
            i7 = i6 - iL;
        }
        eVar.H(i6, i7);
        g(i3 + 1, eVar, interfaceC0077b);
    }

    public static void f(int i3, r.e eVar, b.InterfaceC0077b interfaceC0077b, r.e eVar2) {
        float f4 = eVar2.f4653f0;
        int iD = eVar2.J.d() + eVar2.J.f4629f.c();
        int iC = eVar2.L.f4629f.c() - eVar2.L.d();
        if (iC >= iD) {
            int iL = eVar2.l();
            if (eVar2.f4657h0 != 8) {
                int i4 = eVar2.f4675r;
                if (i4 == 2) {
                    iL = (int) (f4 * 0.5f * (eVar instanceof r.f ? eVar.l() : eVar.U.l()));
                } else if (i4 == 0) {
                    iL = iC - iD;
                }
                iL = Math.max(eVar2.f4680w, iL);
                int i5 = eVar2.f4681x;
                if (i5 > 0) {
                    iL = Math.min(i5, iL);
                }
            }
            int i6 = iD + ((int) ((f4 * ((iC - iD) - iL)) + 0.5f));
            eVar2.H(i6, iL + i6);
            g(i3 + 1, eVar2, interfaceC0077b);
        }
    }

    public static void g(int i3, r.e eVar, b.InterfaceC0077b interfaceC0077b) {
        r.d dVar;
        r.d dVar2;
        r.d dVar3;
        r.d dVar4;
        r.d dVar5;
        if (eVar.f4666m) {
            return;
        }
        boolean z3 = true;
        f4794c++;
        if (!(eVar instanceof r.f) && eVar.z() && a(eVar)) {
            r.f.Z(eVar, interfaceC0077b, new b.a(), 0);
        }
        r.d dVarI = eVar.i(r.d.a.TOP);
        r.d dVarI2 = eVar.i(r.d.a.BOTTOM);
        int iC = dVarI.c();
        int iC2 = dVarI2.c();
        HashSet<r.d> hashSet = dVarI.f4624a;
        if (hashSet != null && dVarI.f4626c) {
            Iterator<r.d> it = hashSet.iterator();
            while (it.hasNext()) {
                r.d next = it.next();
                r.e eVar2 = next.f4627d;
                int i4 = i3 + 1;
                boolean zA = a(eVar2);
                if (eVar2.z() && zA) {
                    r.f.Z(eVar2, interfaceC0077b, new b.a(), 0);
                }
                if (eVar2.q() != 3 || zA) {
                    if (!eVar2.z()) {
                        r.d dVar6 = eVar2.J;
                        if (next == dVar6 && eVar2.L.f4629f == null) {
                            int iD = dVar6.d() + iC;
                            eVar2.H(iD, eVar2.l() + iD);
                            g(i4, eVar2, interfaceC0077b);
                        } else {
                            r.d dVar7 = eVar2.L;
                            if (next == dVar7 && dVar7.f4629f == null) {
                                int iD2 = iC - dVar7.d();
                                eVar2.H(iD2 - eVar2.l(), iD2);
                                g(i4, eVar2, interfaceC0077b);
                            } else if (next == dVar6 && (dVar3 = dVar7.f4629f) != null && dVar3.f4626c) {
                                e(i4, interfaceC0077b, eVar2);
                            }
                        }
                    }
                } else if (eVar2.q() == 3 && eVar2.f4681x >= 0 && eVar2.f4680w >= 0 && ((eVar2.f4657h0 == 8 || (eVar2.f4675r == 0 && eVar2.X == 0.0f)) && !eVar2.y() && !eVar2.F)) {
                    r.d dVar8 = eVar2.J;
                    if ((((next == dVar8 && (dVar5 = eVar2.L.f4629f) != null && dVar5.f4626c) || (next == eVar2.L && (dVar4 = dVar8.f4629f) != null && dVar4.f4626c)) ? z3 : false) && !eVar2.y()) {
                        f(i4, eVar, interfaceC0077b, eVar2);
                    }
                }
                z3 = true;
            }
        }
        if (eVar instanceof r.g) {
            return;
        }
        HashSet<r.d> hashSet2 = dVarI2.f4624a;
        if (hashSet2 != null && dVarI2.f4626c) {
            Iterator<r.d> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                r.d next2 = it2.next();
                r.e eVar3 = next2.f4627d;
                int i5 = i3 + 1;
                boolean zA2 = a(eVar3);
                if (eVar3.z() && zA2) {
                    r.f.Z(eVar3, interfaceC0077b, new b.a(), 0);
                }
                r.d dVar9 = eVar3.J;
                boolean z4 = (next2 == dVar9 && (dVar2 = eVar3.L.f4629f) != null && dVar2.f4626c) || (next2 == eVar3.L && (dVar = dVar9.f4629f) != null && dVar.f4626c);
                if (eVar3.q() != 3 || zA2) {
                    if (!eVar3.z()) {
                        r.d dVar10 = eVar3.J;
                        if (next2 == dVar10 && eVar3.L.f4629f == null) {
                            int iD3 = dVar10.d() + iC2;
                            eVar3.H(iD3, eVar3.l() + iD3);
                            g(i5, eVar3, interfaceC0077b);
                        } else {
                            r.d dVar11 = eVar3.L;
                            if (next2 == dVar11 && dVar10.f4629f == null) {
                                int iD4 = iC2 - dVar11.d();
                                eVar3.H(iD4 - eVar3.l(), iD4);
                                g(i5, eVar3, interfaceC0077b);
                            } else if (z4 && !eVar3.y()) {
                                e(i5, interfaceC0077b, eVar3);
                            }
                        }
                    }
                } else if (eVar3.q() == 3 && eVar3.f4681x >= 0 && eVar3.f4680w >= 0 && (eVar3.f4657h0 == 8 || (eVar3.f4675r == 0 && eVar3.X == 0.0f))) {
                    if (!eVar3.y() && !eVar3.F && z4 && !eVar3.y()) {
                        f(i5, eVar, interfaceC0077b, eVar3);
                    }
                }
            }
        }
        r.d dVarI3 = eVar.i(r.d.a.BASELINE);
        if (dVarI3.f4624a != null && dVarI3.f4626c) {
            int iC3 = dVarI3.c();
            for (r.d dVar12 : dVarI3.f4624a) {
                r.e eVar4 = dVar12.f4627d;
                int i6 = i3 + 1;
                boolean zA3 = a(eVar4);
                if (eVar4.z() && zA3) {
                    r.f.Z(eVar4, interfaceC0077b, new b.a(), 0);
                }
                if (eVar4.q() != 3 || zA3) {
                    if (!eVar4.z() && dVar12 == eVar4.M) {
                        int iD5 = dVar12.d() + iC3;
                        if (eVar4.D) {
                            int i7 = iD5 - eVar4.f4645b0;
                            int i8 = eVar4.W + i7;
                            eVar4.f4643a0 = i7;
                            eVar4.J.j(i7);
                            eVar4.L.j(i8);
                            r.d dVar13 = eVar4.M;
                            dVar13.f4625b = iD5;
                            dVar13.f4626c = true;
                            eVar4.f4662k = true;
                        }
                        g(i6, eVar4, interfaceC0077b);
                    }
                }
            }
        }
        eVar.f4666m = true;
    }
}

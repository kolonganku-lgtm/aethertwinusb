package r;

/* JADX INFO: loaded from: classes.dex */
public class a extends i {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f4600s0 = 0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f4601t0 = true;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f4602u0 = 0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f4603v0 = false;

    @Override // r.e
    public boolean A() {
        return this.f4603v0;
    }

    @Override // r.e
    public boolean B() {
        return this.f4603v0;
    }

    public boolean R() {
        int i3;
        int i4;
        int i5;
        d.a aVar = d.a.BOTTOM;
        d.a aVar2 = d.a.TOP;
        d.a aVar3 = d.a.RIGHT;
        d.a aVar4 = d.a.LEFT;
        int i6 = 0;
        boolean z3 = true;
        while (true) {
            i3 = this.f4700r0;
            if (i6 >= i3) {
                break;
            }
            e eVar = this.f4699q0[i6];
            if ((this.f4601t0 || eVar.e()) && ((((i4 = this.f4600s0) == 0 || i4 == 1) && !eVar.A()) || (((i5 = this.f4600s0) == 2 || i5 == 3) && !eVar.B()))) {
                z3 = false;
            }
            i6++;
        }
        if (!z3 || i3 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z4 = false;
        for (int i7 = 0; i7 < this.f4700r0; i7++) {
            e eVar2 = this.f4699q0[i7];
            if (this.f4601t0 || eVar2.e()) {
                if (!z4) {
                    int i8 = this.f4600s0;
                    if (i8 == 0) {
                        iMax = eVar2.i(aVar4).c();
                    } else if (i8 == 1) {
                        iMax = eVar2.i(aVar3).c();
                    } else if (i8 == 2) {
                        iMax = eVar2.i(aVar2).c();
                    } else if (i8 == 3) {
                        iMax = eVar2.i(aVar).c();
                    }
                    z4 = true;
                }
                int i9 = this.f4600s0;
                if (i9 == 0) {
                    iMax = Math.min(iMax, eVar2.i(aVar4).c());
                } else if (i9 == 1) {
                    iMax = Math.max(iMax, eVar2.i(aVar3).c());
                } else if (i9 == 2) {
                    iMax = Math.min(iMax, eVar2.i(aVar2).c());
                } else if (i9 == 3) {
                    iMax = Math.max(iMax, eVar2.i(aVar).c());
                }
            }
        }
        int i10 = iMax + this.f4602u0;
        int i11 = this.f4600s0;
        if (i11 == 0 || i11 == 1) {
            G(i10, i10);
        } else {
            H(i10, i10);
        }
        this.f4603v0 = true;
        return true;
    }

    public int S() {
        int i3 = this.f4600s0;
        if (i3 == 0 || i3 == 1) {
            return 0;
        }
        return (i3 == 2 || i3 == 3) ? 1 : -1;
    }

    @Override // r.e
    public void d(p.d dVar, boolean z3) {
        d[] dVarArr;
        boolean z4;
        int i3;
        int i4;
        int i5;
        d[] dVarArr2 = this.Q;
        dVarArr2[0] = this.I;
        dVarArr2[2] = this.J;
        dVarArr2[1] = this.K;
        dVarArr2[3] = this.L;
        int i6 = 0;
        while (true) {
            dVarArr = this.Q;
            if (i6 >= dVarArr.length) {
                break;
            }
            dVarArr[i6].f4632i = dVar.l(dVarArr[i6]);
            i6++;
        }
        int i7 = this.f4600s0;
        if (i7 < 0 || i7 >= 4) {
            return;
        }
        d dVar2 = dVarArr[i7];
        if (!this.f4603v0) {
            R();
        }
        if (this.f4603v0) {
            this.f4603v0 = false;
            int i8 = this.f4600s0;
            if (i8 == 0 || i8 == 1) {
                dVar.e(this.I.f4632i, this.Z);
                dVar.e(this.K.f4632i, this.Z);
                return;
            } else {
                if (i8 == 2 || i8 == 3) {
                    dVar.e(this.J.f4632i, this.f4643a0);
                    dVar.e(this.L.f4632i, this.f4643a0);
                    return;
                }
                return;
            }
        }
        int i9 = 0;
        while (true) {
            if (i9 >= this.f4700r0) {
                z4 = false;
                break;
            }
            e eVar = this.f4699q0[i9];
            if ((this.f4601t0 || eVar.e()) && ((((i4 = this.f4600s0) == 0 || i4 == 1) && eVar.m() == 3 && eVar.I.f4629f != null && eVar.K.f4629f != null) || (((i5 = this.f4600s0) == 2 || i5 == 3) && eVar.q() == 3 && eVar.J.f4629f != null && eVar.L.f4629f != null))) {
                z4 = true;
                break;
            }
            i9++;
        }
        boolean z5 = this.I.e() || this.K.e();
        boolean z6 = this.J.e() || this.L.e();
        int i10 = !z4 && (((i3 = this.f4600s0) == 0 && z5) || ((i3 == 2 && z6) || ((i3 == 1 && z5) || (i3 == 3 && z6)))) ? 5 : 4;
        for (int i11 = 0; i11 < this.f4700r0; i11++) {
            e eVar2 = this.f4699q0[i11];
            if (this.f4601t0 || eVar2.e()) {
                p.h hVarL = dVar.l(eVar2.Q[this.f4600s0]);
                d[] dVarArr3 = eVar2.Q;
                int i12 = this.f4600s0;
                dVarArr3[i12].f4632i = hVarL;
                int i13 = (dVarArr3[i12].f4629f == null || dVarArr3[i12].f4629f.f4627d != this) ? 0 : dVarArr3[i12].f4630g + 0;
                if (i12 == 0 || i12 == 2) {
                    p.h hVar = dVar2.f4632i;
                    int i14 = this.f4602u0 - i13;
                    p.b bVarM = dVar.m();
                    p.h hVarN = dVar.n();
                    hVarN.f4571g = 0;
                    bVarM.f(hVar, hVarL, hVarN, i14);
                    dVar.c(bVarM);
                } else {
                    p.h hVar2 = dVar2.f4632i;
                    int i15 = this.f4602u0 + i13;
                    p.b bVarM2 = dVar.m();
                    p.h hVarN2 = dVar.n();
                    hVarN2.f4571g = 0;
                    bVarM2.e(hVar2, hVarL, hVarN2, i15);
                    dVar.c(bVarM2);
                }
                dVar.d(dVar2.f4632i, hVarL, this.f4602u0 + i13, i10);
            }
        }
        int i16 = this.f4600s0;
        if (i16 == 0) {
            dVar.d(this.K.f4632i, this.I.f4632i, 0, 8);
            dVar.d(this.I.f4632i, this.U.K.f4632i, 0, 4);
            dVar.d(this.I.f4632i, this.U.I.f4632i, 0, 0);
            return;
        }
        if (i16 == 1) {
            dVar.d(this.I.f4632i, this.K.f4632i, 0, 8);
            dVar.d(this.I.f4632i, this.U.I.f4632i, 0, 4);
            dVar.d(this.I.f4632i, this.U.K.f4632i, 0, 0);
        } else if (i16 == 2) {
            dVar.d(this.L.f4632i, this.J.f4632i, 0, 8);
            dVar.d(this.J.f4632i, this.U.L.f4632i, 0, 4);
            dVar.d(this.J.f4632i, this.U.J.f4632i, 0, 0);
        } else if (i16 == 3) {
            dVar.d(this.J.f4632i, this.L.f4632i, 0, 8);
            dVar.d(this.J.f4632i, this.U.J.f4632i, 0, 4);
            dVar.d(this.J.f4632i, this.U.L.f4632i, 0, 0);
        }
    }

    @Override // r.e
    public boolean e() {
        return true;
    }

    @Override // r.e
    public String toString() {
        String strA = androidx.activity.b.a(android.support.v4.media.b.a("[Barrier] "), this.f4659i0, " {");
        for (int i3 = 0; i3 < this.f4700r0; i3++) {
            e eVar = this.f4699q0[i3];
            if (i3 > 0) {
                strA = i.f.a(strA, ", ");
            }
            StringBuilder sbA = android.support.v4.media.b.a(strA);
            sbA.append(eVar.f4659i0);
            strA = sbA.toString();
        }
        return i.f.a(strA, "}");
    }
}

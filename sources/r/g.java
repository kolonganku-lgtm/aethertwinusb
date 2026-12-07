package r;

/* JADX INFO: loaded from: classes.dex */
public class g extends e {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public float f4693q0 = -1.0f;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f4694r0 = -1;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f4695s0 = -1;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public d f4696t0 = this.J;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f4697u0 = 0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f4698v0;

    public g() {
        this.R.clear();
        this.R.add(this.f4696t0);
        int length = this.Q.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.Q[i3] = this.f4696t0;
        }
    }

    @Override // r.e
    public boolean A() {
        return this.f4698v0;
    }

    @Override // r.e
    public boolean B() {
        return this.f4698v0;
    }

    @Override // r.e
    public void P(p.d dVar, boolean z3) {
        if (this.U == null) {
            return;
        }
        int iO = dVar.o(this.f4696t0);
        if (this.f4697u0 == 1) {
            this.Z = iO;
            this.f4643a0 = 0;
            I(this.U.l());
            N(0);
            return;
        }
        this.Z = 0;
        this.f4643a0 = iO;
        N(this.U.r());
        I(0);
    }

    public void Q(int i3) {
        d dVar = this.f4696t0;
        dVar.f4625b = i3;
        dVar.f4626c = true;
        this.f4698v0 = true;
    }

    public void R(int i3) {
        if (this.f4697u0 == i3) {
            return;
        }
        this.f4697u0 = i3;
        this.R.clear();
        if (this.f4697u0 == 1) {
            this.f4696t0 = this.I;
        } else {
            this.f4696t0 = this.J;
        }
        this.R.add(this.f4696t0);
        int length = this.Q.length;
        for (int i4 = 0; i4 < length; i4++) {
            this.Q[i4] = this.f4696t0;
        }
    }

    @Override // r.e
    public void d(p.d dVar, boolean z3) {
        f fVar = (f) this.U;
        if (fVar == null) {
            return;
        }
        Object objI = fVar.i(d.a.LEFT);
        Object objI2 = fVar.i(d.a.RIGHT);
        e eVar = this.U;
        boolean z4 = eVar != null && eVar.T[0] == 2;
        if (this.f4697u0 == 0) {
            objI = fVar.i(d.a.TOP);
            objI2 = fVar.i(d.a.BOTTOM);
            e eVar2 = this.U;
            z4 = eVar2 != null && eVar2.T[1] == 2;
        }
        if (this.f4698v0) {
            d dVar2 = this.f4696t0;
            if (dVar2.f4626c) {
                p.h hVarL = dVar.l(dVar2);
                dVar.e(hVarL, this.f4696t0.c());
                if (this.f4694r0 != -1) {
                    if (z4) {
                        dVar.f(dVar.l(objI2), hVarL, 0, 5);
                    }
                } else if (this.f4695s0 != -1 && z4) {
                    p.h hVarL2 = dVar.l(objI2);
                    dVar.f(hVarL, dVar.l(objI), 0, 5);
                    dVar.f(hVarL2, hVarL, 0, 5);
                }
                this.f4698v0 = false;
                return;
            }
        }
        if (this.f4694r0 != -1) {
            p.h hVarL3 = dVar.l(this.f4696t0);
            dVar.d(hVarL3, dVar.l(objI), this.f4694r0, 8);
            if (z4) {
                dVar.f(dVar.l(objI2), hVarL3, 0, 5);
                return;
            }
            return;
        }
        if (this.f4695s0 != -1) {
            p.h hVarL4 = dVar.l(this.f4696t0);
            p.h hVarL5 = dVar.l(objI2);
            dVar.d(hVarL4, hVarL5, -this.f4695s0, 8);
            if (z4) {
                dVar.f(hVarL4, dVar.l(objI), 0, 5);
                dVar.f(hVarL5, hVarL4, 0, 5);
                return;
            }
            return;
        }
        if (this.f4693q0 != -1.0f) {
            p.h hVarL6 = dVar.l(this.f4696t0);
            p.h hVarL7 = dVar.l(objI2);
            float f4 = this.f4693q0;
            p.b bVarM = dVar.m();
            bVarM.f4534d.d(hVarL6, -1.0f);
            bVarM.f4534d.d(hVarL7, f4);
            dVar.c(bVarM);
        }
    }

    @Override // r.e
    public boolean e() {
        return true;
    }

    @Override // r.e
    public d i(d.a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        return null;
                    }
                }
            }
            if (this.f4697u0 == 0) {
                return this.f4696t0;
            }
            return null;
        }
        if (this.f4697u0 == 1) {
            return this.f4696t0;
        }
        return null;
    }
}

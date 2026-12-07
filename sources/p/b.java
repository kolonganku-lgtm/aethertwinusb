package p;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b implements d.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f4534d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f4531a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4532b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList<h> f4533c = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4535e = false;

    public interface a {
        float a(int i3);

        h b(int i3);

        float c(h hVar);

        void clear();

        void d(h hVar, float f4);

        float e(b bVar, boolean z3);

        boolean f(h hVar);

        float g(h hVar, boolean z3);

        void h(float f4);

        void i(h hVar, float f4, boolean z3);

        void j();

        int k();
    }

    public b() {
    }

    @Override // p.d.a
    public h a(d dVar, boolean[] zArr) {
        return i(zArr, null);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0021  */
    @Override // p.d.a
    public void b(h hVar) {
        float f4;
        int i3 = hVar.f4571g;
        if (i3 == 1) {
            f4 = 1.0f;
        } else if (i3 == 2) {
            f4 = 1000.0f;
        } else if (i3 == 3) {
            f4 = 1000000.0f;
        } else if (i3 == 4) {
            f4 = 1.0E9f;
        } else if (i3 == 5) {
            f4 = 1.0E12f;
        } else {
            f4 = 1.0f;
        }
        this.f4534d.d(hVar, f4);
    }

    public b c(d dVar, int i3) {
        this.f4534d.d(dVar.k(i3, "ep"), 1.0f);
        this.f4534d.d(dVar.k(i3, "em"), -1.0f);
        return this;
    }

    @Override // p.d.a
    public void clear() {
        this.f4534d.clear();
        this.f4531a = null;
        this.f4532b = 0.0f;
    }

    public b d(h hVar, h hVar2, h hVar3, h hVar4, float f4) {
        this.f4534d.d(hVar, -1.0f);
        this.f4534d.d(hVar2, 1.0f);
        this.f4534d.d(hVar3, f4);
        this.f4534d.d(hVar4, -f4);
        return this;
    }

    public b e(h hVar, h hVar2, h hVar3, int i3) {
        boolean z3 = false;
        if (i3 != 0) {
            if (i3 < 0) {
                i3 *= -1;
                z3 = true;
            }
            this.f4532b = i3;
        }
        if (z3) {
            this.f4534d.d(hVar, 1.0f);
            this.f4534d.d(hVar2, -1.0f);
            this.f4534d.d(hVar3, -1.0f);
        } else {
            this.f4534d.d(hVar, -1.0f);
            this.f4534d.d(hVar2, 1.0f);
            this.f4534d.d(hVar3, 1.0f);
        }
        return this;
    }

    public b f(h hVar, h hVar2, h hVar3, int i3) {
        boolean z3 = false;
        if (i3 != 0) {
            if (i3 < 0) {
                i3 *= -1;
                z3 = true;
            }
            this.f4532b = i3;
        }
        if (z3) {
            this.f4534d.d(hVar, 1.0f);
            this.f4534d.d(hVar2, -1.0f);
            this.f4534d.d(hVar3, 1.0f);
        } else {
            this.f4534d.d(hVar, -1.0f);
            this.f4534d.d(hVar2, 1.0f);
            this.f4534d.d(hVar3, -1.0f);
        }
        return this;
    }

    public b g(h hVar, h hVar2, h hVar3, h hVar4, float f4) {
        this.f4534d.d(hVar3, 0.5f);
        this.f4534d.d(hVar4, 0.5f);
        this.f4534d.d(hVar, -0.5f);
        this.f4534d.d(hVar2, -0.5f);
        this.f4532b = -f4;
        return this;
    }

    public final boolean h(h hVar) {
        return hVar.f4579o <= 1;
    }

    public final h i(boolean[] zArr, h hVar) {
        int i3;
        int iK = this.f4534d.k();
        h hVar2 = null;
        float f4 = 0.0f;
        for (int i4 = 0; i4 < iK; i4++) {
            float fA = this.f4534d.a(i4);
            if (fA < 0.0f) {
                h hVarB = this.f4534d.b(i4);
                if ((zArr == null || !zArr[hVarB.f4569e]) && hVarB != hVar && (((i3 = hVarB.f4576l) == 3 || i3 == 4) && fA < f4)) {
                    f4 = fA;
                    hVar2 = hVarB;
                }
            }
        }
        return hVar2;
    }

    @Override // p.d.a
    public boolean isEmpty() {
        return this.f4531a == null && this.f4532b == 0.0f && this.f4534d.k() == 0;
    }

    public void j(h hVar) {
        h hVar2 = this.f4531a;
        if (hVar2 != null) {
            this.f4534d.d(hVar2, -1.0f);
            this.f4531a.f4570f = -1;
            this.f4531a = null;
        }
        float fG = this.f4534d.g(hVar, true) * (-1.0f);
        this.f4531a = hVar;
        if (fG == 1.0f) {
            return;
        }
        this.f4532b /= fG;
        this.f4534d.h(fG);
    }

    public void k(d dVar, h hVar, boolean z3) {
        if (hVar.f4573i) {
            float fC = this.f4534d.c(hVar);
            this.f4532b = (hVar.f4572h * fC) + this.f4532b;
            this.f4534d.g(hVar, z3);
            if (z3) {
                hVar.b(this);
            }
            if (this.f4534d.k() == 0) {
                this.f4535e = true;
                dVar.f4543a = true;
            }
        }
    }

    public void l(d dVar, b bVar, boolean z3) {
        float fE = this.f4534d.e(bVar, z3);
        this.f4532b = (bVar.f4532b * fE) + this.f4532b;
        if (z3) {
            bVar.f4531a.b(this);
        }
        if (this.f4531a == null || this.f4534d.k() != 0) {
            return;
        }
        this.f4535e = true;
        dVar.f4543a = true;
    }

    public String toString() {
        String string;
        boolean z3;
        if (this.f4531a == null) {
            string = "0";
        } else {
            StringBuilder sbA = android.support.v4.media.b.a("");
            sbA.append(this.f4531a);
            string = sbA.toString();
        }
        String strA = i.f.a(string, " = ");
        if (this.f4532b != 0.0f) {
            StringBuilder sbA2 = android.support.v4.media.b.a(strA);
            sbA2.append(this.f4532b);
            strA = sbA2.toString();
            z3 = true;
        } else {
            z3 = false;
        }
        int iK = this.f4534d.k();
        for (int i3 = 0; i3 < iK; i3++) {
            h hVarB = this.f4534d.b(i3);
            if (hVarB != null) {
                float fA = this.f4534d.a(i3);
                if (fA != 0.0f) {
                    String string2 = hVarB.toString();
                    if (z3) {
                        if (fA > 0.0f) {
                            strA = i.f.a(strA, " + ");
                        } else {
                            strA = i.f.a(strA, " - ");
                            fA *= -1.0f;
                        }
                    } else if (fA < 0.0f) {
                        strA = i.f.a(strA, "- ");
                        fA *= -1.0f;
                    }
                    strA = fA == 1.0f ? i.f.a(strA, string2) : strA + fA + " " + string2;
                    z3 = true;
                }
            }
        }
        return !z3 ? i.f.a(strA, "0.0") : strA;
    }

    public b(c cVar) {
        this.f4534d = new p.a(this, cVar);
    }
}

package p;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f4540p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f4541q = 1000;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static long f4542r;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f4545c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b[] f4548f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f4554l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f4557o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4543a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4544b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4546d = 32;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4547e = 32;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4549g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean[] f4550h = new boolean[32];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4551i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4552j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4553k = 32;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public h[] f4555m = new h[f4541q];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4556n = 0;

    public interface a {
        h a(d dVar, boolean[] zArr);

        void b(h hVar);

        void clear();

        boolean isEmpty();
    }

    public d() {
        this.f4548f = null;
        this.f4548f = new b[32];
        t();
        c cVar = new c(0);
        this.f4554l = cVar;
        this.f4545c = new f(cVar);
        this.f4557o = new b(cVar);
    }

    public final h a(int i3, String str) {
        h hVar = (h) this.f4554l.f4538c.a();
        if (hVar == null) {
            hVar = new h(i3);
            hVar.f4576l = i3;
        } else {
            hVar.c();
            hVar.f4576l = i3;
        }
        int i4 = this.f4556n;
        int i5 = f4541q;
        if (i4 >= i5) {
            int i6 = i5 * 2;
            f4541q = i6;
            this.f4555m = (h[]) Arrays.copyOf(this.f4555m, i6);
        }
        h[] hVarArr = this.f4555m;
        int i7 = this.f4556n;
        this.f4556n = i7 + 1;
        hVarArr[i7] = hVar;
        return hVar;
    }

    public void b(h hVar, h hVar2, int i3, float f4, h hVar3, h hVar4, int i4, int i5) {
        b bVarM = m();
        if (hVar2 == hVar3) {
            bVarM.f4534d.d(hVar, 1.0f);
            bVarM.f4534d.d(hVar4, 1.0f);
            bVarM.f4534d.d(hVar2, -2.0f);
        } else if (f4 == 0.5f) {
            bVarM.f4534d.d(hVar, 1.0f);
            bVarM.f4534d.d(hVar2, -1.0f);
            bVarM.f4534d.d(hVar3, -1.0f);
            bVarM.f4534d.d(hVar4, 1.0f);
            if (i3 > 0 || i4 > 0) {
                bVarM.f4532b = (-i3) + i4;
            }
        } else if (f4 <= 0.0f) {
            bVarM.f4534d.d(hVar, -1.0f);
            bVarM.f4534d.d(hVar2, 1.0f);
            bVarM.f4532b = i3;
        } else if (f4 >= 1.0f) {
            bVarM.f4534d.d(hVar4, -1.0f);
            bVarM.f4534d.d(hVar3, 1.0f);
            bVarM.f4532b = -i4;
        } else {
            float f5 = 1.0f - f4;
            bVarM.f4534d.d(hVar, f5 * 1.0f);
            bVarM.f4534d.d(hVar2, f5 * (-1.0f));
            bVarM.f4534d.d(hVar3, (-1.0f) * f4);
            bVarM.f4534d.d(hVar4, 1.0f * f4);
            if (i3 > 0 || i4 > 0) {
                bVarM.f4532b = (i4 * f4) + ((-i3) * f5);
            }
        }
        if (i5 != 8) {
            bVarM.c(this, i5);
        }
        c(bVarM);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01a0  */
    public void c(b bVar) {
        boolean z3;
        boolean z4;
        boolean z5;
        h hVarI;
        boolean z6 = true;
        if (this.f4552j + 1 >= this.f4553k || this.f4551i + 1 >= this.f4547e) {
            p();
        }
        if (bVar.f4535e) {
            z3 = false;
        } else {
            if (this.f4548f.length != 0) {
                boolean z7 = false;
                while (!z7) {
                    int iK = bVar.f4534d.k();
                    for (int i3 = 0; i3 < iK; i3++) {
                        h hVarB = bVar.f4534d.b(i3);
                        if (hVarB.f4570f != -1 || hVarB.f4573i) {
                            bVar.f4533c.add(hVarB);
                        }
                    }
                    int size = bVar.f4533c.size();
                    if (size > 0) {
                        for (int i4 = 0; i4 < size; i4++) {
                            h hVar = bVar.f4533c.get(i4);
                            if (hVar.f4573i) {
                                bVar.k(this, hVar, true);
                            } else {
                                bVar.l(this, this.f4548f[hVar.f4570f], true);
                            }
                        }
                        bVar.f4533c.clear();
                    } else {
                        z7 = true;
                    }
                }
                if (bVar.f4531a != null && bVar.f4534d.k() == 0) {
                    bVar.f4535e = true;
                    this.f4543a = true;
                }
            }
            if (bVar.isEmpty()) {
                return;
            }
            float f4 = bVar.f4532b;
            if (f4 < 0.0f) {
                bVar.f4532b = f4 * (-1.0f);
                bVar.f4534d.j();
            }
            int iK2 = bVar.f4534d.k();
            float f5 = 0.0f;
            float f6 = 0.0f;
            h hVar2 = null;
            h hVar3 = null;
            boolean z8 = false;
            boolean z9 = false;
            for (int i5 = 0; i5 < iK2; i5++) {
                float fA = bVar.f4534d.a(i5);
                h hVarB2 = bVar.f4534d.b(i5);
                if (hVarB2.f4576l == 1) {
                    if (hVar2 == null || f5 > fA) {
                        boolean zH = bVar.h(hVarB2);
                        z8 = zH;
                        hVar2 = hVarB2;
                        f5 = fA;
                    } else if (!z8 && bVar.h(hVarB2)) {
                        z8 = true;
                        hVar2 = hVarB2;
                        f5 = fA;
                    }
                } else if (hVar2 == null && fA < 0.0f) {
                    if (hVar3 == null || f6 > fA) {
                        boolean zH2 = bVar.h(hVarB2);
                        z9 = zH2;
                        hVar3 = hVarB2;
                        f6 = fA;
                    } else if (!z9 && bVar.h(hVarB2)) {
                        z9 = true;
                        hVar3 = hVarB2;
                        f6 = fA;
                    }
                }
            }
            if (hVar2 == null) {
                hVar2 = hVar3;
            }
            if (hVar2 == null) {
                z4 = true;
            } else {
                bVar.j(hVar2);
                z4 = false;
            }
            if (bVar.f4534d.k() == 0) {
                bVar.f4535e = true;
            }
            if (z4) {
                if (this.f4551i + 1 >= this.f4547e) {
                    p();
                }
                h hVarA = a(3, null);
                int i6 = this.f4544b + 1;
                this.f4544b = i6;
                this.f4551i++;
                hVarA.f4569e = i6;
                ((h[]) this.f4554l.f4539d)[i6] = hVarA;
                bVar.f4531a = hVarA;
                int i7 = this.f4552j;
                i(bVar);
                if (this.f4552j == i7 + 1) {
                    b bVar2 = (b) this.f4557o;
                    Objects.requireNonNull(bVar2);
                    bVar2.f4531a = null;
                    bVar2.f4534d.clear();
                    for (int i8 = 0; i8 < bVar.f4534d.k(); i8++) {
                        bVar2.f4534d.i(bVar.f4534d.b(i8), bVar.f4534d.a(i8), true);
                    }
                    s(this.f4557o);
                    if (hVarA.f4570f == -1) {
                        if (bVar.f4531a == hVarA && (hVarI = bVar.i(null, hVarA)) != null) {
                            bVar.j(hVarI);
                        }
                        if (!bVar.f4535e) {
                            bVar.f4531a.e(this, bVar);
                        }
                        this.f4554l.f4537b.c(bVar);
                        this.f4552j--;
                    }
                    z5 = true;
                } else {
                    z5 = false;
                }
            } else {
                z5 = false;
            }
            h hVar4 = bVar.f4531a;
            if (hVar4 == null || (hVar4.f4576l != 1 && bVar.f4532b < 0.0f)) {
                z6 = false;
            }
            if (!z6) {
                return;
            } else {
                z3 = z5;
            }
        }
        if (z3) {
            return;
        }
        i(bVar);
    }

    public b d(h hVar, h hVar2, int i3, int i4) {
        if (i4 == 8 && hVar2.f4573i && hVar.f4570f == -1) {
            hVar.d(this, hVar2.f4572h + i3);
            return null;
        }
        b bVarM = m();
        boolean z3 = false;
        if (i3 != 0) {
            if (i3 < 0) {
                i3 *= -1;
                z3 = true;
            }
            bVarM.f4532b = i3;
        }
        if (z3) {
            bVarM.f4534d.d(hVar, 1.0f);
            bVarM.f4534d.d(hVar2, -1.0f);
        } else {
            bVarM.f4534d.d(hVar, -1.0f);
            bVarM.f4534d.d(hVar2, 1.0f);
        }
        if (i4 != 8) {
            bVarM.c(this, i4);
        }
        c(bVarM);
        return bVarM;
    }

    public void e(h hVar, int i3) {
        int i4 = hVar.f4570f;
        if (i4 == -1) {
            hVar.d(this, i3);
            for (int i5 = 0; i5 < this.f4544b + 1; i5++) {
                h hVar2 = ((h[]) this.f4554l.f4539d)[i5];
            }
            return;
        }
        if (i4 == -1) {
            b bVarM = m();
            bVarM.f4531a = hVar;
            float f4 = i3;
            hVar.f4572h = f4;
            bVarM.f4532b = f4;
            bVarM.f4535e = true;
            c(bVarM);
            return;
        }
        b bVar = this.f4548f[i4];
        if (bVar.f4535e) {
            bVar.f4532b = i3;
            return;
        }
        if (bVar.f4534d.k() == 0) {
            bVar.f4535e = true;
            bVar.f4532b = i3;
            return;
        }
        b bVarM2 = m();
        if (i3 < 0) {
            bVarM2.f4532b = i3 * (-1);
            bVarM2.f4534d.d(hVar, 1.0f);
        } else {
            bVarM2.f4532b = i3;
            bVarM2.f4534d.d(hVar, -1.0f);
        }
        c(bVarM2);
    }

    public void f(h hVar, h hVar2, int i3, int i4) {
        b bVarM = m();
        h hVarN = n();
        hVarN.f4571g = 0;
        bVarM.e(hVar, hVar2, hVarN, i3);
        if (i4 != 8) {
            bVarM.f4534d.d(k(i4, null), (int) (bVarM.f4534d.c(hVarN) * (-1.0f)));
        }
        c(bVarM);
    }

    public void g(h hVar, h hVar2, int i3, int i4) {
        b bVarM = m();
        h hVarN = n();
        hVarN.f4571g = 0;
        bVarM.f(hVar, hVar2, hVarN, i3);
        if (i4 != 8) {
            bVarM.f4534d.d(k(i4, null), (int) (bVarM.f4534d.c(hVarN) * (-1.0f)));
        }
        c(bVarM);
    }

    public void h(h hVar, h hVar2, h hVar3, h hVar4, float f4, int i3) {
        b bVarM = m();
        bVarM.d(hVar, hVar2, hVar3, hVar4, f4);
        if (i3 != 8) {
            bVarM.c(this, i3);
        }
        c(bVarM);
    }

    public final void i(b bVar) {
        int i3;
        if (bVar.f4535e) {
            bVar.f4531a.d(this, bVar.f4532b);
        } else {
            b[] bVarArr = this.f4548f;
            int i4 = this.f4552j;
            bVarArr[i4] = bVar;
            h hVar = bVar.f4531a;
            hVar.f4570f = i4;
            this.f4552j = i4 + 1;
            hVar.e(this, bVar);
        }
        if (this.f4543a) {
            int i5 = 0;
            while (i5 < this.f4552j) {
                if (this.f4548f[i5] == null) {
                    System.out.println("WTF");
                }
                b[] bVarArr2 = this.f4548f;
                if (bVarArr2[i5] != null && bVarArr2[i5].f4535e) {
                    b bVar2 = bVarArr2[i5];
                    bVar2.f4531a.d(this, bVar2.f4532b);
                    this.f4554l.f4537b.c(bVar2);
                    this.f4548f[i5] = null;
                    int i6 = i5 + 1;
                    int i7 = i6;
                    while (true) {
                        i3 = this.f4552j;
                        if (i6 >= i3) {
                            break;
                        }
                        b[] bVarArr3 = this.f4548f;
                        int i8 = i6 - 1;
                        bVarArr3[i8] = bVarArr3[i6];
                        if (bVarArr3[i8].f4531a.f4570f == i6) {
                            bVarArr3[i8].f4531a.f4570f = i8;
                        }
                        i7 = i6;
                        i6++;
                    }
                    if (i7 < i3) {
                        this.f4548f[i7] = null;
                    }
                    this.f4552j = i3 - 1;
                    i5--;
                }
                i5++;
            }
            this.f4543a = false;
        }
    }

    public final void j() {
        for (int i3 = 0; i3 < this.f4552j; i3++) {
            b bVar = this.f4548f[i3];
            bVar.f4531a.f4572h = bVar.f4532b;
        }
    }

    public h k(int i3, String str) {
        if (this.f4551i + 1 >= this.f4547e) {
            p();
        }
        h hVarA = a(4, str);
        int i4 = this.f4544b + 1;
        this.f4544b = i4;
        this.f4551i++;
        hVarA.f4569e = i4;
        hVarA.f4571g = i3;
        ((h[]) this.f4554l.f4539d)[i4] = hVarA;
        this.f4545c.b(hVarA);
        return hVarA;
    }

    public h l(Object obj) {
        h hVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f4551i + 1 >= this.f4547e) {
            p();
        }
        if (obj instanceof r.d) {
            r.d dVar = (r.d) obj;
            hVar = dVar.f4632i;
            if (hVar == null) {
                dVar.i();
                hVar = dVar.f4632i;
            }
            int i3 = hVar.f4569e;
            if (i3 == -1 || i3 > this.f4544b || ((h[]) this.f4554l.f4539d)[i3] == null) {
                if (i3 != -1) {
                    hVar.c();
                }
                int i4 = this.f4544b + 1;
                this.f4544b = i4;
                this.f4551i++;
                hVar.f4569e = i4;
                hVar.f4576l = 1;
                ((h[]) this.f4554l.f4539d)[i4] = hVar;
            }
        }
        return hVar;
    }

    public b m() {
        b bVar = (b) this.f4554l.f4537b.a();
        if (bVar == null) {
            bVar = new b(this.f4554l);
            f4542r++;
        } else {
            bVar.f4531a = null;
            bVar.f4534d.clear();
            bVar.f4532b = 0.0f;
            bVar.f4535e = false;
        }
        h.f4567p++;
        return bVar;
    }

    public h n() {
        if (this.f4551i + 1 >= this.f4547e) {
            p();
        }
        h hVarA = a(3, null);
        int i3 = this.f4544b + 1;
        this.f4544b = i3;
        this.f4551i++;
        hVarA.f4569e = i3;
        ((h[]) this.f4554l.f4539d)[i3] = hVarA;
        return hVarA;
    }

    public int o(Object obj) {
        h hVar = ((r.d) obj).f4632i;
        if (hVar != null) {
            return (int) (hVar.f4572h + 0.5f);
        }
        return 0;
    }

    public final void p() {
        int i3 = this.f4546d * 2;
        this.f4546d = i3;
        this.f4548f = (b[]) Arrays.copyOf(this.f4548f, i3);
        c cVar = this.f4554l;
        cVar.f4539d = (h[]) Arrays.copyOf((h[]) cVar.f4539d, this.f4546d);
        int i4 = this.f4546d;
        this.f4550h = new boolean[i4];
        this.f4547e = i4;
        this.f4553k = i4;
    }

    public void q() {
        if (this.f4545c.isEmpty()) {
            j();
            return;
        }
        if (!this.f4549g) {
            r(this.f4545c);
            return;
        }
        boolean z3 = false;
        int i3 = 0;
        while (true) {
            if (i3 >= this.f4552j) {
                z3 = true;
                break;
            } else if (!this.f4548f[i3].f4535e) {
                break;
            } else {
                i3++;
            }
        }
        if (z3) {
            j();
        } else {
            r(this.f4545c);
        }
    }

    public void r(a aVar) {
        float f4;
        int i3;
        boolean z3;
        int i4 = 0;
        while (true) {
            f4 = 0.0f;
            i3 = 1;
            if (i4 >= this.f4552j) {
                z3 = false;
                break;
            }
            b[] bVarArr = this.f4548f;
            if (bVarArr[i4].f4531a.f4576l != 1 && bVarArr[i4].f4532b < 0.0f) {
                z3 = true;
                break;
            }
            i4++;
        }
        if (z3) {
            boolean z4 = false;
            int i5 = 0;
            while (!z4) {
                i5 += i3;
                float f5 = Float.MAX_VALUE;
                int i6 = -1;
                int i7 = -1;
                int i8 = 0;
                int i9 = 0;
                while (i8 < this.f4552j) {
                    b bVar = this.f4548f[i8];
                    if (bVar.f4531a.f4576l != i3 && !bVar.f4535e && bVar.f4532b < f4) {
                        int iK = bVar.f4534d.k();
                        int i10 = 0;
                        while (i10 < iK) {
                            h hVarB = bVar.f4534d.b(i10);
                            float fC = bVar.f4534d.c(hVarB);
                            if (fC > f4) {
                                for (int i11 = 0; i11 < 9; i11++) {
                                    float f6 = hVarB.f4574j[i11] / fC;
                                    if ((f6 < f5 && i11 == i9) || i11 > i9) {
                                        i7 = hVarB.f4569e;
                                        i9 = i11;
                                        f5 = f6;
                                        i6 = i8;
                                    }
                                }
                            }
                            i10++;
                            f4 = 0.0f;
                        }
                    }
                    i8++;
                    f4 = 0.0f;
                    i3 = 1;
                }
                if (i6 != -1) {
                    b bVar2 = this.f4548f[i6];
                    bVar2.f4531a.f4570f = -1;
                    bVar2.j(((h[]) this.f4554l.f4539d)[i7]);
                    h hVar = bVar2.f4531a;
                    hVar.f4570f = i6;
                    hVar.e(this, bVar2);
                } else {
                    z4 = true;
                }
                if (i5 > this.f4551i / 2) {
                    z4 = true;
                }
                f4 = 0.0f;
                i3 = 1;
            }
        }
        s(aVar);
        j();
    }

    public final int s(a aVar) {
        for (int i3 = 0; i3 < this.f4551i; i3++) {
            this.f4550h[i3] = false;
        }
        boolean z3 = false;
        int i4 = 0;
        while (!z3) {
            i4++;
            if (i4 >= this.f4551i * 2) {
                return i4;
            }
            h hVar = ((b) aVar).f4531a;
            if (hVar != null) {
                this.f4550h[hVar.f4569e] = true;
            }
            h hVarA = aVar.a(this, this.f4550h);
            if (hVarA != null) {
                boolean[] zArr = this.f4550h;
                int i5 = hVarA.f4569e;
                if (zArr[i5]) {
                    return i4;
                }
                zArr[i5] = true;
            }
            if (hVarA != null) {
                float f4 = Float.MAX_VALUE;
                int i6 = -1;
                for (int i7 = 0; i7 < this.f4552j; i7++) {
                    b bVar = this.f4548f[i7];
                    if (bVar.f4531a.f4576l != 1 && !bVar.f4535e && bVar.f4534d.f(hVarA)) {
                        float fC = bVar.f4534d.c(hVarA);
                        if (fC < 0.0f) {
                            float f5 = (-bVar.f4532b) / fC;
                            if (f5 < f4) {
                                i6 = i7;
                                f4 = f5;
                            }
                        }
                    }
                }
                if (i6 > -1) {
                    b bVar2 = this.f4548f[i6];
                    bVar2.f4531a.f4570f = -1;
                    bVar2.j(hVarA);
                    h hVar2 = bVar2.f4531a;
                    hVar2.f4570f = i6;
                    hVar2.e(this, bVar2);
                }
            } else {
                z3 = true;
            }
        }
        return i4;
    }

    public final void t() {
        for (int i3 = 0; i3 < this.f4552j; i3++) {
            b bVar = this.f4548f[i3];
            if (bVar != null) {
                this.f4554l.f4537b.c(bVar);
            }
            this.f4548f[i3] = null;
        }
    }

    public void u() {
        c cVar;
        int i3 = 0;
        while (true) {
            cVar = this.f4554l;
            Object obj = cVar.f4539d;
            if (i3 >= ((h[]) obj).length) {
                break;
            }
            h hVar = ((h[]) obj)[i3];
            if (hVar != null) {
                hVar.c();
            }
            i3++;
        }
        e eVar = cVar.f4538c;
        h[] hVarArr = this.f4555m;
        int length = this.f4556n;
        Objects.requireNonNull(eVar);
        if (length > hVarArr.length) {
            length = hVarArr.length;
        }
        for (int i4 = 0; i4 < length; i4++) {
            h hVar2 = hVarArr[i4];
            int i5 = eVar.f4560c;
            Object[] objArr = eVar.f4559b;
            if (i5 < objArr.length) {
                objArr[i5] = hVar2;
                eVar.f4560c = i5 + 1;
            }
        }
        this.f4556n = 0;
        Arrays.fill((h[]) this.f4554l.f4539d, (Object) null);
        this.f4544b = 0;
        this.f4545c.clear();
        this.f4551i = 1;
        for (int i6 = 0; i6 < this.f4552j; i6++) {
            b[] bVarArr = this.f4548f;
            if (bVarArr[i6] != null) {
                Objects.requireNonNull(bVarArr[i6]);
            }
        }
        t();
        this.f4552j = 0;
        this.f4557o = new b(this.f4554l);
    }
}

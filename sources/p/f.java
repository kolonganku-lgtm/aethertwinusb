package p;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class f extends p.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h[] f4561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h[] f4562g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4563h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f4564i;

    public class a implements Comparator<h> {
        public a(f fVar) {
        }

        @Override // java.util.Comparator
        public int compare(h hVar, h hVar2) {
            return hVar.f4569e - hVar2.f4569e;
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public h f4565a;

        public b(f fVar) {
        }

        public String toString() {
            String string = "[ ";
            if (this.f4565a != null) {
                for (int i3 = 0; i3 < 9; i3++) {
                    StringBuilder sbA = android.support.v4.media.b.a(string);
                    sbA.append(this.f4565a.f4575k[i3]);
                    sbA.append(" ");
                    string = sbA.toString();
                }
            }
            return string + "] " + this.f4565a;
        }
    }

    public f(c cVar) {
        super(cVar);
        this.f4561f = new h[128];
        this.f4562g = new h[128];
        this.f4563h = 0;
        this.f4564i = new b(this);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    @Override // p.b, p.d.a
    public h a(d dVar, boolean[] zArr) {
        int i3 = -1;
        for (int i4 = 0; i4 < this.f4563h; i4++) {
            h[] hVarArr = this.f4561f;
            h hVar = hVarArr[i4];
            if (!zArr[hVar.f4569e]) {
                b bVar = this.f4564i;
                bVar.f4565a = hVar;
                int i5 = 8;
                boolean z3 = true;
                if (i3 == -1) {
                    while (true) {
                        if (i5 >= 0) {
                            float f4 = bVar.f4565a.f4575k[i5];
                            if (f4 <= 0.0f) {
                                if (f4 < 0.0f) {
                                    break;
                                }
                                i5--;
                            }
                        }
                        z3 = false;
                        break;
                    }
                    if (z3) {
                        i3 = i4;
                    }
                } else {
                    h hVar2 = hVarArr[i3];
                    while (true) {
                        if (i5 >= 0) {
                            float f5 = hVar2.f4575k[i5];
                            float f6 = bVar.f4565a.f4575k[i5];
                            if (f6 != f5) {
                                if (f6 < f5) {
                                    break;
                                }
                                break;
                            }
                            i5--;
                        }
                        z3 = false;
                        break;
                    }
                    if (z3) {
                        i3 = i4;
                    }
                }
            }
        }
        if (i3 == -1) {
            return null;
        }
        return this.f4561f[i3];
    }

    @Override // p.b, p.d.a
    public void b(h hVar) {
        this.f4564i.f4565a = hVar;
        Arrays.fill(hVar.f4575k, 0.0f);
        hVar.f4575k[hVar.f4571g] = 1.0f;
        m(hVar);
    }

    @Override // p.b, p.d.a
    public void clear() {
        this.f4563h = 0;
        this.f4532b = 0.0f;
    }

    @Override // p.b, p.d.a
    public boolean isEmpty() {
        return this.f4563h == 0;
    }

    @Override // p.b
    public void l(d dVar, p.b bVar, boolean z3) {
        h hVar = bVar.f4531a;
        if (hVar == null) {
            return;
        }
        p.b.a aVar = bVar.f4534d;
        int iK = aVar.k();
        for (int i3 = 0; i3 < iK; i3++) {
            h hVarB = aVar.b(i3);
            float fA = aVar.a(i3);
            b bVar2 = this.f4564i;
            bVar2.f4565a = hVarB;
            boolean z4 = true;
            if (hVarB.f4568d) {
                for (int i4 = 0; i4 < 9; i4++) {
                    float[] fArr = bVar2.f4565a.f4575k;
                    fArr[i4] = (hVar.f4575k[i4] * fA) + fArr[i4];
                    if (Math.abs(fArr[i4]) < 1.0E-4f) {
                        bVar2.f4565a.f4575k[i4] = 0.0f;
                    } else {
                        z4 = false;
                    }
                }
                if (z4) {
                    f.this.n(bVar2.f4565a);
                }
                z4 = false;
            } else {
                for (int i5 = 0; i5 < 9; i5++) {
                    float f4 = hVar.f4575k[i5];
                    if (f4 != 0.0f) {
                        float f5 = f4 * fA;
                        if (Math.abs(f5) < 1.0E-4f) {
                            f5 = 0.0f;
                        }
                        bVar2.f4565a.f4575k[i5] = f5;
                    } else {
                        bVar2.f4565a.f4575k[i5] = 0.0f;
                    }
                }
            }
            if (z4) {
                m(hVarB);
            }
            this.f4532b = (bVar.f4532b * fA) + this.f4532b;
        }
        n(hVar);
    }

    public final void m(h hVar) {
        int i3;
        int i4 = this.f4563h + 1;
        h[] hVarArr = this.f4561f;
        if (i4 > hVarArr.length) {
            h[] hVarArr2 = (h[]) Arrays.copyOf(hVarArr, hVarArr.length * 2);
            this.f4561f = hVarArr2;
            this.f4562g = (h[]) Arrays.copyOf(hVarArr2, hVarArr2.length * 2);
        }
        h[] hVarArr3 = this.f4561f;
        int i5 = this.f4563h;
        hVarArr3[i5] = hVar;
        int i6 = i5 + 1;
        this.f4563h = i6;
        if (i6 > 1 && hVarArr3[i6 - 1].f4569e > hVar.f4569e) {
            int i7 = 0;
            while (true) {
                i3 = this.f4563h;
                if (i7 >= i3) {
                    break;
                }
                this.f4562g[i7] = this.f4561f[i7];
                i7++;
            }
            Arrays.sort(this.f4562g, 0, i3, new a(this));
            for (int i8 = 0; i8 < this.f4563h; i8++) {
                this.f4561f[i8] = this.f4562g[i8];
            }
        }
        hVar.f4568d = true;
        hVar.a(this);
    }

    public final void n(h hVar) {
        int i3 = 0;
        while (i3 < this.f4563h) {
            if (this.f4561f[i3] == hVar) {
                while (true) {
                    int i4 = this.f4563h;
                    if (i3 >= i4 - 1) {
                        this.f4563h = i4 - 1;
                        hVar.f4568d = false;
                        return;
                    } else {
                        h[] hVarArr = this.f4561f;
                        int i5 = i3 + 1;
                        hVarArr[i3] = hVarArr[i5];
                        i3 = i5;
                    }
                }
            } else {
                i3++;
            }
        }
    }

    @Override // p.b
    public String toString() {
        String string = " goal -> (" + this.f4532b + ") : ";
        for (int i3 = 0; i3 < this.f4563h; i3++) {
            this.f4564i.f4565a = this.f4561f[i3];
            StringBuilder sbA = android.support.v4.media.b.a(string);
            sbA.append(this.f4564i);
            sbA.append(" ");
            string = sbA.toString();
        }
        return string;
    }
}

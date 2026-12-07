package p;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f4522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f4523c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4521a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4524d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f4525e = new int[8];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f4526f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f4527g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4528h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4529i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4530j = false;

    public a(b bVar, c cVar) {
        this.f4522b = bVar;
        this.f4523c = cVar;
    }

    @Override // p.b.a
    public float a(int i3) {
        int i4 = this.f4528h;
        for (int i5 = 0; i4 != -1 && i5 < this.f4521a; i5++) {
            if (i5 == i3) {
                return this.f4527g[i4];
            }
            i4 = this.f4526f[i4];
        }
        return 0.0f;
    }

    @Override // p.b.a
    public h b(int i3) {
        int i4 = this.f4528h;
        for (int i5 = 0; i4 != -1 && i5 < this.f4521a; i5++) {
            if (i5 == i3) {
                return ((h[]) this.f4523c.f4539d)[this.f4525e[i4]];
            }
            i4 = this.f4526f[i4];
        }
        return null;
    }

    @Override // p.b.a
    public final float c(h hVar) {
        int i3 = this.f4528h;
        for (int i4 = 0; i3 != -1 && i4 < this.f4521a; i4++) {
            if (this.f4525e[i3] == hVar.f4569e) {
                return this.f4527g[i3];
            }
            i3 = this.f4526f[i3];
        }
        return 0.0f;
    }

    @Override // p.b.a
    public final void clear() {
        int i3 = this.f4528h;
        for (int i4 = 0; i3 != -1 && i4 < this.f4521a; i4++) {
            h hVar = ((h[]) this.f4523c.f4539d)[this.f4525e[i3]];
            if (hVar != null) {
                hVar.b(this.f4522b);
            }
            i3 = this.f4526f[i3];
        }
        this.f4528h = -1;
        this.f4529i = -1;
        this.f4530j = false;
        this.f4521a = 0;
    }

    @Override // p.b.a
    public final void d(h hVar, float f4) {
        if (f4 == 0.0f) {
            g(hVar, true);
            return;
        }
        int i3 = this.f4528h;
        if (i3 == -1) {
            this.f4528h = 0;
            this.f4527g[0] = f4;
            this.f4525e[0] = hVar.f4569e;
            this.f4526f[0] = -1;
            hVar.f4579o++;
            hVar.a(this.f4522b);
            this.f4521a++;
            if (this.f4530j) {
                return;
            }
            int i4 = this.f4529i + 1;
            this.f4529i = i4;
            int[] iArr = this.f4525e;
            if (i4 >= iArr.length) {
                this.f4530j = true;
                this.f4529i = iArr.length - 1;
                return;
            }
            return;
        }
        int i5 = -1;
        for (int i6 = 0; i3 != -1 && i6 < this.f4521a; i6++) {
            int[] iArr2 = this.f4525e;
            int i7 = iArr2[i3];
            int i8 = hVar.f4569e;
            if (i7 == i8) {
                this.f4527g[i3] = f4;
                return;
            }
            if (iArr2[i3] < i8) {
                i5 = i3;
            }
            i3 = this.f4526f[i3];
        }
        int length = this.f4529i;
        int i9 = length + 1;
        if (this.f4530j) {
            int[] iArr3 = this.f4525e;
            if (iArr3[length] != -1) {
                length = iArr3.length;
            }
        } else {
            length = i9;
        }
        int[] iArr4 = this.f4525e;
        if (length >= iArr4.length && this.f4521a < iArr4.length) {
            int i10 = 0;
            while (true) {
                int[] iArr5 = this.f4525e;
                if (i10 >= iArr5.length) {
                    break;
                }
                if (iArr5[i10] == -1) {
                    length = i10;
                    break;
                }
                i10++;
            }
        }
        int[] iArr6 = this.f4525e;
        if (length >= iArr6.length) {
            length = iArr6.length;
            int i11 = this.f4524d * 2;
            this.f4524d = i11;
            this.f4530j = false;
            this.f4529i = length - 1;
            this.f4527g = Arrays.copyOf(this.f4527g, i11);
            this.f4525e = Arrays.copyOf(this.f4525e, this.f4524d);
            this.f4526f = Arrays.copyOf(this.f4526f, this.f4524d);
        }
        this.f4525e[length] = hVar.f4569e;
        this.f4527g[length] = f4;
        if (i5 != -1) {
            int[] iArr7 = this.f4526f;
            iArr7[length] = iArr7[i5];
            iArr7[i5] = length;
        } else {
            this.f4526f[length] = this.f4528h;
            this.f4528h = length;
        }
        hVar.f4579o++;
        hVar.a(this.f4522b);
        int i12 = this.f4521a + 1;
        this.f4521a = i12;
        if (!this.f4530j) {
            this.f4529i++;
        }
        int[] iArr8 = this.f4525e;
        if (i12 >= iArr8.length) {
            this.f4530j = true;
        }
        if (this.f4529i >= iArr8.length) {
            this.f4530j = true;
            this.f4529i = iArr8.length - 1;
        }
    }

    @Override // p.b.a
    public float e(b bVar, boolean z3) {
        float fC = c(bVar.f4531a);
        g(bVar.f4531a, z3);
        b.a aVar = bVar.f4534d;
        int iK = aVar.k();
        for (int i3 = 0; i3 < iK; i3++) {
            h hVarB = aVar.b(i3);
            i(hVarB, aVar.c(hVarB) * fC, z3);
        }
        return fC;
    }

    @Override // p.b.a
    public boolean f(h hVar) {
        int i3 = this.f4528h;
        if (i3 == -1) {
            return false;
        }
        for (int i4 = 0; i3 != -1 && i4 < this.f4521a; i4++) {
            if (this.f4525e[i3] == hVar.f4569e) {
                return true;
            }
            i3 = this.f4526f[i3];
        }
        return false;
    }

    @Override // p.b.a
    public final float g(h hVar, boolean z3) {
        int i3 = this.f4528h;
        if (i3 == -1) {
            return 0.0f;
        }
        int i4 = 0;
        int i5 = -1;
        while (i3 != -1 && i4 < this.f4521a) {
            if (this.f4525e[i3] == hVar.f4569e) {
                if (i3 == this.f4528h) {
                    this.f4528h = this.f4526f[i3];
                } else {
                    int[] iArr = this.f4526f;
                    iArr[i5] = iArr[i3];
                }
                if (z3) {
                    hVar.b(this.f4522b);
                }
                hVar.f4579o--;
                this.f4521a--;
                this.f4525e[i3] = -1;
                if (this.f4530j) {
                    this.f4529i = i3;
                }
                return this.f4527g[i3];
            }
            i4++;
            i5 = i3;
            i3 = this.f4526f[i3];
        }
        return 0.0f;
    }

    @Override // p.b.a
    public void h(float f4) {
        int i3 = this.f4528h;
        for (int i4 = 0; i3 != -1 && i4 < this.f4521a; i4++) {
            float[] fArr = this.f4527g;
            fArr[i3] = fArr[i3] / f4;
            i3 = this.f4526f[i3];
        }
    }

    @Override // p.b.a
    public void i(h hVar, float f4, boolean z3) {
        if (f4 <= -0.001f || f4 >= 0.001f) {
            int i3 = this.f4528h;
            if (i3 == -1) {
                this.f4528h = 0;
                this.f4527g[0] = f4;
                this.f4525e[0] = hVar.f4569e;
                this.f4526f[0] = -1;
                hVar.f4579o++;
                hVar.a(this.f4522b);
                this.f4521a++;
                if (this.f4530j) {
                    return;
                }
                int i4 = this.f4529i + 1;
                this.f4529i = i4;
                int[] iArr = this.f4525e;
                if (i4 >= iArr.length) {
                    this.f4530j = true;
                    this.f4529i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i5 = -1;
            for (int i6 = 0; i3 != -1 && i6 < this.f4521a; i6++) {
                int[] iArr2 = this.f4525e;
                int i7 = iArr2[i3];
                int i8 = hVar.f4569e;
                if (i7 == i8) {
                    float[] fArr = this.f4527g;
                    float f5 = fArr[i3] + f4;
                    if (f5 > -0.001f && f5 < 0.001f) {
                        f5 = 0.0f;
                    }
                    fArr[i3] = f5;
                    if (f5 == 0.0f) {
                        if (i3 == this.f4528h) {
                            this.f4528h = this.f4526f[i3];
                        } else {
                            int[] iArr3 = this.f4526f;
                            iArr3[i5] = iArr3[i3];
                        }
                        if (z3) {
                            hVar.b(this.f4522b);
                        }
                        if (this.f4530j) {
                            this.f4529i = i3;
                        }
                        hVar.f4579o--;
                        this.f4521a--;
                        return;
                    }
                    return;
                }
                if (iArr2[i3] < i8) {
                    i5 = i3;
                }
                i3 = this.f4526f[i3];
            }
            int length = this.f4529i;
            int i9 = length + 1;
            if (this.f4530j) {
                int[] iArr4 = this.f4525e;
                if (iArr4[length] != -1) {
                    length = iArr4.length;
                }
            } else {
                length = i9;
            }
            int[] iArr5 = this.f4525e;
            if (length >= iArr5.length && this.f4521a < iArr5.length) {
                int i10 = 0;
                while (true) {
                    int[] iArr6 = this.f4525e;
                    if (i10 >= iArr6.length) {
                        break;
                    }
                    if (iArr6[i10] == -1) {
                        length = i10;
                        break;
                    }
                    i10++;
                }
            }
            int[] iArr7 = this.f4525e;
            if (length >= iArr7.length) {
                length = iArr7.length;
                int i11 = this.f4524d * 2;
                this.f4524d = i11;
                this.f4530j = false;
                this.f4529i = length - 1;
                this.f4527g = Arrays.copyOf(this.f4527g, i11);
                this.f4525e = Arrays.copyOf(this.f4525e, this.f4524d);
                this.f4526f = Arrays.copyOf(this.f4526f, this.f4524d);
            }
            this.f4525e[length] = hVar.f4569e;
            this.f4527g[length] = f4;
            if (i5 != -1) {
                int[] iArr8 = this.f4526f;
                iArr8[length] = iArr8[i5];
                iArr8[i5] = length;
            } else {
                this.f4526f[length] = this.f4528h;
                this.f4528h = length;
            }
            hVar.f4579o++;
            hVar.a(this.f4522b);
            this.f4521a++;
            if (!this.f4530j) {
                this.f4529i++;
            }
            int i12 = this.f4529i;
            int[] iArr9 = this.f4525e;
            if (i12 >= iArr9.length) {
                this.f4530j = true;
                this.f4529i = iArr9.length - 1;
            }
        }
    }

    @Override // p.b.a
    public void j() {
        int i3 = this.f4528h;
        for (int i4 = 0; i3 != -1 && i4 < this.f4521a; i4++) {
            float[] fArr = this.f4527g;
            fArr[i3] = fArr[i3] * (-1.0f);
            i3 = this.f4526f[i3];
        }
    }

    @Override // p.b.a
    public int k() {
        return this.f4521a;
    }

    public String toString() {
        int i3 = this.f4528h;
        String string = "";
        for (int i4 = 0; i3 != -1 && i4 < this.f4521a; i4++) {
            StringBuilder sbA = android.support.v4.media.b.a(i.f.a(string, " -> "));
            sbA.append(this.f4527g[i3]);
            sbA.append(" : ");
            StringBuilder sbA2 = android.support.v4.media.b.a(sbA.toString());
            sbA2.append(((h[]) this.f4523c.f4539d)[this.f4525e[i3]]);
            string = sbA2.toString();
            i3 = this.f4526f[i3];
        }
        return string;
    }
}

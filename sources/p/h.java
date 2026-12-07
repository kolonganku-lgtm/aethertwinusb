package p;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class h implements Comparable<h> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f4567p = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4568d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4572h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4576l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4569e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4570f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4571g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4573i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float[] f4574j = new float[9];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float[] f4575k = new float[9];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b[] f4577m = new b[16];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4578n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4579o = 0;

    public h(int i3) {
        this.f4576l = i3;
    }

    public final void a(b bVar) {
        int i3 = 0;
        while (true) {
            int i4 = this.f4578n;
            if (i3 >= i4) {
                b[] bVarArr = this.f4577m;
                if (i4 >= bVarArr.length) {
                    this.f4577m = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f4577m;
                int i5 = this.f4578n;
                bVarArr2[i5] = bVar;
                this.f4578n = i5 + 1;
                return;
            }
            if (this.f4577m[i3] == bVar) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void b(b bVar) {
        int i3 = this.f4578n;
        int i4 = 0;
        while (i4 < i3) {
            if (this.f4577m[i4] == bVar) {
                while (i4 < i3 - 1) {
                    b[] bVarArr = this.f4577m;
                    int i5 = i4 + 1;
                    bVarArr[i4] = bVarArr[i5];
                    i4 = i5;
                }
                this.f4578n--;
                return;
            }
            i4++;
        }
    }

    public void c() {
        this.f4576l = 5;
        this.f4571g = 0;
        this.f4569e = -1;
        this.f4570f = -1;
        this.f4572h = 0.0f;
        this.f4573i = false;
        int i3 = this.f4578n;
        for (int i4 = 0; i4 < i3; i4++) {
            this.f4577m[i4] = null;
        }
        this.f4578n = 0;
        this.f4579o = 0;
        this.f4568d = false;
        Arrays.fill(this.f4575k, 0.0f);
    }

    @Override // java.lang.Comparable
    public int compareTo(h hVar) {
        return this.f4569e - hVar.f4569e;
    }

    public void d(d dVar, float f4) {
        this.f4572h = f4;
        this.f4573i = true;
        int i3 = this.f4578n;
        this.f4570f = -1;
        for (int i4 = 0; i4 < i3; i4++) {
            this.f4577m[i4].k(dVar, this, false);
        }
        this.f4578n = 0;
    }

    public final void e(d dVar, b bVar) {
        int i3 = this.f4578n;
        for (int i4 = 0; i4 < i3; i4++) {
            this.f4577m[i4].l(dVar, bVar, false);
        }
        this.f4578n = 0;
    }

    public String toString() {
        StringBuilder sbA = android.support.v4.media.b.a("");
        sbA.append(this.f4569e);
        return sbA.toString();
    }
}

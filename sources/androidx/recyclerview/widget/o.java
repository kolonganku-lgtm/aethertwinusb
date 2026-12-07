package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ThreadLocal<o> f2198h = new ThreadLocal<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Comparator<c> f2199i = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2202f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<RecyclerView> f2200d = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList<c> f2203g = new ArrayList<>();

    public static class a implements Comparator<c> {
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
        
            if (r0 == null) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0023, code lost:
        
            if (r0 != false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
        
            return 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
        
            return -1;
         */
        @Override // java.util.Comparator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int compare(androidx.recyclerview.widget.o.c r7, androidx.recyclerview.widget.o.c r8) {
            /*
                r6 = this;
                androidx.recyclerview.widget.o$c r7 = (androidx.recyclerview.widget.o.c) r7
                androidx.recyclerview.widget.o$c r8 = (androidx.recyclerview.widget.o.c) r8
                androidx.recyclerview.widget.RecyclerView r0 = r7.f2211d
                r1 = 0
                r2 = 1
                if (r0 != 0) goto Lc
                r3 = r2
                goto Ld
            Lc:
                r3 = r1
            Ld:
                androidx.recyclerview.widget.RecyclerView r4 = r8.f2211d
                if (r4 != 0) goto L13
                r4 = r2
                goto L14
            L13:
                r4 = r1
            L14:
                r5 = -1
                if (r3 == r4) goto L1d
                if (r0 != 0) goto L1b
            L19:
                r1 = r2
                goto L37
            L1b:
                r1 = r5
                goto L37
            L1d:
                boolean r0 = r7.f2208a
                boolean r3 = r8.f2208a
                if (r0 == r3) goto L26
                if (r0 == 0) goto L19
                goto L1b
            L26:
                int r0 = r8.f2209b
                int r2 = r7.f2209b
                int r0 = r0 - r2
                if (r0 == 0) goto L2f
                r1 = r0
                goto L37
            L2f:
                int r7 = r7.f2210c
                int r8 = r8.f2210c
                int r7 = r7 - r8
                if (r7 == 0) goto L37
                r1 = r7
            L37:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.o.a.compare(java.lang.Object, java.lang.Object):int");
        }
    }

    @SuppressLint({"VisibleForTests"})
    public static class b implements RecyclerView.m.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2205b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int[] f2206c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2207d;

        public void a(int i3, int i4) {
            if (i3 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i4 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i5 = this.f2207d * 2;
            int[] iArr = this.f2206c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f2206c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i5 >= iArr.length) {
                int[] iArr3 = new int[i5 * 2];
                this.f2206c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f2206c;
            iArr4[i5] = i3;
            iArr4[i5 + 1] = i4;
            this.f2207d++;
        }

        public void b(RecyclerView recyclerView, boolean z3) {
            this.f2207d = 0;
            int[] iArr = this.f2206c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.m mVar = recyclerView.f1905p;
            if (recyclerView.f1903o == null || mVar == null || !mVar.f1975i) {
                return;
            }
            if (z3) {
                if (!recyclerView.f1887g.g()) {
                    mVar.j(recyclerView.f1903o.c(), this);
                }
            } else if (!recyclerView.N()) {
                mVar.i(this.f2204a, this.f2205b, recyclerView.f1894j0, this);
            }
            int i3 = this.f2207d;
            if (i3 > mVar.f1976j) {
                mVar.f1976j = i3;
                mVar.f1977k = z3;
                recyclerView.f1883e.l();
            }
        }

        public boolean c(int i3) {
            if (this.f2206c != null) {
                int i4 = this.f2207d * 2;
                for (int i5 = 0; i5 < i4; i5 += 2) {
                    if (this.f2206c[i5] == i3) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2210c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView f2211d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2212e;
    }

    public void a(RecyclerView recyclerView, int i3, int i4) {
        if (recyclerView.isAttachedToWindow() && this.f2201e == 0) {
            this.f2201e = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        b bVar = recyclerView.f1892i0;
        bVar.f2204a = i3;
        bVar.f2205b = i4;
    }

    public void b(long j3) {
        c cVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        c cVar2;
        int size = this.f2200d.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView3 = this.f2200d.get(i4);
            if (recyclerView3.getWindowVisibility() == 0) {
                recyclerView3.f1892i0.b(recyclerView3, false);
                i3 += recyclerView3.f1892i0.f2207d;
            }
        }
        this.f2203g.ensureCapacity(i3);
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            RecyclerView recyclerView4 = this.f2200d.get(i6);
            if (recyclerView4.getWindowVisibility() == 0) {
                b bVar = recyclerView4.f1892i0;
                int iAbs = Math.abs(bVar.f2205b) + Math.abs(bVar.f2204a);
                for (int i7 = 0; i7 < bVar.f2207d * 2; i7 += 2) {
                    if (i5 >= this.f2203g.size()) {
                        cVar2 = new c();
                        this.f2203g.add(cVar2);
                    } else {
                        cVar2 = this.f2203g.get(i5);
                    }
                    int[] iArr = bVar.f2206c;
                    int i8 = iArr[i7 + 1];
                    cVar2.f2208a = i8 <= iAbs;
                    cVar2.f2209b = iAbs;
                    cVar2.f2210c = i8;
                    cVar2.f2211d = recyclerView4;
                    cVar2.f2212e = iArr[i7];
                    i5++;
                }
            }
        }
        Collections.sort(this.f2203g, f2199i);
        for (int i9 = 0; i9 < this.f2203g.size() && (recyclerView = (cVar = this.f2203g.get(i9)).f2211d) != null; i9++) {
            RecyclerView.b0 b0VarC = c(recyclerView, cVar.f2212e, cVar.f2208a ? Long.MAX_VALUE : j3);
            if (b0VarC != null && b0VarC.f1938e != null && b0VarC.j() && !b0VarC.k() && (recyclerView2 = b0VarC.f1938e.get()) != null) {
                if (recyclerView2.F && recyclerView2.f1889h.h() != 0) {
                    recyclerView2.b0();
                }
                b bVar2 = recyclerView2.f1892i0;
                bVar2.b(recyclerView2, true);
                if (bVar2.f2207d != 0) {
                    try {
                        int i10 = e0.b.f3510a;
                        Trace.beginSection("RV Nested Prefetch");
                        RecyclerView.y yVar = recyclerView2.f1894j0;
                        RecyclerView.e eVar = recyclerView2.f1903o;
                        yVar.f2026d = 1;
                        yVar.f2027e = eVar.c();
                        yVar.f2029g = false;
                        yVar.f2030h = false;
                        yVar.f2031i = false;
                        for (int i11 = 0; i11 < bVar2.f2207d * 2; i11 += 2) {
                            c(recyclerView2, bVar2.f2206c[i11], j3);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i12 = e0.b.f3510a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            cVar.f2208a = false;
            cVar.f2209b = 0;
            cVar.f2210c = 0;
            cVar.f2211d = null;
            cVar.f2212e = 0;
        }
    }

    public final RecyclerView.b0 c(RecyclerView recyclerView, int i3, long j3) {
        boolean z3;
        int iH = recyclerView.f1889h.h();
        int i4 = 0;
        while (true) {
            if (i4 >= iH) {
                z3 = false;
                break;
            }
            RecyclerView.b0 b0VarK = RecyclerView.K(recyclerView.f1889h.g(i4));
            if (b0VarK.f1939f == i3 && !b0VarK.k()) {
                z3 = true;
                break;
            }
            i4++;
        }
        if (z3) {
            return null;
        }
        RecyclerView.t tVar = recyclerView.f1883e;
        try {
            recyclerView.U();
            RecyclerView.b0 b0VarJ = tVar.j(i3, false, j3);
            if (b0VarJ != null) {
                if (!b0VarJ.j() || b0VarJ.k()) {
                    tVar.a(b0VarJ, false);
                } else {
                    tVar.g(b0VarJ.f1937d);
                }
            }
            return b0VarJ;
        } finally {
            recyclerView.V(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            int i3 = e0.b.f3510a;
            Trace.beginSection("RV Prefetch");
            if (this.f2200d.isEmpty()) {
                this.f2201e = 0L;
                return;
            }
            int size = this.f2200d.size();
            long jMax = 0;
            for (int i4 = 0; i4 < size; i4++) {
                RecyclerView recyclerView = this.f2200d.get(i4);
                if (recyclerView.getWindowVisibility() == 0) {
                    jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.f2201e = 0L;
            } else {
                b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f2202f);
                this.f2201e = 0L;
            }
        } finally {
            this.f2201e = 0L;
            int i5 = e0.b.f3510a;
            Trace.endSection();
        }
    }
}

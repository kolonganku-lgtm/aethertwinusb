package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.m implements RecyclerView.x.b {
    public boolean D;
    public boolean E;
    public e F;
    public int[] J;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2037p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public f[] f2038q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public u f2039r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u f2040s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2041t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2042u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final p f2043v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f2044w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public BitSet f2046y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f2045x = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f2047z = -1;
    public int A = Integer.MIN_VALUE;
    public d B = new d();
    public int C = 2;
    public final Rect G = new Rect();
    public final b H = new b();
    public boolean I = true;
    public final Runnable K = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.L0();
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2050b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f2051c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f2052d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f2053e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int[] f2054f;

        public b() {
            b();
        }

        public void a() {
            this.f2050b = this.f2051c ? StaggeredGridLayoutManager.this.f2039r.g() : StaggeredGridLayoutManager.this.f2039r.k();
        }

        public void b() {
            this.f2049a = -1;
            this.f2050b = Integer.MIN_VALUE;
            this.f2051c = false;
            this.f2052d = false;
            this.f2053e = false;
            int[] iArr = this.f2054f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }
    }

    public static class c extends RecyclerView.n {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public f f2056e;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(int i3, int i4) {
            super(i3, i4);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2063d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2064e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2065f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int[] f2066g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f2067h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int[] f2068i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public List<d.a> f2069j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f2070k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f2071l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f2072m;

        public static class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public e[] newArray(int i3) {
                return new e[i3];
            }
        }

        public e() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.f2063d);
            parcel.writeInt(this.f2064e);
            parcel.writeInt(this.f2065f);
            if (this.f2065f > 0) {
                parcel.writeIntArray(this.f2066g);
            }
            parcel.writeInt(this.f2067h);
            if (this.f2067h > 0) {
                parcel.writeIntArray(this.f2068i);
            }
            parcel.writeInt(this.f2070k ? 1 : 0);
            parcel.writeInt(this.f2071l ? 1 : 0);
            parcel.writeInt(this.f2072m ? 1 : 0);
            parcel.writeList(this.f2069j);
        }

        public e(Parcel parcel) {
            this.f2063d = parcel.readInt();
            this.f2064e = parcel.readInt();
            int i3 = parcel.readInt();
            this.f2065f = i3;
            if (i3 > 0) {
                int[] iArr = new int[i3];
                this.f2066g = iArr;
                parcel.readIntArray(iArr);
            }
            int i4 = parcel.readInt();
            this.f2067h = i4;
            if (i4 > 0) {
                int[] iArr2 = new int[i4];
                this.f2068i = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f2070k = parcel.readInt() == 1;
            this.f2071l = parcel.readInt() == 1;
            this.f2072m = parcel.readInt() == 1;
            this.f2069j = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f2065f = eVar.f2065f;
            this.f2063d = eVar.f2063d;
            this.f2064e = eVar.f2064e;
            this.f2066g = eVar.f2066g;
            this.f2067h = eVar.f2067h;
            this.f2068i = eVar.f2068i;
            this.f2070k = eVar.f2070k;
            this.f2071l = eVar.f2071l;
            this.f2072m = eVar.f2072m;
            this.f2069j = eVar.f2069j;
        }
    }

    public class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList<View> f2073a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2074b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2075c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2076d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f2077e;

        public f(int i3) {
            this.f2077e = i3;
        }

        public void a(View view) {
            c cVarJ = j(view);
            cVarJ.f2056e = this;
            this.f2073a.add(view);
            this.f2075c = Integer.MIN_VALUE;
            if (this.f2073a.size() == 1) {
                this.f2074b = Integer.MIN_VALUE;
            }
            if (cVarJ.c() || cVarJ.b()) {
                this.f2076d = StaggeredGridLayoutManager.this.f2039r.c(view) + this.f2076d;
            }
        }

        public void b() {
            ArrayList<View> arrayList = this.f2073a;
            View view = arrayList.get(arrayList.size() - 1);
            c cVarJ = j(view);
            this.f2075c = StaggeredGridLayoutManager.this.f2039r.b(view);
            Objects.requireNonNull(cVarJ);
        }

        public void c() {
            View view = this.f2073a.get(0);
            c cVarJ = j(view);
            this.f2074b = StaggeredGridLayoutManager.this.f2039r.e(view);
            Objects.requireNonNull(cVarJ);
        }

        public void d() {
            this.f2073a.clear();
            this.f2074b = Integer.MIN_VALUE;
            this.f2075c = Integer.MIN_VALUE;
            this.f2076d = 0;
        }

        public int e() {
            return StaggeredGridLayoutManager.this.f2044w ? g(this.f2073a.size() - 1, -1, true) : g(0, this.f2073a.size(), true);
        }

        public int f() {
            return StaggeredGridLayoutManager.this.f2044w ? g(0, this.f2073a.size(), true) : g(this.f2073a.size() - 1, -1, true);
        }

        public int g(int i3, int i4, boolean z3) {
            int iK = StaggeredGridLayoutManager.this.f2039r.k();
            int iG = StaggeredGridLayoutManager.this.f2039r.g();
            int i5 = i4 > i3 ? 1 : -1;
            while (i3 != i4) {
                View view = this.f2073a.get(i3);
                int iE = StaggeredGridLayoutManager.this.f2039r.e(view);
                int iB = StaggeredGridLayoutManager.this.f2039r.b(view);
                boolean z4 = false;
                boolean z5 = !z3 ? iE >= iG : iE > iG;
                if (!z3 ? iB > iK : iB >= iK) {
                    z4 = true;
                }
                if (z5 && z4 && (iE < iK || iB > iG)) {
                    return StaggeredGridLayoutManager.this.P(view);
                }
                i3 += i5;
            }
            return -1;
        }

        public int h(int i3) {
            int i4 = this.f2075c;
            if (i4 != Integer.MIN_VALUE) {
                return i4;
            }
            if (this.f2073a.size() == 0) {
                return i3;
            }
            b();
            return this.f2075c;
        }

        public View i(int i3, int i4) {
            View view = null;
            if (i4 != -1) {
                int size = this.f2073a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f2073a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f2044w && staggeredGridLayoutManager.P(view2) >= i3) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f2044w && staggeredGridLayoutManager2.P(view2) <= i3) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f2073a.size();
                int i5 = 0;
                while (i5 < size2) {
                    View view3 = this.f2073a.get(i5);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.f2044w && staggeredGridLayoutManager3.P(view3) <= i3) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f2044w && staggeredGridLayoutManager4.P(view3) >= i3) || !view3.hasFocusable()) {
                        break;
                    }
                    i5++;
                    view = view3;
                }
            }
            return view;
        }

        public c j(View view) {
            return (c) view.getLayoutParams();
        }

        public int k(int i3) {
            int i4 = this.f2074b;
            if (i4 != Integer.MIN_VALUE) {
                return i4;
            }
            if (this.f2073a.size() == 0) {
                return i3;
            }
            c();
            return this.f2074b;
        }

        public void l() {
            int size = this.f2073a.size();
            View viewRemove = this.f2073a.remove(size - 1);
            c cVarJ = j(viewRemove);
            cVarJ.f2056e = null;
            if (cVarJ.c() || cVarJ.b()) {
                this.f2076d -= StaggeredGridLayoutManager.this.f2039r.c(viewRemove);
            }
            if (size == 1) {
                this.f2074b = Integer.MIN_VALUE;
            }
            this.f2075c = Integer.MIN_VALUE;
        }

        public void m() {
            View viewRemove = this.f2073a.remove(0);
            c cVarJ = j(viewRemove);
            cVarJ.f2056e = null;
            if (this.f2073a.size() == 0) {
                this.f2075c = Integer.MIN_VALUE;
            }
            if (cVarJ.c() || cVarJ.b()) {
                this.f2076d -= StaggeredGridLayoutManager.this.f2039r.c(viewRemove);
            }
            this.f2074b = Integer.MIN_VALUE;
        }

        public void n(View view) {
            c cVarJ = j(view);
            cVarJ.f2056e = this;
            this.f2073a.add(0, view);
            this.f2074b = Integer.MIN_VALUE;
            if (this.f2073a.size() == 1) {
                this.f2075c = Integer.MIN_VALUE;
            }
            if (cVarJ.c() || cVarJ.b()) {
                this.f2076d = StaggeredGridLayoutManager.this.f2039r.c(view) + this.f2076d;
            }
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i3, int i4) {
        this.f2037p = -1;
        this.f2044w = false;
        RecyclerView.m.d dVarQ = RecyclerView.m.Q(context, attributeSet, i3, i4);
        int i5 = dVarQ.f1984a;
        if (i5 != 0 && i5 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        d(null);
        if (i5 != this.f2041t) {
            this.f2041t = i5;
            u uVar = this.f2039r;
            this.f2039r = this.f2040s;
            this.f2040s = uVar;
            v0();
        }
        int i6 = dVarQ.f1985b;
        d(null);
        if (i6 != this.f2037p) {
            this.B.a();
            v0();
            this.f2037p = i6;
            this.f2046y = new BitSet(this.f2037p);
            this.f2038q = new f[this.f2037p];
            for (int i7 = 0; i7 < this.f2037p; i7++) {
                this.f2038q[i7] = new f(i7);
            }
            v0();
        }
        boolean z3 = dVarQ.f1986c;
        d(null);
        e eVar = this.F;
        if (eVar != null && eVar.f2070k != z3) {
            eVar.f2070k = z3;
        }
        this.f2044w = z3;
        v0();
        this.f2043v = new p();
        this.f2039r = u.a(this, this.f2041t);
        this.f2040s = u.a(this, 1 - this.f2041t);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void B0(Rect rect, int i3, int i4) {
        int iH;
        int iH2;
        int iN = N() + M();
        int iL = L() + O();
        if (this.f2041t == 1) {
            iH2 = RecyclerView.m.h(i4, rect.height() + iL, J());
            iH = RecyclerView.m.h(i3, (this.f2042u * this.f2037p) + iN, K());
        } else {
            iH = RecyclerView.m.h(i3, rect.width() + iN, K());
            iH2 = RecyclerView.m.h(i4, (this.f2042u * this.f2037p) + iL, J());
        }
        this.f1968b.setMeasuredDimension(iH, iH2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void H0(RecyclerView recyclerView, RecyclerView.y yVar, int i3) {
        q qVar = new q(recyclerView.getContext());
        qVar.f2008a = i3;
        I0(qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean J0() {
        return this.F == null;
    }

    public final int K0(int i3) {
        if (x() == 0) {
            return this.f2045x ? 1 : -1;
        }
        return (i3 < U0()) != this.f2045x ? -1 : 1;
    }

    public boolean L0() {
        int iU0;
        if (x() != 0 && this.C != 0 && this.f1973g) {
            if (this.f2045x) {
                iU0 = V0();
                U0();
            } else {
                iU0 = U0();
                V0();
            }
            if (iU0 == 0 && Z0() != null) {
                this.B.a();
                this.f1972f = true;
                v0();
                return true;
            }
        }
        return false;
    }

    public final int M0(RecyclerView.y yVar) {
        if (x() == 0) {
            return 0;
        }
        return a0.a(yVar, this.f2039r, R0(!this.I), Q0(!this.I), this, this.I);
    }

    public final int N0(RecyclerView.y yVar) {
        if (x() == 0) {
            return 0;
        }
        return a0.b(yVar, this.f2039r, R0(!this.I), Q0(!this.I), this, this.I, this.f2045x);
    }

    public final int O0(RecyclerView.y yVar) {
        if (x() == 0) {
            return 0;
        }
        return a0.c(yVar, this.f2039r, R0(!this.I), Q0(!this.I), this, this.I);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [androidx.recyclerview.widget.RecyclerView$m, androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20, types: [int] */
    /* JADX WARN: Type inference failed for: r3v24, types: [int] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    public final int P0(RecyclerView.t tVar, p pVar, RecyclerView.y yVar) {
        int i3;
        int iW0;
        f fVar;
        ?? r3;
        int iC;
        int iC2;
        int iK;
        int iC3;
        boolean z3;
        int i4;
        ?? r4;
        int i5;
        ?? r5;
        ?? r6;
        boolean z4 = false;
        this.f2046y.set(0, this.f2037p, true);
        if (this.f2043v.f2221i) {
            i3 = pVar.f2217e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i3 = pVar.f2217e == 1 ? pVar.f2219g + pVar.f2214b : pVar.f2218f - pVar.f2214b;
        }
        l1(pVar.f2217e, i3);
        int iG = this.f2045x ? this.f2039r.g() : this.f2039r.k();
        boolean z5 = false;
        while (true) {
            int i6 = pVar.f2215c;
            if (!((i6 < 0 || i6 >= yVar.b()) ? z4 : true) || (!this.f2043v.f2221i && this.f2046y.isEmpty())) {
                break;
            }
            View view = tVar.j(pVar.f2215c, z4, Long.MAX_VALUE).f1937d;
            pVar.f2215c += pVar.f2216d;
            c cVar = (c) view.getLayoutParams();
            int iA = cVar.a();
            int[] iArr = this.B.f2057a;
            int i7 = (iArr == null || iA >= iArr.length) ? -1 : iArr[iA];
            if (i7 == -1 ? true : z4) {
                if (d1(pVar.f2217e)) {
                    i4 = -1;
                    i5 = -1;
                    r4 = this.f2037p - 1;
                } else {
                    i4 = this.f2037p;
                    r4 = z4;
                    i5 = 1;
                }
                f fVar2 = null;
                if (pVar.f2217e == 1) {
                    int iK2 = this.f2039r.k();
                    int i8 = Integer.MAX_VALUE;
                    while (r6 != i4) {
                        f fVar3 = this.f2038q[r6];
                        int iH = fVar3.h(iK2);
                        if (iH < i8) {
                            r6 = r4;
                            fVar2 = fVar3;
                            i8 = iH;
                        } else {
                            r6 = r4;
                        }
                        r6 += i5;
                    }
                    r6 = r4;
                } else {
                    int iG2 = this.f2039r.g();
                    int i9 = Integer.MIN_VALUE;
                    while (r5 != i4) {
                        f fVar4 = this.f2038q[r5];
                        int iK3 = fVar4.k(iG2);
                        if (iK3 > i9) {
                            r5 = r4;
                            fVar2 = fVar4;
                            i9 = iK3;
                        } else {
                            r5 = r4;
                        }
                        r5 += i5;
                    }
                    r5 = r4;
                }
                fVar = fVar2;
                d dVar = this.B;
                dVar.b(iA);
                dVar.f2057a[iA] = fVar.f2077e;
            } else {
                fVar = this.f2038q[i7];
            }
            f fVar5 = fVar;
            cVar.f2056e = fVar5;
            if (pVar.f2217e == 1) {
                r3 = 0;
                c(view, -1, false);
            } else {
                r3 = 0;
                c(view, 0, false);
            }
            if (this.f2041t == 1) {
                b1(view, RecyclerView.m.y(this.f2042u, this.f1978l, r3, ((ViewGroup.MarginLayoutParams) cVar).width, r3), RecyclerView.m.y(this.f1981o, this.f1979m, L() + O(), ((ViewGroup.MarginLayoutParams) cVar).height, true), r3);
            } else {
                b1(view, RecyclerView.m.y(this.f1980n, this.f1978l, N() + M(), ((ViewGroup.MarginLayoutParams) cVar).width, true), RecyclerView.m.y(this.f2042u, this.f1979m, 0, ((ViewGroup.MarginLayoutParams) cVar).height, false), false);
            }
            if (pVar.f2217e == 1) {
                int iH2 = fVar5.h(iG);
                iC2 = iH2;
                iC = this.f2039r.c(view) + iH2;
            } else {
                int iK4 = fVar5.k(iG);
                iC = iK4;
                iC2 = iK4 - this.f2039r.c(view);
            }
            if (pVar.f2217e == 1) {
                cVar.f2056e.a(view);
            } else {
                cVar.f2056e.n(view);
            }
            if (a1() && this.f2041t == 1) {
                iC3 = this.f2040s.g() - (((this.f2037p - 1) - fVar5.f2077e) * this.f2042u);
                iK = iC3 - this.f2040s.c(view);
            } else {
                iK = this.f2040s.k() + (fVar5.f2077e * this.f2042u);
                iC3 = this.f2040s.c(view) + iK;
            }
            int i10 = iC3;
            int i11 = iK;
            if (this.f2041t == 1) {
                V(view, i11, iC2, i10, iC);
            } else {
                V(view, iC2, i11, iC, i10);
            }
            n1(fVar5, this.f2043v.f2217e, i3);
            f1(tVar, this.f2043v);
            if (this.f2043v.f2220h && view.hasFocusable()) {
                z3 = false;
                this.f2046y.set(fVar5.f2077e, false);
            } else {
                z3 = false;
            }
            z4 = z3;
            z5 = true;
        }
        boolean z6 = z4;
        if (!z5) {
            f1(tVar, this.f2043v);
        }
        if (this.f2043v.f2217e == -1) {
            iW0 = this.f2039r.k() - X0(this.f2039r.k());
        } else {
            iW0 = W0(this.f2039r.g()) - this.f2039r.g();
        }
        return iW0 > 0 ? Math.min(pVar.f2214b, iW0) : z6 ? 1 : 0;
    }

    public View Q0(boolean z3) {
        int iK = this.f2039r.k();
        int iG = this.f2039r.g();
        View view = null;
        for (int iX = x() - 1; iX >= 0; iX--) {
            View viewW = w(iX);
            int iE = this.f2039r.e(viewW);
            int iB = this.f2039r.b(viewW);
            if (iB > iK && iE < iG) {
                if (iB <= iG || !z3) {
                    return viewW;
                }
                if (view == null) {
                    view = viewW;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int R(RecyclerView.t tVar, RecyclerView.y yVar) {
        return this.f2041t == 0 ? this.f2037p : super.R(tVar, yVar);
    }

    public View R0(boolean z3) {
        int iK = this.f2039r.k();
        int iG = this.f2039r.g();
        int iX = x();
        View view = null;
        for (int i3 = 0; i3 < iX; i3++) {
            View viewW = w(i3);
            int iE = this.f2039r.e(viewW);
            if (this.f2039r.b(viewW) > iK && iE < iG) {
                if (iE >= iK || !z3) {
                    return viewW;
                }
                if (view == null) {
                    view = viewW;
                }
            }
        }
        return view;
    }

    public final void S0(RecyclerView.t tVar, RecyclerView.y yVar, boolean z3) {
        int iG;
        int iW0 = W0(Integer.MIN_VALUE);
        if (iW0 != Integer.MIN_VALUE && (iG = this.f2039r.g() - iW0) > 0) {
            int i3 = iG - (-j1(-iG, tVar, yVar));
            if (!z3 || i3 <= 0) {
                return;
            }
            this.f2039r.p(i3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean T() {
        return this.C != 0;
    }

    public final void T0(RecyclerView.t tVar, RecyclerView.y yVar, boolean z3) {
        int iK;
        int iX0 = X0(Integer.MAX_VALUE);
        if (iX0 != Integer.MAX_VALUE && (iK = iX0 - this.f2039r.k()) > 0) {
            int iJ1 = iK - j1(iK, tVar, yVar);
            if (!z3 || iJ1 <= 0) {
                return;
            }
            this.f2039r.p(-iJ1);
        }
    }

    public int U0() {
        if (x() == 0) {
            return 0;
        }
        return P(w(0));
    }

    public int V0() {
        int iX = x();
        if (iX == 0) {
            return 0;
        }
        return P(w(iX - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void W(int i3) {
        super.W(i3);
        for (int i4 = 0; i4 < this.f2037p; i4++) {
            f fVar = this.f2038q[i4];
            int i5 = fVar.f2074b;
            if (i5 != Integer.MIN_VALUE) {
                fVar.f2074b = i5 + i3;
            }
            int i6 = fVar.f2075c;
            if (i6 != Integer.MIN_VALUE) {
                fVar.f2075c = i6 + i3;
            }
        }
    }

    public final int W0(int i3) {
        int iH = this.f2038q[0].h(i3);
        for (int i4 = 1; i4 < this.f2037p; i4++) {
            int iH2 = this.f2038q[i4].h(i3);
            if (iH2 > iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void X(int i3) {
        super.X(i3);
        for (int i4 = 0; i4 < this.f2037p; i4++) {
            f fVar = this.f2038q[i4];
            int i5 = fVar.f2074b;
            if (i5 != Integer.MIN_VALUE) {
                fVar.f2074b = i5 + i3;
            }
            int i6 = fVar.f2075c;
            if (i6 != Integer.MIN_VALUE) {
                fVar.f2075c = i6 + i3;
            }
        }
    }

    public final int X0(int i3) {
        int iK = this.f2038q[0].k(i3);
        for (int i4 = 1; i4 < this.f2037p; i4++) {
            int iK2 = this.f2038q[i4].k(i3);
            if (iK2 < iK) {
                iK = iK2;
            }
        }
        return iK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void Y(RecyclerView recyclerView, RecyclerView.t tVar) {
        Runnable runnable = this.K;
        RecyclerView recyclerView2 = this.f1968b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(runnable);
        }
        for (int i3 = 0; i3 < this.f2037p; i3++) {
            this.f2038q[i3].d();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0025  */
    /* JADX WARN: Code duplicated, block: B:17:0x0028 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    public final void Y0(int i3, int i4, int i5) {
        int i6;
        int i7;
        int iV0;
        int iV1 = this.f2045x ? V0() : U0();
        if (i5 == 8) {
            if (i3 < i4) {
                i6 = i4 + 1;
            } else {
                i6 = i3 + 1;
                i7 = i4;
            }
            this.B.d(i7);
            if (i5 != 1) {
                this.B.e(i3, i4);
            } else if (i5 != 2) {
                this.B.f(i3, i4);
            } else if (i5 == 8) {
                this.B.f(i3, 1);
                this.B.e(i4, 1);
            }
            if (i6 <= iV1) {
                return;
            }
            if (this.f2045x) {
                iV0 = U0();
            } else {
                iV0 = V0();
            }
            if (i7 <= iV0) {
                v0();
            }
        }
        i6 = i3 + i4;
        i7 = i3;
        this.B.d(i7);
        if (i5 != 1) {
            this.B.e(i3, i4);
        } else if (i5 != 2) {
            this.B.f(i3, i4);
        } else if (i5 == 8) {
            this.B.f(i3, 1);
            this.B.e(i4, 1);
        }
        if (i6 <= iV1) {
            return;
        }
        if (this.f2045x) {
            iV0 = U0();
        } else {
            iV0 = V0();
        }
        if (i7 <= iV0) {
            v0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0059  */
    /* JADX WARN: Code duplicated, block: B:46:0x005b  */
    @Override // androidx.recyclerview.widget.RecyclerView.m
    public View Z(View view, int i3, RecyclerView.t tVar, RecyclerView.y yVar) {
        View viewR;
        int i4;
        if (x() == 0 || (viewR = r(view)) == null) {
            return null;
        }
        i1();
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 17) {
                    if (i3 != 33) {
                        if (i3 == 66 ? this.f2041t == 0 : !(i3 != 130 || this.f2041t != 1)) {
                            i4 = 1;
                        }
                    } else if (this.f2041t == 1) {
                        i4 = -1;
                    }
                    i4 = Integer.MIN_VALUE;
                } else if (this.f2041t == 0) {
                    i4 = -1;
                } else {
                    i4 = Integer.MIN_VALUE;
                }
            } else if (this.f2041t != 1 && a1()) {
                i4 = -1;
            } else {
                i4 = 1;
            }
        } else if (this.f2041t != 1 && a1()) {
            i4 = 1;
        } else {
            i4 = -1;
        }
        if (i4 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewR.getLayoutParams();
        Objects.requireNonNull(cVar);
        f fVar = cVar.f2056e;
        int iV0 = i4 == 1 ? V0() : U0();
        m1(iV0, yVar);
        k1(i4);
        p pVar = this.f2043v;
        pVar.f2215c = pVar.f2216d + iV0;
        pVar.f2214b = (int) (this.f2039r.l() * 0.33333334f);
        p pVar2 = this.f2043v;
        pVar2.f2220h = true;
        pVar2.f2213a = false;
        P0(tVar, pVar2, yVar);
        this.D = this.f2045x;
        View viewI = fVar.i(iV0, i4);
        if (viewI != null && viewI != viewR) {
            return viewI;
        }
        if (d1(i4)) {
            for (int i5 = this.f2037p - 1; i5 >= 0; i5--) {
                View viewI2 = this.f2038q[i5].i(iV0, i4);
                if (viewI2 != null && viewI2 != viewR) {
                    return viewI2;
                }
            }
        } else {
            for (int i6 = 0; i6 < this.f2037p; i6++) {
                View viewI3 = this.f2038q[i6].i(iV0, i4);
                if (viewI3 != null && viewI3 != viewR) {
                    return viewI3;
                }
            }
        }
        boolean z3 = (this.f2044w ^ true) == (i4 == -1);
        View viewS = s(z3 ? fVar.e() : fVar.f());
        if (viewS != null && viewS != viewR) {
            return viewS;
        }
        if (d1(i4)) {
            for (int i7 = this.f2037p - 1; i7 >= 0; i7--) {
                if (i7 != fVar.f2077e) {
                    View viewS2 = s(z3 ? this.f2038q[i7].e() : this.f2038q[i7].f());
                    if (viewS2 != null && viewS2 != viewR) {
                        return viewS2;
                    }
                }
            }
        } else {
            for (int i8 = 0; i8 < this.f2037p; i8++) {
                View viewS3 = s(z3 ? this.f2038q[i8].e() : this.f2038q[i8].f());
                if (viewS3 != null && viewS3 != viewR) {
                    return viewS3;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d2  */
    public View Z0() {
        int i3;
        boolean z3;
        boolean z4;
        int iX = x() - 1;
        BitSet bitSet = new BitSet(this.f2037p);
        bitSet.set(0, this.f2037p, true);
        byte b4 = (this.f2041t == 1 && a1()) ? (byte) 1 : (byte) -1;
        if (this.f2045x) {
            i3 = -1;
        } else {
            i3 = iX + 1;
            iX = 0;
        }
        int i4 = iX < i3 ? 1 : -1;
        while (iX != i3) {
            View viewW = w(iX);
            c cVar = (c) viewW.getLayoutParams();
            if (bitSet.get(cVar.f2056e.f2077e)) {
                f fVar = cVar.f2056e;
                if (this.f2045x) {
                    int i5 = fVar.f2075c;
                    if (i5 == Integer.MIN_VALUE) {
                        fVar.b();
                        i5 = fVar.f2075c;
                    }
                    if (i5 < this.f2039r.g()) {
                        ArrayList<View> arrayList = fVar.f2073a;
                        Objects.requireNonNull(fVar.j(arrayList.get(arrayList.size() - 1)));
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } else {
                    int i6 = fVar.f2074b;
                    if (i6 == Integer.MIN_VALUE) {
                        fVar.c();
                        i6 = fVar.f2074b;
                    }
                    if (i6 > this.f2039r.k()) {
                        Objects.requireNonNull(fVar.j(fVar.f2073a.get(0)));
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
                if (z4) {
                    return viewW;
                }
                bitSet.clear(cVar.f2056e.f2077e);
            }
            int i7 = iX + i4;
            if (i7 != i3) {
                View viewW2 = w(i7);
                if (this.f2045x) {
                    int iB = this.f2039r.b(viewW);
                    int iB2 = this.f2039r.b(viewW2);
                    if (iB < iB2) {
                        return viewW;
                    }
                    if (iB == iB2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    int iE = this.f2039r.e(viewW);
                    int iE2 = this.f2039r.e(viewW2);
                    if (iE > iE2) {
                        return viewW;
                    }
                    if (iE == iE2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                if (z3) {
                    if ((cVar.f2056e.f2077e - ((c) viewW2.getLayoutParams()).f2056e.f2077e < 0) != (b4 < 0)) {
                        return viewW;
                    }
                } else {
                    continue;
                }
            }
            iX += i4;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.x.b
    public PointF a(int i3) {
        int iK0 = K0(i3);
        PointF pointF = new PointF();
        if (iK0 == 0) {
            return null;
        }
        if (this.f2041t == 0) {
            pointF.x = iK0;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iK0;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void a0(AccessibilityEvent accessibilityEvent) {
        super.a0(accessibilityEvent);
        if (x() > 0) {
            View viewR0 = R0(false);
            View viewQ0 = Q0(false);
            if (viewR0 == null || viewQ0 == null) {
                return;
            }
            int iP = P(viewR0);
            int iP2 = P(viewQ0);
            if (iP < iP2) {
                accessibilityEvent.setFromIndex(iP);
                accessibilityEvent.setToIndex(iP2);
            } else {
                accessibilityEvent.setFromIndex(iP2);
                accessibilityEvent.setToIndex(iP);
            }
        }
    }

    public boolean a1() {
        return I() == 1;
    }

    public final void b1(View view, int i3, int i4, boolean z3) {
        Rect rect = this.G;
        RecyclerView recyclerView = this.f1968b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.M(view));
        }
        c cVar = (c) view.getLayoutParams();
        int i5 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect2 = this.G;
        int iO1 = o1(i3, i5 + rect2.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect2.right);
        int i6 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect3 = this.G;
        int iO2 = o1(i4, i6 + rect3.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect3.bottom);
        if (z3 ? G0(view, iO1, iO2, cVar) : E0(view, iO1, iO2, cVar)) {
            view.measure(iO1, iO2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:248:0x040f  */
    public final void c1(RecyclerView.t tVar, RecyclerView.y yVar, boolean z3) {
        boolean z4;
        e eVar;
        boolean z5;
        int iP;
        int i3;
        b bVar = this.H;
        if (!(this.F == null && this.f2047z == -1) && yVar.b() == 0) {
            p0(tVar);
            bVar.b();
            return;
        }
        boolean z6 = (bVar.f2053e && this.f2047z == -1 && this.F == null) ? false : true;
        if (z6) {
            bVar.b();
            e eVar2 = this.F;
            if (eVar2 != null) {
                int i4 = eVar2.f2065f;
                if (i4 > 0) {
                    if (i4 == this.f2037p) {
                        for (int i5 = 0; i5 < this.f2037p; i5++) {
                            this.f2038q[i5].d();
                            e eVar3 = this.F;
                            int iG = eVar3.f2066g[i5];
                            if (iG != Integer.MIN_VALUE) {
                                iG += eVar3.f2071l ? this.f2039r.g() : this.f2039r.k();
                            }
                            f fVar = this.f2038q[i5];
                            fVar.f2074b = iG;
                            fVar.f2075c = iG;
                        }
                    } else {
                        eVar2.f2066g = null;
                        eVar2.f2065f = 0;
                        eVar2.f2067h = 0;
                        eVar2.f2068i = null;
                        eVar2.f2069j = null;
                        eVar2.f2063d = eVar2.f2064e;
                    }
                }
                e eVar4 = this.F;
                this.E = eVar4.f2072m;
                boolean z7 = eVar4.f2070k;
                d(null);
                e eVar5 = this.F;
                if (eVar5 != null && eVar5.f2070k != z7) {
                    eVar5.f2070k = z7;
                }
                this.f2044w = z7;
                v0();
                i1();
                e eVar6 = this.F;
                int i6 = eVar6.f2063d;
                if (i6 != -1) {
                    this.f2047z = i6;
                    bVar.f2051c = eVar6.f2071l;
                } else {
                    bVar.f2051c = this.f2045x;
                }
                if (eVar6.f2067h > 1) {
                    d dVar = this.B;
                    dVar.f2057a = eVar6.f2068i;
                    dVar.f2058b = eVar6.f2069j;
                }
            } else {
                i1();
                bVar.f2051c = this.f2045x;
            }
            if (yVar.f2029g || (i3 = this.f2047z) == -1) {
                z5 = false;
            } else if (i3 < 0 || i3 >= yVar.b()) {
                this.f2047z = -1;
                this.A = Integer.MIN_VALUE;
                z5 = false;
            } else {
                e eVar7 = this.F;
                if (eVar7 == null || eVar7.f2063d == -1 || eVar7.f2065f < 1) {
                    View viewS = s(this.f2047z);
                    if (viewS != null) {
                        bVar.f2049a = this.f2045x ? V0() : U0();
                        if (this.A != Integer.MIN_VALUE) {
                            if (bVar.f2051c) {
                                bVar.f2050b = (this.f2039r.g() - this.A) - this.f2039r.b(viewS);
                            } else {
                                bVar.f2050b = (this.f2039r.k() + this.A) - this.f2039r.e(viewS);
                            }
                        } else if (this.f2039r.c(viewS) > this.f2039r.l()) {
                            bVar.f2050b = bVar.f2051c ? this.f2039r.g() : this.f2039r.k();
                        } else {
                            int iE = this.f2039r.e(viewS) - this.f2039r.k();
                            if (iE < 0) {
                                bVar.f2050b = -iE;
                            } else {
                                int iG2 = this.f2039r.g() - this.f2039r.b(viewS);
                                if (iG2 < 0) {
                                    bVar.f2050b = iG2;
                                } else {
                                    bVar.f2050b = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i7 = this.f2047z;
                        bVar.f2049a = i7;
                        int i8 = this.A;
                        if (i8 == Integer.MIN_VALUE) {
                            bVar.f2051c = K0(i7) == 1;
                            bVar.a();
                        } else if (bVar.f2051c) {
                            bVar.f2050b = StaggeredGridLayoutManager.this.f2039r.g() - i8;
                        } else {
                            bVar.f2050b = StaggeredGridLayoutManager.this.f2039r.k() + i8;
                        }
                        bVar.f2052d = true;
                    }
                } else {
                    bVar.f2050b = Integer.MIN_VALUE;
                    bVar.f2049a = this.f2047z;
                }
                z5 = true;
            }
            if (!z5) {
                if (this.D) {
                    int iB = yVar.b();
                    int iX = x();
                    while (true) {
                        iX--;
                        if (iX < 0) {
                            iP = 0;
                            break;
                        }
                        iP = P(w(iX));
                        if (iP >= 0 && iP < iB) {
                            break;
                        }
                    }
                } else {
                    int iB2 = yVar.b();
                    int iX2 = x();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= iX2) {
                            iP = 0;
                            break;
                        }
                        int iP2 = P(w(i9));
                        if (iP2 >= 0 && iP2 < iB2) {
                            iP = iP2;
                            break;
                        }
                        i9++;
                    }
                }
                bVar.f2049a = iP;
                bVar.f2050b = Integer.MIN_VALUE;
            }
            bVar.f2053e = true;
        }
        if (this.F == null && this.f2047z == -1 && (bVar.f2051c != this.D || a1() != this.E)) {
            this.B.a();
            bVar.f2052d = true;
        }
        if (x() > 0 && ((eVar = this.F) == null || eVar.f2065f < 1)) {
            if (bVar.f2052d) {
                for (int i10 = 0; i10 < this.f2037p; i10++) {
                    this.f2038q[i10].d();
                    int i11 = bVar.f2050b;
                    if (i11 != Integer.MIN_VALUE) {
                        f fVar2 = this.f2038q[i10];
                        fVar2.f2074b = i11;
                        fVar2.f2075c = i11;
                    }
                }
            } else if (z6 || this.H.f2054f == null) {
                for (int i12 = 0; i12 < this.f2037p; i12++) {
                    f fVar3 = this.f2038q[i12];
                    boolean z8 = this.f2045x;
                    int i13 = bVar.f2050b;
                    int iH = z8 ? fVar3.h(Integer.MIN_VALUE) : fVar3.k(Integer.MIN_VALUE);
                    fVar3.d();
                    if (iH != Integer.MIN_VALUE && ((!z8 || iH >= StaggeredGridLayoutManager.this.f2039r.g()) && (z8 || iH <= StaggeredGridLayoutManager.this.f2039r.k()))) {
                        if (i13 != Integer.MIN_VALUE) {
                            iH += i13;
                        }
                        fVar3.f2075c = iH;
                        fVar3.f2074b = iH;
                    }
                }
                b bVar2 = this.H;
                f[] fVarArr = this.f2038q;
                Objects.requireNonNull(bVar2);
                int length = fVarArr.length;
                int[] iArr = bVar2.f2054f;
                if (iArr == null || iArr.length < length) {
                    bVar2.f2054f = new int[StaggeredGridLayoutManager.this.f2038q.length];
                }
                for (int i14 = 0; i14 < length; i14++) {
                    bVar2.f2054f[i14] = fVarArr[i14].k(Integer.MIN_VALUE);
                }
            } else {
                for (int i15 = 0; i15 < this.f2037p; i15++) {
                    f fVar4 = this.f2038q[i15];
                    fVar4.d();
                    int i16 = this.H.f2054f[i15];
                    fVar4.f2074b = i16;
                    fVar4.f2075c = i16;
                }
            }
        }
        q(tVar);
        this.f2043v.f2213a = false;
        int iL = this.f2040s.l();
        this.f2042u = iL / this.f2037p;
        View.MeasureSpec.makeMeasureSpec(iL, this.f2040s.i());
        m1(bVar.f2049a, yVar);
        if (bVar.f2051c) {
            k1(-1);
            P0(tVar, this.f2043v, yVar);
            k1(1);
            p pVar = this.f2043v;
            pVar.f2215c = bVar.f2049a + pVar.f2216d;
            P0(tVar, pVar, yVar);
        } else {
            k1(1);
            P0(tVar, this.f2043v, yVar);
            k1(-1);
            p pVar2 = this.f2043v;
            pVar2.f2215c = bVar.f2049a + pVar2.f2216d;
            P0(tVar, pVar2, yVar);
        }
        if (this.f2040s.i() != 1073741824) {
            float fMax = 0.0f;
            int iX3 = x();
            for (int i17 = 0; i17 < iX3; i17++) {
                View viewW = w(i17);
                float fC = this.f2040s.c(viewW);
                if (fC >= fMax) {
                    Objects.requireNonNull((c) viewW.getLayoutParams());
                    fMax = Math.max(fMax, fC);
                }
            }
            int i18 = this.f2042u;
            int iRound = Math.round(fMax * this.f2037p);
            if (this.f2040s.i() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, this.f2040s.l());
            }
            this.f2042u = iRound / this.f2037p;
            View.MeasureSpec.makeMeasureSpec(iRound, this.f2040s.i());
            if (this.f2042u != i18) {
                for (int i19 = 0; i19 < iX3; i19++) {
                    View viewW2 = w(i19);
                    c cVar = (c) viewW2.getLayoutParams();
                    Objects.requireNonNull(cVar);
                    if (a1() && this.f2041t == 1) {
                        int i20 = this.f2037p;
                        int i21 = cVar.f2056e.f2077e;
                        viewW2.offsetLeftAndRight(((-((i20 - 1) - i21)) * this.f2042u) - ((-((i20 - 1) - i21)) * i18));
                    } else {
                        int i22 = cVar.f2056e.f2077e;
                        int i23 = this.f2042u * i22;
                        int i24 = i22 * i18;
                        if (this.f2041t == 1) {
                            viewW2.offsetLeftAndRight(i23 - i24);
                        } else {
                            viewW2.offsetTopAndBottom(i23 - i24);
                        }
                    }
                }
            }
        }
        if (x() > 0) {
            if (this.f2045x) {
                S0(tVar, yVar, true);
                T0(tVar, yVar, false);
            } else {
                T0(tVar, yVar, true);
                S0(tVar, yVar, false);
            }
        }
        if (z3 && !yVar.f2029g) {
            if ((this.C == 0 || x() <= 0 || Z0() == null) ? false : true) {
                Runnable runnable = this.K;
                RecyclerView recyclerView = this.f1968b;
                if (recyclerView != null) {
                    recyclerView.removeCallbacks(runnable);
                }
                z4 = L0();
            }
        }
        if (yVar.f2029g) {
            this.H.b();
        }
        this.D = bVar.f2051c;
        this.E = a1();
        if (z4) {
            this.H.b();
            c1(tVar, yVar, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void d(String str) {
        RecyclerView recyclerView;
        if (this.F != null || (recyclerView = this.f1968b) == null) {
            return;
        }
        recyclerView.i(str);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void d0(RecyclerView.t tVar, RecyclerView.y yVar, View view, j0.b bVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            c0(view, bVar);
            return;
        }
        c cVar = (c) layoutParams;
        if (this.f2041t == 0) {
            f fVar = cVar.f2056e;
            bVar.f4163a.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) j0.b.c.a(fVar != null ? fVar.f2077e : -1, 1, -1, -1, false, false).f4181a);
        } else {
            f fVar2 = cVar.f2056e;
            bVar.f4163a.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) j0.b.c.a(-1, -1, fVar2 != null ? fVar2.f2077e : -1, 1, false, false).f4181a);
        }
    }

    public final boolean d1(int i3) {
        if (this.f2041t == 0) {
            return (i3 == -1) != this.f2045x;
        }
        return ((i3 == -1) == this.f2045x) == a1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean e() {
        return this.f2041t == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void e0(RecyclerView recyclerView, int i3, int i4) {
        Y0(i3, i4, 1);
    }

    public void e1(int i3, RecyclerView.y yVar) {
        int i4;
        int iU0;
        if (i3 > 0) {
            iU0 = V0();
            i4 = 1;
        } else {
            i4 = -1;
            iU0 = U0();
        }
        this.f2043v.f2213a = true;
        m1(iU0, yVar);
        k1(i4);
        p pVar = this.f2043v;
        pVar.f2215c = iU0 + pVar.f2216d;
        pVar.f2214b = Math.abs(i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean f() {
        return this.f2041t == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void f0(RecyclerView recyclerView) {
        this.B.a();
        v0();
    }

    public final void f1(RecyclerView.t tVar, p pVar) {
        int iMin;
        if (!pVar.f2213a || pVar.f2221i) {
            return;
        }
        if (pVar.f2214b == 0) {
            if (pVar.f2217e == -1) {
                g1(tVar, pVar.f2219g);
                return;
            } else {
                h1(tVar, pVar.f2218f);
                return;
            }
        }
        int i3 = 1;
        if (pVar.f2217e == -1) {
            int i4 = pVar.f2218f;
            int iK = this.f2038q[0].k(i4);
            while (i3 < this.f2037p) {
                int iK2 = this.f2038q[i3].k(i4);
                if (iK2 > iK) {
                    iK = iK2;
                }
                i3++;
            }
            int i5 = i4 - iK;
            g1(tVar, i5 < 0 ? pVar.f2219g : pVar.f2219g - Math.min(i5, pVar.f2214b));
            return;
        }
        int i6 = pVar.f2219g;
        int iH = this.f2038q[0].h(i6);
        while (i3 < this.f2037p) {
            int iH2 = this.f2038q[i3].h(i6);
            if (iH2 < iH) {
                iH = iH2;
            }
            i3++;
        }
        int i7 = iH - pVar.f2219g;
        if (i7 < 0) {
            iMin = pVar.f2218f;
        } else {
            iMin = Math.min(i7, pVar.f2214b) + pVar.f2218f;
        }
        h1(tVar, iMin);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean g(RecyclerView.n nVar) {
        return nVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void g0(RecyclerView recyclerView, int i3, int i4, int i5) {
        Y0(i3, i4, 8);
    }

    public final void g1(RecyclerView.t tVar, int i3) {
        for (int iX = x() - 1; iX >= 0; iX--) {
            View viewW = w(iX);
            if (this.f2039r.e(viewW) < i3 || this.f2039r.o(viewW) < i3) {
                return;
            }
            c cVar = (c) viewW.getLayoutParams();
            Objects.requireNonNull(cVar);
            if (cVar.f2056e.f2073a.size() == 1) {
                return;
            }
            cVar.f2056e.l();
            r0(viewW, tVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void h0(RecyclerView recyclerView, int i3, int i4) {
        Y0(i3, i4, 2);
    }

    public final void h1(RecyclerView.t tVar, int i3) {
        while (x() > 0) {
            View viewW = w(0);
            if (this.f2039r.b(viewW) > i3 || this.f2039r.n(viewW) > i3) {
                return;
            }
            c cVar = (c) viewW.getLayoutParams();
            Objects.requireNonNull(cVar);
            if (cVar.f2056e.f2073a.size() == 1) {
                return;
            }
            cVar.f2056e.m();
            r0(viewW, tVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void i(int i3, int i4, RecyclerView.y yVar, RecyclerView.m.c cVar) {
        int iH;
        int iK;
        if (this.f2041t != 0) {
            i3 = i4;
        }
        if (x() == 0 || i3 == 0) {
            return;
        }
        e1(i3, yVar);
        int[] iArr = this.J;
        if (iArr == null || iArr.length < this.f2037p) {
            this.J = new int[this.f2037p];
        }
        int i5 = 0;
        for (int i6 = 0; i6 < this.f2037p; i6++) {
            p pVar = this.f2043v;
            if (pVar.f2216d == -1) {
                iH = pVar.f2218f;
                iK = this.f2038q[i6].k(iH);
            } else {
                iH = this.f2038q[i6].h(pVar.f2219g);
                iK = this.f2043v.f2219g;
            }
            int i7 = iH - iK;
            if (i7 >= 0) {
                this.J[i5] = i7;
                i5++;
            }
        }
        Arrays.sort(this.J, 0, i5);
        for (int i8 = 0; i8 < i5; i8++) {
            int i9 = this.f2043v.f2215c;
            if (!(i9 >= 0 && i9 < yVar.b())) {
                return;
            }
            ((o.b) cVar).a(this.f2043v.f2215c, this.J[i8]);
            p pVar2 = this.f2043v;
            pVar2.f2215c += pVar2.f2216d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void i0(RecyclerView recyclerView, int i3, int i4, Object obj) {
        Y0(i3, i4, 4);
    }

    public final void i1() {
        if (this.f2041t == 1 || !a1()) {
            this.f2045x = this.f2044w;
        } else {
            this.f2045x = !this.f2044w;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void j0(RecyclerView.t tVar, RecyclerView.y yVar) {
        c1(tVar, yVar, true);
    }

    public int j1(int i3, RecyclerView.t tVar, RecyclerView.y yVar) {
        if (x() == 0 || i3 == 0) {
            return 0;
        }
        e1(i3, yVar);
        int iP0 = P0(tVar, this.f2043v, yVar);
        if (this.f2043v.f2214b >= iP0) {
            i3 = i3 < 0 ? -iP0 : iP0;
        }
        this.f2039r.p(-i3);
        this.D = this.f2045x;
        p pVar = this.f2043v;
        pVar.f2214b = 0;
        f1(tVar, pVar);
        return i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int k(RecyclerView.y yVar) {
        return M0(yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void k0(RecyclerView.y yVar) {
        this.f2047z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.b();
    }

    public final void k1(int i3) {
        p pVar = this.f2043v;
        pVar.f2217e = i3;
        pVar.f2216d = this.f2045x != (i3 == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int l(RecyclerView.y yVar) {
        return N0(yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void l0(Parcelable parcelable) {
        if (parcelable instanceof e) {
            this.F = (e) parcelable;
            v0();
        }
    }

    public final void l1(int i3, int i4) {
        for (int i5 = 0; i5 < this.f2037p; i5++) {
            if (!this.f2038q[i5].f2073a.isEmpty()) {
                n1(this.f2038q[i5], i3, i4);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int m(RecyclerView.y yVar) {
        return O0(yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public Parcelable m0() {
        int iK;
        int iK2;
        int[] iArr;
        e eVar = this.F;
        if (eVar != null) {
            return new e(eVar);
        }
        e eVar2 = new e();
        eVar2.f2070k = this.f2044w;
        eVar2.f2071l = this.D;
        eVar2.f2072m = this.E;
        d dVar = this.B;
        if (dVar == null || (iArr = dVar.f2057a) == null) {
            eVar2.f2067h = 0;
        } else {
            eVar2.f2068i = iArr;
            eVar2.f2067h = iArr.length;
            eVar2.f2069j = dVar.f2058b;
        }
        if (x() > 0) {
            eVar2.f2063d = this.D ? V0() : U0();
            View viewQ0 = this.f2045x ? Q0(true) : R0(true);
            eVar2.f2064e = viewQ0 != null ? P(viewQ0) : -1;
            int i3 = this.f2037p;
            eVar2.f2065f = i3;
            eVar2.f2066g = new int[i3];
            for (int i4 = 0; i4 < this.f2037p; i4++) {
                if (this.D) {
                    iK = this.f2038q[i4].h(Integer.MIN_VALUE);
                    if (iK != Integer.MIN_VALUE) {
                        iK2 = this.f2039r.g();
                        iK -= iK2;
                    }
                } else {
                    iK = this.f2038q[i4].k(Integer.MIN_VALUE);
                    if (iK != Integer.MIN_VALUE) {
                        iK2 = this.f2039r.k();
                        iK -= iK2;
                    }
                }
                eVar2.f2066g[i4] = iK;
            }
        } else {
            eVar2.f2063d = -1;
            eVar2.f2064e = -1;
            eVar2.f2065f = 0;
        }
        return eVar2;
    }

    public final void m1(int i3, RecyclerView.y yVar) {
        int iL;
        int iL2;
        int i4;
        p pVar = this.f2043v;
        boolean z3 = false;
        pVar.f2214b = 0;
        pVar.f2215c = i3;
        RecyclerView.x xVar = this.f1971e;
        if (!(xVar != null && xVar.f2012e) || (i4 = yVar.f2023a) == -1) {
            iL = 0;
            iL2 = 0;
        } else {
            if (this.f2045x == (i4 < i3)) {
                iL = this.f2039r.l();
                iL2 = 0;
            } else {
                iL2 = this.f2039r.l();
                iL = 0;
            }
        }
        RecyclerView recyclerView = this.f1968b;
        if (recyclerView != null && recyclerView.f1893j) {
            this.f2043v.f2218f = this.f2039r.k() - iL2;
            this.f2043v.f2219g = this.f2039r.g() + iL;
        } else {
            this.f2043v.f2219g = this.f2039r.f() + iL;
            this.f2043v.f2218f = -iL2;
        }
        p pVar2 = this.f2043v;
        pVar2.f2220h = false;
        pVar2.f2213a = true;
        if (this.f2039r.i() == 0 && this.f2039r.f() == 0) {
            z3 = true;
        }
        pVar2.f2221i = z3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int n(RecyclerView.y yVar) {
        return M0(yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void n0(int i3) {
        if (i3 == 0) {
            L0();
        }
    }

    public final void n1(f fVar, int i3, int i4) {
        int i5 = fVar.f2076d;
        if (i3 == -1) {
            int i6 = fVar.f2074b;
            if (i6 == Integer.MIN_VALUE) {
                fVar.c();
                i6 = fVar.f2074b;
            }
            if (i6 + i5 <= i4) {
                this.f2046y.set(fVar.f2077e, false);
                return;
            }
            return;
        }
        int i7 = fVar.f2075c;
        if (i7 == Integer.MIN_VALUE) {
            fVar.b();
            i7 = fVar.f2075c;
        }
        if (i7 - i5 >= i4) {
            this.f2046y.set(fVar.f2077e, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int o(RecyclerView.y yVar) {
        return N0(yVar);
    }

    public final int o1(int i3, int i4, int i5) {
        if (i4 == 0 && i5 == 0) {
            return i3;
        }
        int mode = View.MeasureSpec.getMode(i3);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i3) - i4) - i5), mode) : i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int p(RecyclerView.y yVar) {
        return O0(yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.n t() {
        return this.f2041t == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.n u(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.n v(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int w0(int i3, RecyclerView.t tVar, RecyclerView.y yVar) {
        return j1(i3, tVar, yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void x0(int i3) {
        e eVar = this.F;
        if (eVar != null && eVar.f2063d != i3) {
            eVar.f2066g = null;
            eVar.f2065f = 0;
            eVar.f2063d = -1;
            eVar.f2064e = -1;
        }
        this.f2047z = i3;
        this.A = Integer.MIN_VALUE;
        v0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int y0(int i3, RecyclerView.t tVar, RecyclerView.y yVar) {
        return j1(i3, tVar, yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int z(RecyclerView.t tVar, RecyclerView.y yVar) {
        return this.f2041t == 1 ? this.f2037p : super.z(tVar, yVar);
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f2057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<a> f2058b;

        public void a() {
            int[] iArr = this.f2057a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f2058b = null;
        }

        public void b(int i3) {
            int[] iArr = this.f2057a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i3, 10) + 1];
                this.f2057a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i3 >= iArr.length) {
                int length = iArr.length;
                while (length <= i3) {
                    length *= 2;
                }
                int[] iArr3 = new int[length];
                this.f2057a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f2057a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        public a c(int i3) {
            List<a> list = this.f2058b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f2058b.get(size);
                if (aVar.f2059d == i3) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x000e  */
        public int d(int i3) {
            int i4;
            int[] iArr = this.f2057a;
            if (iArr == null || i3 >= iArr.length) {
                return -1;
            }
            if (this.f2058b != null) {
                a aVarC = c(i3);
                if (aVarC != null) {
                    this.f2058b.remove(aVarC);
                }
                int size = this.f2058b.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size) {
                        i5 = -1;
                        break;
                    }
                    if (this.f2058b.get(i5).f2059d >= i3) {
                        break;
                    }
                    i5++;
                }
                if (i5 != -1) {
                    a aVar = this.f2058b.get(i5);
                    this.f2058b.remove(i5);
                    i4 = aVar.f2059d;
                } else {
                    i4 = -1;
                }
            } else {
                i4 = -1;
            }
            if (i4 == -1) {
                int[] iArr2 = this.f2057a;
                Arrays.fill(iArr2, i3, iArr2.length, -1);
                return this.f2057a.length;
            }
            int i6 = i4 + 1;
            Arrays.fill(this.f2057a, i3, i6, -1);
            return i6;
        }

        public void e(int i3, int i4) {
            int[] iArr = this.f2057a;
            if (iArr == null || i3 >= iArr.length) {
                return;
            }
            int i5 = i3 + i4;
            b(i5);
            int[] iArr2 = this.f2057a;
            System.arraycopy(iArr2, i3, iArr2, i5, (iArr2.length - i3) - i4);
            Arrays.fill(this.f2057a, i3, i5, -1);
            List<a> list = this.f2058b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f2058b.get(size);
                int i6 = aVar.f2059d;
                if (i6 >= i3) {
                    aVar.f2059d = i6 + i4;
                }
            }
        }

        public void f(int i3, int i4) {
            int[] iArr = this.f2057a;
            if (iArr == null || i3 >= iArr.length) {
                return;
            }
            int i5 = i3 + i4;
            b(i5);
            int[] iArr2 = this.f2057a;
            System.arraycopy(iArr2, i5, iArr2, i3, (iArr2.length - i3) - i4);
            int[] iArr3 = this.f2057a;
            Arrays.fill(iArr3, iArr3.length - i4, iArr3.length, -1);
            List<a> list = this.f2058b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f2058b.get(size);
                int i6 = aVar.f2059d;
                if (i6 >= i3) {
                    if (i6 < i5) {
                        this.f2058b.remove(size);
                    } else {
                        aVar.f2059d = i6 - i4;
                    }
                }
            }
        }

        @SuppressLint({"BanParcelableUsage"})
        public static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0023a();

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f2059d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f2060e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int[] f2061f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public boolean f2062g;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            public static class C0023a implements Parcelable.Creator<a> {
                @Override // android.os.Parcelable.Creator
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                public a[] newArray(int i3) {
                    return new a[i3];
                }
            }

            public a(Parcel parcel) {
                this.f2059d = parcel.readInt();
                this.f2060e = parcel.readInt();
                this.f2062g = parcel.readInt() == 1;
                int i3 = parcel.readInt();
                if (i3 > 0) {
                    int[] iArr = new int[i3];
                    this.f2061f = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                StringBuilder sbA = android.support.v4.media.b.a("FullSpanItem{mPosition=");
                sbA.append(this.f2059d);
                sbA.append(", mGapDir=");
                sbA.append(this.f2060e);
                sbA.append(", mHasUnwantedGapAfter=");
                sbA.append(this.f2062g);
                sbA.append(", mGapPerSpan=");
                sbA.append(Arrays.toString(this.f2061f));
                sbA.append('}');
                return sbA.toString();
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i3) {
                parcel.writeInt(this.f2059d);
                parcel.writeInt(this.f2060e);
                parcel.writeInt(this.f2062g ? 1 : 0);
                int[] iArr = this.f2061f;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f2061f);
                }
            }

            public a() {
            }
        }
    }
}

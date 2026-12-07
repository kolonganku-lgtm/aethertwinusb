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
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.m implements RecyclerView.x.b {
    public final a A;
    public final b B;
    public int C;
    public int[] D;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1843p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c f1844q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public u f1845r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1846s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1847t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1848u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1849v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1850w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1851x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1852y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public d f1853z;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public u f1854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1855b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1856c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1857d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1858e;

        public a() {
            d();
        }

        public void a() {
            this.f1856c = this.f1857d ? this.f1854a.g() : this.f1854a.k();
        }

        public void b(View view, int i3) {
            if (this.f1857d) {
                this.f1856c = this.f1854a.m() + this.f1854a.b(view);
            } else {
                this.f1856c = this.f1854a.e(view);
            }
            this.f1855b = i3;
        }

        public void c(View view, int i3) {
            int iM = this.f1854a.m();
            if (iM >= 0) {
                b(view, i3);
                return;
            }
            this.f1855b = i3;
            if (!this.f1857d) {
                int iE = this.f1854a.e(view);
                int iK = iE - this.f1854a.k();
                this.f1856c = iE;
                if (iK > 0) {
                    int iG = (this.f1854a.g() - Math.min(0, (this.f1854a.g() - iM) - this.f1854a.b(view))) - (this.f1854a.c(view) + iE);
                    if (iG < 0) {
                        this.f1856c -= Math.min(iK, -iG);
                        return;
                    }
                    return;
                }
                return;
            }
            int iG2 = (this.f1854a.g() - iM) - this.f1854a.b(view);
            this.f1856c = this.f1854a.g() - iG2;
            if (iG2 > 0) {
                int iC = this.f1856c - this.f1854a.c(view);
                int iK2 = this.f1854a.k();
                int iMin = iC - (Math.min(this.f1854a.e(view) - iK2, 0) + iK2);
                if (iMin < 0) {
                    this.f1856c = Math.min(iG2, -iMin) + this.f1856c;
                }
            }
        }

        public void d() {
            this.f1855b = -1;
            this.f1856c = Integer.MIN_VALUE;
            this.f1857d = false;
            this.f1858e = false;
        }

        public String toString() {
            StringBuilder sbA = android.support.v4.media.b.a("AnchorInfo{mPosition=");
            sbA.append(this.f1855b);
            sbA.append(", mCoordinate=");
            sbA.append(this.f1856c);
            sbA.append(", mLayoutFromEnd=");
            sbA.append(this.f1857d);
            sbA.append(", mValid=");
            sbA.append(this.f1858e);
            sbA.append('}');
            return sbA.toString();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1861c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1862d;
    }

    public static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1865c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1866d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1867e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1868f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1869g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1872j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f1874l;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1863a = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1870h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1871i = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List<RecyclerView.b0> f1873k = null;

        public void a(View view) {
            int iA;
            int size = this.f1873k.size();
            View view2 = null;
            int i3 = Integer.MAX_VALUE;
            for (int i4 = 0; i4 < size; i4++) {
                View view3 = this.f1873k.get(i4).f1937d;
                RecyclerView.n nVar = (RecyclerView.n) view3.getLayoutParams();
                if (view3 != view && !nVar.c() && (iA = (nVar.a() - this.f1866d) * this.f1867e) >= 0 && iA < i3) {
                    view2 = view3;
                    if (iA == 0) {
                        break;
                    } else {
                        i3 = iA;
                    }
                }
            }
            if (view2 == null) {
                this.f1866d = -1;
            } else {
                this.f1866d = ((RecyclerView.n) view2.getLayoutParams()).a();
            }
        }

        public boolean b(RecyclerView.y yVar) {
            int i3 = this.f1866d;
            return i3 >= 0 && i3 < yVar.b();
        }

        public View c(RecyclerView.t tVar) {
            List<RecyclerView.b0> list = this.f1873k;
            if (list == null) {
                View view = tVar.j(this.f1866d, false, Long.MAX_VALUE).f1937d;
                this.f1866d += this.f1867e;
                return view;
            }
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                View view2 = this.f1873k.get(i3).f1937d;
                RecyclerView.n nVar = (RecyclerView.n) view2.getLayoutParams();
                if (!nVar.c() && this.f1866d == nVar.a()) {
                    a(view2);
                    return view2;
                }
            }
            return null;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1875d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1876e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f1877f;

        public static class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public d[] newArray(int i3) {
                return new d[i3];
            }
        }

        public d() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean j() {
            return this.f1875d >= 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.f1875d);
            parcel.writeInt(this.f1876e);
            parcel.writeInt(this.f1877f ? 1 : 0);
        }

        public d(Parcel parcel) {
            this.f1875d = parcel.readInt();
            this.f1876e = parcel.readInt();
            this.f1877f = parcel.readInt() == 1;
        }

        public d(d dVar) {
            this.f1875d = dVar.f1875d;
            this.f1876e = dVar.f1876e;
            this.f1877f = dVar.f1877f;
        }
    }

    public LinearLayoutManager(Context context) {
        this(1, false);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean F0() {
        boolean z3;
        if (this.f1979m == 1073741824 || this.f1978l == 1073741824) {
            return false;
        }
        int iX = x();
        for (int i3 = 0; i3 < iX; i3++) {
            ViewGroup.LayoutParams layoutParams = w(i3).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                z3 = true;
                if (z3) {
                    return true;
                }
                return false;
            }
        }
        z3 = false;
        if (z3) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void H0(RecyclerView recyclerView, RecyclerView.y yVar, int i3) {
        q qVar = new q(recyclerView.getContext());
        qVar.f2008a = i3;
        I0(qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean J0() {
        return this.f1853z == null && this.f1846s == this.f1849v;
    }

    public void K0(RecyclerView.y yVar, int[] iArr) {
        int i3;
        int iL = yVar.f2023a != -1 ? this.f1845r.l() : 0;
        if (this.f1844q.f1868f == -1) {
            i3 = 0;
        } else {
            i3 = iL;
            iL = 0;
        }
        iArr[0] = iL;
        iArr[1] = i3;
    }

    public void L0(RecyclerView.y yVar, c cVar, RecyclerView.m.c cVar2) {
        int i3 = cVar.f1866d;
        if (i3 < 0 || i3 >= yVar.b()) {
            return;
        }
        ((o.b) cVar2).a(i3, Math.max(0, cVar.f1869g));
    }

    public final int M0(RecyclerView.y yVar) {
        if (x() == 0) {
            return 0;
        }
        Q0();
        return a0.a(yVar, this.f1845r, U0(!this.f1850w, true), T0(!this.f1850w, true), this, this.f1850w);
    }

    public final int N0(RecyclerView.y yVar) {
        if (x() == 0) {
            return 0;
        }
        Q0();
        return a0.b(yVar, this.f1845r, U0(!this.f1850w, true), T0(!this.f1850w, true), this, this.f1850w, this.f1848u);
    }

    public final int O0(RecyclerView.y yVar) {
        if (x() == 0) {
            return 0;
        }
        Q0();
        return a0.c(yVar, this.f1845r, U0(!this.f1850w, true), T0(!this.f1850w, true), this, this.f1850w);
    }

    public int P0(int i3) {
        if (i3 == 1) {
            return (this.f1843p != 1 && f1()) ? 1 : -1;
        }
        if (i3 == 2) {
            return (this.f1843p != 1 && f1()) ? -1 : 1;
        }
        if (i3 == 17) {
            return this.f1843p == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i3 == 33) {
            return this.f1843p == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i3 != 66) {
            return (i3 == 130 && this.f1843p == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f1843p == 0 ? 1 : Integer.MIN_VALUE;
    }

    public void Q0() {
        if (this.f1844q == null) {
            this.f1844q = new c();
        }
    }

    public int R0(RecyclerView.t tVar, c cVar, RecyclerView.y yVar, boolean z3) {
        int i3 = cVar.f1865c;
        int i4 = cVar.f1869g;
        if (i4 != Integer.MIN_VALUE) {
            if (i3 < 0) {
                cVar.f1869g = i4 + i3;
            }
            i1(tVar, cVar);
        }
        int i5 = cVar.f1865c + cVar.f1870h;
        b bVar = this.B;
        while (true) {
            if ((!cVar.f1874l && i5 <= 0) || !cVar.b(yVar)) {
                break;
            }
            bVar.f1859a = 0;
            bVar.f1860b = false;
            bVar.f1861c = false;
            bVar.f1862d = false;
            g1(tVar, yVar, cVar, bVar);
            if (!bVar.f1860b) {
                int i6 = cVar.f1864b;
                int i7 = bVar.f1859a;
                cVar.f1864b = (cVar.f1868f * i7) + i6;
                if (!bVar.f1861c || cVar.f1873k != null || !yVar.f2029g) {
                    cVar.f1865c -= i7;
                    i5 -= i7;
                }
                int i8 = cVar.f1869g;
                if (i8 != Integer.MIN_VALUE) {
                    int i9 = i8 + i7;
                    cVar.f1869g = i9;
                    int i10 = cVar.f1865c;
                    if (i10 < 0) {
                        cVar.f1869g = i9 + i10;
                    }
                    i1(tVar, cVar);
                }
                if (z3 && bVar.f1862d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i3 - cVar.f1865c;
    }

    public final View S0(RecyclerView.t tVar, RecyclerView.y yVar) {
        return a1(tVar, yVar, 0, x(), yVar.b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean T() {
        return true;
    }

    public View T0(boolean z3, boolean z4) {
        return this.f1848u ? Z0(0, x(), z3, z4) : Z0(x() - 1, -1, z3, z4);
    }

    public View U0(boolean z3, boolean z4) {
        return this.f1848u ? Z0(x() - 1, -1, z3, z4) : Z0(0, x(), z3, z4);
    }

    public int V0() {
        View viewZ0 = Z0(0, x(), false, true);
        if (viewZ0 == null) {
            return -1;
        }
        return P(viewZ0);
    }

    public final View W0(RecyclerView.t tVar, RecyclerView.y yVar) {
        return a1(tVar, yVar, x() - 1, -1, yVar.b());
    }

    public int X0() {
        View viewZ0 = Z0(x() - 1, -1, false, true);
        if (viewZ0 == null) {
            return -1;
        }
        return P(viewZ0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void Y(RecyclerView recyclerView, RecyclerView.t tVar) {
    }

    public View Y0(int i3, int i4) {
        byte b4;
        int i5;
        int i6;
        Q0();
        if (i4 > i3) {
            b4 = 1;
        } else {
            b4 = i4 < i3 ? (byte) -1 : (byte) 0;
        }
        if (b4 == 0) {
            return w(i3);
        }
        if (this.f1845r.e(w(i3)) < this.f1845r.k()) {
            i5 = 16644;
            i6 = 16388;
        } else {
            i5 = 4161;
            i6 = 4097;
        }
        return this.f1843p == 0 ? this.f1969c.a(i3, i4, i5, i6) : this.f1970d.a(i3, i4, i5, i6);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public View Z(View view, int i3, RecyclerView.t tVar, RecyclerView.y yVar) {
        int iP0;
        View viewY0;
        l1();
        if (x() == 0 || (iP0 = P0(i3)) == Integer.MIN_VALUE) {
            return null;
        }
        Q0();
        p1(iP0, (int) (this.f1845r.l() * 0.33333334f), false, yVar);
        c cVar = this.f1844q;
        cVar.f1869g = Integer.MIN_VALUE;
        cVar.f1863a = false;
        R0(tVar, cVar, yVar, true);
        if (iP0 == -1) {
            viewY0 = this.f1848u ? Y0(x() - 1, -1) : Y0(0, x());
        } else {
            viewY0 = this.f1848u ? Y0(0, x()) : Y0(x() - 1, -1);
        }
        View viewE1 = iP0 == -1 ? e1() : d1();
        if (!viewE1.hasFocusable()) {
            return viewY0;
        }
        if (viewY0 == null) {
            return null;
        }
        return viewE1;
    }

    public View Z0(int i3, int i4, boolean z3, boolean z4) {
        Q0();
        int i5 = z3 ? 24579 : 320;
        int i6 = z4 ? 320 : 0;
        return this.f1843p == 0 ? this.f1969c.a(i3, i4, i5, i6) : this.f1970d.a(i3, i4, i5, i6);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.x.b
    public PointF a(int i3) {
        if (x() == 0) {
            return null;
        }
        int i4 = (i3 < P(w(0))) != this.f1848u ? -1 : 1;
        return this.f1843p == 0 ? new PointF(i4, 0.0f) : new PointF(0.0f, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void a0(AccessibilityEvent accessibilityEvent) {
        super.a0(accessibilityEvent);
        if (x() > 0) {
            accessibilityEvent.setFromIndex(V0());
            accessibilityEvent.setToIndex(X0());
        }
    }

    public View a1(RecyclerView.t tVar, RecyclerView.y yVar, int i3, int i4, int i5) {
        Q0();
        int iK = this.f1845r.k();
        int iG = this.f1845r.g();
        int i6 = i4 > i3 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i3 != i4) {
            View viewW = w(i3);
            int iP = P(viewW);
            if (iP >= 0 && iP < i5) {
                if (((RecyclerView.n) viewW.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = viewW;
                    }
                } else {
                    if (this.f1845r.e(viewW) < iG && this.f1845r.b(viewW) >= iK) {
                        return viewW;
                    }
                    if (view == null) {
                        view = viewW;
                    }
                }
            }
            i3 += i6;
        }
        return view != null ? view : view2;
    }

    public final int b1(int i3, RecyclerView.t tVar, RecyclerView.y yVar, boolean z3) {
        int iG;
        int iG2 = this.f1845r.g() - i3;
        if (iG2 <= 0) {
            return 0;
        }
        int i4 = -m1(-iG2, tVar, yVar);
        int i5 = i3 + i4;
        if (!z3 || (iG = this.f1845r.g() - i5) <= 0) {
            return i4;
        }
        this.f1845r.p(iG);
        return iG + i4;
    }

    public final int c1(int i3, RecyclerView.t tVar, RecyclerView.y yVar, boolean z3) {
        int iK;
        int iK2 = i3 - this.f1845r.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i4 = -m1(iK2, tVar, yVar);
        int i5 = i3 + i4;
        if (!z3 || (iK = i5 - this.f1845r.k()) <= 0) {
            return i4;
        }
        this.f1845r.p(-iK);
        return i4 - iK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void d(String str) {
        RecyclerView recyclerView;
        if (this.f1853z != null || (recyclerView = this.f1968b) == null) {
            return;
        }
        recyclerView.i(str);
    }

    public final View d1() {
        return w(this.f1848u ? 0 : x() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean e() {
        return this.f1843p == 0;
    }

    public final View e1() {
        return w(this.f1848u ? x() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean f() {
        return this.f1843p == 1;
    }

    public boolean f1() {
        return I() == 1;
    }

    public void g1(RecyclerView.t tVar, RecyclerView.y yVar, c cVar, b bVar) {
        int i3;
        int i4;
        int i5;
        int iM;
        int iD;
        View viewC = cVar.c(tVar);
        if (viewC == null) {
            bVar.f1860b = true;
            return;
        }
        RecyclerView.n nVar = (RecyclerView.n) viewC.getLayoutParams();
        if (cVar.f1873k == null) {
            if (this.f1848u == (cVar.f1868f == -1)) {
                c(viewC, -1, false);
            } else {
                c(viewC, 0, false);
            }
        } else {
            if (this.f1848u == (cVar.f1868f == -1)) {
                c(viewC, -1, true);
            } else {
                c(viewC, 0, true);
            }
        }
        RecyclerView.n nVar2 = (RecyclerView.n) viewC.getLayoutParams();
        Rect rectM = this.f1968b.M(viewC);
        int i6 = rectM.left + rectM.right + 0;
        int i7 = rectM.top + rectM.bottom + 0;
        int iY = RecyclerView.m.y(this.f1980n, this.f1978l, N() + M() + ((ViewGroup.MarginLayoutParams) nVar2).leftMargin + ((ViewGroup.MarginLayoutParams) nVar2).rightMargin + i6, ((ViewGroup.MarginLayoutParams) nVar2).width, e());
        int iY2 = RecyclerView.m.y(this.f1981o, this.f1979m, L() + O() + ((ViewGroup.MarginLayoutParams) nVar2).topMargin + ((ViewGroup.MarginLayoutParams) nVar2).bottomMargin + i7, ((ViewGroup.MarginLayoutParams) nVar2).height, f());
        if (E0(viewC, iY, iY2, nVar2)) {
            viewC.measure(iY, iY2);
        }
        bVar.f1859a = this.f1845r.c(viewC);
        if (this.f1843p == 1) {
            if (f1()) {
                iD = this.f1980n - N();
                iM = iD - this.f1845r.d(viewC);
            } else {
                iM = M();
                iD = this.f1845r.d(viewC) + iM;
            }
            if (cVar.f1868f == -1) {
                int i8 = cVar.f1864b;
                i5 = i8;
                i4 = iD;
                i3 = i8 - bVar.f1859a;
            } else {
                int i9 = cVar.f1864b;
                i3 = i9;
                i4 = iD;
                i5 = bVar.f1859a + i9;
            }
        } else {
            int iO = O();
            int iD2 = this.f1845r.d(viewC) + iO;
            if (cVar.f1868f == -1) {
                int i10 = cVar.f1864b;
                i4 = i10;
                i3 = iO;
                i5 = iD2;
                iM = i10 - bVar.f1859a;
            } else {
                int i11 = cVar.f1864b;
                i3 = iO;
                i4 = bVar.f1859a + i11;
                i5 = iD2;
                iM = i11;
            }
        }
        V(viewC, iM, i3, i4, i5);
        if (nVar.c() || nVar.b()) {
            bVar.f1861c = true;
        }
        bVar.f1862d = viewC.hasFocusable();
    }

    public void h1(RecyclerView.t tVar, RecyclerView.y yVar, a aVar, int i3) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void i(int i3, int i4, RecyclerView.y yVar, RecyclerView.m.c cVar) {
        if (this.f1843p != 0) {
            i3 = i4;
        }
        if (x() == 0 || i3 == 0) {
            return;
        }
        Q0();
        p1(i3 > 0 ? 1 : -1, Math.abs(i3), true, yVar);
        L0(yVar, this.f1844q, cVar);
    }

    public final void i1(RecyclerView.t tVar, c cVar) {
        if (!cVar.f1863a || cVar.f1874l) {
            return;
        }
        int i3 = cVar.f1869g;
        int i4 = cVar.f1871i;
        if (cVar.f1868f == -1) {
            int iX = x();
            if (i3 < 0) {
                return;
            }
            int iF = (this.f1845r.f() - i3) + i4;
            if (this.f1848u) {
                for (int i5 = 0; i5 < iX; i5++) {
                    View viewW = w(i5);
                    if (this.f1845r.e(viewW) < iF || this.f1845r.o(viewW) < iF) {
                        j1(tVar, 0, i5);
                        return;
                    }
                }
                return;
            }
            int i6 = iX - 1;
            for (int i7 = i6; i7 >= 0; i7--) {
                View viewW2 = w(i7);
                if (this.f1845r.e(viewW2) < iF || this.f1845r.o(viewW2) < iF) {
                    j1(tVar, i6, i7);
                    return;
                }
            }
            return;
        }
        if (i3 < 0) {
            return;
        }
        int i8 = i3 - i4;
        int iX2 = x();
        if (!this.f1848u) {
            for (int i9 = 0; i9 < iX2; i9++) {
                View viewW3 = w(i9);
                if (this.f1845r.b(viewW3) > i8 || this.f1845r.n(viewW3) > i8) {
                    j1(tVar, 0, i9);
                    return;
                }
            }
            return;
        }
        int i10 = iX2 - 1;
        for (int i11 = i10; i11 >= 0; i11--) {
            View viewW4 = w(i11);
            if (this.f1845r.b(viewW4) > i8 || this.f1845r.n(viewW4) > i8) {
                j1(tVar, i10, i11);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void j(int i3, RecyclerView.m.c cVar) {
        boolean z3;
        int i4;
        d dVar = this.f1853z;
        if (dVar == null || !dVar.j()) {
            l1();
            z3 = this.f1848u;
            i4 = this.f1851x;
            if (i4 == -1) {
                i4 = z3 ? i3 - 1 : 0;
            }
        } else {
            d dVar2 = this.f1853z;
            z3 = dVar2.f1877f;
            i4 = dVar2.f1875d;
        }
        int i5 = z3 ? -1 : 1;
        for (int i6 = 0; i6 < this.C && i4 >= 0 && i4 < i3; i6++) {
            ((o.b) cVar).a(i4, 0);
            i4 += i5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:104:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:106:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:107:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:111:0x01db  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:123:0x0211  */
    /* JADX WARN: Code duplicated, block: B:125:0x0214  */
    /* JADX WARN: Code duplicated, block: B:127:0x0218  */
    /* JADX WARN: Code duplicated, block: B:128:0x021f  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b8  */
    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void j0(RecyclerView.t tVar, RecyclerView.y yVar) {
        boolean z3;
        boolean z4;
        View viewS0;
        boolean z5;
        int iK;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int iB1;
        int i8;
        View viewS;
        int iE;
        int iG;
        if (!(this.f1853z == null && this.f1851x == -1) && yVar.b() == 0) {
            p0(tVar);
            return;
        }
        d dVar = this.f1853z;
        if (dVar != null && dVar.j()) {
            this.f1851x = this.f1853z.f1875d;
        }
        Q0();
        this.f1844q.f1863a = false;
        l1();
        View viewG = G();
        a aVar = this.A;
        boolean z6 = true;
        if (!aVar.f1858e || this.f1851x != -1 || this.f1853z != null) {
            aVar.d();
            a aVar2 = this.A;
            aVar2.f1857d = this.f1848u ^ this.f1849v;
            if (yVar.f2029g || (i3 = this.f1851x) == -1) {
                z3 = false;
            } else if (i3 < 0 || i3 >= yVar.b()) {
                this.f1851x = -1;
                this.f1852y = Integer.MIN_VALUE;
                z3 = false;
            } else {
                aVar2.f1855b = this.f1851x;
                d dVar2 = this.f1853z;
                if (dVar2 != null && dVar2.j()) {
                    boolean z7 = this.f1853z.f1877f;
                    aVar2.f1857d = z7;
                    if (z7) {
                        aVar2.f1856c = this.f1845r.g() - this.f1853z.f1876e;
                    } else {
                        aVar2.f1856c = this.f1845r.k() + this.f1853z.f1876e;
                    }
                } else if (this.f1852y == Integer.MIN_VALUE) {
                    View viewS2 = s(this.f1851x);
                    if (viewS2 == null) {
                        if (x() > 0) {
                            aVar2.f1857d = (this.f1851x < P(w(0))) == this.f1848u;
                        }
                        aVar2.a();
                    } else if (this.f1845r.c(viewS2) > this.f1845r.l()) {
                        aVar2.a();
                    } else if (this.f1845r.e(viewS2) - this.f1845r.k() < 0) {
                        aVar2.f1856c = this.f1845r.k();
                        aVar2.f1857d = false;
                    } else if (this.f1845r.g() - this.f1845r.b(viewS2) < 0) {
                        aVar2.f1856c = this.f1845r.g();
                        aVar2.f1857d = true;
                    } else {
                        aVar2.f1856c = aVar2.f1857d ? this.f1845r.m() + this.f1845r.b(viewS2) : this.f1845r.e(viewS2);
                    }
                } else {
                    boolean z8 = this.f1848u;
                    aVar2.f1857d = z8;
                    if (z8) {
                        aVar2.f1856c = this.f1845r.g() - this.f1852y;
                    } else {
                        aVar2.f1856c = this.f1845r.k() + this.f1852y;
                    }
                }
                z3 = true;
            }
            if (!z3) {
                if (x() != 0) {
                    View viewG2 = G();
                    if (viewG2 != null) {
                        RecyclerView.n nVar = (RecyclerView.n) viewG2.getLayoutParams();
                        if (!nVar.c() && nVar.a() >= 0 && nVar.a() < yVar.b()) {
                            aVar2.c(viewG2, P(viewG2));
                        } else {
                            if (this.f1846s == this.f1849v) {
                                if (aVar2.f1857d) {
                                    if (this.f1848u) {
                                        viewS0 = S0(tVar, yVar);
                                    } else {
                                        viewS0 = W0(tVar, yVar);
                                    }
                                } else if (this.f1848u) {
                                    viewS0 = W0(tVar, yVar);
                                } else {
                                    viewS0 = S0(tVar, yVar);
                                }
                                if (viewS0 != null) {
                                    aVar2.b(viewS0, P(viewS0));
                                    if (!yVar.f2029g && J0()) {
                                        if (this.f1845r.e(viewS0) < this.f1845r.g() || this.f1845r.b(viewS0) < this.f1845r.k()) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (z5) {
                                            if (aVar2.f1857d) {
                                                iK = this.f1845r.g();
                                            } else {
                                                iK = this.f1845r.k();
                                            }
                                            aVar2.f1856c = iK;
                                        }
                                    }
                                }
                            }
                            z4 = false;
                        }
                        z4 = true;
                    } else {
                        if (this.f1846s == this.f1849v) {
                            if (aVar2.f1857d) {
                                if (this.f1848u) {
                                    viewS0 = S0(tVar, yVar);
                                } else {
                                    viewS0 = W0(tVar, yVar);
                                }
                            } else if (this.f1848u) {
                                viewS0 = W0(tVar, yVar);
                            } else {
                                viewS0 = S0(tVar, yVar);
                            }
                            if (viewS0 != null) {
                                aVar2.b(viewS0, P(viewS0));
                                if (!yVar.f2029g) {
                                    if (this.f1845r.e(viewS0) < this.f1845r.g()) {
                                        z5 = true;
                                    } else {
                                        z5 = true;
                                    }
                                    if (z5) {
                                        if (aVar2.f1857d) {
                                            iK = this.f1845r.g();
                                        } else {
                                            iK = this.f1845r.k();
                                        }
                                        aVar2.f1856c = iK;
                                    }
                                }
                                z4 = true;
                            }
                        }
                        z4 = false;
                    }
                } else {
                    z4 = false;
                }
                if (!z4) {
                    aVar2.a();
                    aVar2.f1855b = this.f1849v ? yVar.b() - 1 : 0;
                }
            }
            this.A.f1858e = true;
        } else if (viewG != null && (this.f1845r.e(viewG) >= this.f1845r.g() || this.f1845r.b(viewG) <= this.f1845r.k())) {
            this.A.c(viewG, P(viewG));
        }
        c cVar = this.f1844q;
        cVar.f1868f = cVar.f1872j >= 0 ? 1 : -1;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        K0(yVar, iArr);
        int iK2 = this.f1845r.k() + Math.max(0, this.D[0]);
        int iH = this.f1845r.h() + Math.max(0, this.D[1]);
        if (yVar.f2029g && (i8 = this.f1851x) != -1 && this.f1852y != Integer.MIN_VALUE && (viewS = s(i8)) != null) {
            if (this.f1848u) {
                iG = this.f1845r.g() - this.f1845r.b(viewS);
                iE = this.f1852y;
            } else {
                iE = this.f1845r.e(viewS) - this.f1845r.k();
                iG = this.f1852y;
            }
            int i9 = iG - iE;
            if (i9 > 0) {
                iK2 += i9;
            } else {
                iH -= i9;
            }
        }
        a aVar3 = this.A;
        h1(tVar, yVar, aVar3, (!aVar3.f1857d ? this.f1848u : !this.f1848u) ? 1 : -1);
        q(tVar);
        this.f1844q.f1874l = k1();
        Objects.requireNonNull(this.f1844q);
        this.f1844q.f1871i = 0;
        a aVar4 = this.A;
        if (aVar4.f1857d) {
            r1(aVar4.f1855b, aVar4.f1856c);
            c cVar2 = this.f1844q;
            cVar2.f1870h = iK2;
            R0(tVar, cVar2, yVar, false);
            c cVar3 = this.f1844q;
            i5 = cVar3.f1864b;
            int i10 = cVar3.f1866d;
            int i11 = cVar3.f1865c;
            if (i11 > 0) {
                iH += i11;
            }
            a aVar5 = this.A;
            q1(aVar5.f1855b, aVar5.f1856c);
            c cVar4 = this.f1844q;
            cVar4.f1870h = iH;
            cVar4.f1866d += cVar4.f1867e;
            R0(tVar, cVar4, yVar, false);
            c cVar5 = this.f1844q;
            i4 = cVar5.f1864b;
            int i12 = cVar5.f1865c;
            if (i12 > 0) {
                r1(i10, i5);
                c cVar6 = this.f1844q;
                cVar6.f1870h = i12;
                R0(tVar, cVar6, yVar, false);
                i5 = this.f1844q.f1864b;
            }
        } else {
            q1(aVar4.f1855b, aVar4.f1856c);
            c cVar7 = this.f1844q;
            cVar7.f1870h = iH;
            R0(tVar, cVar7, yVar, false);
            c cVar8 = this.f1844q;
            i4 = cVar8.f1864b;
            int i13 = cVar8.f1866d;
            int i14 = cVar8.f1865c;
            if (i14 > 0) {
                iK2 += i14;
            }
            a aVar6 = this.A;
            r1(aVar6.f1855b, aVar6.f1856c);
            c cVar9 = this.f1844q;
            cVar9.f1870h = iK2;
            cVar9.f1866d += cVar9.f1867e;
            R0(tVar, cVar9, yVar, false);
            c cVar10 = this.f1844q;
            i5 = cVar10.f1864b;
            int i15 = cVar10.f1865c;
            if (i15 > 0) {
                q1(i13, i4);
                c cVar11 = this.f1844q;
                cVar11.f1870h = i15;
                R0(tVar, cVar11, yVar, false);
                i4 = this.f1844q.f1864b;
            }
        }
        if (x() > 0) {
            if (this.f1848u ^ this.f1849v) {
                int iB2 = b1(i4, tVar, yVar, true);
                i6 = i5 + iB2;
                i7 = i4 + iB2;
                iB1 = c1(i6, tVar, yVar, false);
            } else {
                int iC1 = c1(i5, tVar, yVar, true);
                i6 = i5 + iC1;
                i7 = i4 + iC1;
                iB1 = b1(i7, tVar, yVar, false);
            }
            i5 = i6 + iB1;
            i4 = i7 + iB1;
        }
        if (yVar.f2033k && x() != 0 && !yVar.f2029g && J0()) {
            List<RecyclerView.b0> list = tVar.f2001d;
            int size = list.size();
            int iP = P(w(0));
            int i16 = 0;
            int iC = 0;
            int iC2 = 0;
            while (i16 < size) {
                RecyclerView.b0 b0Var = list.get(i16);
                if (!b0Var.m()) {
                    if (((b0Var.f() < iP ? z6 : false) != this.f1848u ? (byte) -1 : (byte) 1) == -1) {
                        iC += this.f1845r.c(b0Var.f1937d);
                    } else {
                        iC2 += this.f1845r.c(b0Var.f1937d);
                    }
                }
                i16++;
                z6 = true;
            }
            this.f1844q.f1873k = list;
            if (iC > 0) {
                r1(P(e1()), i5);
                c cVar12 = this.f1844q;
                cVar12.f1870h = iC;
                cVar12.f1865c = 0;
                cVar12.a(null);
                R0(tVar, this.f1844q, yVar, false);
            }
            if (iC2 > 0) {
                q1(P(d1()), i4);
                c cVar13 = this.f1844q;
                cVar13.f1870h = iC2;
                cVar13.f1865c = 0;
                cVar13.a(null);
                R0(tVar, this.f1844q, yVar, false);
            }
            this.f1844q.f1873k = null;
        }
        if (yVar.f2029g) {
            this.A.d();
        } else {
            u uVar = this.f1845r;
            uVar.f2232b = uVar.l();
        }
        this.f1846s = this.f1849v;
    }

    public final void j1(RecyclerView.t tVar, int i3, int i4) {
        if (i3 == i4) {
            return;
        }
        if (i4 <= i3) {
            while (i3 > i4) {
                s0(i3, tVar);
                i3--;
            }
        } else {
            for (int i5 = i4 - 1; i5 >= i3; i5--) {
                s0(i5, tVar);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int k(RecyclerView.y yVar) {
        return M0(yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void k0(RecyclerView.y yVar) {
        this.f1853z = null;
        this.f1851x = -1;
        this.f1852y = Integer.MIN_VALUE;
        this.A.d();
    }

    public boolean k1() {
        return this.f1845r.i() == 0 && this.f1845r.f() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int l(RecyclerView.y yVar) {
        return N0(yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void l0(Parcelable parcelable) {
        if (parcelable instanceof d) {
            this.f1853z = (d) parcelable;
            v0();
        }
    }

    public final void l1() {
        if (this.f1843p == 1 || !f1()) {
            this.f1848u = this.f1847t;
        } else {
            this.f1848u = !this.f1847t;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int m(RecyclerView.y yVar) {
        return O0(yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public Parcelable m0() {
        d dVar = this.f1853z;
        if (dVar != null) {
            return new d(dVar);
        }
        d dVar2 = new d();
        if (x() > 0) {
            Q0();
            boolean z3 = this.f1846s ^ this.f1848u;
            dVar2.f1877f = z3;
            if (z3) {
                View viewD1 = d1();
                dVar2.f1876e = this.f1845r.g() - this.f1845r.b(viewD1);
                dVar2.f1875d = P(viewD1);
            } else {
                View viewE1 = e1();
                dVar2.f1875d = P(viewE1);
                dVar2.f1876e = this.f1845r.e(viewE1) - this.f1845r.k();
            }
        } else {
            dVar2.f1875d = -1;
        }
        return dVar2;
    }

    public int m1(int i3, RecyclerView.t tVar, RecyclerView.y yVar) {
        if (x() == 0 || i3 == 0) {
            return 0;
        }
        Q0();
        this.f1844q.f1863a = true;
        int i4 = i3 > 0 ? 1 : -1;
        int iAbs = Math.abs(i3);
        p1(i4, iAbs, true, yVar);
        c cVar = this.f1844q;
        int iR0 = R0(tVar, cVar, yVar, false) + cVar.f1869g;
        if (iR0 < 0) {
            return 0;
        }
        if (iAbs > iR0) {
            i3 = i4 * iR0;
        }
        this.f1845r.p(-i3);
        this.f1844q.f1872j = i3;
        return i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int n(RecyclerView.y yVar) {
        return M0(yVar);
    }

    public void n1(int i3) {
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i3);
        }
        d(null);
        if (i3 != this.f1843p || this.f1845r == null) {
            u uVarA = u.a(this, i3);
            this.f1845r = uVarA;
            this.A.f1854a = uVarA;
            this.f1843p = i3;
            v0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int o(RecyclerView.y yVar) {
        return N0(yVar);
    }

    public void o1(boolean z3) {
        d(null);
        if (this.f1849v == z3) {
            return;
        }
        this.f1849v = z3;
        v0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int p(RecyclerView.y yVar) {
        return O0(yVar);
    }

    public final void p1(int i3, int i4, boolean z3, RecyclerView.y yVar) {
        int iK;
        this.f1844q.f1874l = k1();
        this.f1844q.f1868f = i3;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        K0(yVar, iArr);
        int iMax = Math.max(0, this.D[0]);
        int iMax2 = Math.max(0, this.D[1]);
        boolean z4 = i3 == 1;
        c cVar = this.f1844q;
        int i5 = z4 ? iMax2 : iMax;
        cVar.f1870h = i5;
        if (!z4) {
            iMax = iMax2;
        }
        cVar.f1871i = iMax;
        if (z4) {
            cVar.f1870h = this.f1845r.h() + i5;
            View viewD1 = d1();
            c cVar2 = this.f1844q;
            cVar2.f1867e = this.f1848u ? -1 : 1;
            int iP = P(viewD1);
            c cVar3 = this.f1844q;
            cVar2.f1866d = iP + cVar3.f1867e;
            cVar3.f1864b = this.f1845r.b(viewD1);
            iK = this.f1845r.b(viewD1) - this.f1845r.g();
        } else {
            View viewE1 = e1();
            c cVar4 = this.f1844q;
            cVar4.f1870h = this.f1845r.k() + cVar4.f1870h;
            c cVar5 = this.f1844q;
            cVar5.f1867e = this.f1848u ? 1 : -1;
            int iP2 = P(viewE1);
            c cVar6 = this.f1844q;
            cVar5.f1866d = iP2 + cVar6.f1867e;
            cVar6.f1864b = this.f1845r.e(viewE1);
            iK = (-this.f1845r.e(viewE1)) + this.f1845r.k();
        }
        c cVar7 = this.f1844q;
        cVar7.f1865c = i4;
        if (z3) {
            cVar7.f1865c = i4 - iK;
        }
        cVar7.f1869g = iK;
    }

    public final void q1(int i3, int i4) {
        this.f1844q.f1865c = this.f1845r.g() - i4;
        c cVar = this.f1844q;
        cVar.f1867e = this.f1848u ? -1 : 1;
        cVar.f1866d = i3;
        cVar.f1868f = 1;
        cVar.f1864b = i4;
        cVar.f1869g = Integer.MIN_VALUE;
    }

    public final void r1(int i3, int i4) {
        this.f1844q.f1865c = i4 - this.f1845r.k();
        c cVar = this.f1844q;
        cVar.f1866d = i3;
        cVar.f1867e = this.f1848u ? 1 : -1;
        cVar.f1868f = -1;
        cVar.f1864b = i4;
        cVar.f1869g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public View s(int i3) {
        int iX = x();
        if (iX == 0) {
            return null;
        }
        int iP = i3 - P(w(0));
        if (iP >= 0 && iP < iX) {
            View viewW = w(iP);
            if (P(viewW) == i3) {
                return viewW;
            }
        }
        return super.s(i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.n t() {
        return new RecyclerView.n(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int w0(int i3, RecyclerView.t tVar, RecyclerView.y yVar) {
        if (this.f1843p == 1) {
            return 0;
        }
        return m1(i3, tVar, yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void x0(int i3) {
        this.f1851x = i3;
        this.f1852y = Integer.MIN_VALUE;
        d dVar = this.f1853z;
        if (dVar != null) {
            dVar.f1875d = -1;
        }
        v0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int y0(int i3, RecyclerView.t tVar, RecyclerView.y yVar) {
        if (this.f1843p == 0) {
            return 0;
        }
        return m1(i3, tVar, yVar);
    }

    public LinearLayoutManager(int i3, boolean z3) {
        this.f1843p = 1;
        this.f1847t = false;
        this.f1848u = false;
        this.f1849v = false;
        this.f1850w = true;
        this.f1851x = -1;
        this.f1852y = Integer.MIN_VALUE;
        this.f1853z = null;
        this.A = new a();
        this.B = new b();
        this.C = 2;
        this.D = new int[2];
        n1(i3);
        d(null);
        if (z3 == this.f1847t) {
            return;
        }
        this.f1847t = z3;
        v0();
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i3, int i4) {
        this.f1843p = 1;
        this.f1847t = false;
        this.f1848u = false;
        this.f1849v = false;
        this.f1850w = true;
        this.f1851x = -1;
        this.f1852y = Integer.MIN_VALUE;
        this.f1853z = null;
        this.A = new a();
        this.B = new b();
        this.C = 2;
        this.D = new int[2];
        RecyclerView.m.d dVarQ = RecyclerView.m.Q(context, attributeSet, i3, i4);
        n1(dVarQ.f1984a);
        boolean z3 = dVarQ.f1986c;
        d(null);
        if (z3 != this.f1847t) {
            this.f1847t = z3;
            v0();
        }
        o1(dVarQ.f1987d);
    }
}

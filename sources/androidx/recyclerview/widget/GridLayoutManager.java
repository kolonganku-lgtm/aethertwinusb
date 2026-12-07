package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean E;
    public int F;
    public int[] G;
    public View[] H;
    public final SparseIntArray I;
    public final SparseIntArray J;
    public c K;
    public final Rect L;

    public static final class a extends c {
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseIntArray f1841a = new SparseIntArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SparseIntArray f1842b = new SparseIntArray();

        public int a(int i3, int i4) {
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                i5++;
                if (i5 == i4) {
                    i6++;
                    i5 = 0;
                } else if (i5 > i4) {
                    i6++;
                    i5 = 1;
                }
            }
            return i5 + 1 > i4 ? i6 + 1 : i6;
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new a();
        this.L = new Rect();
        A1(RecyclerView.m.Q(context, attributeSet, i3, i4).f1985b);
    }

    public void A1(int i3) {
        if (i3 == this.F) {
            return;
        }
        this.E = true;
        if (i3 >= 1) {
            this.F = i3;
            this.K.f1841a.clear();
            v0();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void B0(Rect rect, int i3, int i4) {
        int iH;
        int iH2;
        if (this.G == null) {
            super.B0(rect, i3, i4);
        }
        int iN = N() + M();
        int iL = L() + O();
        if (this.f1843p == 1) {
            iH2 = RecyclerView.m.h(i4, rect.height() + iL, J());
            int[] iArr = this.G;
            iH = RecyclerView.m.h(i3, iArr[iArr.length - 1] + iN, K());
        } else {
            iH = RecyclerView.m.h(i3, rect.width() + iN, K());
            int[] iArr2 = this.G;
            iH2 = RecyclerView.m.h(i4, iArr2[iArr2.length - 1] + iL, J());
        }
        this.f1968b.setMeasuredDimension(iH, iH2);
    }

    public final void B1() {
        int iL;
        int iO;
        if (this.f1843p == 1) {
            iL = this.f1980n - N();
            iO = M();
        } else {
            iL = this.f1981o - L();
            iO = O();
        }
        s1(iL - iO);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public boolean J0() {
        return this.f1853z == null && !this.E;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void L0(RecyclerView.y yVar, LinearLayoutManager.c cVar, RecyclerView.m.c cVar2) {
        int i3 = this.F;
        for (int i4 = 0; i4 < this.F && cVar.b(yVar) && i3 > 0; i4++) {
            ((o.b) cVar2).a(cVar.f1866d, Math.max(0, cVar.f1869g));
            Objects.requireNonNull(this.K);
            i3--;
            cVar.f1866d += cVar.f1867e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int R(RecyclerView.t tVar, RecyclerView.y yVar) {
        if (this.f1843p == 0) {
            return this.F;
        }
        if (yVar.b() < 1) {
            return 0;
        }
        return v1(tVar, yVar, yVar.b() - 1) + 1;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x010a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0110  */
    /* JADX WARN: Code duplicated, block: B:82:0x0121  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public View Z(View view, int i3, RecyclerView.t tVar, RecyclerView.y yVar) {
        int iX;
        int i4;
        int iX2;
        View view2;
        View view3;
        int i5;
        int i6;
        boolean z3;
        RecyclerView.t tVar2 = tVar;
        RecyclerView.y yVar2 = yVar;
        View viewR = r(view);
        View view4 = null;
        if (viewR == null) {
            return null;
        }
        b bVar = (b) viewR.getLayoutParams();
        int i7 = bVar.f1839e;
        int i8 = bVar.f1840f + i7;
        if (super.Z(view, i3, tVar, yVar) == null) {
            return null;
        }
        if ((P0(i3) == 1) != this.f1848u) {
            iX2 = x() - 1;
            iX = -1;
            i4 = -1;
        } else {
            iX = x();
            i4 = 1;
            iX2 = 0;
        }
        boolean z4 = this.f1843p == 1 && f1();
        int iV1 = v1(tVar2, yVar2, iX2);
        int i9 = -1;
        int i10 = -1;
        int i11 = i4;
        int iMin = 0;
        int iMin2 = 0;
        int i12 = iX2;
        View view5 = null;
        while (i12 != iX) {
            int i13 = iX;
            int iV2 = v1(tVar2, yVar2, i12);
            View viewW = w(i12);
            if (viewW == viewR) {
                break;
            }
            if (!viewW.hasFocusable() || iV2 == iV1) {
                b bVar2 = (b) viewW.getLayoutParams();
                int i14 = bVar2.f1839e;
                view2 = viewR;
                int i15 = bVar2.f1840f + i14;
                if (viewW.hasFocusable() && i14 == i7 && i15 == i8) {
                    return viewW;
                }
                if (!(viewW.hasFocusable() && view4 == null) && (viewW.hasFocusable() || view5 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i15, i8) - Math.max(i14, i7);
                    if (!viewW.hasFocusable()) {
                        if (view4 == null) {
                            i5 = iMin;
                            i6 = iV1;
                            if (!(this.f1969c.b(viewW, 24579) && this.f1970d.b(viewW, 24579))) {
                                if (iMin3 <= iMin2) {
                                    if (iMin3 == iMin2) {
                                        if (z4 == (i14 > i9)) {
                                        }
                                    }
                                }
                                z3 = true;
                            }
                            if (z3) {
                                if (viewW.hasFocusable()) {
                                    int i16 = bVar2.f1839e;
                                    iMin = Math.min(i15, i8) - Math.max(i14, i7);
                                    i10 = i16;
                                    view5 = view3;
                                    view4 = viewW;
                                } else {
                                    int i17 = bVar2.f1839e;
                                    iMin2 = Math.min(i15, i8) - Math.max(i14, i7);
                                    i9 = i17;
                                    iMin = i5;
                                    view5 = viewW;
                                }
                            }
                            i12 += i11;
                            tVar2 = tVar;
                            yVar2 = yVar;
                            iX = i13;
                            viewR = view2;
                            iV1 = i6;
                        }
                        z3 = false;
                        if (z3) {
                            if (viewW.hasFocusable()) {
                                int i18 = bVar2.f1839e;
                                iMin = Math.min(i15, i8) - Math.max(i14, i7);
                                i10 = i18;
                                view5 = view3;
                                view4 = viewW;
                            } else {
                                int i19 = bVar2.f1839e;
                                iMin2 = Math.min(i15, i8) - Math.max(i14, i7);
                                i9 = i19;
                                iMin = i5;
                                view5 = viewW;
                            }
                        }
                        i12 += i11;
                        tVar2 = tVar;
                        yVar2 = yVar;
                        iX = i13;
                        viewR = view2;
                        iV1 = i6;
                    } else if (iMin3 <= iMin) {
                        if (iMin3 == iMin) {
                            if (z4 == (i14 > i10)) {
                            }
                            if (z3) {
                                if (viewW.hasFocusable()) {
                                    int i110 = bVar2.f1839e;
                                    iMin = Math.min(i15, i8) - Math.max(i14, i7);
                                    i10 = i110;
                                    view5 = view3;
                                    view4 = viewW;
                                } else {
                                    int i111 = bVar2.f1839e;
                                    iMin2 = Math.min(i15, i8) - Math.max(i14, i7);
                                    i9 = i111;
                                    iMin = i5;
                                    view5 = viewW;
                                }
                            }
                            i12 += i11;
                            tVar2 = tVar;
                            yVar2 = yVar;
                            iX = i13;
                            viewR = view2;
                            iV1 = i6;
                        }
                    }
                    i5 = iMin;
                    i6 = iV1;
                    z3 = false;
                    if (z3) {
                        if (viewW.hasFocusable()) {
                            int i112 = bVar2.f1839e;
                            iMin = Math.min(i15, i8) - Math.max(i14, i7);
                            i10 = i112;
                            view5 = view3;
                            view4 = viewW;
                        } else {
                            int i113 = bVar2.f1839e;
                            iMin2 = Math.min(i15, i8) - Math.max(i14, i7);
                            i9 = i113;
                            iMin = i5;
                            view5 = viewW;
                        }
                    }
                    i12 += i11;
                    tVar2 = tVar;
                    yVar2 = yVar;
                    iX = i13;
                    viewR = view2;
                    iV1 = i6;
                } else {
                    view3 = view5;
                }
                i5 = iMin;
                i6 = iV1;
                z3 = true;
                if (z3) {
                    if (viewW.hasFocusable()) {
                        int i114 = bVar2.f1839e;
                        iMin = Math.min(i15, i8) - Math.max(i14, i7);
                        i10 = i114;
                        view5 = view3;
                        view4 = viewW;
                    } else {
                        int i115 = bVar2.f1839e;
                        iMin2 = Math.min(i15, i8) - Math.max(i14, i7);
                        i9 = i115;
                        iMin = i5;
                        view5 = viewW;
                    }
                }
                i12 += i11;
                tVar2 = tVar;
                yVar2 = yVar;
                iX = i13;
                viewR = view2;
                iV1 = i6;
            } else {
                if (view4 != null) {
                    break;
                }
                view2 = viewR;
                view3 = view5;
                i5 = iMin;
                i6 = iV1;
            }
            iMin = i5;
            view5 = view3;
            i12 += i11;
            tVar2 = tVar;
            yVar2 = yVar;
            iX = i13;
            viewR = view2;
            iV1 = i6;
        }
        return view4 != null ? view4 : view5;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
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
            if (iP >= 0 && iP < i5 && w1(tVar, yVar, iP) == 0) {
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

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void d0(RecyclerView.t tVar, RecyclerView.y yVar, View view, j0.b bVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            c0(view, bVar);
            return;
        }
        b bVar2 = (b) layoutParams;
        int iV1 = v1(tVar, yVar, bVar2.a());
        if (this.f1843p == 0) {
            bVar.n(j0.b.c.a(bVar2.f1839e, bVar2.f1840f, iV1, 1, false, false));
        } else {
            bVar.n(j0.b.c.a(iV1, 1, bVar2.f1839e, bVar2.f1840f, false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void e0(RecyclerView recyclerView, int i3, int i4) {
        this.K.f1841a.clear();
        this.K.f1842b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void f0(RecyclerView recyclerView) {
        this.K.f1841a.clear();
        this.K.f1842b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean g(RecyclerView.n nVar) {
        return nVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void g0(RecyclerView recyclerView, int i3, int i4, int i5) {
        this.K.f1841a.clear();
        this.K.f1842b.clear();
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0259  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void g1(RecyclerView.t tVar, RecyclerView.y yVar, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int iD;
        int iO;
        int iM;
        int iD2;
        int i9;
        int i10;
        int iD3;
        int i11;
        int i12;
        int iY;
        int iY2;
        View viewC;
        int iJ = this.f1845r.j();
        boolean z3 = iJ != 1073741824;
        int i13 = x() > 0 ? this.G[this.F] : 0;
        if (z3) {
            B1();
        }
        boolean z4 = cVar.f1867e == 1;
        int iW1 = this.F;
        if (!z4) {
            iW1 = w1(tVar, yVar, cVar.f1866d) + x1(tVar, yVar, cVar.f1866d);
        }
        int i14 = 0;
        while (i14 < this.F && cVar.b(yVar) && iW1 > 0) {
            int i15 = cVar.f1866d;
            int iX1 = x1(tVar, yVar, i15);
            if (iX1 > this.F) {
                throw new IllegalArgumentException("Item at position " + i15 + " requires " + iX1 + " spans but GridLayoutManager has only " + this.F + " spans.");
            }
            iW1 -= iX1;
            if (iW1 < 0 || (viewC = cVar.c(tVar)) == null) {
                break;
            }
            this.H[i14] = viewC;
            i14++;
        }
        if (i14 == 0) {
            bVar.f1860b = true;
            return;
        }
        if (z4) {
            i3 = 0;
            i4 = 0;
            i6 = 1;
            i5 = i14;
        } else {
            i3 = i14 - 1;
            i4 = 0;
            i5 = -1;
            i6 = -1;
        }
        while (i3 != i5) {
            View view = this.H[i3];
            b bVar2 = (b) view.getLayoutParams();
            int iX2 = x1(tVar, yVar, P(view));
            bVar2.f1840f = iX2;
            bVar2.f1839e = i4;
            i4 += iX2;
            i3 += i6;
        }
        float f4 = 0.0f;
        int i16 = 0;
        for (int i17 = 0; i17 < i14; i17++) {
            View view2 = this.H[i17];
            if (cVar.f1873k == null) {
                if (z4) {
                    b(view2);
                } else {
                    c(view2, 0, false);
                }
            } else if (z4) {
                c(view2, -1, true);
            } else {
                c(view2, 0, true);
            }
            Rect rect = this.L;
            RecyclerView recyclerView = this.f1968b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.M(view2));
            }
            y1(view2, iJ, false);
            int iC = this.f1845r.c(view2);
            if (iC > i16) {
                i16 = iC;
            }
            float fD = (this.f1845r.d(view2) * 1.0f) / ((b) view2.getLayoutParams()).f1840f;
            if (fD > f4) {
                f4 = fD;
            }
        }
        if (z3) {
            s1(Math.max(Math.round(f4 * this.F), i13));
            i16 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                View view3 = this.H[i18];
                y1(view3, 1073741824, true);
                int iC2 = this.f1845r.c(view3);
                if (iC2 > i16) {
                    i16 = iC2;
                }
            }
        }
        for (int i19 = 0; i19 < i14; i19++) {
            View view4 = this.H[i19];
            if (this.f1845r.c(view4) != i16) {
                b bVar3 = (b) view4.getLayoutParams();
                Rect rect2 = bVar3.f1989b;
                int i20 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) bVar3).topMargin + ((ViewGroup.MarginLayoutParams) bVar3).bottomMargin;
                int i21 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) bVar3).leftMargin + ((ViewGroup.MarginLayoutParams) bVar3).rightMargin;
                int iU1 = u1(bVar3.f1839e, bVar3.f1840f);
                if (this.f1843p == 1) {
                    iY2 = RecyclerView.m.y(iU1, 1073741824, i21, ((ViewGroup.MarginLayoutParams) bVar3).width, false);
                    iY = View.MeasureSpec.makeMeasureSpec(i16 - i20, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - i21, 1073741824);
                    iY = RecyclerView.m.y(iU1, 1073741824, i20, ((ViewGroup.MarginLayoutParams) bVar3).height, false);
                    iY2 = iMakeMeasureSpec;
                }
                z1(view4, iY2, iY, true);
            }
        }
        bVar.f1859a = i16;
        if (this.f1843p == 1) {
            if (cVar.f1868f == -1) {
                iD2 = cVar.f1864b;
                i12 = iD2 - i16;
            } else {
                i12 = cVar.f1864b;
                iD2 = i16 + i12;
            }
            iO = i12;
            iM = 0;
            iD = 0;
        } else {
            if (cVar.f1868f == -1) {
                i8 = cVar.f1864b;
                i7 = i8 - i16;
            } else {
                i7 = cVar.f1864b;
                i8 = i16 + i7;
            }
            iD = i7;
            iO = 0;
            iM = i8;
            iD2 = 0;
        }
        int i22 = 0;
        while (i22 < i14) {
            View view5 = this.H[i22];
            b bVar4 = (b) view5.getLayoutParams();
            if (this.f1843p == 1) {
                if (f1()) {
                    iM = M() + this.G[this.F - bVar4.f1839e];
                    iD = iM - this.f1845r.d(view5);
                } else {
                    int iM2 = M() + this.G[bVar4.f1839e];
                    i11 = iD2;
                    i9 = iM2;
                    i10 = iO;
                    iD3 = this.f1845r.d(view5) + iM2;
                }
                V(view5, i9, i10, iD3, i11);
                if (bVar4.c() || bVar4.b()) {
                    bVar.f1861c = true;
                }
                bVar.f1862d |= view5.hasFocusable();
                i22++;
                iD2 = i11;
                iM = iD3;
                iO = i10;
                iD = i9;
            } else {
                iO = this.G[bVar4.f1839e] + O();
                iD2 = this.f1845r.d(view5) + iO;
            }
            i11 = iD2;
            iD3 = iM;
            i10 = iO;
            i9 = iD;
            V(view5, i9, i10, iD3, i11);
            if (bVar4.c()) {
                bVar.f1861c = true;
            } else {
                bVar.f1861c = true;
            }
            bVar.f1862d |= view5.hasFocusable();
            i22++;
            iD2 = i11;
            iM = iD3;
            iO = i10;
            iD = i9;
        }
        Arrays.fill(this.H, (Object) null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void h0(RecyclerView recyclerView, int i3, int i4) {
        this.K.f1841a.clear();
        this.K.f1842b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void h1(RecyclerView.t tVar, RecyclerView.y yVar, LinearLayoutManager.a aVar, int i3) {
        B1();
        if (yVar.b() > 0 && !yVar.f2029g) {
            boolean z3 = i3 == 1;
            int iW1 = w1(tVar, yVar, aVar.f1855b);
            if (z3) {
                while (iW1 > 0) {
                    int i4 = aVar.f1855b;
                    if (i4 <= 0) {
                        break;
                    }
                    int i5 = i4 - 1;
                    aVar.f1855b = i5;
                    iW1 = w1(tVar, yVar, i5);
                }
            } else {
                int iB = yVar.b() - 1;
                int i6 = aVar.f1855b;
                while (i6 < iB) {
                    int i7 = i6 + 1;
                    int iW2 = w1(tVar, yVar, i7);
                    if (iW2 <= iW1) {
                        break;
                    }
                    i6 = i7;
                    iW1 = iW2;
                }
                aVar.f1855b = i6;
            }
        }
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void i0(RecyclerView recyclerView, int i3, int i4, Object obj) {
        this.K.f1841a.clear();
        this.K.f1842b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void j0(RecyclerView.t tVar, RecyclerView.y yVar) {
        if (yVar.f2029g) {
            int iX = x();
            for (int i3 = 0; i3 < iX; i3++) {
                b bVar = (b) w(i3).getLayoutParams();
                int iA = bVar.a();
                this.I.put(iA, bVar.f1840f);
                this.J.put(iA, bVar.f1839e);
            }
        }
        super.j0(tVar, yVar);
        this.I.clear();
        this.J.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void k0(RecyclerView.y yVar) {
        this.f1853z = null;
        this.f1851x = -1;
        this.f1852y = Integer.MIN_VALUE;
        this.A.d();
        this.E = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int l(RecyclerView.y yVar) {
        return N0(yVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int m(RecyclerView.y yVar) {
        return O0(yVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int o(RecyclerView.y yVar) {
        return N0(yVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void o1(boolean z3) {
        if (z3) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        d(null);
        if (this.f1849v) {
            this.f1849v = false;
            v0();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int p(RecyclerView.y yVar) {
        return O0(yVar);
    }

    public final void s1(int i3) {
        int i4;
        int[] iArr = this.G;
        int i5 = this.F;
        if (iArr == null || iArr.length != i5 + 1 || iArr[iArr.length - 1] != i3) {
            iArr = new int[i5 + 1];
        }
        int i6 = 0;
        iArr[0] = 0;
        int i7 = i3 / i5;
        int i8 = i3 % i5;
        int i9 = 0;
        for (int i10 = 1; i10 <= i5; i10++) {
            i6 += i8;
            if (i6 <= 0 || i5 - i6 >= i8) {
                i4 = i7;
            } else {
                i4 = i7 + 1;
                i6 -= i5;
            }
            i9 += i4;
            iArr[i10] = i9;
        }
        this.G = iArr;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.n t() {
        return this.f1843p == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    public final void t1() {
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.n u(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    public int u1(int i3, int i4) {
        if (this.f1843p != 1 || !f1()) {
            int[] iArr = this.G;
            return iArr[i4 + i3] - iArr[i3];
        }
        int[] iArr2 = this.G;
        int i5 = this.F;
        return iArr2[i5 - i3] - iArr2[(i5 - i3) - i4];
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.n v(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    public final int v1(RecyclerView.t tVar, RecyclerView.y yVar, int i3) {
        if (!yVar.f2029g) {
            return this.K.a(i3, this.F);
        }
        int iC = tVar.c(i3);
        if (iC != -1) {
            return this.K.a(iC, this.F);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i3);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int w0(int i3, RecyclerView.t tVar, RecyclerView.y yVar) {
        B1();
        t1();
        if (this.f1843p == 1) {
            return 0;
        }
        return m1(i3, tVar, yVar);
    }

    public final int w1(RecyclerView.t tVar, RecyclerView.y yVar, int i3) {
        if (!yVar.f2029g) {
            c cVar = this.K;
            int i4 = this.F;
            Objects.requireNonNull(cVar);
            return i3 % i4;
        }
        int i5 = this.J.get(i3, -1);
        if (i5 != -1) {
            return i5;
        }
        int iC = tVar.c(i3);
        if (iC != -1) {
            c cVar2 = this.K;
            int i6 = this.F;
            Objects.requireNonNull(cVar2);
            return iC % i6;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i3);
        return 0;
    }

    public final int x1(RecyclerView.t tVar, RecyclerView.y yVar, int i3) {
        if (!yVar.f2029g) {
            Objects.requireNonNull(this.K);
            return 1;
        }
        int i4 = this.I.get(i3, -1);
        if (i4 != -1) {
            return i4;
        }
        if (tVar.c(i3) != -1) {
            Objects.requireNonNull(this.K);
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i3);
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int y0(int i3, RecyclerView.t tVar, RecyclerView.y yVar) {
        B1();
        t1();
        if (this.f1843p == 0) {
            return 0;
        }
        return m1(i3, tVar, yVar);
    }

    public final void y1(View view, int i3, boolean z3) {
        int iY;
        int iY2;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f1989b;
        int i4 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i5 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int iU1 = u1(bVar.f1839e, bVar.f1840f);
        if (this.f1843p == 1) {
            iY2 = RecyclerView.m.y(iU1, i3, i5, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            iY = RecyclerView.m.y(this.f1845r.l(), this.f1979m, i4, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            int iY3 = RecyclerView.m.y(iU1, i3, i4, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            int iY4 = RecyclerView.m.y(this.f1845r.l(), this.f1978l, i5, ((ViewGroup.MarginLayoutParams) bVar).width, true);
            iY = iY3;
            iY2 = iY4;
        }
        z1(view, iY2, iY, z3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int z(RecyclerView.t tVar, RecyclerView.y yVar) {
        if (this.f1843p == 1) {
            return this.F;
        }
        if (yVar.b() < 1) {
            return 0;
        }
        return v1(tVar, yVar, yVar.b() - 1) + 1;
    }

    public final void z1(View view, int i3, int i4, boolean z3) {
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        if (z3 ? G0(view, i3, i4, nVar) : E0(view, i3, i4, nVar)) {
            view.measure(i3, i4);
        }
    }

    public static class b extends RecyclerView.n {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1839e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1840f;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1839e = -1;
            this.f1840f = 0;
        }

        public b(int i3, int i4) {
            super(i3, i4);
            this.f1839e = -1;
            this.f1840f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1839e = -1;
            this.f1840f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1839e = -1;
            this.f1840f = 0;
        }
    }

    public GridLayoutManager(Context context, int i3, int i4, boolean z3) {
        super(i4, z3);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new a();
        this.L = new Rect();
        A1(i3);
    }

    public GridLayoutManager(Context context, int i3) {
        super(1, false);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new a();
        this.L = new Rect();
        A1(i3);
    }
}

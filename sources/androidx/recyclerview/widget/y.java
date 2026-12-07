package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class y implements a.InterfaceC0024a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f2238a;

    public y(RecyclerView recyclerView) {
        this.f2238a = recyclerView;
    }

    public void a(a.b bVar) {
        int i3 = bVar.f2085a;
        if (i3 == 1) {
            RecyclerView recyclerView = this.f2238a;
            recyclerView.f1905p.e0(recyclerView, bVar.f2086b, bVar.f2088d);
            return;
        }
        if (i3 == 2) {
            RecyclerView recyclerView2 = this.f2238a;
            recyclerView2.f1905p.h0(recyclerView2, bVar.f2086b, bVar.f2088d);
        } else if (i3 == 4) {
            RecyclerView recyclerView3 = this.f2238a;
            recyclerView3.f1905p.i0(recyclerView3, bVar.f2086b, bVar.f2088d, bVar.f2087c);
        } else {
            if (i3 != 8) {
                return;
            }
            RecyclerView recyclerView4 = this.f2238a;
            recyclerView4.f1905p.g0(recyclerView4, bVar.f2086b, bVar.f2088d, 1);
        }
    }

    public RecyclerView.b0 b(int i3) {
        RecyclerView recyclerView = this.f2238a;
        int iH = recyclerView.f1889h.h();
        RecyclerView.b0 b0Var = null;
        for (int i4 = 0; i4 < iH; i4++) {
            RecyclerView.b0 b0VarK = RecyclerView.K(recyclerView.f1889h.g(i4));
            if (b0VarK != null && !b0VarK.m() && b0VarK.f1939f == i3) {
                if (!recyclerView.f1889h.k(b0VarK.f1937d)) {
                    b0Var = b0VarK;
                    break;
                }
                b0Var = b0VarK;
            }
        }
        if (b0Var == null || this.f2238a.f1889h.k(b0Var.f1937d)) {
            return null;
        }
        return b0Var;
    }

    public void c(int i3, int i4, Object obj) {
        int i5;
        int i6;
        RecyclerView recyclerView = this.f2238a;
        int iH = recyclerView.f1889h.h();
        int i7 = i4 + i3;
        for (int i8 = 0; i8 < iH; i8++) {
            View viewG = recyclerView.f1889h.g(i8);
            RecyclerView.b0 b0VarK = RecyclerView.K(viewG);
            if (b0VarK != null && !b0VarK.u() && (i6 = b0VarK.f1939f) >= i3 && i6 < i7) {
                b0VarK.b(2);
                b0VarK.a(obj);
                ((RecyclerView.n) viewG.getLayoutParams()).f1990c = true;
            }
        }
        RecyclerView.t tVar = recyclerView.f1883e;
        int size = tVar.f2000c.size();
        while (true) {
            size--;
            if (size < 0) {
                this.f2238a.f1902n0 = true;
                return;
            }
            RecyclerView.b0 b0Var = tVar.f2000c.get(size);
            if (b0Var != null && (i5 = b0Var.f1939f) >= i3 && i5 < i7) {
                b0Var.b(2);
                tVar.f(size);
            }
        }
    }

    public void d(int i3, int i4) {
        RecyclerView recyclerView = this.f2238a;
        int iH = recyclerView.f1889h.h();
        for (int i5 = 0; i5 < iH; i5++) {
            RecyclerView.b0 b0VarK = RecyclerView.K(recyclerView.f1889h.g(i5));
            if (b0VarK != null && !b0VarK.u() && b0VarK.f1939f >= i3) {
                b0VarK.q(i4, false);
                recyclerView.f1894j0.f2028f = true;
            }
        }
        RecyclerView.t tVar = recyclerView.f1883e;
        int size = tVar.f2000c.size();
        for (int i6 = 0; i6 < size; i6++) {
            RecyclerView.b0 b0Var = tVar.f2000c.get(i6);
            if (b0Var != null && b0Var.f1939f >= i3) {
                b0Var.q(i4, true);
            }
        }
        recyclerView.requestLayout();
        this.f2238a.f1900m0 = true;
    }

    public void e(int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        RecyclerView recyclerView = this.f2238a;
        int iH = recyclerView.f1889h.h();
        int i12 = -1;
        if (i3 < i4) {
            i6 = i3;
            i5 = i4;
            i7 = -1;
        } else {
            i5 = i3;
            i6 = i4;
            i7 = 1;
        }
        for (int i13 = 0; i13 < iH; i13++) {
            RecyclerView.b0 b0VarK = RecyclerView.K(recyclerView.f1889h.g(i13));
            if (b0VarK != null && (i11 = b0VarK.f1939f) >= i6 && i11 <= i5) {
                if (i11 == i3) {
                    b0VarK.q(i4 - i3, false);
                } else {
                    b0VarK.q(i7, false);
                }
                recyclerView.f1894j0.f2028f = true;
            }
        }
        RecyclerView.t tVar = recyclerView.f1883e;
        if (i3 < i4) {
            i9 = i3;
            i8 = i4;
        } else {
            i8 = i3;
            i9 = i4;
            i12 = 1;
        }
        int size = tVar.f2000c.size();
        for (int i14 = 0; i14 < size; i14++) {
            RecyclerView.b0 b0Var = tVar.f2000c.get(i14);
            if (b0Var != null && (i10 = b0Var.f1939f) >= i9 && i10 <= i8) {
                if (i10 == i3) {
                    b0Var.q(i4 - i3, false);
                } else {
                    b0Var.q(i12, false);
                }
            }
        }
        recyclerView.requestLayout();
        this.f2238a.f1900m0 = true;
    }
}

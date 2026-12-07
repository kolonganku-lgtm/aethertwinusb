package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class s extends u {
    public s(RecyclerView.m mVar) {
        super(mVar, null);
    }

    @Override // androidx.recyclerview.widget.u
    public int b(View view) {
        return this.f2231a.E(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.n) view.getLayoutParams())).rightMargin;
    }

    @Override // androidx.recyclerview.widget.u
    public int c(View view) {
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        return this.f2231a.D(view) + ((ViewGroup.MarginLayoutParams) nVar).leftMargin + ((ViewGroup.MarginLayoutParams) nVar).rightMargin;
    }

    @Override // androidx.recyclerview.widget.u
    public int d(View view) {
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        return this.f2231a.C(view) + ((ViewGroup.MarginLayoutParams) nVar).topMargin + ((ViewGroup.MarginLayoutParams) nVar).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.u
    public int e(View view) {
        return this.f2231a.B(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.n) view.getLayoutParams())).leftMargin;
    }

    @Override // androidx.recyclerview.widget.u
    public int f() {
        return this.f2231a.f1980n;
    }

    @Override // androidx.recyclerview.widget.u
    public int g() {
        RecyclerView.m mVar = this.f2231a;
        return mVar.f1980n - mVar.N();
    }

    @Override // androidx.recyclerview.widget.u
    public int h() {
        return this.f2231a.N();
    }

    @Override // androidx.recyclerview.widget.u
    public int i() {
        return this.f2231a.f1978l;
    }

    @Override // androidx.recyclerview.widget.u
    public int j() {
        return this.f2231a.f1979m;
    }

    @Override // androidx.recyclerview.widget.u
    public int k() {
        return this.f2231a.M();
    }

    @Override // androidx.recyclerview.widget.u
    public int l() {
        RecyclerView.m mVar = this.f2231a;
        return (mVar.f1980n - mVar.M()) - this.f2231a.N();
    }

    @Override // androidx.recyclerview.widget.u
    public int n(View view) {
        this.f2231a.S(view, true, this.f2233c);
        return this.f2233c.right;
    }

    @Override // androidx.recyclerview.widget.u
    public int o(View view) {
        this.f2231a.S(view, true, this.f2233c);
        return this.f2233c.left;
    }

    @Override // androidx.recyclerview.widget.u
    public void p(int i3) {
        this.f2231a.W(i3);
    }
}

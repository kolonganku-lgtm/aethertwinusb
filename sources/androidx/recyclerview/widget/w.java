package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class w extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u f2235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u f2236d;

    @Override // androidx.recyclerview.widget.c0
    public int[] b(RecyclerView.m mVar, View view) {
        int[] iArr = new int[2];
        if (mVar.e()) {
            iArr[0] = e(view, g(mVar));
        } else {
            iArr[0] = 0;
        }
        if (mVar.f()) {
            iArr[1] = e(view, h(mVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.c0
    public View c(RecyclerView.m mVar) {
        if (mVar.f()) {
            return f(mVar, h(mVar));
        }
        if (mVar.e()) {
            return f(mVar, g(mVar));
        }
        return null;
    }

    public final int e(View view, u uVar) {
        return ((uVar.c(view) / 2) + uVar.e(view)) - ((uVar.l() / 2) + uVar.k());
    }

    public final View f(RecyclerView.m mVar, u uVar) {
        int iX = mVar.x();
        View view = null;
        if (iX == 0) {
            return null;
        }
        int iL = (uVar.l() / 2) + uVar.k();
        int i3 = Integer.MAX_VALUE;
        for (int i4 = 0; i4 < iX; i4++) {
            View viewW = mVar.w(i4);
            int iAbs = Math.abs(((uVar.c(viewW) / 2) + uVar.e(viewW)) - iL);
            if (iAbs < i3) {
                view = viewW;
                i3 = iAbs;
            }
        }
        return view;
    }

    public final u g(RecyclerView.m mVar) {
        u uVar = this.f2236d;
        if (uVar == null || uVar.f2231a != mVar) {
            this.f2236d = new s(mVar);
        }
        return this.f2236d;
    }

    public final u h(RecyclerView.m mVar) {
        u uVar = this.f2235c;
        if (uVar == null || uVar.f2231a != mVar) {
            this.f2235c = new t(mVar);
        }
        return this.f2235c;
    }
}

package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class l implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f2899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f2900e;

    public l(g gVar, v vVar) {
        this.f2900e = gVar;
        this.f2899d = vVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iV0 = this.f2900e.s0().V0() + 1;
        if (iV0 < this.f2900e.f2887f0.getAdapter().c()) {
            this.f2900e.u0(this.f2899d.n(iV0));
        }
    }
}

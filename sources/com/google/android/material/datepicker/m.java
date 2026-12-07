package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class m implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f2901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f2902e;

    public m(g gVar, v vVar) {
        this.f2902e = gVar;
        this.f2901d = vVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iX0 = this.f2902e.s0().X0() - 1;
        if (iX0 >= 0) {
            this.f2902e.u0(this.f2901d.n(iX0));
        }
    }
}

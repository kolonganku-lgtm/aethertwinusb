package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class p implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f2919d;

    public p(o oVar) {
        this.f2919d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        o oVar = this.f2919d;
        oVar.D0.setEnabled(oVar.f2908s0.b());
        this.f2919d.B0.toggle();
        o oVar2 = this.f2919d;
        oVar2.A0(oVar2.B0);
        this.f2919d.y0();
    }
}

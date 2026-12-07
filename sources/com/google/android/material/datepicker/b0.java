package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class b0 implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f2866e;

    public b0(c0 c0Var, int i3) {
        this.f2866e = c0Var;
        this.f2865d = i3;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        s sVarK = s.k(this.f2865d, this.f2866e.f2875c.f2883b0.f2923e);
        a aVar = this.f2866e.f2875c.f2882a0;
        if (sVarK.compareTo(aVar.f2846d) < 0) {
            sVarK = aVar.f2846d;
        } else if (sVarK.compareTo(aVar.f2847e) > 0) {
            sVarK = aVar.f2847e;
        }
        this.f2866e.f2875c.u0(sVarK);
        this.f2866e.f2875c.v0(1);
    }
}

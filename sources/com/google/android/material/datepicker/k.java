package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class k implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f2898d;

    public k(g gVar) {
        this.f2898d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        g gVar = this.f2898d;
        int i3 = gVar.f2884c0;
        if (i3 == 2) {
            gVar.v0(1);
        } else if (i3 == 1) {
            gVar.v0(2);
        }
    }
}

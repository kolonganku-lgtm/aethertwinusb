package com.google.android.material.datepicker;

import android.view.View;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class i extends i0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f2894d;

    public i(g gVar) {
        this.f2894d = gVar;
    }

    @Override // i0.a
    public void d(View view, j0.b bVar) {
        this.f4033a.onInitializeAccessibilityNodeInfo(view, bVar.f4163a);
        bVar.f4163a.setHintText(this.f2894d.f2889h0.getVisibility() == 0 ? this.f2894d.D(R.string.mtrl_picker_toggle_to_year_selection) : this.f2894d.D(R.string.mtrl_picker_toggle_to_day_selection));
    }
}

package com.google.android.material.timepicker;

import android.view.View;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class b extends i0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f3247d;

    public b(ClockFaceView clockFaceView) {
        this.f3247d = clockFaceView;
    }

    @Override // i0.a
    public void d(View view, j0.b bVar) {
        this.f4033a.onInitializeAccessibilityNodeInfo(view, bVar.f4163a);
        int iIntValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (iIntValue > 0) {
            bVar.f4163a.setTraversalAfter(this.f3247d.B.get(iIntValue - 1));
        }
        bVar.n(j0.b.c.a(0, 1, iIntValue, 1, false, view.isSelected()));
    }
}

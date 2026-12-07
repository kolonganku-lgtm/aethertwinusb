package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public class a implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f3246d;

    public a(ClockFaceView clockFaceView) {
        this.f3246d = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        if (!this.f3246d.isShown()) {
            return true;
        }
        this.f3246d.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = this.f3246d.getHeight() / 2;
        ClockFaceView clockFaceView = this.f3246d;
        int i3 = (height - clockFaceView.f3222y.f3230i) - clockFaceView.F;
        if (i3 != clockFaceView.f3249w) {
            clockFaceView.f3249w = i3;
            clockFaceView.s();
            ClockHandView clockHandView = clockFaceView.f3222y;
            clockHandView.f3238q = clockFaceView.f3249w;
            clockHandView.invalidate();
        }
        return true;
    }
}

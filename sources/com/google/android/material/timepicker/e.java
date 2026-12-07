package com.google.android.material.timepicker;

import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class e extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TimePickerView f3253a;

    public e(TimePickerView timePickerView) {
        this.f3253a = timePickerView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        boolean zOnDoubleTap = super.onDoubleTap(motionEvent);
        TimePickerView timePickerView = this.f3253a;
        int i3 = TimePickerView.f3240z;
        Objects.requireNonNull(timePickerView);
        return zOnDoubleTap;
    }
}

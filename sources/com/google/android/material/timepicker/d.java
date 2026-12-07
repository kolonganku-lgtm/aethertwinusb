package com.google.android.material.timepicker;

import com.google.android.material.button.MaterialButtonToggleGroup;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class d implements MaterialButtonToggleGroup.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TimePickerView f3252a;

    public d(TimePickerView timePickerView) {
        this.f3252a = timePickerView;
    }

    @Override // com.google.android.material.button.MaterialButtonToggleGroup.e
    public void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i3, boolean z3) {
        TimePickerView timePickerView = this.f3252a;
        int i4 = TimePickerView.f3240z;
        Objects.requireNonNull(timePickerView);
    }
}

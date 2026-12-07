package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import i0.o;
import i0.r;
import java.util.Objects;
import java.util.WeakHashMap;
import xyz.aethersx2.android.FileHelper;
import xyz.aethersx2.android.MemoryCardInfo;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
class TimePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f3240z = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Chip f3241v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Chip f3242w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final MaterialButtonToggleGroup f3243x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final View.OnClickListener f3244y;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TimePickerView timePickerView = TimePickerView.this;
            int i3 = TimePickerView.f3240z;
            Objects.requireNonNull(timePickerView);
        }
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        a aVar = new a();
        this.f3244y = aVar;
        LayoutInflater.from(context).inflate(R.layout.material_timepicker, this);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R.id.material_clock_period_toggle);
        this.f3243x = materialButtonToggleGroup;
        materialButtonToggleGroup.f2770g.add(new d(this));
        Chip chip = (Chip) findViewById(R.id.material_minute_tv);
        this.f3241v = chip;
        Chip chip2 = (Chip) findViewById(R.id.material_hour_tv);
        this.f3242w = chip2;
        f fVar = new f(this, new GestureDetector(getContext(), new e(this)));
        chip.setOnTouchListener(fVar);
        chip2.setOnTouchListener(fVar);
        chip.setTag(R.id.selection_type, 12);
        chip2.setTag(R.id.selection_type, 10);
        chip.setOnClickListener(aVar);
        chip2.setOnClickListener(aVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        s();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        if (view == this && i3 == 0) {
            s();
        }
    }

    public final void s() {
        androidx.constraintlayout.widget.b.a aVar;
        if (this.f3243x.getVisibility() == 0) {
            androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
            bVar.c(this);
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            char c4 = getLayoutDirection() == 0 ? (char) 2 : (char) 1;
            if (bVar.f978c.containsKey(Integer.valueOf(R.id.material_clock_display)) && (aVar = bVar.f978c.get(Integer.valueOf(R.id.material_clock_display))) != null) {
                switch (c4) {
                    case 1:
                        androidx.constraintlayout.widget.b.C0012b c0012b = aVar.f982d;
                        c0012b.f1015i = -1;
                        c0012b.f1013h = -1;
                        c0012b.F = -1;
                        c0012b.M = Integer.MIN_VALUE;
                        break;
                    case 2:
                        androidx.constraintlayout.widget.b.C0012b c0012b2 = aVar.f982d;
                        c0012b2.f1019k = -1;
                        c0012b2.f1017j = -1;
                        c0012b2.G = -1;
                        c0012b2.O = Integer.MIN_VALUE;
                        break;
                    case 3:
                        androidx.constraintlayout.widget.b.C0012b c0012b3 = aVar.f982d;
                        c0012b3.f1023m = -1;
                        c0012b3.f1021l = -1;
                        c0012b3.H = 0;
                        c0012b3.N = Integer.MIN_VALUE;
                        break;
                    case 4:
                        androidx.constraintlayout.widget.b.C0012b c0012b4 = aVar.f982d;
                        c0012b4.f1025n = -1;
                        c0012b4.f1027o = -1;
                        c0012b4.I = 0;
                        c0012b4.P = Integer.MIN_VALUE;
                        break;
                    case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                        androidx.constraintlayout.widget.b.C0012b c0012b5 = aVar.f982d;
                        c0012b5.f1029p = -1;
                        c0012b5.f1030q = -1;
                        c0012b5.f1031r = -1;
                        c0012b5.L = 0;
                        c0012b5.S = Integer.MIN_VALUE;
                        break;
                    case 6:
                        androidx.constraintlayout.widget.b.C0012b c0012b6 = aVar.f982d;
                        c0012b6.f1032s = -1;
                        c0012b6.f1033t = -1;
                        c0012b6.K = 0;
                        c0012b6.R = Integer.MIN_VALUE;
                        break;
                    case 7:
                        androidx.constraintlayout.widget.b.C0012b c0012b7 = aVar.f982d;
                        c0012b7.f1034u = -1;
                        c0012b7.f1035v = -1;
                        c0012b7.J = 0;
                        c0012b7.Q = Integer.MIN_VALUE;
                        break;
                    case FileHelper.FILESYSTEM_FIND_FOLDERS /* 8 */:
                        androidx.constraintlayout.widget.b.C0012b c0012b8 = aVar.f982d;
                        c0012b8.B = -1.0f;
                        c0012b8.A = -1;
                        c0012b8.f1039z = -1;
                        break;
                    default:
                        throw new IllegalArgumentException("unknown constraint");
                }
            }
            bVar.b(this, true);
            setConstraintSet(null);
            requestLayout();
        }
    }
}

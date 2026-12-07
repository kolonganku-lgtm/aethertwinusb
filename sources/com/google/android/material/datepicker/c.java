package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f2872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f2873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f2874h;

    public c(LinearLayout linearLayout, Button button, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4, RadioButton radioButton5, EditText editText) {
        this.f2867a = linearLayout;
        this.f2868b = button;
        this.f2869c = radioButton;
        this.f2870d = radioButton2;
        this.f2871e = radioButton3;
        this.f2872f = radioButton4;
        this.f2873g = radioButton5;
        this.f2874h = editText;
    }

    public c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(d2.b.c(context, R.attr.materialCalendarStyle, g.class.getCanonicalName()), h1.a.f3948s);
        this.f2867a = b.a(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        this.f2873g = b.a(context, typedArrayObtainStyledAttributes.getResourceId(1, 0));
        this.f2868b = b.a(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        this.f2869c = b.a(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        ColorStateList colorStateListA = d2.c.a(context, typedArrayObtainStyledAttributes, 6);
        this.f2870d = b.a(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        this.f2871e = b.a(context, typedArrayObtainStyledAttributes.getResourceId(7, 0));
        this.f2872f = b.a(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        Paint paint = new Paint();
        this.f2874h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}

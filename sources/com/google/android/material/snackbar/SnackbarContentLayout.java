package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import h1.a;
import i0.o;
import i0.r;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f3038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Button f3039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3041g;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.F);
        this.f3040f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f3041g = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean a(int i3, int i4, int i5) {
        boolean z3;
        if (i3 != getOrientation()) {
            setOrientation(i3);
            z3 = true;
        } else {
            z3 = false;
        }
        if (this.f3038d.getPaddingTop() == i4 && this.f3038d.getPaddingBottom() == i5) {
            return z3;
        }
        TextView textView = this.f3038d;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        if (textView.isPaddingRelative()) {
            textView.setPaddingRelative(textView.getPaddingStart(), i4, textView.getPaddingEnd(), i5);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i4, textView.getPaddingRight(), i5);
        return true;
    }

    public Button getActionView() {
        return this.f3039e;
    }

    public TextView getMessageView() {
        return this.f3038d;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f3038d = (TextView) findViewById(R.id.snackbar_text);
        this.f3039e = (Button) findViewById(R.id.snackbar_action);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (this.f3040f > 0) {
            int measuredWidth = getMeasuredWidth();
            int i5 = this.f3040f;
            if (measuredWidth > i5) {
                i3 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
                super.onMeasure(i3, i4);
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical);
        boolean z3 = false;
        boolean z4 = this.f3038d.getLayout().getLineCount() > 1;
        if (!z4 || this.f3041g <= 0 || this.f3039e.getMeasuredWidth() <= this.f3041g) {
            if (!z4) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (a(0, dimensionPixelSize, dimensionPixelSize)) {
                z3 = true;
            }
        } else if (a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            z3 = true;
        }
        if (z3) {
            super.onMeasure(i3, i4);
        }
    }

    public void setMaxInlineActionWidth(int i3) {
        this.f3041g = i3;
    }
}

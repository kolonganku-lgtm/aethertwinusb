package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.widget.TextView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f2859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f2860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f2861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ColorStateList f2862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g2.i f2864f;

    public b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i3, g2.i iVar, Rect rect) {
        d.a.b(rect.left);
        d.a.b(rect.top);
        d.a.b(rect.right);
        d.a.b(rect.bottom);
        this.f2859a = rect;
        this.f2860b = colorStateList2;
        this.f2861c = colorStateList;
        this.f2862d = colorStateList3;
        this.f2863e = i3;
        this.f2864f = iVar;
    }

    public static b a(Context context, int i3) {
        if (!(i3 != 0)) {
            throw new IllegalArgumentException("Cannot create a CalendarItemStyle with a styleResId of 0");
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, h1.a.f3949t);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList colorStateListA = d2.c.a(context, typedArrayObtainStyledAttributes, 4);
        ColorStateList colorStateListA2 = d2.c.a(context, typedArrayObtainStyledAttributes, 9);
        ColorStateList colorStateListA3 = d2.c.a(context, typedArrayObtainStyledAttributes, 7);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        g2.i iVarA = g2.i.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0), new g2.a(0)).a();
        typedArrayObtainStyledAttributes.recycle();
        return new b(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, iVarA, rect);
    }

    public void b(TextView textView) {
        g2.f fVar = new g2.f();
        g2.f fVar2 = new g2.f();
        fVar.setShapeAppearanceModel(this.f2864f);
        fVar2.setShapeAppearanceModel(this.f2864f);
        fVar.p(this.f2861c);
        fVar.s(this.f2863e, this.f2862d);
        textView.setTextColor(this.f2860b);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f2860b.withAlpha(30), fVar, fVar2);
        Rect rect = this.f2859a;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        textView.setBackground(insetDrawable);
    }
}

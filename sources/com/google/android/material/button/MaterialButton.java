package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.f;
import g2.i;
import g2.m;
import i0.o;
import i0.r;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import z1.p;
import z1.q;
import z1.t;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends f implements Checkable, m {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f2750s = {R.attr.state_checkable};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int[] f2751t = {R.attr.state_checked};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o1.a f2752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashSet<a> f2753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f2754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f2755i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f2756j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f2757k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2758l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2759m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2760n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2761o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2762p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2763q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2764r;

    public interface a {
        void a(MaterialButton materialButton, boolean z3);
    }

    public interface b {
    }

    public static class c extends n0.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f2765f;

        public static class a implements Parcelable.ClassLoaderCreator<c> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new c[i3];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // n0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f4394d, i3);
            parcel.writeInt(this.f2765f ? 1 : 0);
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                c.class.getClassLoader();
            }
            this.f2765f = parcel.readInt() == 1;
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        super(l2.a.a(context, attributeSet, xyz.aethersx2.custom.R.attr.materialButtonStyle, xyz.aethersx2.custom.R.style.Widget_MaterialComponents_Button), attributeSet, xyz.aethersx2.custom.R.attr.materialButtonStyle);
        this.f2753g = new LinkedHashSet<>();
        this.f2762p = false;
        this.f2763q = false;
        Context context2 = getContext();
        TypedArray typedArrayD = p.d(context2, attributeSet, h1.a.f3946q, xyz.aethersx2.custom.R.attr.materialButtonStyle, xyz.aethersx2.custom.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.f2761o = typedArrayD.getDimensionPixelSize(12, 0);
        this.f2755i = t.c(typedArrayD.getInt(15, -1), PorterDuff.Mode.SRC_IN);
        this.f2756j = d2.c.a(getContext(), typedArrayD, 14);
        this.f2757k = d2.c.d(getContext(), typedArrayD, 10);
        this.f2764r = typedArrayD.getInteger(11, 1);
        this.f2758l = typedArrayD.getDimensionPixelSize(13, 0);
        o1.a aVar = new o1.a(this, i.b(context2, attributeSet, xyz.aethersx2.custom.R.attr.materialButtonStyle, xyz.aethersx2.custom.R.style.Widget_MaterialComponents_Button, new g2.a(0)).a());
        this.f2752f = aVar;
        aVar.f4502c = typedArrayD.getDimensionPixelOffset(1, 0);
        aVar.f4503d = typedArrayD.getDimensionPixelOffset(2, 0);
        aVar.f4504e = typedArrayD.getDimensionPixelOffset(3, 0);
        aVar.f4505f = typedArrayD.getDimensionPixelOffset(4, 0);
        if (typedArrayD.hasValue(8)) {
            int dimensionPixelSize = typedArrayD.getDimensionPixelSize(8, -1);
            aVar.f4506g = dimensionPixelSize;
            aVar.e(aVar.f4501b.e(dimensionPixelSize));
            aVar.f4515p = true;
        }
        aVar.f4507h = typedArrayD.getDimensionPixelSize(20, 0);
        aVar.f4508i = t.c(typedArrayD.getInt(7, -1), PorterDuff.Mode.SRC_IN);
        aVar.f4509j = d2.c.a(getContext(), typedArrayD, 6);
        aVar.f4510k = d2.c.a(getContext(), typedArrayD, 19);
        aVar.f4511l = d2.c.a(getContext(), typedArrayD, 16);
        aVar.f4516q = typedArrayD.getBoolean(5, false);
        aVar.f4518s = typedArrayD.getDimensionPixelSize(9, 0);
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayD.hasValue(0)) {
            aVar.f4514o = true;
            setSupportBackgroundTintList(aVar.f4509j);
            setSupportBackgroundTintMode(aVar.f4508i);
        } else {
            aVar.g();
        }
        setPaddingRelative(paddingStart + aVar.f4502c, paddingTop + aVar.f4504e, paddingEnd + aVar.f4503d, paddingBottom + aVar.f4505f);
        typedArrayD.recycle();
        setCompoundDrawablePadding(this.f2761o);
        g(this.f2757k != null);
    }

    private String getA11yClassName() {
        return (a() ? CompoundButton.class : Button.class).getName();
    }

    private int getTextHeight() {
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextWidth() {
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        return Math.min((int) paint.measureText(string), getLayout().getEllipsizedWidth());
    }

    public boolean a() {
        o1.a aVar = this.f2752f;
        return aVar != null && aVar.f4516q;
    }

    public final boolean b() {
        int i3 = this.f2764r;
        return i3 == 3 || i3 == 4;
    }

    public final boolean c() {
        int i3 = this.f2764r;
        return i3 == 1 || i3 == 2;
    }

    public final boolean d() {
        int i3 = this.f2764r;
        return i3 == 16 || i3 == 32;
    }

    public final boolean e() {
        o1.a aVar = this.f2752f;
        return (aVar == null || aVar.f4514o) ? false : true;
    }

    public final void f() {
        if (c()) {
            setCompoundDrawablesRelative(this.f2757k, null, null, null);
        } else if (b()) {
            setCompoundDrawablesRelative(null, null, this.f2757k, null);
        } else if (d()) {
            setCompoundDrawablesRelative(null, this.f2757k, null, null);
        }
    }

    public final void g(boolean z3) {
        Drawable drawable = this.f2757k;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f2757k = drawableMutate;
            drawableMutate.setTintList(this.f2756j);
            PorterDuff.Mode mode = this.f2755i;
            if (mode != null) {
                this.f2757k.setTintMode(mode);
            }
            int intrinsicWidth = this.f2758l;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f2757k.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f2758l;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f2757k.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f2757k;
            int i3 = this.f2759m;
            int i4 = this.f2760n;
            drawable2.setBounds(i3, i4, intrinsicWidth + i3, intrinsicHeight + i4);
        }
        if (z3) {
            f();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        boolean z4 = false;
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        if ((c() && drawable3 != this.f2757k) || ((b() && drawable5 != this.f2757k) || (d() && drawable4 != this.f2757k))) {
            z4 = true;
        }
        if (z4) {
            f();
        }
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (e()) {
            return this.f2752f.f4506g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f2757k;
    }

    public int getIconGravity() {
        return this.f2764r;
    }

    public int getIconPadding() {
        return this.f2761o;
    }

    public int getIconSize() {
        return this.f2758l;
    }

    public ColorStateList getIconTint() {
        return this.f2756j;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f2755i;
    }

    public int getInsetBottom() {
        return this.f2752f.f4505f;
    }

    public int getInsetTop() {
        return this.f2752f.f4504e;
    }

    public ColorStateList getRippleColor() {
        if (e()) {
            return this.f2752f.f4511l;
        }
        return null;
    }

    public i getShapeAppearanceModel() {
        if (e()) {
            return this.f2752f.f4501b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (e()) {
            return this.f2752f.f4510k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (e()) {
            return this.f2752f.f4507h;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.f
    public ColorStateList getSupportBackgroundTintList() {
        return e() ? this.f2752f.f4509j : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.f
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return e() ? this.f2752f.f4508i : super.getSupportBackgroundTintMode();
    }

    public final void h(int i3, int i4) {
        if (this.f2757k == null || getLayout() == null) {
            return;
        }
        if (!c() && !b()) {
            if (d()) {
                this.f2759m = 0;
                if (this.f2764r == 16) {
                    this.f2760n = 0;
                    g(false);
                    return;
                }
                int intrinsicHeight = this.f2758l;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f2757k.getIntrinsicHeight();
                }
                int textHeight = (((((i4 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f2761o) - getPaddingBottom()) / 2;
                if (this.f2760n != textHeight) {
                    this.f2760n = textHeight;
                    g(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f2760n = 0;
        int i5 = this.f2764r;
        if (i5 == 1 || i5 == 3) {
            this.f2759m = 0;
            g(false);
            return;
        }
        int intrinsicWidth = this.f2758l;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f2757k.getIntrinsicWidth();
        }
        int textWidth = i3 - getTextWidth();
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        int paddingEnd = ((((textWidth - getPaddingEnd()) - intrinsicWidth) - this.f2761o) - getPaddingStart()) / 2;
        if ((getLayoutDirection() == 1) != (this.f2764r == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.f2759m != paddingEnd) {
            this.f2759m = paddingEnd;
            g(false);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f2762p;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (e()) {
            q.q(this, this.f2752f.b());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 2);
        if (a()) {
            Button.mergeDrawableStates(iArrOnCreateDrawableState, f2750s);
        }
        if (isChecked()) {
            Button.mergeDrawableStates(iArrOnCreateDrawableState, f2751t);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.f, android.widget.TextView, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        super.onLayout(z3, i3, i4, i5, i6);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.f4394d);
        setChecked(cVar.f2765f);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f2765f = this.f2762p;
        return cVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        h(i3, i4);
    }

    @Override // androidx.appcompat.widget.f, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        super.onTextChanged(charSequence, i3, i4, i5);
        h(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        if (!e()) {
            super.setBackgroundColor(i3);
            return;
        }
        o1.a aVar = this.f2752f;
        if (aVar.b() != null) {
            aVar.b().setTint(i3);
        }
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!e()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        o1.a aVar = this.f2752f;
        aVar.f4514o = true;
        aVar.f4500a.setSupportBackgroundTintList(aVar.f4509j);
        aVar.f4500a.setSupportBackgroundTintMode(aVar.f4508i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void setBackgroundResource(int i3) {
        setBackgroundDrawable(i3 != 0 ? f.a.a(getContext(), i3) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z3) {
        if (e()) {
            this.f2752f.f4516q = z3;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z3) {
        if (a() && isEnabled() && this.f2762p != z3) {
            this.f2762p = z3;
            refreshDrawableState();
            if (this.f2763q) {
                return;
            }
            this.f2763q = true;
            Iterator<a> it = this.f2753g.iterator();
            while (it.hasNext()) {
                it.next().a(this, this.f2762p);
            }
            this.f2763q = false;
        }
    }

    public void setCornerRadius(int i3) {
        if (e()) {
            o1.a aVar = this.f2752f;
            if (aVar.f4515p && aVar.f4506g == i3) {
                return;
            }
            aVar.f4506g = i3;
            aVar.f4515p = true;
            aVar.e(aVar.f4501b.e(i3));
        }
    }

    public void setCornerRadiusResource(int i3) {
        if (e()) {
            setCornerRadius(getResources().getDimensionPixelSize(i3));
        }
    }

    @Override // android.view.View
    public void setElevation(float f4) {
        super.setElevation(f4);
        if (e()) {
            g2.f fVarB = this.f2752f.b();
            g2.f.b bVar = fVarB.f3819d;
            if (bVar.f3856o != f4) {
                bVar.f3856o = f4;
                fVarB.w();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f2757k != drawable) {
            this.f2757k = drawable;
            g(true);
            h(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i3) {
        if (this.f2764r != i3) {
            this.f2764r = i3;
            h(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i3) {
        if (this.f2761o != i3) {
            this.f2761o = i3;
            setCompoundDrawablePadding(i3);
        }
    }

    public void setIconResource(int i3) {
        setIcon(i3 != 0 ? f.a.a(getContext(), i3) : null);
    }

    public void setIconSize(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f2758l != i3) {
            this.f2758l = i3;
            g(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f2756j != colorStateList) {
            this.f2756j = colorStateList;
            g(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f2755i != mode) {
            this.f2755i = mode;
            g(false);
        }
    }

    public void setIconTintResource(int i3) {
        Context context = getContext();
        ThreadLocal<TypedValue> threadLocal = f.a.f3719a;
        setIconTint(context.getColorStateList(i3));
    }

    public void setInsetBottom(int i3) {
        o1.a aVar = this.f2752f;
        aVar.f(aVar.f4504e, i3);
    }

    public void setInsetTop(int i3) {
        o1.a aVar = this.f2752f;
        aVar.f(i3, aVar.f4505f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(b bVar) {
        this.f2754h = bVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z3) {
        b bVar = this.f2754h;
        if (bVar != null) {
            MaterialButtonToggleGroup.this.invalidate();
        }
        super.setPressed(z3);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (e()) {
            o1.a aVar = this.f2752f;
            if (aVar.f4511l != colorStateList) {
                aVar.f4511l = colorStateList;
                if (aVar.f4500a.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) aVar.f4500a.getBackground()).setColor(e2.a.b(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i3) {
        if (e()) {
            Context context = getContext();
            ThreadLocal<TypedValue> threadLocal = f.a.f3719a;
            setRippleColor(context.getColorStateList(i3));
        }
    }

    @Override // g2.m
    public void setShapeAppearanceModel(i iVar) {
        if (!e()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f2752f.e(iVar);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z3) {
        if (e()) {
            o1.a aVar = this.f2752f;
            aVar.f4513n = z3;
            aVar.h();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (e()) {
            o1.a aVar = this.f2752f;
            if (aVar.f4510k != colorStateList) {
                aVar.f4510k = colorStateList;
                aVar.h();
            }
        }
    }

    public void setStrokeColorResource(int i3) {
        if (e()) {
            Context context = getContext();
            ThreadLocal<TypedValue> threadLocal = f.a.f3719a;
            setStrokeColor(context.getColorStateList(i3));
        }
    }

    public void setStrokeWidth(int i3) {
        if (e()) {
            o1.a aVar = this.f2752f;
            if (aVar.f4507h != i3) {
                aVar.f4507h = i3;
                aVar.h();
            }
        }
    }

    public void setStrokeWidthResource(int i3) {
        if (e()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i3));
        }
    }

    @Override // androidx.appcompat.widget.f
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!e()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        o1.a aVar = this.f2752f;
        if (aVar.f4509j != colorStateList) {
            aVar.f4509j = colorStateList;
            if (aVar.b() != null) {
                aVar.b().setTintList(aVar.f4509j);
            }
        }
    }

    @Override // androidx.appcompat.widget.f
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!e()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        o1.a aVar = this.f2752f;
        if (aVar.f4508i != mode) {
            aVar.f4508i = mode;
            if (aVar.b() == null || aVar.f4508i == null) {
                return;
            }
            aVar.b().setTintMode(aVar.f4508i);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f2762p);
    }
}

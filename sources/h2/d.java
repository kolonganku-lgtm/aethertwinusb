package h2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import i0.o;
import i0.r;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;
import z1.t;

/* JADX INFO: loaded from: classes.dex */
public class d extends FrameLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final View.OnTouchListener f3956k = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f3957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f3958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f3960g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f3961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorStateList f3962i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public PorterDuff.Mode f3963j;

    public static class a implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    public d(Context context, AttributeSet attributeSet) {
        super(l2.a.a(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, h1.a.F);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            setElevation(dimensionPixelSize);
        }
        this.f3959f = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f3960g = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(d2.c.a(context2, typedArrayObtainStyledAttributes, 4));
        setBackgroundTintMode(t.c(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.f3961h = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(f3956k);
        setFocusable(true);
        if (getBackground() == null) {
            float dimension = getResources().getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(dimension);
            gradientDrawable.setColor(u0.a.e(u0.a.d(this, R.attr.colorSurface), u0.a.d(this, R.attr.colorOnSurface), getBackgroundOverlayColorAlpha()));
            ColorStateList colorStateList = this.f3962i;
            if (colorStateList != null) {
                gradientDrawable.setTintList(colorStateList);
            }
            WeakHashMap<View, r> weakHashMap2 = o.f4062a;
            setBackground(gradientDrawable);
        }
    }

    public float getActionTextColorAlpha() {
        return this.f3961h;
    }

    public int getAnimationMode() {
        return this.f3959f;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f3960g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        b bVar = this.f3958e;
        if (bVar != null) {
            bVar.onViewAttachedToWindow(this);
        }
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b bVar = this.f3958e;
        if (bVar != null) {
            bVar.onViewDetachedFromWindow(this);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        super.onLayout(z3, i3, i4, i5, i6);
        c cVar = this.f3957d;
        if (cVar != null) {
            cVar.a(this, i3, i4, i5, i6);
        }
    }

    public void setAnimationMode(int i3) {
        this.f3959f = i3;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f3962i != null) {
            drawable = drawable.mutate();
            drawable.setTintList(this.f3962i);
            drawable.setTintMode(this.f3963j);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f3962i = colorStateList;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            drawableMutate.setTintList(colorStateList);
            drawableMutate.setTintMode(this.f3963j);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f3963j = mode;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            drawableMutate.setTintMode(mode);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    public void setOnAttachStateChangeListener(b bVar) {
        this.f3958e = bVar;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f3956k);
        super.setOnClickListener(onClickListener);
    }

    public void setOnLayoutChangeListener(c cVar) {
        this.f3957d = cVar;
    }
}

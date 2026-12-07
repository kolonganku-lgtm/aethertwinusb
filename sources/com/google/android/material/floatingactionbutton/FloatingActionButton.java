package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import g2.f;
import g2.i;
import g2.m;
import i0.o;
import i0.r;
import i1.g;
import i1.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import o.h;
import xyz.aethersx2.custom.R;
import z1.p;
import z1.q;
import z1.t;
import z1.u;

/* JADX INFO: loaded from: classes.dex */
public class FloatingActionButton extends u implements x1.a, m, CoordinatorLayout.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f2952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f2953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f2954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f2955h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorStateList f2956i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2957j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2958k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2959l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2960m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2961n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f2962o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f2963p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Rect f2964q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final androidx.appcompat.widget.m f2965r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final x1.b f2966s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public d f2967t;

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static abstract class a {
        public void a(FloatingActionButton floatingActionButton) {
        }

        public void b(FloatingActionButton floatingActionButton) {
        }
    }

    public class b implements f2.b {
        public b() {
        }
    }

    public class c<T extends FloatingActionButton> implements d.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j<T> f2971a;

        public c(j<T> jVar) {
            this.f2971a = jVar;
        }

        @Override // com.google.android.material.floatingactionbutton.d.e
        public void a() {
            this.f2971a.a(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.d.e
        public void b() {
            this.f2971a.b(FloatingActionButton.this);
        }

        public boolean equals(Object obj) {
            return (obj instanceof c) && ((c) obj).f2971a.equals(this.f2971a);
        }

        public int hashCode() {
            return this.f2971a.hashCode();
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        super(l2.a.a(context, attributeSet, R.attr.floatingActionButtonStyle, R.style.Widget_Design_FloatingActionButton), attributeSet, R.attr.floatingActionButtonStyle);
        this.f2963p = new Rect();
        this.f2964q = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayD = p.d(context2, attributeSet, h1.a.f3940k, R.attr.floatingActionButtonStyle, R.style.Widget_Design_FloatingActionButton, new int[0]);
        this.f2952e = d2.c.a(context2, typedArrayD, 1);
        this.f2953f = t.c(typedArrayD.getInt(2, -1), null);
        this.f2956i = d2.c.a(context2, typedArrayD, 12);
        this.f2958k = typedArrayD.getInt(7, -1);
        this.f2959l = typedArrayD.getDimensionPixelSize(6, 0);
        this.f2957j = typedArrayD.getDimensionPixelSize(3, 0);
        float dimension = typedArrayD.getDimension(4, 0.0f);
        float dimension2 = typedArrayD.getDimension(9, 0.0f);
        float dimension3 = typedArrayD.getDimension(11, 0.0f);
        this.f2962o = typedArrayD.getBoolean(16, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.mtrl_fab_min_touch_target);
        this.f2961n = typedArrayD.getDimensionPixelSize(10, 0);
        g gVarA = g.a(context2, typedArrayD, 15);
        g gVarA2 = g.a(context2, typedArrayD, 8);
        i iVarA = i.b(context2, attributeSet, R.attr.floatingActionButtonStyle, R.style.Widget_Design_FloatingActionButton, i.f3865m).a();
        boolean z3 = typedArrayD.getBoolean(5, false);
        setEnabled(typedArrayD.getBoolean(0, true));
        typedArrayD.recycle();
        androidx.appcompat.widget.m mVar = new androidx.appcompat.widget.m(this);
        this.f2965r = mVar;
        mVar.b(attributeSet, R.attr.floatingActionButtonStyle);
        this.f2966s = new x1.b(this);
        getImpl().q(iVarA);
        getImpl().f(this.f2952e, this.f2953f, this.f2956i, this.f2957j);
        getImpl().f2992k = dimensionPixelSize;
        d impl = getImpl();
        if (impl.f2989h != dimension) {
            impl.f2989h = dimension;
            impl.l(dimension, impl.f2990i, impl.f2991j);
        }
        d impl2 = getImpl();
        if (impl2.f2990i != dimension2) {
            impl2.f2990i = dimension2;
            impl2.l(impl2.f2989h, dimension2, impl2.f2991j);
        }
        d impl3 = getImpl();
        if (impl3.f2991j != dimension3) {
            impl3.f2991j = dimension3;
            impl3.l(impl3.f2989h, impl3.f2990i, dimension3);
        }
        d impl4 = getImpl();
        int i3 = this.f2961n;
        if (impl4.f3001t != i3) {
            impl4.f3001t = i3;
            impl4.o(impl4.f3000s);
        }
        getImpl().f2997p = gVarA;
        getImpl().f2998q = gVarA2;
        getImpl().f2987f = z3;
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    private d getImpl() {
        if (this.f2967t == null) {
            this.f2967t = new y1.d(this, new b());
        }
        return this.f2967t;
    }

    public static int n(int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        if (mode == Integer.MIN_VALUE) {
            return Math.min(i3, size);
        }
        if (mode == 0) {
            return i3;
        }
        if (mode == 1073741824) {
            return size;
        }
        throw new IllegalArgumentException();
    }

    @Override // x1.a
    public boolean a() {
        return this.f2966s.f4967b;
    }

    public void d(Animator.AnimatorListener animatorListener) {
        d impl = getImpl();
        if (impl.f3004w == null) {
            impl.f3004w = new ArrayList<>();
        }
        impl.f3004w.add(null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().k(getDrawableState());
    }

    public void e(Animator.AnimatorListener animatorListener) {
        d impl = getImpl();
        if (impl.f3003v == null) {
            impl.f3003v = new ArrayList<>();
        }
        impl.f3003v.add(animatorListener);
    }

    public void f(j<? extends FloatingActionButton> jVar) {
        d impl = getImpl();
        c cVar = new c(null);
        if (impl.f3005x == null) {
            impl.f3005x = new ArrayList<>();
        }
        impl.f3005x.add(cVar);
    }

    @Deprecated
    public boolean g(Rect rect) {
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        if (!isLaidOut()) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        l(rect);
        return true;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f2952e;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f2953f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().d();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f2990i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().f2991j;
    }

    public Drawable getContentBackground() {
        return getImpl().f2986e;
    }

    public int getCustomSize() {
        return this.f2959l;
    }

    public int getExpandedComponentIdHint() {
        return this.f2966s.f4968c;
    }

    public g getHideMotionSpec() {
        return getImpl().f2998q;
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f2956i;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f2956i;
    }

    public i getShapeAppearanceModel() {
        i iVar = getImpl().f2982a;
        Objects.requireNonNull(iVar);
        return iVar;
    }

    public g getShowMotionSpec() {
        return getImpl().f2997p;
    }

    public int getSize() {
        return this.f2958k;
    }

    public int getSizeDimension() {
        return h(this.f2958k);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f2954g;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f2955h;
    }

    public boolean getUseCompatPadding() {
        return this.f2962o;
    }

    public final int h(int i3) {
        int i4 = this.f2959l;
        if (i4 != 0) {
            return i4;
        }
        Resources resources = getResources();
        if (i3 != -1) {
            return i3 != 1 ? resources.getDimensionPixelSize(R.dimen.design_fab_size_normal) : resources.getDimensionPixelSize(R.dimen.design_fab_size_mini);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? h(1) : h(0);
    }

    public void i(a aVar, boolean z3) {
        d impl = getImpl();
        com.google.android.material.floatingactionbutton.a aVar2 = aVar == null ? null : new com.google.android.material.floatingactionbutton.a(this, aVar);
        if (impl.g()) {
            return;
        }
        Animator animator = impl.f2996o;
        if (animator != null) {
            animator.cancel();
        }
        if (!impl.s()) {
            impl.f3006y.b(z3 ? 8 : 4, z3);
            if (aVar2 != null) {
                aVar2.f2973a.a(aVar2.f2974b);
                return;
            }
            return;
        }
        g gVar = impl.f2998q;
        if (gVar == null) {
            if (impl.f2995n == null) {
                impl.f2995n = g.b(impl.f3006y.getContext(), R.animator.design_fab_hide_motion_spec);
            }
            gVar = impl.f2995n;
            Objects.requireNonNull(gVar);
        }
        AnimatorSet animatorSetB = impl.b(gVar, 0.0f, 0.0f, 0.0f);
        animatorSetB.addListener(new com.google.android.material.floatingactionbutton.b(impl, z3, aVar2));
        ArrayList<Animator.AnimatorListener> arrayList = impl.f3004w;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetB.addListener(it.next());
            }
        }
        animatorSetB.start();
    }

    public boolean j() {
        return getImpl().g();
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().i();
    }

    public boolean k() {
        return getImpl().h();
    }

    public final void l(Rect rect) {
        int i3 = rect.left;
        Rect rect2 = this.f2963p;
        rect.left = i3 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    public final void m() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f2954g;
        if (colorStateList == null) {
            drawable.clearColorFilter();
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f2955h;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(androidx.appcompat.widget.j.c(colorForState, mode));
    }

    public void o(a aVar, boolean z3) {
        d impl = getImpl();
        com.google.android.material.floatingactionbutton.a aVar2 = aVar == null ? null : new com.google.android.material.floatingactionbutton.a(this, aVar);
        if (impl.h()) {
            return;
        }
        Animator animator = impl.f2996o;
        if (animator != null) {
            animator.cancel();
        }
        if (!impl.s()) {
            impl.f3006y.b(0, z3);
            impl.f3006y.setAlpha(1.0f);
            impl.f3006y.setScaleY(1.0f);
            impl.f3006y.setScaleX(1.0f);
            impl.o(1.0f);
            if (aVar2 != null) {
                aVar2.f2973a.b(aVar2.f2974b);
                return;
            }
            return;
        }
        if (impl.f3006y.getVisibility() != 0) {
            impl.f3006y.setAlpha(0.0f);
            impl.f3006y.setScaleY(0.0f);
            impl.f3006y.setScaleX(0.0f);
            impl.o(0.0f);
        }
        g gVar = impl.f2997p;
        if (gVar == null) {
            if (impl.f2994m == null) {
                impl.f2994m = g.b(impl.f3006y.getContext(), R.animator.design_fab_show_motion_spec);
            }
            gVar = impl.f2994m;
            Objects.requireNonNull(gVar);
        }
        AnimatorSet animatorSetB = impl.b(gVar, 1.0f, 1.0f, 1.0f);
        animatorSetB.addListener(new com.google.android.material.floatingactionbutton.c(impl, z3, aVar2));
        ArrayList<Animator.AnimatorListener> arrayList = impl.f3003v;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetB.addListener(it.next());
            }
        }
        animatorSetB.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        d impl = getImpl();
        f fVar = impl.f2983b;
        if (fVar != null) {
            q.q(impl.f3006y, fVar);
        }
        if (!(impl instanceof y1.d)) {
            ViewTreeObserver viewTreeObserver = impl.f3006y.getViewTreeObserver();
            if (impl.E == null) {
                impl.E = new y1.c(impl);
            }
            viewTreeObserver.addOnPreDrawListener(impl.E);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d impl = getImpl();
        ViewTreeObserver viewTreeObserver = impl.f3006y.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = impl.E;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            impl.E = null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i3, int i4) {
        int sizeDimension = getSizeDimension();
        this.f2960m = (sizeDimension - this.f2961n) / 2;
        getImpl().v();
        int iMin = Math.min(n(sizeDimension, i3), n(sizeDimension, i4));
        Rect rect = this.f2963p;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof i2.a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i2.a aVar = (i2.a) parcelable;
        super.onRestoreInstanceState(aVar.f4394d);
        x1.b bVar = this.f2966s;
        Bundle orDefault = aVar.f4127f.getOrDefault("expandableWidgetHelper", null);
        Objects.requireNonNull(orDefault);
        Bundle bundle = orDefault;
        Objects.requireNonNull(bVar);
        bVar.f4967b = bundle.getBoolean("expanded", false);
        bVar.f4968c = bundle.getInt("expandedComponentIdHint", 0);
        if (bVar.f4967b) {
            ViewParent parent = bVar.f4966a.getParent();
            if (parent instanceof CoordinatorLayout) {
                ((CoordinatorLayout) parent).c(bVar.f4966a);
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        i2.a aVar = new i2.a(parcelableOnSaveInstanceState);
        h<String, Bundle> hVar = aVar.f4127f;
        x1.b bVar = this.f2966s;
        Objects.requireNonNull(bVar);
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", bVar.f4967b);
        bundle.putInt("expandedComponentIdHint", bVar.f4968c);
        hVar.put("expandableWidgetHelper", bundle);
        return aVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && g(this.f2964q) && !this.f2964q.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f2952e != colorStateList) {
            this.f2952e = colorStateList;
            d impl = getImpl();
            f fVar = impl.f2983b;
            if (fVar != null) {
                fVar.setTintList(colorStateList);
            }
            y1.a aVar = impl.f2985d;
            if (aVar != null) {
                aVar.b(colorStateList);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f2953f != mode) {
            this.f2953f = mode;
            f fVar = getImpl().f2983b;
            if (fVar != null) {
                fVar.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f4) {
        d impl = getImpl();
        if (impl.f2989h != f4) {
            impl.f2989h = f4;
            impl.l(f4, impl.f2990i, impl.f2991j);
        }
    }

    public void setCompatElevationResource(int i3) {
        setCompatElevation(getResources().getDimension(i3));
    }

    public void setCompatHoveredFocusedTranslationZ(float f4) {
        d impl = getImpl();
        if (impl.f2990i != f4) {
            impl.f2990i = f4;
            impl.l(impl.f2989h, f4, impl.f2991j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i3) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i3));
    }

    public void setCompatPressedTranslationZ(float f4) {
        d impl = getImpl();
        if (impl.f2991j != f4) {
            impl.f2991j = f4;
            impl.l(impl.f2989h, impl.f2990i, f4);
        }
    }

    public void setCompatPressedTranslationZResource(int i3) {
        setCompatPressedTranslationZ(getResources().getDimension(i3));
    }

    public void setCustomSize(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i3 != this.f2959l) {
            this.f2959l = i3;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f4) {
        super.setElevation(f4);
        getImpl().w(f4);
    }

    public void setEnsureMinTouchTargetSize(boolean z3) {
        if (z3 != getImpl().f2987f) {
            getImpl().f2987f = z3;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i3) {
        this.f2966s.f4968c = i3;
    }

    public void setHideMotionSpec(g gVar) {
        getImpl().f2998q = gVar;
    }

    public void setHideMotionSpecResource(int i3) {
        setHideMotionSpec(g.b(getContext(), i3));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            d impl = getImpl();
            impl.o(impl.f3000s);
            if (this.f2954g != null) {
                m();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i3) {
        this.f2965r.c(i3);
        m();
    }

    public void setRippleColor(int i3) {
        setRippleColor(ColorStateList.valueOf(i3));
    }

    @Override // android.view.View
    public void setScaleX(float f4) {
        super.setScaleX(f4);
        getImpl().m();
    }

    @Override // android.view.View
    public void setScaleY(float f4) {
        super.setScaleY(f4);
        getImpl().m();
    }

    public void setShadowPaddingEnabled(boolean z3) {
        d impl = getImpl();
        impl.f2988g = z3;
        impl.v();
    }

    @Override // g2.m
    public void setShapeAppearanceModel(i iVar) {
        getImpl().q(iVar);
    }

    public void setShowMotionSpec(g gVar) {
        getImpl().f2997p = gVar;
    }

    public void setShowMotionSpecResource(int i3) {
        setShowMotionSpec(g.b(getContext(), i3));
    }

    public void setSize(int i3) {
        this.f2959l = 0;
        if (i3 != this.f2958k) {
            this.f2958k = i3;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f2954g != colorStateList) {
            this.f2954g = colorStateList;
            m();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f2955h != mode) {
            this.f2955h = mode;
            m();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f4) {
        super.setTranslationX(f4);
        getImpl().n();
    }

    @Override // android.view.View
    public void setTranslationY(float f4) {
        super.setTranslationY(f4);
        getImpl().n();
    }

    @Override // android.view.View
    public void setTranslationZ(float f4) {
        super.setTranslationZ(f4);
        getImpl().n();
    }

    public void setUseCompatPadding(boolean z3) {
        if (this.f2962o != z3) {
            this.f2962o = z3;
            getImpl().j();
        }
    }

    @Override // z1.u, android.widget.ImageView, android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
    }

    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f2968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f2969b;

        public BaseBehavior() {
            this.f2969b = true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean a(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            Rect rect2 = floatingActionButton.f2963p;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void c(CoordinatorLayout.f fVar) {
            if (fVar.f1121h == 0) {
                fVar.f1121h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                t(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.f ? ((CoordinatorLayout.f) layoutParams).f1114a instanceof BottomSheetBehavior : false) {
                    u(view2, floatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean h(CoordinatorLayout coordinatorLayout, View view, int i3) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            List<View> listE = coordinatorLayout.e(floatingActionButton);
            int size = listE.size();
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                View view2 = listE.get(i5);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof CoordinatorLayout.f ? ((CoordinatorLayout.f) layoutParams).f1114a instanceof BottomSheetBehavior : false) && u(view2, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (t(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.s(floatingActionButton, i3);
            Rect rect = floatingActionButton.f2963p;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return true;
            }
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) floatingActionButton.getLayoutParams();
            int i6 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) fVar).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) fVar).leftMargin ? -rect.left : 0;
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) {
                i4 = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) fVar).topMargin) {
                i4 = -rect.top;
            }
            if (i4 != 0) {
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                floatingActionButton.offsetTopAndBottom(i4);
            }
            if (i6 == 0) {
                return true;
            }
            WeakHashMap<View, r> weakHashMap2 = o.f4062a;
            floatingActionButton.offsetLeftAndRight(i6);
            return true;
        }

        public final boolean s(View view, FloatingActionButton floatingActionButton) {
            return this.f2969b && ((CoordinatorLayout.f) floatingActionButton.getLayoutParams()).f1119f == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        public final boolean t(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!s(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f2968a == null) {
                this.f2968a = new Rect();
            }
            Rect rect = this.f2968a;
            z1.d.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.i(null, false);
                return true;
            }
            floatingActionButton.o(null, false);
            return true;
        }

        public final boolean u(View view, FloatingActionButton floatingActionButton) {
            if (!s(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.i(null, false);
                return true;
            }
            floatingActionButton.o(null, false);
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h1.a.f3941l);
            this.f2969b = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f2956i != colorStateList) {
            this.f2956i = colorStateList;
            getImpl().p(this.f2956i);
        }
    }
}

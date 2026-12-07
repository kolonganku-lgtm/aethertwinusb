package com.google.android.material.appbar;

import android.animation.AnimatorInflater;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import g2.f;
import i0.o;
import i0.r;
import i0.v;
import j1.d;
import j1.g;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;
import z1.p;
import z1.q;

/* JADX INFO: loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2647i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public v f2648j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2649k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2650l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2651m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2652n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public WeakReference<View> f2653o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ValueAnimator f2654p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int[] f2655q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Drawable f2656r;

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends d {
        public ScrollingViewBehavior() {
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            CoordinatorLayout.c cVar = ((CoordinatorLayout.f) view2.getLayoutParams()).f1114a;
            if (cVar instanceof BaseBehavior) {
                int bottom = (((view2.getBottom() - view.getTop()) + ((BaseBehavior) cVar).f2657j) + this.f4198e) - v(view2);
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                view.offsetTopAndBottom(bottom);
            }
            if (!(view2 instanceof AppBarLayout)) {
                return false;
            }
            AppBarLayout appBarLayout = (AppBarLayout) view2;
            if (!appBarLayout.f2651m) {
                return false;
            }
            appBarLayout.c(appBarLayout.d(view));
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                o.m(j0.b.a.f4169h.a(), coordinatorLayout);
                o.i(coordinatorLayout, 0);
                o.m(j0.b.a.f4170i.a(), coordinatorLayout);
                o.i(coordinatorLayout, 0);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean m(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z3) {
            AppBarLayout appBarLayoutW = w(coordinatorLayout.e(view));
            if (appBarLayoutW != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.f4196c;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    appBarLayoutW.b(false, !z3, true);
                    return true;
                }
            }
            return false;
        }

        public AppBarLayout w(List<View> list) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                View view = list.get(i3);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h1.a.D);
            this.f4199f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        super(l2.a.a(context, attributeSet, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout), attributeSet, R.attr.appBarLayoutStyle);
        this.f2643e = -1;
        this.f2644f = -1;
        this.f2645g = -1;
        this.f2647i = 0;
        Context context2 = getContext();
        setOrientation(1);
        setOutlineProvider(ViewOutlineProvider.BOUNDS);
        Context context3 = getContext();
        TypedArray typedArrayD = p.d(context3, attributeSet, g.f4207a, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout, new int[0]);
        try {
            if (typedArrayD.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, typedArrayD.getResourceId(0, 0)));
            }
            typedArrayD.recycle();
            TypedArray typedArrayD2 = p.d(context2, attributeSet, h1.a.f3930a, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout, new int[0]);
            Drawable drawable = typedArrayD2.getDrawable(0);
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            setBackground(drawable);
            if (getBackground() instanceof ColorDrawable) {
                ColorDrawable colorDrawable = (ColorDrawable) getBackground();
                f fVar = new f();
                fVar.p(ColorStateList.valueOf(colorDrawable.getColor()));
                fVar.f3819d.f3843b = new w1.a(context2);
                fVar.w();
                setBackground(fVar);
            }
            if (typedArrayD2.hasValue(4)) {
                b(typedArrayD2.getBoolean(4, false), false, false);
            }
            if (typedArrayD2.hasValue(3)) {
                g.a(this, typedArrayD2.getDimensionPixelSize(3, 0));
            }
            if (typedArrayD2.hasValue(2)) {
                setKeyboardNavigationCluster(typedArrayD2.getBoolean(2, false));
            }
            if (typedArrayD2.hasValue(1)) {
                setTouchscreenBlocksFocus(typedArrayD2.getBoolean(1, false));
            }
            this.f2651m = typedArrayD2.getBoolean(5, false);
            this.f2652n = typedArrayD2.getResourceId(6, -1);
            setStatusBarForeground(typedArrayD2.getDrawable(7));
            typedArrayD2.recycle();
            o.c.c(this, new j1.a(this));
        } catch (Throwable th) {
            typedArrayD.recycle();
            throw th;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new a((LinearLayout.LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new a((ViewGroup.MarginLayoutParams) layoutParams) : new a(layoutParams);
    }

    public final void b(boolean z3, boolean z4, boolean z5) {
        this.f2647i = (z3 ? 1 : 2) | (z4 ? 4 : 0) | (z5 ? 8 : 0);
        requestLayout();
    }

    public boolean c(boolean z3) {
        if (this.f2650l == z3) {
            return false;
        }
        this.f2650l = z3;
        refreshDrawableState();
        if (this.f2651m && (getBackground() instanceof f)) {
            f fVar = (f) getBackground();
            float dimension = getResources().getDimension(R.dimen.design_appbar_elevation);
            float f4 = z3 ? 0.0f : dimension;
            if (!z3) {
                dimension = 0.0f;
            }
            ValueAnimator valueAnimator = this.f2654p;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f4, dimension);
            this.f2654p = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            this.f2654p.setInterpolator(i1.a.f4108a);
            this.f2654p.addUpdateListener(new j1.b(this, fVar));
            this.f2654p.start();
        }
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public boolean d(View view) {
        int i3;
        if (this.f2653o == null && (i3 = this.f2652n) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i3) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f2652n);
            }
            if (viewFindViewById != null) {
                this.f2653o = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.f2653o;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f2656r != null && getTopInset() > 0) {
            int iSave = canvas.save();
            canvas.translate(0.0f, -this.f2642d);
            this.f2656r.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f2656r;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public final boolean e() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        if (childAt.getVisibility() == 8) {
            return false;
        }
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        return !childAt.getFitsSystemWindows();
    }

    public final void f() {
        setWillNotDraw(!(this.f2656r != null && getTopInset() > 0));
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a(-1, -2);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<AppBarLayout> getBehavior() {
        return new Behavior();
    }

    public int getDownNestedPreScrollRange() {
        int minimumHeight;
        int i3 = this.f2644f;
        if (i3 != -1) {
            return i3;
        }
        int i4 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            a aVar = (a) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i5 = aVar.f2667a;
            if ((i5 & 5) != 5) {
                if (i4 > 0) {
                    break;
                }
            } else {
                int i6 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                if ((i5 & 8) != 0) {
                    WeakHashMap<View, r> weakHashMap = o.f4062a;
                    minimumHeight = i6 + childAt.getMinimumHeight();
                } else if ((i5 & 2) != 0) {
                    WeakHashMap<View, r> weakHashMap2 = o.f4062a;
                    minimumHeight = i6 + (measuredHeight - childAt.getMinimumHeight());
                } else {
                    minimumHeight = i6 + measuredHeight;
                }
                if (childCount == 0) {
                    WeakHashMap<View, r> weakHashMap3 = o.f4062a;
                    if (childAt.getFitsSystemWindows()) {
                        minimumHeight = Math.min(minimumHeight, measuredHeight - getTopInset());
                    }
                }
                i4 += minimumHeight;
            }
        }
        int iMax = Math.max(0, i4);
        this.f2644f = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i3 = this.f2645g;
        if (i3 != -1) {
            return i3;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            a aVar = (a) childAt.getLayoutParams();
            int measuredHeight = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin + childAt.getMeasuredHeight();
            int i5 = aVar.f2667a;
            if ((i5 & 1) == 0) {
                break;
            }
            minimumHeight += measuredHeight;
            if ((i5 & 2) != 0) {
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                minimumHeight -= childAt.getMinimumHeight();
                break;
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.f2645g = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f2652n;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        int minimumHeight = getMinimumHeight();
        if (minimumHeight == 0) {
            int childCount = getChildCount();
            minimumHeight = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
            if (minimumHeight == 0) {
                return getHeight() / 3;
            }
        }
        return (minimumHeight * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f2647i;
    }

    public Drawable getStatusBarForeground() {
        return this.f2656r;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        v vVar = this.f2648j;
        if (vVar != null) {
            return vVar.e();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i3 = this.f2643e;
        if (i3 != -1) {
            return i3;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            a aVar = (a) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i5 = aVar.f2667a;
            if ((i5 & 1) == 0) {
                break;
            }
            int topInset = measuredHeight + ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin + minimumHeight;
            if (i4 == 0) {
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                if (childAt.getFitsSystemWindows()) {
                    topInset -= getTopInset();
                }
            }
            minimumHeight = topInset;
            if ((i5 & 2) != 0) {
                WeakHashMap<View, r> weakHashMap2 = o.f4062a;
                minimumHeight -= childAt.getMinimumHeight();
                break;
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.f2643e = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof f) {
            q.q(this, (f) background);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i3) {
        if (this.f2655q == null) {
            this.f2655q = new int[4];
        }
        int[] iArr = this.f2655q;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + iArr.length);
        boolean z3 = this.f2649k;
        iArr[0] = z3 ? R.attr.state_liftable : -2130969448;
        iArr[1] = (z3 && this.f2650l) ? R.attr.state_lifted : -2130969449;
        iArr[2] = z3 ? R.attr.state_collapsible : -2130969446;
        iArr[3] = (z3 && this.f2650l) ? R.attr.state_collapsed : -2130969445;
        return LinearLayout.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference<View> weakReference = this.f2653o;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f2653o = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        boolean z4;
        super.onLayout(z3, i3, i4, i5, i6);
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        boolean z5 = true;
        if (getFitsSystemWindows() && e()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                getChildAt(childCount).offsetTopAndBottom(topInset);
            }
        }
        this.f2643e = -1;
        this.f2644f = -1;
        this.f2645g = -1;
        this.f2646h = false;
        int childCount2 = getChildCount();
        for (int i7 = 0; i7 < childCount2; i7++) {
            if (((a) getChildAt(i7).getLayoutParams()).f2668b != null) {
                this.f2646h = true;
                break;
            }
        }
        Drawable drawable = this.f2656r;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (!this.f2651m) {
            int childCount3 = getChildCount();
            int i8 = 0;
            while (true) {
                if (i8 >= childCount3) {
                    z4 = false;
                    break;
                }
                int i9 = ((a) getChildAt(i8).getLayoutParams()).f2667a;
                if ((i9 & 1) == 1 && (i9 & 10) != 0) {
                    z4 = true;
                    break;
                }
                i8++;
            }
            if (!z4) {
                z5 = false;
            }
        }
        if (this.f2649k != z5) {
            this.f2649k = z5;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        int mode = View.MeasureSpec.getMode(i4);
        if (mode != 1073741824) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            if (getFitsSystemWindows() && e()) {
                int measuredHeight = getMeasuredHeight();
                if (mode == Integer.MIN_VALUE) {
                    measuredHeight = d.a.e(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i4));
                } else if (mode == 0) {
                    measuredHeight += getTopInset();
                }
                setMeasuredDimension(getMeasuredWidth(), measuredHeight);
            }
        }
        this.f2643e = -1;
        this.f2644f = -1;
        this.f2645g = -1;
    }

    @Override // android.view.View
    public void setElevation(float f4) {
        super.setElevation(f4);
        q.p(this, f4);
    }

    public void setExpanded(boolean z3) {
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        b(z3, isLaidOut(), true);
    }

    public void setLiftOnScroll(boolean z3) {
        this.f2651m = z3;
    }

    public void setLiftOnScrollTargetViewId(int i3) {
        this.f2652n = i3;
        WeakReference<View> weakReference = this.f2653o;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f2653o = null;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i3) {
        if (i3 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i3);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f2656r;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f2656r = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f2656r.setState(getDrawableState());
                }
                Drawable drawable3 = this.f2656r;
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                drawable3.setLayoutDirection(getLayoutDirection());
                this.f2656r.setVisible(getVisibility() == 0, false);
                this.f2656r.setCallback(this);
            }
            f();
            WeakHashMap<View, r> weakHashMap2 = o.f4062a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i3) {
        setStatusBarForeground(new ColorDrawable(i3));
    }

    public void setStatusBarForegroundResource(int i3) {
        setStatusBarForeground(f.a.a(getContext(), i3));
    }

    @Deprecated
    public void setTargetElevation(float f4) {
        g.a(this, f4);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z3 = i3 == 0;
        Drawable drawable = this.f2656r;
        if (drawable != null) {
            drawable.setVisible(z3, false);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f2656r;
    }

    public static class BaseBehavior<T extends AppBarLayout> extends j1.c<T> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f2657j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f2658k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public ValueAnimator f2659l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f2660m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f2661n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f2662o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public WeakReference<View> f2663p;

        public BaseBehavior() {
            this.f2660m = -1;
        }

        public static boolean A(int i3, int i4) {
            return (i3 & i4) == i4;
        }

        public final View B(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = coordinatorLayout.getChildAt(i3);
                if ((childAt instanceof i0.f) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        public void C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i3, int[] iArr) {
            int i4;
            int downNestedPreScrollRange;
            if (i3 != 0) {
                if (i3 < 0) {
                    i4 = -appBarLayout.getTotalScrollRange();
                    downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange() + i4;
                } else {
                    i4 = -appBarLayout.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                int i5 = i4;
                int i6 = downNestedPreScrollRange;
                if (i5 != i6) {
                    iArr[1] = w(coordinatorLayout, appBarLayout, i3, i5, i6);
                }
            }
            if (appBarLayout.f2651m) {
                appBarLayout.c(appBarLayout.d(view));
            }
        }

        public final void D(CoordinatorLayout coordinatorLayout, T t3) {
            int iV = v();
            int childCount = t3.getChildCount();
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    i3 = -1;
                    break;
                }
                View childAt = t3.getChildAt(i3);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                a aVar = (a) childAt.getLayoutParams();
                if (A(aVar.f2667a, 32)) {
                    top -= ((LinearLayout.LayoutParams) aVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) aVar).bottomMargin;
                }
                int i4 = -iV;
                if (top <= i4 && bottom >= i4) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 >= 0) {
                View childAt2 = t3.getChildAt(i3);
                a aVar2 = (a) childAt2.getLayoutParams();
                int i5 = aVar2.f2667a;
                if ((i5 & 17) == 17) {
                    int i6 = -childAt2.getTop();
                    int minimumHeight = -childAt2.getBottom();
                    if (i3 == t3.getChildCount() - 1) {
                        minimumHeight += t3.getTopInset();
                    }
                    if (A(i5, 2)) {
                        WeakHashMap<View, r> weakHashMap = o.f4062a;
                        minimumHeight += childAt2.getMinimumHeight();
                    } else if (A(i5, 5)) {
                        WeakHashMap<View, r> weakHashMap2 = o.f4062a;
                        int minimumHeight2 = childAt2.getMinimumHeight() + minimumHeight;
                        if (iV < minimumHeight2) {
                            i6 = minimumHeight2;
                        } else {
                            minimumHeight = minimumHeight2;
                        }
                    }
                    if (A(i5, 32)) {
                        i6 += ((LinearLayout.LayoutParams) aVar2).topMargin;
                        minimumHeight -= ((LinearLayout.LayoutParams) aVar2).bottomMargin;
                    }
                    if (iV < (minimumHeight + i6) / 2) {
                        i6 = minimumHeight;
                    }
                    z(coordinatorLayout, t3, d.a.e(i6, -t3.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        public final void E(CoordinatorLayout coordinatorLayout, T t3) {
            j0.b.a aVar = j0.b.a.f4169h;
            o.m(aVar.a(), coordinatorLayout);
            o.i(coordinatorLayout, 0);
            j0.b.a aVar2 = j0.b.a.f4170i;
            o.m(aVar2.a(), coordinatorLayout);
            o.i(coordinatorLayout, 0);
            View viewB = B(coordinatorLayout);
            if (viewB == null || t3.getTotalScrollRange() == 0 || !(((CoordinatorLayout.f) viewB.getLayoutParams()).f1114a instanceof ScrollingViewBehavior)) {
                return;
            }
            if (v() != (-t3.getTotalScrollRange()) && viewB.canScrollVertically(1)) {
                o.n(coordinatorLayout, aVar, null, new c(this, t3, false));
            }
            if (v() != 0) {
                if (!viewB.canScrollVertically(-1)) {
                    o.n(coordinatorLayout, aVar2, null, new c(this, t3, true));
                    return;
                }
                int i3 = -t3.getDownNestedPreScrollRange();
                if (i3 != 0) {
                    o.n(coordinatorLayout, aVar2, null, new b(this, coordinatorLayout, t3, viewB, i3));
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:26:0x005d  */
        public final void F(CoordinatorLayout coordinatorLayout, T t3, int i3, int i4, boolean z3) {
            View childAt;
            boolean zD;
            int iAbs = Math.abs(i3);
            int childCount = t3.getChildCount();
            boolean z4 = false;
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    childAt = null;
                    break;
                }
                childAt = t3.getChildAt(i5);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    break;
                } else {
                    i5++;
                }
            }
            if (childAt != null) {
                int i6 = ((a) childAt.getLayoutParams()).f2667a;
                if ((i6 & 1) != 0) {
                    WeakHashMap<View, r> weakHashMap = o.f4062a;
                    int minimumHeight = childAt.getMinimumHeight();
                    if (i4 <= 0 || (i6 & 12) == 0 ? (i6 & 2) == 0 || (-i3) < (childAt.getBottom() - minimumHeight) - t3.getTopInset() : (-i3) < (childAt.getBottom() - minimumHeight) - t3.getTopInset()) {
                        zD = false;
                    } else {
                        zD = true;
                    }
                } else {
                    zD = false;
                }
                if (t3.f2651m) {
                    zD = t3.d(B(coordinatorLayout));
                }
                boolean zC = t3.c(zD);
                if (!z3) {
                    if (!zC) {
                        return;
                    }
                    List<View> listF = coordinatorLayout.f(t3);
                    int size = listF.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        CoordinatorLayout.c cVar = ((CoordinatorLayout.f) listF.get(i7).getLayoutParams()).f1114a;
                        if (cVar instanceof ScrollingViewBehavior) {
                            if (((ScrollingViewBehavior) cVar).f4199f == 0) {
                                break;
                            }
                            z4 = true;
                            break;
                        }
                    }
                    if (!z4) {
                        return;
                    }
                }
                t3.jumpDrawablesToCurrentState();
            }
        }

        @Override // j1.e, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean h(CoordinatorLayout coordinatorLayout, View view, int i3) {
            int iRound;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            super.h(coordinatorLayout, appBarLayout, i3);
            int pendingAction = appBarLayout.getPendingAction();
            int i4 = this.f2660m;
            if (i4 >= 0 && (pendingAction & 8) == 0) {
                View childAt = appBarLayout.getChildAt(i4);
                int i5 = -childAt.getBottom();
                if (this.f2661n) {
                    WeakHashMap<View, r> weakHashMap = o.f4062a;
                    iRound = appBarLayout.getTopInset() + childAt.getMinimumHeight() + i5;
                } else {
                    iRound = Math.round(childAt.getHeight() * this.f2662o) + i5;
                }
                x(coordinatorLayout, appBarLayout, iRound);
            } else if (pendingAction != 0) {
                boolean z3 = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i6 = -appBarLayout.getUpNestedPreScrollRange();
                    if (z3) {
                        z(coordinatorLayout, appBarLayout, i6, 0.0f);
                    } else {
                        x(coordinatorLayout, appBarLayout, i6);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z3) {
                        z(coordinatorLayout, appBarLayout, 0, 0.0f);
                    } else {
                        x(coordinatorLayout, appBarLayout, 0);
                    }
                }
            }
            appBarLayout.f2647i = 0;
            this.f2660m = -1;
            u(d.a.e(s(), -appBarLayout.getTotalScrollRange(), 0));
            F(coordinatorLayout, appBarLayout, s(), 0, true);
            appBarLayout.f2642d = s();
            if (!appBarLayout.willNotDraw()) {
                WeakHashMap<View, r> weakHashMap2 = o.f4062a;
                appBarLayout.postInvalidateOnAnimation();
            }
            E(coordinatorLayout, appBarLayout);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean i(CoordinatorLayout coordinatorLayout, View view, int i3, int i4, int i5, int i6) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.t(appBarLayout, i3, i4, View.MeasureSpec.makeMeasureSpec(0, 0), i6);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ void k(CoordinatorLayout coordinatorLayout, View view, View view2, int i3, int i4, int[] iArr, int i5) {
            C(coordinatorLayout, (AppBarLayout) view, view2, i4, iArr);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void l(CoordinatorLayout coordinatorLayout, View view, View view2, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (i6 < 0) {
                iArr[1] = w(coordinatorLayout, appBarLayout, i6, -appBarLayout.getDownNestedScrollRange(), 0);
            }
            if (i6 == 0) {
                E(coordinatorLayout, appBarLayout);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void n(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
            if (!(parcelable instanceof a)) {
                this.f2660m = -1;
                return;
            }
            a aVar = (a) parcelable;
            this.f2660m = aVar.f2664f;
            this.f2662o = aVar.f2665g;
            this.f2661n = aVar.f2666h;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public Parcelable o(CoordinatorLayout coordinatorLayout, View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            int iS = s();
            int childCount = appBarLayout.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = appBarLayout.getChildAt(i3);
                int bottom = childAt.getBottom() + iS;
                if (childAt.getTop() + iS <= 0 && bottom >= 0) {
                    a aVar = new a(absSavedState);
                    aVar.f2664f = i3;
                    WeakHashMap<View, r> weakHashMap = o.f4062a;
                    aVar.f2666h = bottom == appBarLayout.getTopInset() + childAt.getMinimumHeight();
                    aVar.f2665g = bottom / childAt.getHeight();
                    return aVar;
                }
            }
            return absSavedState;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x002c  */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i3, int i4) {
            ValueAnimator valueAnimator;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int i5 = i3 & 2;
            boolean z3 = true;
            if (i5 == 0) {
                z3 = false;
            } else if (!appBarLayout.f2651m) {
                if (!((appBarLayout.getTotalScrollRange() != 0) && coordinatorLayout.getHeight() - view2.getHeight() <= appBarLayout.getHeight())) {
                    z3 = false;
                }
            }
            if (z3 && (valueAnimator = this.f2659l) != null) {
                valueAnimator.cancel();
            }
            this.f2663p = null;
            this.f2658k = i4;
            return z3;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i3) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.f2658k == 0 || i3 == 1) {
                D(coordinatorLayout, appBarLayout);
                if (appBarLayout.f2651m) {
                    appBarLayout.c(appBarLayout.d(view2));
                }
            }
            this.f2663p = new WeakReference<>(view2);
        }

        @Override // j1.c
        public int v() {
            return s() + this.f2657j;
        }

        @Override // j1.c
        public int y(CoordinatorLayout coordinatorLayout, View view, int i3, int i4, int i5) {
            int top;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int iV = v();
            int topInset = 0;
            if (i4 == 0 || iV < i4 || iV > i5) {
                this.f2657j = 0;
            } else {
                int iE = d.a.e(i3, i4, i5);
                if (iV != iE) {
                    if (!appBarLayout.f2646h) {
                        top = iE;
                        break;
                    }
                    int iAbs = Math.abs(iE);
                    int childCount = appBarLayout.getChildCount();
                    int i6 = 0;
                    while (true) {
                        if (i6 < childCount) {
                            View childAt = appBarLayout.getChildAt(i6);
                            a aVar = (a) childAt.getLayoutParams();
                            Interpolator interpolator = aVar.f2668b;
                            if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                                if (interpolator != null) {
                                    int i7 = aVar.f2667a;
                                    if ((i7 & 1) != 0) {
                                        topInset = 0 + childAt.getHeight() + ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                                        if ((i7 & 2) != 0) {
                                            WeakHashMap<View, r> weakHashMap = o.f4062a;
                                            topInset -= childAt.getMinimumHeight();
                                        }
                                    }
                                    WeakHashMap<View, r> weakHashMap2 = o.f4062a;
                                    if (childAt.getFitsSystemWindows()) {
                                        topInset -= appBarLayout.getTopInset();
                                    }
                                    if (topInset > 0) {
                                        float f4 = topInset;
                                        top = (childAt.getTop() + Math.round(interpolator.getInterpolation((iAbs - childAt.getTop()) / f4) * f4)) * Integer.signum(iE);
                                        break;
                                    }
                                }
                            } else {
                                i6++;
                            }
                        }
                        top = iE;
                        break;
                    }
                    boolean zU = u(top);
                    int i8 = iV - iE;
                    this.f2657j = iE - top;
                    if (!zU && appBarLayout.f2646h) {
                        coordinatorLayout.c(appBarLayout);
                    }
                    appBarLayout.f2642d = s();
                    if (!appBarLayout.willNotDraw()) {
                        WeakHashMap<View, r> weakHashMap3 = o.f4062a;
                        appBarLayout.postInvalidateOnAnimation();
                    }
                    F(coordinatorLayout, appBarLayout, iE, iE < iV ? -1 : 1, false);
                    topInset = i8;
                }
            }
            E(coordinatorLayout, appBarLayout);
            return topInset;
        }

        public final void z(CoordinatorLayout coordinatorLayout, T t3, int i3, float f4) {
            int iAbs = Math.abs(v() - i3);
            float fAbs = Math.abs(f4);
            int iRound = fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / t3.getHeight()) + 1.0f) * 150.0f);
            int iV = v();
            if (iV == i3) {
                ValueAnimator valueAnimator = this.f2659l;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f2659l.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f2659l;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f2659l = valueAnimator3;
                valueAnimator3.setInterpolator(i1.a.f4112e);
                this.f2659l.addUpdateListener(new com.google.android.material.appbar.a(this, coordinatorLayout, t3));
            } else {
                valueAnimator2.cancel();
            }
            this.f2659l.setDuration(Math.min(iRound, 600));
            this.f2659l.setIntValues(iV, i3);
            this.f2659l.start();
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2660m = -1;
        }

        public static class a extends n0.a {
            public static final Parcelable.Creator<a> CREATOR = new C0033a();

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f2664f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public float f2665g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public boolean f2666h;

            /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a$a, reason: collision with other inner class name */
            public static class C0033a implements Parcelable.ClassLoaderCreator<a> {
                @Override // android.os.Parcelable.ClassLoaderCreator
                public a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new a(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                public Object[] newArray(int i3) {
                    return new a[i3];
                }

                @Override // android.os.Parcelable.Creator
                public Object createFromParcel(Parcel parcel) {
                    return new a(parcel, null);
                }
            }

            public a(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f2664f = parcel.readInt();
                this.f2665g = parcel.readFloat();
                this.f2666h = parcel.readByte() != 0;
            }

            @Override // n0.a, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i3) {
                parcel.writeParcelable(this.f4394d, i3);
                parcel.writeInt(this.f2664f);
                parcel.writeFloat(this.f2665g);
                parcel.writeByte(this.f2666h ? (byte) 1 : (byte) 0);
            }

            public a(Parcelable parcelable) {
                super(parcelable);
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new a(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public static class a extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Interpolator f2668b;

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2667a = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h1.a.f3931b);
            this.f2667a = typedArrayObtainStyledAttributes.getInt(0, 0);
            if (typedArrayObtainStyledAttributes.hasValue(1)) {
                this.f2668b = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(1, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public a(int i3, int i4) {
            super(i3, i4);
            this.f2667a = 1;
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2667a = 1;
        }

        public a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2667a = 1;
        }

        public a(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2667a = 1;
        }
    }
}

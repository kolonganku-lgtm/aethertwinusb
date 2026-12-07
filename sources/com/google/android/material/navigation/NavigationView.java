package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.b1;
import com.google.android.material.internal.NavigationMenuView;
import d2.c;
import g2.f;
import g2.i;
import i0.o;
import i0.r;
import i0.v;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.WeakHashMap;
import z1.g;
import z1.h;
import z1.h.C0087h;
import z1.h.c;
import z1.k;
import z1.p;
import z1.q;

/* JADX INFO: loaded from: classes.dex */
public class NavigationView extends k {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f3025p = {R.attr.state_checked};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f3026q = {-16842910};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f3027i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h f3028j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f3029k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3030l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int[] f3031m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public MenuInflater f3032n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ViewTreeObserver.OnGlobalLayoutListener f3033o;

    public interface a {
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0173  */
    public NavigationView(Context context, AttributeSet attributeSet) {
        int iL;
        boolean z3;
        super(l2.a.a(context, attributeSet, xyz.aethersx2.custom.R.attr.navigationViewStyle, xyz.aethersx2.custom.R.style.Widget_Design_NavigationView), attributeSet, xyz.aethersx2.custom.R.attr.navigationViewStyle);
        h hVar = new h();
        this.f3028j = hVar;
        this.f3031m = new int[2];
        Context context2 = getContext();
        g gVar = new g(context2);
        this.f3027i = gVar;
        int[] iArr = h1.a.A;
        p.a(context2, attributeSet, xyz.aethersx2.custom.R.attr.navigationViewStyle, xyz.aethersx2.custom.R.style.Widget_Design_NavigationView);
        p.b(context2, attributeSet, iArr, xyz.aethersx2.custom.R.attr.navigationViewStyle, xyz.aethersx2.custom.R.style.Widget_Design_NavigationView, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, xyz.aethersx2.custom.R.attr.navigationViewStyle, xyz.aethersx2.custom.R.style.Widget_Design_NavigationView);
        b1 b1Var = new b1(context2, typedArrayObtainStyledAttributes);
        if (b1Var.o(0)) {
            Drawable drawableG = b1Var.g(0);
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            setBackground(drawableG);
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            i iVarA = i.b(context2, attributeSet, xyz.aethersx2.custom.R.attr.navigationViewStyle, xyz.aethersx2.custom.R.style.Widget_Design_NavigationView, new g2.a(0)).a();
            Drawable background = getBackground();
            f fVar = new f(iVarA);
            if (background instanceof ColorDrawable) {
                fVar.p(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            fVar.f3819d.f3843b = new w1.a(context2);
            fVar.w();
            WeakHashMap<View, r> weakHashMap2 = o.f4062a;
            setBackground(fVar);
        }
        if (b1Var.o(3)) {
            setElevation(b1Var.f(3, 0));
        }
        setFitsSystemWindows(b1Var.a(1, false));
        this.f3030l = b1Var.f(2, 0);
        ColorStateList colorStateListC = b1Var.o(9) ? b1Var.c(9) : b(R.attr.textColorSecondary);
        if (b1Var.o(18)) {
            iL = b1Var.l(18, 0);
            z3 = true;
        } else {
            iL = 0;
            z3 = false;
        }
        if (b1Var.o(8)) {
            setItemIconSize(b1Var.f(8, 0));
        }
        ColorStateList colorStateListC2 = b1Var.o(19) ? b1Var.c(19) : null;
        if (!z3 && colorStateListC2 == null) {
            colorStateListC2 = b(R.attr.textColorPrimary);
        }
        Drawable drawableG2 = b1Var.g(5);
        if (drawableG2 == null) {
            if (b1Var.o(11) || b1Var.o(12)) {
                f fVar2 = new f(i.a(getContext(), b1Var.l(11, 0), b1Var.l(12, 0), new g2.a(0)).a());
                fVar2.p(c.b(getContext(), b1Var, 13));
                drawableG2 = new InsetDrawable((Drawable) fVar2, b1Var.f(16, 0), b1Var.f(17, 0), b1Var.f(15, 0), b1Var.f(14, 0));
            }
        }
        if (b1Var.o(6)) {
            hVar.a(b1Var.f(6, 0));
        }
        int iF = b1Var.f(7, 0);
        setItemMaxLines(b1Var.j(10, 1));
        gVar.f289e = new com.google.android.material.navigation.a(this);
        hVar.f5365g = 1;
        hVar.l(context2, gVar);
        hVar.f5371m = colorStateListC;
        hVar.k(false);
        int overScrollMode = getOverScrollMode();
        hVar.f5381w = overScrollMode;
        NavigationMenuView navigationMenuView = hVar.f5362d;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(overScrollMode);
        }
        if (z3) {
            hVar.f5368j = iL;
            hVar.f5369k = true;
            hVar.k(false);
        }
        hVar.f5370l = colorStateListC2;
        hVar.k(false);
        hVar.f5372n = drawableG2;
        hVar.k(false);
        hVar.e(iF);
        gVar.b(hVar, gVar.f285a);
        if (hVar.f5362d == null) {
            NavigationMenuView navigationMenuView2 = (NavigationMenuView) hVar.f5367i.inflate(xyz.aethersx2.custom.R.layout.design_navigation_menu, (ViewGroup) this, false);
            hVar.f5362d = navigationMenuView2;
            navigationMenuView2.setAccessibilityDelegateCompat(hVar.new C0087h(hVar.f5362d));
            if (hVar.f5366h == null) {
                hVar.f5366h = hVar.new c();
            }
            int i3 = hVar.f5381w;
            if (i3 != -1) {
                hVar.f5362d.setOverScrollMode(i3);
            }
            hVar.f5363e = (LinearLayout) hVar.f5367i.inflate(xyz.aethersx2.custom.R.layout.design_navigation_item_header, (ViewGroup) hVar.f5362d, false);
            hVar.f5362d.setAdapter(hVar.f5366h);
        }
        addView(hVar.f5362d);
        if (b1Var.o(20)) {
            int iL2 = b1Var.l(20, 0);
            hVar.i(true);
            getMenuInflater().inflate(iL2, gVar);
            hVar.i(false);
            hVar.k(false);
        }
        if (b1Var.o(4)) {
            hVar.f5363e.addView(hVar.f5367i.inflate(b1Var.l(4, 0), (ViewGroup) hVar.f5363e, false));
            NavigationMenuView navigationMenuView3 = hVar.f5362d;
            navigationMenuView3.setPadding(0, 0, 0, navigationMenuView3.getPaddingBottom());
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f3033o = new a2.a(this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f3033o);
    }

    private MenuInflater getMenuInflater() {
        if (this.f3032n == null) {
            this.f3032n = new i.g(getContext());
        }
        return this.f3032n;
    }

    @Override // z1.k
    public void a(v vVar) {
        h hVar = this.f3028j;
        Objects.requireNonNull(hVar);
        int iE = vVar.e();
        if (hVar.f5379u != iE) {
            hVar.f5379u = iE;
            hVar.o();
        }
        NavigationMenuView navigationMenuView = hVar.f5362d;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, vVar.b());
        o.c(hVar.f5363e, vVar);
    }

    public final ColorStateList b(int i3) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i3, typedValue, true)) {
            return null;
        }
        Context context = getContext();
        int i4 = typedValue.resourceId;
        ThreadLocal<TypedValue> threadLocal = f.a.f3719a;
        ColorStateList colorStateList = context.getColorStateList(i4);
        if (!getContext().getTheme().resolveAttribute(xyz.aethersx2.custom.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i5 = typedValue.data;
        int defaultColor = colorStateList.getDefaultColor();
        int[] iArr = f3026q;
        return new ColorStateList(new int[][]{iArr, f3025p, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(iArr, defaultColor), i5, defaultColor});
    }

    public MenuItem getCheckedItem() {
        return this.f3028j.f5366h.f5385d;
    }

    public int getHeaderCount() {
        return this.f3028j.f5363e.getChildCount();
    }

    public Drawable getItemBackground() {
        return this.f3028j.f5372n;
    }

    public int getItemHorizontalPadding() {
        return this.f3028j.f5373o;
    }

    public int getItemIconPadding() {
        return this.f3028j.f5374p;
    }

    public ColorStateList getItemIconTintList() {
        return this.f3028j.f5371m;
    }

    public int getItemMaxLines() {
        return this.f3028j.f5378t;
    }

    public ColorStateList getItemTextColor() {
        return this.f3028j.f5370l;
    }

    public Menu getMenu() {
        return this.f3027i;
    }

    @Override // z1.k, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof f) {
            q.q(this, (f) background);
        }
    }

    @Override // z1.k, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f3033o);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i3);
        if (mode == Integer.MIN_VALUE) {
            i3 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i3), this.f3030l), 1073741824);
        } else if (mode == 0) {
            i3 = View.MeasureSpec.makeMeasureSpec(this.f3030l, 1073741824);
        }
        super.onMeasure(i3, i4);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.f4394d);
        g gVar = this.f3027i;
        Bundle bundle = bVar.f3034f;
        Objects.requireNonNull(gVar);
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || gVar.f305u.isEmpty()) {
            return;
        }
        for (WeakReference<androidx.appcompat.view.menu.i> weakReference : gVar.f305u) {
            androidx.appcompat.view.menu.i iVar = weakReference.get();
            if (iVar == null) {
                gVar.f305u.remove(weakReference);
            } else {
                int iC = iVar.c();
                if (iC > 0 && (parcelable2 = (Parcelable) sparseParcelableArray.get(iC)) != null) {
                    iVar.m(parcelable2);
                }
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableJ;
        b bVar = new b(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        bVar.f3034f = bundle;
        g gVar = this.f3027i;
        if (!gVar.f305u.isEmpty()) {
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            for (WeakReference<androidx.appcompat.view.menu.i> weakReference : gVar.f305u) {
                androidx.appcompat.view.menu.i iVar = weakReference.get();
                if (iVar == null) {
                    gVar.f305u.remove(weakReference);
                } else {
                    int iC = iVar.c();
                    if (iC > 0 && (parcelableJ = iVar.j()) != null) {
                        sparseArray.put(iC, parcelableJ);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
        }
        return bVar;
    }

    public void setCheckedItem(int i3) {
        MenuItem menuItemFindItem = this.f3027i.findItem(i3);
        if (menuItemFindItem != null) {
            this.f3028j.f5366h.o((androidx.appcompat.view.menu.g) menuItemFindItem);
        }
    }

    @Override // android.view.View
    public void setElevation(float f4) {
        super.setElevation(f4);
        q.p(this, f4);
    }

    public void setItemBackground(Drawable drawable) {
        h hVar = this.f3028j;
        hVar.f5372n = drawable;
        hVar.k(false);
    }

    public void setItemBackgroundResource(int i3) {
        Context context = getContext();
        Object obj = z.a.f5284a;
        setItemBackground(context.getDrawable(i3));
    }

    public void setItemHorizontalPadding(int i3) {
        h hVar = this.f3028j;
        hVar.f5373o = i3;
        hVar.k(false);
    }

    public void setItemHorizontalPaddingResource(int i3) {
        this.f3028j.a(getResources().getDimensionPixelSize(i3));
    }

    public void setItemIconPadding(int i3) {
        h hVar = this.f3028j;
        hVar.f5374p = i3;
        hVar.k(false);
    }

    public void setItemIconPaddingResource(int i3) {
        this.f3028j.e(getResources().getDimensionPixelSize(i3));
    }

    public void setItemIconSize(int i3) {
        h hVar = this.f3028j;
        if (hVar.f5375q != i3) {
            hVar.f5375q = i3;
            hVar.f5376r = true;
            hVar.k(false);
        }
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        h hVar = this.f3028j;
        hVar.f5371m = colorStateList;
        hVar.k(false);
    }

    public void setItemMaxLines(int i3) {
        h hVar = this.f3028j;
        hVar.f5378t = i3;
        hVar.k(false);
    }

    public void setItemTextAppearance(int i3) {
        h hVar = this.f3028j;
        hVar.f5368j = i3;
        hVar.f5369k = true;
        hVar.k(false);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        h hVar = this.f3028j;
        hVar.f5370l = colorStateList;
        hVar.k(false);
    }

    public void setNavigationItemSelectedListener(a aVar) {
        this.f3029k = aVar;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i3) {
        super.setOverScrollMode(i3);
        h hVar = this.f3028j;
        if (hVar != null) {
            hVar.f5381w = i3;
            NavigationMenuView navigationMenuView = hVar.f5362d;
            if (navigationMenuView != null) {
                navigationMenuView.setOverScrollMode(i3);
            }
        }
    }

    public static class b extends n0.a {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Bundle f3034f;

        public static class a implements Parcelable.ClassLoaderCreator<b> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new b[i3];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new b(parcel, null);
            }
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3034f = parcel.readBundle(classLoader);
        }

        @Override // n0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f4394d, i3);
            parcel.writeBundle(this.f3034f);
        }

        public b(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem menuItemFindItem = this.f3027i.findItem(menuItem.getItemId());
        if (menuItemFindItem != null) {
            this.f3028j.f5366h.o((androidx.appcompat.view.menu.g) menuItemFindItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}

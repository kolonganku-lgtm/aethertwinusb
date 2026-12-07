package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends j0 implements androidx.appcompat.view.menu.e.b, androidx.appcompat.view.menu.j {
    public int A;
    public int B;
    public int C;
    public e D;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public androidx.appcompat.view.menu.e f424s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Context f425t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f426u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f427v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public androidx.appcompat.widget.c f428w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public androidx.appcompat.view.menu.i.a f429x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public androidx.appcompat.view.menu.e.a f430y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f431z;

    public interface a {
        boolean a();

        boolean b();
    }

    public static class b implements androidx.appcompat.view.menu.i.a {
        @Override // androidx.appcompat.view.menu.i.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z3) {
        }

        @Override // androidx.appcompat.view.menu.i.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            return false;
        }
    }

    public static class c extends j0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f433b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f434c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f435d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f436e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f437f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(c cVar) {
            super(cVar);
            this.f432a = cVar.f432a;
        }

        public c(int i3, int i4) {
            super(i3, i4);
            this.f432a = false;
        }
    }

    public class d implements androidx.appcompat.view.menu.e.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void a(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.e.a aVar = ActionMenuView.this.f430y;
            if (aVar != null) {
                aVar.a(eVar);
            }
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean b(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            e eVar2 = ActionMenuView.this.D;
            if (eVar2 == null) {
                return false;
            }
            Toolbar.f fVar = Toolbar.this.J;
            return fVar != null ? e.p.this.f3452c.onMenuItemSelected(0, menuItem) : false;
        }
    }

    public interface e {
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f4 = context.getResources().getDisplayMetrics().density;
        this.B = (int) (56.0f * f4);
        this.C = (int) (f4 * 4.0f);
        this.f425t = context;
        this.f426u = 0;
    }

    public static int o(View view, int i3, int i4, int i5, int i6) {
        c cVar = (c) view.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i5) - i6, View.MeasureSpec.getMode(i5));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z3 = false;
        boolean z4 = actionMenuItemView != null && actionMenuItemView.c();
        int i7 = 2;
        if (i4 <= 0 || (z4 && i4 < 2)) {
            i7 = 0;
        } else {
            view.measure(View.MeasureSpec.makeMeasureSpec(i4 * i3, Integer.MIN_VALUE), iMakeMeasureSpec);
            int measuredWidth = view.getMeasuredWidth();
            int i8 = measuredWidth / i3;
            if (measuredWidth % i3 != 0) {
                i8++;
            }
            if (!z4 || i8 >= 2) {
                i7 = i8;
            }
        }
        if (!cVar.f432a && z4) {
            z3 = true;
        }
        cVar.f435d = z3;
        cVar.f433b = i7;
        view.measure(View.MeasureSpec.makeMeasureSpec(i3 * i7, 1073741824), iMakeMeasureSpec);
        return i7;
    }

    @Override // androidx.appcompat.view.menu.e.b
    public boolean b(androidx.appcompat.view.menu.g gVar) {
        return this.f424s.r(gVar, null, 0);
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(androidx.appcompat.view.menu.e eVar) {
        this.f424s = eVar;
    }

    @Override // androidx.appcompat.widget.j0, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f424s == null) {
            Context context = getContext();
            androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
            this.f424s = eVar;
            eVar.f289e = new d();
            androidx.appcompat.widget.c cVar = new androidx.appcompat.widget.c(context);
            this.f428w = cVar;
            cVar.f599p = true;
            cVar.f600q = true;
            androidx.appcompat.view.menu.i.a bVar = this.f429x;
            if (bVar == null) {
                bVar = new b();
            }
            cVar.f233h = bVar;
            this.f424s.b(cVar, this.f425t);
            androidx.appcompat.widget.c cVar2 = this.f428w;
            cVar2.f236k = this;
            this.f424s = cVar2.f231f;
        }
        return this.f424s;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        androidx.appcompat.widget.c cVar = this.f428w;
        androidx.appcompat.widget.c.d dVar = cVar.f596m;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (cVar.f598o) {
            return cVar.f597n;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f426u;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.widget.j0
    /* JADX INFO: renamed from: i */
    public j0.a generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.j0
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public c generateDefaultLayoutParams() {
        c cVar = new c(-2, -2);
        ((LinearLayout.LayoutParams) cVar).gravity = 16;
        return cVar;
    }

    @Override // androidx.appcompat.widget.j0
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        c cVar = layoutParams instanceof c ? new c((c) layoutParams) : new c(layoutParams);
        if (((LinearLayout.LayoutParams) cVar).gravity <= 0) {
            ((LinearLayout.LayoutParams) cVar).gravity = 16;
        }
        return cVar;
    }

    public boolean n(int i3) {
        boolean zB = false;
        if (i3 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i3 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i3);
        if (i3 < getChildCount() && (childAt instanceof a)) {
            zB = false | ((a) childAt).b();
        }
        return (i3 <= 0 || !(childAt2 instanceof a)) ? zB : zB | ((a) childAt2).a();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.widget.c cVar = this.f428w;
        if (cVar != null) {
            cVar.k(false);
            if (this.f428w.p()) {
                this.f428w.i();
                this.f428w.q();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        androidx.appcompat.widget.c cVar = this.f428w;
        if (cVar != null) {
            cVar.a();
        }
    }

    @Override // androidx.appcompat.widget.j0, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        int width;
        int paddingLeft;
        if (!this.f431z) {
            super.onLayout(z3, i3, i4, i5, i6);
            return;
        }
        int childCount = getChildCount();
        int i7 = (i6 - i4) / 2;
        int dividerWidth = getDividerWidth();
        int i8 = i5 - i3;
        int paddingRight = (i8 - getPaddingRight()) - getPaddingLeft();
        boolean zB = f1.b(this);
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f432a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (n(i11)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zB) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) cVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) cVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i12 = i7 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i12, width, measuredHeight + i12);
                    paddingRight -= measuredWidth;
                    i9 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) cVar).leftMargin) + ((LinearLayout.LayoutParams) cVar).rightMargin;
                    n(i11);
                    i10++;
                }
            }
        }
        if (childCount == 1 && i9 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i13 = (i8 / 2) - (measuredWidth2 / 2);
            int i14 = i7 - (measuredHeight2 / 2);
            childAt2.layout(i13, i14, measuredWidth2 + i13, measuredHeight2 + i14);
            return;
        }
        int i15 = i10 - (i9 ^ 1);
        int iMax = Math.max(0, i15 > 0 ? paddingRight / i15 : 0);
        if (zB) {
            int width2 = getWidth() - getPaddingRight();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt3 = getChildAt(i16);
                c cVar2 = (c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.f432a) {
                    int i17 = width2 - ((LinearLayout.LayoutParams) cVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i18 = i7 - (measuredHeight3 / 2);
                    childAt3.layout(i17 - measuredWidth3, i18, i17, measuredHeight3 + i18);
                    width2 = i17 - ((measuredWidth3 + ((LinearLayout.LayoutParams) cVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt4 = getChildAt(i19);
            c cVar3 = (c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.f432a) {
                int i20 = paddingLeft2 + ((LinearLayout.LayoutParams) cVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i21 = i7 - (measuredHeight4 / 2);
                childAt4.layout(i20, i21, i20 + measuredWidth4, measuredHeight4 + i21);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) cVar3).rightMargin + iMax + i20;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v40 */
    @Override // androidx.appcompat.widget.j0, android.view.View
    public void onMeasure(int i3, int i4) {
        int i5;
        boolean z3;
        ?? r3;
        androidx.appcompat.view.menu.e eVar;
        boolean z4 = this.f431z;
        boolean z5 = View.MeasureSpec.getMode(i3) == 1073741824;
        this.f431z = z5;
        if (z4 != z5) {
            this.A = 0;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (this.f431z && (eVar = this.f424s) != null && size != this.A) {
            this.A = size;
            eVar.p(true);
        }
        int childCount = getChildCount();
        if (!this.f431z || childCount <= 0) {
            for (int i6 = 0; i6 < childCount; i6++) {
                c cVar = (c) getChildAt(i6).getLayoutParams();
                ((LinearLayout.LayoutParams) cVar).rightMargin = 0;
                ((LinearLayout.LayoutParams) cVar).leftMargin = 0;
            }
            super.onMeasure(i3, i4);
            return;
        }
        int mode = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i3);
        int size3 = View.MeasureSpec.getSize(i4);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i4, paddingBottom, -2);
        int i7 = size2 - paddingRight;
        int i8 = this.B;
        int i9 = i7 / i8;
        int i10 = i7 % i8;
        if (i9 == 0) {
            setMeasuredDimension(i7, 0);
            return;
        }
        int i11 = (i10 / i9) + i8;
        int childCount2 = getChildCount();
        int i12 = 0;
        int iMax = 0;
        int iMax2 = 0;
        int i13 = 0;
        int i14 = 0;
        boolean z6 = false;
        long j3 = 0;
        while (i14 < childCount2) {
            View childAt = getChildAt(i14);
            int i15 = size3;
            int i16 = i7;
            if (childAt.getVisibility() != 8) {
                boolean z7 = childAt instanceof ActionMenuItemView;
                int i17 = i12 + 1;
                if (z7) {
                    int i18 = this.C;
                    r3 = 0;
                    childAt.setPadding(i18, 0, i18, 0);
                } else {
                    r3 = 0;
                }
                c cVar2 = (c) childAt.getLayoutParams();
                cVar2.f437f = r3;
                cVar2.f434c = r3;
                cVar2.f433b = r3;
                cVar2.f435d = r3;
                ((LinearLayout.LayoutParams) cVar2).leftMargin = r3;
                ((LinearLayout.LayoutParams) cVar2).rightMargin = r3;
                cVar2.f436e = z7 && ((ActionMenuItemView) childAt).c();
                int iO = o(childAt, i11, cVar2.f432a ? 1 : i9, childMeasureSpec, paddingBottom);
                iMax2 = Math.max(iMax2, iO);
                if (cVar2.f435d) {
                    i13++;
                }
                if (cVar2.f432a) {
                    z6 = true;
                }
                i9 -= iO;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iO == 1) {
                    j3 |= (long) (1 << i14);
                }
                i12 = i17;
            }
            i14++;
            size3 = i15;
            i7 = i16;
        }
        int i19 = i7;
        int i20 = size3;
        boolean z8 = z6 && i12 == 2;
        boolean z9 = false;
        while (true) {
            if (i13 <= 0 || i9 <= 0) {
                i5 = iMax;
                z3 = z9;
                break;
            }
            int i21 = Integer.MAX_VALUE;
            int i22 = 0;
            int i23 = 0;
            long j4 = 0;
            while (i22 < childCount2) {
                int i24 = iMax;
                c cVar3 = (c) getChildAt(i22).getLayoutParams();
                boolean z10 = z9;
                if (cVar3.f435d) {
                    int i25 = cVar3.f433b;
                    if (i25 < i21) {
                        j4 = 1 << i22;
                        i21 = i25;
                        i23 = 1;
                    } else if (i25 == i21) {
                        i23++;
                        j4 |= 1 << i22;
                    }
                }
                i22++;
                z9 = z10;
                iMax = i24;
            }
            i5 = iMax;
            z3 = z9;
            j3 |= j4;
            if (i23 > i9) {
                break;
            }
            int i26 = i21 + 1;
            int i27 = 0;
            while (i27 < childCount2) {
                View childAt2 = getChildAt(i27);
                c cVar4 = (c) childAt2.getLayoutParams();
                int i28 = i13;
                long j5 = 1 << i27;
                if ((j4 & j5) == 0) {
                    if (cVar4.f433b == i26) {
                        j3 |= j5;
                    }
                    z8 = z8;
                } else {
                    if (z8 && cVar4.f436e && i9 == 1) {
                        int i29 = this.C;
                        childAt2.setPadding(i29 + i11, 0, i29, 0);
                    }
                    cVar4.f433b++;
                    cVar4.f437f = true;
                    i9--;
                }
                i27++;
                i13 = i28;
                z8 = z8;
            }
            iMax = i5;
            z9 = true;
        }
        boolean z11 = !z6 && i12 == 1;
        if (i9 > 0 && j3 != 0 && (i9 < i12 - 1 || z11 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j3);
            if (!z11) {
                if ((j3 & 1) != 0 && !((c) getChildAt(0).getLayoutParams()).f436e) {
                    fBitCount -= 0.5f;
                }
                int i30 = childCount2 - 1;
                if ((j3 & ((long) (1 << i30))) != 0 && !((c) getChildAt(i30).getLayoutParams()).f436e) {
                    fBitCount -= 0.5f;
                }
            }
            int i31 = fBitCount > 0.0f ? (int) ((i9 * i11) / fBitCount) : 0;
            for (int i32 = 0; i32 < childCount2; i32++) {
                if ((j3 & ((long) (1 << i32))) != 0) {
                    View childAt3 = getChildAt(i32);
                    c cVar5 = (c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        cVar5.f434c = i31;
                        cVar5.f437f = true;
                        if (i32 == 0 && !cVar5.f436e) {
                            ((LinearLayout.LayoutParams) cVar5).leftMargin = (-i31) / 2;
                        }
                        z3 = true;
                    } else if (cVar5.f432a) {
                        cVar5.f434c = i31;
                        cVar5.f437f = true;
                        ((LinearLayout.LayoutParams) cVar5).rightMargin = (-i31) / 2;
                        z3 = true;
                    } else {
                        if (i32 != 0) {
                            ((LinearLayout.LayoutParams) cVar5).leftMargin = i31 / 2;
                        }
                        if (i32 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) cVar5).rightMargin = i31 / 2;
                        }
                    }
                }
            }
        }
        if (z3) {
            for (int i33 = 0; i33 < childCount2; i33++) {
                View childAt4 = getChildAt(i33);
                c cVar6 = (c) childAt4.getLayoutParams();
                if (cVar6.f437f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((cVar6.f433b * i11) + cVar6.f434c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i19, mode != 1073741824 ? i5 : i20);
    }

    public void setExpandedActionViewsExclusive(boolean z3) {
        this.f428w.f604u = z3;
    }

    public void setOnMenuItemClickListener(e eVar) {
        this.D = eVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        androidx.appcompat.widget.c cVar = this.f428w;
        androidx.appcompat.widget.c.d dVar = cVar.f596m;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            cVar.f598o = true;
            cVar.f597n = drawable;
        }
    }

    public void setOverflowReserved(boolean z3) {
        this.f427v = z3;
    }

    public void setPopupTheme(int i3) {
        if (this.f426u != i3) {
            this.f426u = i3;
            if (i3 == 0) {
                this.f425t = getContext();
            } else {
                this.f425t = new ContextThemeWrapper(getContext(), i3);
            }
        }
    }

    public void setPresenter(androidx.appcompat.widget.c cVar) {
        this.f428w = cVar;
        cVar.f236k = this;
        this.f424s = cVar.f231f;
    }

    @Override // androidx.appcompat.widget.j0, android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }
}

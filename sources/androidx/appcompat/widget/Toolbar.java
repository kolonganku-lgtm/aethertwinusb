package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public CharSequence A;
    public CharSequence B;
    public ColorStateList C;
    public ColorStateList D;
    public boolean E;
    public boolean F;
    public final ArrayList<View> G;
    public final ArrayList<View> H;
    public final int[] I;
    public f J;
    public final ActionMenuView.e K;
    public d1 L;
    public androidx.appcompat.widget.c M;
    public d N;
    public androidx.appcompat.view.menu.i.a O;
    public androidx.appcompat.view.menu.e.a P;
    public boolean Q;
    public final Runnable R;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionMenuView f525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageButton f528g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f529h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f530i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f531j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageButton f532k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f533l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Context f534m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f535n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f536o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f537p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f538q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f539r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f540s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f541t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f542u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f543v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public t0 f544w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f545x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f546y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f547z;

    public class a implements ActionMenuView.e {
        public a() {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.v();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d dVar = Toolbar.this.N;
            androidx.appcompat.view.menu.g gVar = dVar == null ? null : dVar.f552e;
            if (gVar != null) {
                gVar.collapseActionView();
            }
        }
    }

    public class d implements androidx.appcompat.view.menu.i {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public androidx.appcompat.view.menu.e f551d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public androidx.appcompat.view.menu.g f552e;

        public d() {
        }

        @Override // androidx.appcompat.view.menu.i
        public void b(androidx.appcompat.view.menu.e eVar, boolean z3) {
        }

        @Override // androidx.appcompat.view.menu.i
        public int c() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.i
        public boolean d(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            Toolbar.this.c();
            ViewParent parent = Toolbar.this.f532k.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f532k);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f532k);
            }
            Toolbar.this.f533l = gVar.getActionView();
            this.f552e = gVar;
            ViewParent parent2 = Toolbar.this.f533l.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f533l);
                }
                e eVarGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                eVarGenerateDefaultLayoutParams.f3365a = 8388611 | (toolbar4.f538q & 112);
                eVarGenerateDefaultLayoutParams.f554b = 2;
                toolbar4.f533l.setLayoutParams(eVarGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f533l);
            }
            Toolbar toolbar6 = Toolbar.this;
            int childCount = toolbar6.getChildCount();
            while (true) {
                childCount--;
                if (childCount < 0) {
                    break;
                }
                View childAt = toolbar6.getChildAt(childCount);
                if (((e) childAt.getLayoutParams()).f554b != 2 && childAt != toolbar6.f525d) {
                    toolbar6.removeViewAt(childCount);
                    toolbar6.H.add(childAt);
                }
            }
            Toolbar.this.requestLayout();
            gVar.C = true;
            gVar.f325n.p(false);
            KeyEvent.Callback callback = Toolbar.this.f533l;
            if (callback instanceof i.b) {
                ((i.b) callback).a();
            }
            return true;
        }

        @Override // androidx.appcompat.view.menu.i
        public boolean g(androidx.appcompat.view.menu.l lVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.i
        public boolean h() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.i
        public Parcelable j() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.i
        public void k(boolean z3) {
            if (this.f552e != null) {
                androidx.appcompat.view.menu.e eVar = this.f551d;
                boolean z4 = false;
                if (eVar != null) {
                    int size = eVar.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        if (this.f551d.getItem(i3) == this.f552e) {
                            z4 = true;
                            break;
                        }
                    }
                }
                if (z4) {
                    return;
                }
                n(this.f551d, this.f552e);
            }
        }

        @Override // androidx.appcompat.view.menu.i
        public void l(Context context, androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.g gVar;
            androidx.appcompat.view.menu.e eVar2 = this.f551d;
            if (eVar2 != null && (gVar = this.f552e) != null) {
                eVar2.d(gVar);
            }
            this.f551d = eVar;
        }

        @Override // androidx.appcompat.view.menu.i
        public void m(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.i
        public boolean n(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            KeyEvent.Callback callback = Toolbar.this.f533l;
            if (callback instanceof i.b) {
                ((i.b) callback).e();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f533l);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f532k);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f533l = null;
            int size = toolbar3.H.size();
            while (true) {
                size--;
                if (size < 0) {
                    toolbar3.H.clear();
                    this.f552e = null;
                    Toolbar.this.requestLayout();
                    gVar.C = false;
                    gVar.f325n.p(false);
                    return true;
                }
                toolbar3.addView(toolbar3.H.get(size));
            }
        }
    }

    public interface f {
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    private MenuInflater getMenuInflater() {
        return new i.g(getContext());
    }

    public final void a(List<View> list, int i3) {
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        boolean z3 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, getLayoutDirection());
        list.clear();
        if (!z3) {
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.f554b == 0 && u(childAt) && j(eVar.f3365a) == absoluteGravity) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i5 = childCount - 1; i5 >= 0; i5--) {
            View childAt2 = getChildAt(i5);
            e eVar2 = (e) childAt2.getLayoutParams();
            if (eVar2.f554b == 0 && u(childAt2) && j(eVar2.f3365a) == absoluteGravity) {
                list.add(childAt2);
            }
        }
    }

    public final void b(View view, boolean z3) {
        e eVarGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            eVarGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            eVarGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (e) layoutParams;
        }
        eVarGenerateLayoutParams.f554b = 1;
        if (!z3 || this.f533l == null) {
            addView(view, eVarGenerateLayoutParams);
        } else {
            view.setLayoutParams(eVarGenerateLayoutParams);
            this.H.add(view);
        }
    }

    public void c() {
        if (this.f532k == null) {
            l lVar = new l(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f532k = lVar;
            lVar.setImageDrawable(this.f530i);
            this.f532k.setContentDescription(this.f531j);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f3365a = 8388611 | (this.f538q & 112);
            eVarGenerateDefaultLayoutParams.f554b = 2;
            this.f532k.setLayoutParams(eVarGenerateDefaultLayoutParams);
            this.f532k.setOnClickListener(new c());
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof e);
    }

    public final void d() {
        if (this.f544w == null) {
            this.f544w = new t0();
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.f525d;
        if (actionMenuView.f424s == null) {
            androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) actionMenuView.getMenu();
            if (this.N == null) {
                this.N = new d();
            }
            this.f525d.setExpandedActionViewsExclusive(true);
            eVar.b(this.N, this.f534m);
        }
    }

    public final void f() {
        if (this.f525d == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f525d = actionMenuView;
            actionMenuView.setPopupTheme(this.f535n);
            this.f525d.setOnMenuItemClickListener(this.K);
            ActionMenuView actionMenuView2 = this.f525d;
            androidx.appcompat.view.menu.i.a aVar = this.O;
            androidx.appcompat.view.menu.e.a aVar2 = this.P;
            actionMenuView2.f429x = aVar;
            actionMenuView2.f430y = aVar2;
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f3365a = 8388613 | (this.f538q & 112);
            this.f525d.setLayoutParams(eVarGenerateDefaultLayoutParams);
            b(this.f525d, false);
        }
    }

    public final void g() {
        if (this.f528g == null) {
            this.f528g = new l(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f3365a = 8388611 | (this.f538q & 112);
            this.f528g.setLayoutParams(eVarGenerateDefaultLayoutParams);
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f532k;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f532k;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        t0 t0Var = this.f544w;
        if (t0Var != null) {
            return t0Var.f796g ? t0Var.f790a : t0Var.f791b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i3 = this.f546y;
        return i3 != Integer.MIN_VALUE ? i3 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        t0 t0Var = this.f544w;
        if (t0Var != null) {
            return t0Var.f790a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        t0 t0Var = this.f544w;
        if (t0Var != null) {
            return t0Var.f791b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        t0 t0Var = this.f544w;
        if (t0Var != null) {
            return t0Var.f796g ? t0Var.f791b : t0Var.f790a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i3 = this.f545x;
        return i3 != Integer.MIN_VALUE ? i3 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.e eVar;
        ActionMenuView actionMenuView = this.f525d;
        return actionMenuView != null && (eVar = actionMenuView.f424s) != null && eVar.hasVisibleItems() ? Math.max(getContentInsetEnd(), Math.max(this.f546y, 0)) : getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f545x, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f529h;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f529h;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f525d.getMenu();
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f528g;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f528g;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public androidx.appcompat.widget.c getOuterActionMenuPresenter() {
        return this.M;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f525d.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f534m;
    }

    public int getPopupTheme() {
        return this.f535n;
    }

    public CharSequence getSubtitle() {
        return this.B;
    }

    public final TextView getSubtitleTextView() {
        return this.f527f;
    }

    public CharSequence getTitle() {
        return this.A;
    }

    public int getTitleMarginBottom() {
        return this.f543v;
    }

    public int getTitleMarginEnd() {
        return this.f541t;
    }

    public int getTitleMarginStart() {
        return this.f540s;
    }

    public int getTitleMarginTop() {
        return this.f542u;
    }

    public final TextView getTitleTextView() {
        return this.f526e;
    }

    public e0 getWrapper() {
        if (this.L == null) {
            this.L = new d1(this, true);
        }
        return this.L;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof e) {
            return new e((e) layoutParams);
        }
        if (layoutParams instanceof e.a.C0046a) {
            return new e((e.a.C0046a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    public final int j(int i3) {
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        int layoutDirection = getLayoutDirection();
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
        if (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) {
            return absoluteGravity;
        }
        return layoutDirection == 1 ? 5 : 3;
    }

    public final int k(View view, int i3) {
        e eVar = (e) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = i3 > 0 ? (measuredHeight - i3) / 2 : 0;
        int i5 = eVar.f3365a & 112;
        if (i5 != 16 && i5 != 48 && i5 != 80) {
            i5 = this.f547z & 112;
        }
        if (i5 == 48) {
            return getPaddingTop() - i4;
        }
        if (i5 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - i4;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i6 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        if (iMax < i6) {
            iMax = i6;
        } else {
            int i7 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i8 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            if (i7 < i8) {
                iMax = Math.max(0, iMax - (i8 - i7));
            }
        }
        return paddingTop + iMax;
    }

    public final int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    public final int m(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public void n(int i3) {
        getMenuInflater().inflate(i3, getMenu());
    }

    public final boolean o(View view) {
        return view.getParent() == this || this.H.contains(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.R);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.F = false;
        }
        if (!this.F) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.F = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.F = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x028b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0290  */
    /* JADX WARN: Code duplicated, block: B:105:0x02a1 A[LOOP:0: B:104:0x029f->B:105:0x02a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x02c3 A[LOOP:1: B:107:0x02c1->B:108:0x02c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x02e8 A[LOOP:2: B:110:0x02e6->B:111:0x02e8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x0329 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x032b  */
    /* JADX WARN: Code duplicated, block: B:117:0x032f  */
    /* JADX WARN: Code duplicated, block: B:120:0x033d A[LOOP:3: B:119:0x033b->B:120:0x033d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x006a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0081  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:40:0x0102  */
    /* JADX WARN: Code duplicated, block: B:42:0x0107  */
    /* JADX WARN: Code duplicated, block: B:43:0x011f  */
    /* JADX WARN: Code duplicated, block: B:48:0x012c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x012e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0131  */
    /* JADX WARN: Code duplicated, block: B:52:0x0135  */
    /* JADX WARN: Code duplicated, block: B:53:0x0138  */
    /* JADX WARN: Code duplicated, block: B:56:0x0148  */
    /* JADX WARN: Code duplicated, block: B:58:0x0150 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0169  */
    /* JADX WARN: Code duplicated, block: B:67:0x016d  */
    /* JADX WARN: Code duplicated, block: B:69:0x017f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0182  */
    /* JADX WARN: Code duplicated, block: B:72:0x018d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0199  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:79:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:86:0x021c  */
    /* JADX WARN: Code duplicated, block: B:88:0x021f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0227 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0229  */
    /* JADX WARN: Code duplicated, block: B:92:0x022c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0240  */
    /* JADX WARN: Code duplicated, block: B:96:0x0263  */
    /* JADX WARN: Code duplicated, block: B:98:0x0266  */
    /* JADX WARN: Code duplicated, block: B:99:0x0288  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        int iQ;
        int iR;
        int iMax;
        int iMin;
        boolean zU;
        boolean zU2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        e eVar;
        e eVar2;
        boolean z4;
        int i7;
        int i8;
        int paddingTop;
        int i9;
        int iMax2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int iMax3;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int size;
        int iQ2;
        int i20;
        int i21;
        int size2;
        int i22;
        ArrayList<View> arrayList;
        int i23;
        int size3;
        int i24;
        int i25;
        int measuredWidth;
        int i26;
        int i27;
        int size4;
        int i28;
        int iQ3;
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        boolean z5 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i29 = width - paddingRight;
        int[] iArr = this.I;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i6 - i4) : 0;
        if (u(this.f528g)) {
            if (z5) {
                iR = r(this.f528g, i29, iArr, iMin2);
                iQ = paddingLeft;
            } else {
                iQ = q(this.f528g, paddingLeft, iArr, iMin2);
            }
            if (u(this.f532k)) {
                if (z5) {
                    iR = r(this.f532k, iR, iArr, iMin2);
                } else {
                    iQ = q(this.f532k, iQ, iArr, iMin2);
                }
            }
            if (u(this.f525d)) {
                if (z5) {
                    iQ = q(this.f525d, iQ, iArr, iMin2);
                } else {
                    iR = r(this.f525d, iR, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iQ);
            iArr[1] = Math.max(0, currentContentInsetRight - (i29 - iR));
            iMax = Math.max(iQ, currentContentInsetLeft);
            iMin = Math.min(iR, i29 - currentContentInsetRight);
            if (u(this.f533l)) {
                if (z5) {
                    iMin = r(this.f533l, iMin, iArr, iMin2);
                } else {
                    iMax = q(this.f533l, iMax, iArr, iMin2);
                }
            }
            if (u(this.f529h)) {
                if (z5) {
                    iMin = r(this.f529h, iMin, iArr, iMin2);
                } else {
                    iMax = q(this.f529h, iMax, iArr, iMin2);
                }
            }
            zU = u(this.f526e);
            zU2 = u(this.f527f);
            if (zU) {
                e eVar3 = (e) this.f526e.getLayoutParams();
                measuredHeight = this.f526e.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar3).topMargin + ((ViewGroup.MarginLayoutParams) eVar3).bottomMargin + 0;
            } else {
                measuredHeight = 0;
            }
            if (zU2) {
                e eVar4 = (e) this.f527f.getLayoutParams();
                measuredHeight += this.f527f.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar4).topMargin + ((ViewGroup.MarginLayoutParams) eVar4).bottomMargin;
            }
            if (!zU || zU2) {
                if (zU) {
                    textView = this.f526e;
                } else {
                    textView = this.f527f;
                }
                if (zU2) {
                    textView2 = this.f527f;
                } else {
                    textView2 = this.f526e;
                }
                eVar = (e) textView.getLayoutParams();
                eVar2 = (e) textView2.getLayoutParams();
                z4 = (!zU && this.f526e.getMeasuredWidth() > 0) || (zU2 && this.f527f.getMeasuredWidth() > 0);
                i7 = this.f547z & 112;
                i8 = paddingLeft;
                if (i7 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.f542u;
                } else if (i7 != 80) {
                    iMax3 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i15 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                    i16 = this.f542u;
                    if (iMax3 < i15 + i16) {
                        iMax3 = i15 + i16;
                    } else {
                        i17 = (((height - paddingBottom) - measuredHeight) - iMax3) - paddingTop2;
                        i18 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                        i19 = this.f543v;
                        if (i17 < i18 + i19) {
                            iMax3 = Math.max(0, iMax3 - ((((ViewGroup.MarginLayoutParams) eVar2).bottomMargin + i19) - i17));
                        }
                    }
                    paddingTop = paddingTop2 + iMax3;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin) - this.f543v) - measuredHeight;
                }
                if (z5) {
                    if (z4) {
                        i12 = this.f540s;
                    } else {
                        i12 = 0;
                    }
                    int i30 = i12 - iArr[1];
                    iMin -= Math.max(0, i30);
                    iArr[1] = Math.max(0, -i30);
                    if (zU) {
                        e eVar5 = (e) this.f526e.getLayoutParams();
                        int measuredWidth2 = iMin - this.f526e.getMeasuredWidth();
                        int measuredHeight2 = this.f526e.getMeasuredHeight() + paddingTop;
                        this.f526e.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i13 = measuredWidth2 - this.f541t;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) eVar5).bottomMargin;
                    } else {
                        i13 = iMin;
                    }
                    if (zU2) {
                        int i31 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f527f.getLayoutParams())).topMargin;
                        this.f527f.layout(iMin - this.f527f.getMeasuredWidth(), i31, iMin, this.f527f.getMeasuredHeight() + i31);
                        i14 = iMin - this.f541t;
                    } else {
                        i14 = iMin;
                    }
                    if (z4) {
                        iMin = Math.min(i13, i14);
                    }
                    iMax = iMax;
                } else {
                    if (z4) {
                        i9 = this.f540s;
                    } else {
                        i9 = 0;
                    }
                    int i32 = i9 - iArr[0];
                    iMax2 = Math.max(0, i32) + iMax;
                    iArr[0] = Math.max(0, -i32);
                    if (zU) {
                        e eVar6 = (e) this.f526e.getLayoutParams();
                        int measuredWidth3 = this.f526e.getMeasuredWidth() + iMax2;
                        int measuredHeight3 = this.f526e.getMeasuredHeight() + paddingTop;
                        this.f526e.layout(iMax2, paddingTop, measuredWidth3, measuredHeight3);
                        i10 = measuredWidth3 + this.f541t;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) eVar6).bottomMargin;
                    } else {
                        i10 = iMax2;
                    }
                    if (zU2) {
                        int i33 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f527f.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.f527f.getMeasuredWidth() + iMax2;
                        this.f527f.layout(iMax2, i33, measuredWidth4, this.f527f.getMeasuredHeight() + i33);
                        i11 = measuredWidth4 + this.f541t;
                    } else {
                        i11 = iMax2;
                    }
                    if (z4) {
                        iMax = Math.max(i10, i11);
                    } else {
                        iMax = iMax2;
                    }
                }
            } else {
                i8 = paddingLeft;
                iMin2 = iMin2;
            }
            a(this.G, 3);
            size = this.G.size();
            iQ2 = iMax;
            for (i20 = 0; i20 < size; i20++) {
                iQ2 = q(this.G.get(i20), iQ2, iArr, iMin2);
            }
            i21 = iMin2;
            a(this.G, 5);
            size2 = this.G.size();
            for (i22 = 0; i22 < size2; i22++) {
                iMin = r(this.G.get(i22), iMin, iArr, i21);
            }
            a(this.G, 1);
            arrayList = this.G;
            int i34 = iArr[0];
            i23 = iArr[1];
            size3 = arrayList.size();
            i24 = i34;
            i25 = 0;
            measuredWidth = 0;
            while (i25 < size3) {
                View view = arrayList.get(i25);
                e eVar7 = (e) view.getLayoutParams();
                int i35 = ((ViewGroup.MarginLayoutParams) eVar7).leftMargin - i24;
                int i36 = ((ViewGroup.MarginLayoutParams) eVar7).rightMargin - i23;
                int iMax4 = Math.max(0, i35);
                int iMax5 = Math.max(0, i36);
                int iMax6 = Math.max(0, -i35);
                int iMax7 = Math.max(0, -i36);
                measuredWidth += view.getMeasuredWidth() + iMax4 + iMax5;
                i25++;
                i23 = iMax7;
                i24 = iMax6;
            }
            i26 = ((((width - i8) - paddingRight) / 2) + i8) - (measuredWidth / 2);
            i27 = measuredWidth + i26;
            if (i26 >= iQ2) {
                if (i27 > iMin) {
                    iQ2 = i26 - (i27 - iMin);
                } else {
                    iQ2 = i26;
                }
            }
            size4 = this.G.size();
            int i37 = iQ2;
            iQ3 = i37;
            for (i28 = 0; i28 < size4; i28++) {
                iQ3 = q(this.G.get(i28), iQ3, iArr, i21);
            }
            this.G.clear();
        }
        iQ = paddingLeft;
        iR = i29;
        if (u(this.f532k)) {
            if (z5) {
                iR = r(this.f532k, iR, iArr, iMin2);
            } else {
                iQ = q(this.f532k, iQ, iArr, iMin2);
            }
        }
        if (u(this.f525d)) {
            if (z5) {
                iQ = q(this.f525d, iQ, iArr, iMin2);
            } else {
                iR = r(this.f525d, iR, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iQ);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i29 - iR));
        iMax = Math.max(iQ, currentContentInsetLeft2);
        iMin = Math.min(iR, i29 - currentContentInsetRight2);
        if (u(this.f533l)) {
            if (z5) {
                iMin = r(this.f533l, iMin, iArr, iMin2);
            } else {
                iMax = q(this.f533l, iMax, iArr, iMin2);
            }
        }
        if (u(this.f529h)) {
            if (z5) {
                iMin = r(this.f529h, iMin, iArr, iMin2);
            } else {
                iMax = q(this.f529h, iMax, iArr, iMin2);
            }
        }
        zU = u(this.f526e);
        zU2 = u(this.f527f);
        if (zU) {
            e eVar8 = (e) this.f526e.getLayoutParams();
            measuredHeight = this.f526e.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar8).topMargin + ((ViewGroup.MarginLayoutParams) eVar8).bottomMargin + 0;
        } else {
            measuredHeight = 0;
        }
        if (zU2) {
            e eVar9 = (e) this.f527f.getLayoutParams();
            measuredHeight += this.f527f.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar9).topMargin + ((ViewGroup.MarginLayoutParams) eVar9).bottomMargin;
        }
        if (zU) {
            if (zU) {
                textView = this.f526e;
            } else {
                textView = this.f527f;
            }
            if (zU2) {
                textView2 = this.f527f;
            } else {
                textView2 = this.f526e;
            }
            eVar = (e) textView.getLayoutParams();
            eVar2 = (e) textView2.getLayoutParams();
            if (zU) {
            }
            i7 = this.f547z & 112;
            i8 = paddingLeft;
            if (i7 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.f542u;
            } else if (i7 != 80) {
                iMax3 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i15 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                i16 = this.f542u;
                if (iMax3 < i15 + i16) {
                    iMax3 = i15 + i16;
                } else {
                    i17 = (((height - paddingBottom) - measuredHeight) - iMax3) - paddingTop2;
                    i18 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                    i19 = this.f543v;
                    if (i17 < i18 + i19) {
                        iMax3 = Math.max(0, iMax3 - ((((ViewGroup.MarginLayoutParams) eVar2).bottomMargin + i19) - i17));
                    }
                }
                paddingTop = paddingTop2 + iMax3;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin) - this.f543v) - measuredHeight;
            }
            if (z5) {
                if (z4) {
                    i12 = this.f540s;
                } else {
                    i12 = 0;
                }
                int i38 = i12 - iArr[1];
                iMin -= Math.max(0, i38);
                iArr[1] = Math.max(0, -i38);
                if (zU) {
                    e eVar10 = (e) this.f526e.getLayoutParams();
                    int measuredWidth5 = iMin - this.f526e.getMeasuredWidth();
                    int measuredHeight4 = this.f526e.getMeasuredHeight() + paddingTop;
                    this.f526e.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i13 = measuredWidth5 - this.f541t;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) eVar10).bottomMargin;
                } else {
                    i13 = iMin;
                }
                if (zU2) {
                    int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f527f.getLayoutParams())).topMargin;
                    this.f527f.layout(iMin - this.f527f.getMeasuredWidth(), i39, iMin, this.f527f.getMeasuredHeight() + i39);
                    i14 = iMin - this.f541t;
                } else {
                    i14 = iMin;
                }
                if (z4) {
                    iMin = Math.min(i13, i14);
                }
                iMax = iMax;
            } else {
                if (z4) {
                    i9 = this.f540s;
                } else {
                    i9 = 0;
                }
                int i310 = i9 - iArr[0];
                iMax2 = Math.max(0, i310) + iMax;
                iArr[0] = Math.max(0, -i310);
                if (zU) {
                    e eVar11 = (e) this.f526e.getLayoutParams();
                    int measuredWidth6 = this.f526e.getMeasuredWidth() + iMax2;
                    int measuredHeight5 = this.f526e.getMeasuredHeight() + paddingTop;
                    this.f526e.layout(iMax2, paddingTop, measuredWidth6, measuredHeight5);
                    i10 = measuredWidth6 + this.f541t;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) eVar11).bottomMargin;
                } else {
                    i10 = iMax2;
                }
                if (zU2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f527f.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.f527f.getMeasuredWidth() + iMax2;
                    this.f527f.layout(iMax2, i311, measuredWidth7, this.f527f.getMeasuredHeight() + i311);
                    i11 = measuredWidth7 + this.f541t;
                } else {
                    i11 = iMax2;
                }
                if (z4) {
                    iMax = Math.max(i10, i11);
                } else {
                    iMax = iMax2;
                }
            }
        } else {
            if (zU) {
                textView = this.f526e;
            } else {
                textView = this.f527f;
            }
            if (zU2) {
                textView2 = this.f527f;
            } else {
                textView2 = this.f526e;
            }
            eVar = (e) textView.getLayoutParams();
            eVar2 = (e) textView2.getLayoutParams();
            if (zU) {
            }
            i7 = this.f547z & 112;
            i8 = paddingLeft;
            if (i7 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.f542u;
            } else if (i7 != 80) {
                iMax3 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i15 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                i16 = this.f542u;
                if (iMax3 < i15 + i16) {
                    iMax3 = i15 + i16;
                } else {
                    i17 = (((height - paddingBottom) - measuredHeight) - iMax3) - paddingTop2;
                    i18 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                    i19 = this.f543v;
                    if (i17 < i18 + i19) {
                        iMax3 = Math.max(0, iMax3 - ((((ViewGroup.MarginLayoutParams) eVar2).bottomMargin + i19) - i17));
                    }
                }
                paddingTop = paddingTop2 + iMax3;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin) - this.f543v) - measuredHeight;
            }
            if (z5) {
                if (z4) {
                    i12 = this.f540s;
                } else {
                    i12 = 0;
                }
                int i312 = i12 - iArr[1];
                iMin -= Math.max(0, i312);
                iArr[1] = Math.max(0, -i312);
                if (zU) {
                    e eVar12 = (e) this.f526e.getLayoutParams();
                    int measuredWidth8 = iMin - this.f526e.getMeasuredWidth();
                    int measuredHeight6 = this.f526e.getMeasuredHeight() + paddingTop;
                    this.f526e.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i13 = measuredWidth8 - this.f541t;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) eVar12).bottomMargin;
                } else {
                    i13 = iMin;
                }
                if (zU2) {
                    int i313 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f527f.getLayoutParams())).topMargin;
                    this.f527f.layout(iMin - this.f527f.getMeasuredWidth(), i313, iMin, this.f527f.getMeasuredHeight() + i313);
                    i14 = iMin - this.f541t;
                } else {
                    i14 = iMin;
                }
                if (z4) {
                    iMin = Math.min(i13, i14);
                }
                iMax = iMax;
            } else {
                if (z4) {
                    i9 = this.f540s;
                } else {
                    i9 = 0;
                }
                int i314 = i9 - iArr[0];
                iMax2 = Math.max(0, i314) + iMax;
                iArr[0] = Math.max(0, -i314);
                if (zU) {
                    e eVar13 = (e) this.f526e.getLayoutParams();
                    int measuredWidth9 = this.f526e.getMeasuredWidth() + iMax2;
                    int measuredHeight7 = this.f526e.getMeasuredHeight() + paddingTop;
                    this.f526e.layout(iMax2, paddingTop, measuredWidth9, measuredHeight7);
                    i10 = measuredWidth9 + this.f541t;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) eVar13).bottomMargin;
                } else {
                    i10 = iMax2;
                }
                if (zU2) {
                    int i315 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f527f.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.f527f.getMeasuredWidth() + iMax2;
                    this.f527f.layout(iMax2, i315, measuredWidth10, this.f527f.getMeasuredHeight() + i315);
                    i11 = measuredWidth10 + this.f541t;
                } else {
                    i11 = iMax2;
                }
                if (z4) {
                    iMax = Math.max(i10, i11);
                } else {
                    iMax = iMax2;
                }
            }
        }
        a(this.G, 3);
        size = this.G.size();
        iQ2 = iMax;
        while (i20 < size) {
            iQ2 = q(this.G.get(i20), iQ2, iArr, iMin2);
        }
        i21 = iMin2;
        a(this.G, 5);
        size2 = this.G.size();
        while (i22 < size2) {
            iMin = r(this.G.get(i22), iMin, iArr, i21);
        }
        a(this.G, 1);
        arrayList = this.G;
        int i316 = iArr[0];
        i23 = iArr[1];
        size3 = arrayList.size();
        i24 = i316;
        i25 = 0;
        measuredWidth = 0;
        while (i25 < size3) {
            View view2 = arrayList.get(i25);
            e eVar14 = (e) view2.getLayoutParams();
            int i317 = ((ViewGroup.MarginLayoutParams) eVar14).leftMargin - i24;
            int i318 = ((ViewGroup.MarginLayoutParams) eVar14).rightMargin - i23;
            int iMax8 = Math.max(0, i317);
            int iMax9 = Math.max(0, i318);
            int iMax10 = Math.max(0, -i317);
            int iMax11 = Math.max(0, -i318);
            measuredWidth += view2.getMeasuredWidth() + iMax8 + iMax9;
            i25++;
            i23 = iMax11;
            i24 = iMax10;
        }
        i26 = ((((width - i8) - paddingRight) / 2) + i8) - (measuredWidth / 2);
        i27 = measuredWidth + i26;
        if (i26 >= iQ2) {
            if (i27 > iMin) {
                iQ2 = i26 - (i27 - iMin);
            } else {
                iQ2 = i26;
            }
        }
        size4 = this.G.size();
        int i319 = iQ2;
        iQ3 = i319;
        while (i28 < size4) {
            iQ3 = q(this.G.get(i28), iQ3, iArr, i21);
        }
        this.G.clear();
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        int iL;
        int iMax;
        int iCombineMeasuredStates;
        int iL2;
        int iM;
        int iCombineMeasuredStates2;
        int iMax2;
        int[] iArr = this.I;
        boolean zB = f1.b(this);
        boolean z3 = true;
        int i5 = !zB ? 1 : 0;
        if (u(this.f528g)) {
            t(this.f528g, i3, 0, i4, 0, this.f539r);
            iL = l(this.f528g) + this.f528g.getMeasuredWidth();
            iMax = Math.max(0, m(this.f528g) + this.f528g.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f528g.getMeasuredState());
        } else {
            iL = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (u(this.f532k)) {
            t(this.f532k, i3, 0, i4, 0, this.f539r);
            iL = l(this.f532k) + this.f532k.getMeasuredWidth();
            iMax = Math.max(iMax, m(this.f532k) + this.f532k.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f532k.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iL) + 0;
        iArr[zB ? 1 : 0] = Math.max(0, currentContentInsetStart - iL);
        if (u(this.f525d)) {
            t(this.f525d, i3, iMax3, i4, 0, this.f539r);
            iL2 = l(this.f525d) + this.f525d.getMeasuredWidth();
            iMax = Math.max(iMax, m(this.f525d) + this.f525d.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f525d.getMeasuredState());
        } else {
            iL2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = Math.max(currentContentInsetEnd, iL2) + iMax3;
        iArr[i5] = Math.max(0, currentContentInsetEnd - iL2);
        if (u(this.f533l)) {
            iMax4 += s(this.f533l, i3, iMax4, i4, 0, iArr);
            iMax = Math.max(iMax, m(this.f533l) + this.f533l.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f533l.getMeasuredState());
        }
        if (u(this.f529h)) {
            iMax4 += s(this.f529h, i3, iMax4, i4, 0, iArr);
            iMax = Math.max(iMax, m(this.f529h) + this.f529h.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f529h.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (((e) childAt.getLayoutParams()).f554b == 0 && u(childAt)) {
                iMax4 += s(childAt, i3, iMax4, i4, 0, iArr);
                iMax = Math.max(iMax, m(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i7 = this.f542u + this.f543v;
        int i8 = this.f540s + this.f541t;
        if (u(this.f526e)) {
            s(this.f526e, i3, iMax4 + i8, i4, i7, iArr);
            int iL3 = l(this.f526e) + this.f526e.getMeasuredWidth();
            iM = m(this.f526e) + this.f526e.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f526e.getMeasuredState());
            iMax2 = iL3;
        } else {
            iM = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (u(this.f527f)) {
            iMax2 = Math.max(iMax2, s(this.f527f, i3, iMax4 + i8, i4, iM + i7, iArr));
            iM = m(this.f527f) + this.f527f.getMeasuredHeight() + iM;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f527f.getMeasuredState());
        }
        int iMax5 = Math.max(iMax, iM);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax5;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax4 + iMax2, getSuggestedMinimumWidth()), i3, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i4, iCombineMeasuredStates2 << 16);
        if (!this.Q) {
            z3 = false;
            break;
        }
        int childCount2 = getChildCount();
        for (int i9 = 0; i9 < childCount2; i9++) {
            View childAt2 = getChildAt(i9);
            if (u(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                z3 = false;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, z3 ? 0 : iResolveSizeAndState2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.f4394d);
        ActionMenuView actionMenuView = this.f525d;
        androidx.appcompat.view.menu.e eVar = actionMenuView != null ? actionMenuView.f424s : null;
        int i3 = gVar.f555f;
        if (i3 != 0 && this.N != null && eVar != null && (menuItemFindItem = eVar.findItem(i3)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (gVar.f556g) {
            removeCallbacks(this.R);
            post(this.R);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i3) {
        super.onRtlPropertiesChanged(i3);
        d();
        t0 t0Var = this.f544w;
        boolean z3 = i3 == 1;
        if (z3 == t0Var.f796g) {
            return;
        }
        t0Var.f796g = z3;
        if (!t0Var.f797h) {
            t0Var.f790a = t0Var.f794e;
            t0Var.f791b = t0Var.f795f;
            return;
        }
        if (z3) {
            int i4 = t0Var.f793d;
            if (i4 == Integer.MIN_VALUE) {
                i4 = t0Var.f794e;
            }
            t0Var.f790a = i4;
            int i5 = t0Var.f792c;
            if (i5 == Integer.MIN_VALUE) {
                i5 = t0Var.f795f;
            }
            t0Var.f791b = i5;
            return;
        }
        int i6 = t0Var.f792c;
        if (i6 == Integer.MIN_VALUE) {
            i6 = t0Var.f794e;
        }
        t0Var.f790a = i6;
        int i7 = t0Var.f793d;
        if (i7 == Integer.MIN_VALUE) {
            i7 = t0Var.f795f;
        }
        t0Var.f791b = i7;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.g gVar;
        g gVar2 = new g(super.onSaveInstanceState());
        d dVar = this.N;
        if (dVar != null && (gVar = dVar.f552e) != null) {
            gVar2.f555f = gVar.f312a;
        }
        gVar2.f556g = p();
        return gVar2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.E = false;
        }
        if (!this.E) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.E = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.E = false;
        }
        return true;
    }

    public boolean p() {
        ActionMenuView actionMenuView = this.f525d;
        if (actionMenuView != null) {
            androidx.appcompat.widget.c cVar = actionMenuView.f428w;
            if (cVar != null && cVar.p()) {
                return true;
            }
        }
        return false;
    }

    public final int q(View view, int i3, int[] iArr, int i4) {
        e eVar = (e) view.getLayoutParams();
        int i5 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin - iArr[0];
        int iMax = Math.max(0, i5) + i3;
        iArr[0] = Math.max(0, -i5);
        int iK = k(view, i4);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iK, iMax + measuredWidth, view.getMeasuredHeight() + iK);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).rightMargin + iMax;
    }

    public final int r(View view, int i3, int[] iArr, int i4) {
        e eVar = (e) view.getLayoutParams();
        int i5 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin - iArr[1];
        int iMax = i3 - Math.max(0, i5);
        iArr[1] = Math.max(0, -i5);
        int iK = k(view, i4);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iK, iMax, view.getMeasuredHeight() + iK);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).leftMargin);
    }

    public final int s(View view, int i3, int i4, int i5, int i6, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i7 = marginLayoutParams.leftMargin - iArr[0];
        int i8 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i8) + Math.max(0, i7);
        iArr[0] = Math.max(0, -i7);
        iArr[1] = Math.max(0, -i8);
        view.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + iMax + i4, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i5, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i6, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public void setCollapseContentDescription(int i3) {
        setCollapseContentDescription(i3 != 0 ? getContext().getText(i3) : null);
    }

    public void setCollapseIcon(int i3) {
        setCollapseIcon(f.a.a(getContext(), i3));
    }

    public void setCollapsible(boolean z3) {
        this.Q = z3;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i3) {
        if (i3 < 0) {
            i3 = Integer.MIN_VALUE;
        }
        if (i3 != this.f546y) {
            this.f546y = i3;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i3) {
        if (i3 < 0) {
            i3 = Integer.MIN_VALUE;
        }
        if (i3 != this.f545x) {
            this.f545x = i3;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i3) {
        setLogo(f.a.a(getContext(), i3));
    }

    public void setLogoDescription(int i3) {
        setLogoDescription(getContext().getText(i3));
    }

    public void setNavigationContentDescription(int i3) {
        setNavigationContentDescription(i3 != 0 ? getContext().getText(i3) : null);
    }

    public void setNavigationIcon(int i3) {
        setNavigationIcon(f.a.a(getContext(), i3));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.f528g.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(f fVar) {
        this.J = fVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f525d.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i3) {
        if (this.f535n != i3) {
            this.f535n = i3;
            if (i3 == 0) {
                this.f534m = getContext();
            } else {
                this.f534m = new ContextThemeWrapper(getContext(), i3);
            }
        }
    }

    public void setSubtitle(int i3) {
        setSubtitle(getContext().getText(i3));
    }

    public void setSubtitleTextColor(int i3) {
        setSubtitleTextColor(ColorStateList.valueOf(i3));
    }

    public void setTitle(int i3) {
        setTitle(getContext().getText(i3));
    }

    public void setTitleMarginBottom(int i3) {
        this.f543v = i3;
        requestLayout();
    }

    public void setTitleMarginEnd(int i3) {
        this.f541t = i3;
        requestLayout();
    }

    public void setTitleMarginStart(int i3) {
        this.f540s = i3;
        requestLayout();
    }

    public void setTitleMarginTop(int i3) {
        this.f542u = i3;
        requestLayout();
    }

    public void setTitleTextColor(int i3) {
        setTitleTextColor(ColorStateList.valueOf(i3));
    }

    public final void t(View view, int i3, int i4, int i5, int i6, int i7) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i4, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i5, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i6, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i7 >= 0) {
            if (mode != 0) {
                i7 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i7);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean u(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public boolean v() {
        ActionMenuView actionMenuView = this.f525d;
        if (actionMenuView != null) {
            androidx.appcompat.widget.c cVar = actionMenuView.f428w;
            if (cVar != null && cVar.q()) {
                return true;
            }
        }
        return false;
    }

    public static class e extends e.a.C0046a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f554b;

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f554b = 0;
        }

        public e(int i3, int i4) {
            super(i3, i4);
            this.f554b = 0;
            this.f3365a = 8388627;
        }

        public e(e eVar) {
            super((e.a.C0046a) eVar);
            this.f554b = 0;
            this.f554b = eVar.f554b;
        }

        public e(e.a.C0046a c0046a) {
            super(c0046a);
            this.f554b = 0;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f554b = 0;
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f554b = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f547z = 8388627;
        this.G = new ArrayList<>();
        this.H = new ArrayList<>();
        this.I = new int[2];
        this.K = new a();
        this.R = new b();
        Context context2 = getContext();
        int[] iArr = d.b.f3305x;
        b1 b1VarQ = b1.q(context2, attributeSet, iArr, i3, 0);
        i0.o.o(this, context, iArr, attributeSet, b1VarQ.f594b, i3, 0);
        this.f536o = b1VarQ.l(28, 0);
        this.f537p = b1VarQ.l(19, 0);
        this.f547z = b1VarQ.f594b.getInteger(0, this.f547z);
        this.f538q = b1VarQ.f594b.getInteger(2, 48);
        int iE = b1VarQ.e(22, 0);
        iE = b1VarQ.o(27) ? b1VarQ.e(27, iE) : iE;
        this.f543v = iE;
        this.f542u = iE;
        this.f541t = iE;
        this.f540s = iE;
        int iE2 = b1VarQ.e(25, -1);
        if (iE2 >= 0) {
            this.f540s = iE2;
        }
        int iE3 = b1VarQ.e(24, -1);
        if (iE3 >= 0) {
            this.f541t = iE3;
        }
        int iE4 = b1VarQ.e(26, -1);
        if (iE4 >= 0) {
            this.f542u = iE4;
        }
        int iE5 = b1VarQ.e(23, -1);
        if (iE5 >= 0) {
            this.f543v = iE5;
        }
        this.f539r = b1VarQ.f(13, -1);
        int iE6 = b1VarQ.e(9, Integer.MIN_VALUE);
        int iE7 = b1VarQ.e(5, Integer.MIN_VALUE);
        int iF = b1VarQ.f(7, 0);
        int iF2 = b1VarQ.f(8, 0);
        d();
        t0 t0Var = this.f544w;
        t0Var.f797h = false;
        if (iF != Integer.MIN_VALUE) {
            t0Var.f794e = iF;
            t0Var.f790a = iF;
        }
        if (iF2 != Integer.MIN_VALUE) {
            t0Var.f795f = iF2;
            t0Var.f791b = iF2;
        }
        if (iE6 != Integer.MIN_VALUE || iE7 != Integer.MIN_VALUE) {
            t0Var.a(iE6, iE7);
        }
        this.f545x = b1VarQ.e(10, Integer.MIN_VALUE);
        this.f546y = b1VarQ.e(6, Integer.MIN_VALUE);
        this.f530i = b1VarQ.g(4);
        this.f531j = b1VarQ.n(3);
        CharSequence charSequenceN = b1VarQ.n(21);
        if (!TextUtils.isEmpty(charSequenceN)) {
            setTitle(charSequenceN);
        }
        CharSequence charSequenceN2 = b1VarQ.n(18);
        if (!TextUtils.isEmpty(charSequenceN2)) {
            setSubtitle(charSequenceN2);
        }
        this.f534m = getContext();
        setPopupTheme(b1VarQ.l(17, 0));
        Drawable drawableG = b1VarQ.g(16);
        if (drawableG != null) {
            setNavigationIcon(drawableG);
        }
        CharSequence charSequenceN3 = b1VarQ.n(15);
        if (!TextUtils.isEmpty(charSequenceN3)) {
            setNavigationContentDescription(charSequenceN3);
        }
        Drawable drawableG2 = b1VarQ.g(11);
        if (drawableG2 != null) {
            setLogo(drawableG2);
        }
        CharSequence charSequenceN4 = b1VarQ.n(12);
        if (!TextUtils.isEmpty(charSequenceN4)) {
            setLogoDescription(charSequenceN4);
        }
        if (b1VarQ.o(29)) {
            setTitleTextColor(b1VarQ.c(29));
        }
        if (b1VarQ.o(20)) {
            setSubtitleTextColor(b1VarQ.c(20));
        }
        if (b1VarQ.o(14)) {
            getMenuInflater().inflate(b1VarQ.l(14, 0), getMenu());
        }
        b1VarQ.f594b.recycle();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        ImageButton imageButton = this.f532k;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f532k.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f532k;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f530i);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f529h == null) {
                this.f529h = new n(getContext(), null, 0);
            }
            if (!o(this.f529h)) {
                b(this.f529h, true);
            }
        } else {
            ImageView imageView = this.f529h;
            if (imageView != null && o(imageView)) {
                removeView(this.f529h);
                this.H.remove(this.f529h);
            }
        }
        ImageView imageView2 = this.f529h;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f529h == null) {
            this.f529h = new n(getContext(), null, 0);
        }
        ImageView imageView = this.f529h;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f528g;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!o(this.f528g)) {
                b(this.f528g, true);
            }
        } else {
            ImageButton imageButton = this.f528g;
            if (imageButton != null && o(imageButton)) {
                removeView(this.f528g);
                this.H.remove(this.f528g);
            }
        }
        ImageButton imageButton2 = this.f528g;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f527f;
            if (textView != null && o(textView)) {
                removeView(this.f527f);
                this.H.remove(this.f527f);
            }
        } else {
            if (this.f527f == null) {
                Context context = getContext();
                a0 a0Var = new a0(context, null);
                this.f527f = a0Var;
                a0Var.setSingleLine();
                this.f527f.setEllipsize(TextUtils.TruncateAt.END);
                int i3 = this.f537p;
                if (i3 != 0) {
                    this.f527f.setTextAppearance(context, i3);
                }
                ColorStateList colorStateList = this.D;
                if (colorStateList != null) {
                    this.f527f.setTextColor(colorStateList);
                }
            }
            if (!o(this.f527f)) {
                b(this.f527f, true);
            }
        }
        TextView textView2 = this.f527f;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.B = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.D = colorStateList;
        TextView textView = this.f527f;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f526e;
            if (textView != null && o(textView)) {
                removeView(this.f526e);
                this.H.remove(this.f526e);
            }
        } else {
            if (this.f526e == null) {
                Context context = getContext();
                a0 a0Var = new a0(context, null);
                this.f526e = a0Var;
                a0Var.setSingleLine();
                this.f526e.setEllipsize(TextUtils.TruncateAt.END);
                int i3 = this.f536o;
                if (i3 != 0) {
                    this.f526e.setTextAppearance(context, i3);
                }
                ColorStateList colorStateList = this.C;
                if (colorStateList != null) {
                    this.f526e.setTextColor(colorStateList);
                }
            }
            if (!o(this.f526e)) {
                b(this.f526e, true);
            }
        }
        TextView textView2 = this.f526e;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.A = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.C = colorStateList;
        TextView textView = this.f526e;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public static class g extends n0.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f555f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f556g;

        public class a implements Parcelable.ClassLoaderCreator<g> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new g[i3];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new g(parcel, null);
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f555f = parcel.readInt();
            this.f556g = parcel.readInt() != 0;
        }

        @Override // n0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f4394d, i3);
            parcel.writeInt(this.f555f);
            parcel.writeInt(this.f556g ? 1 : 0);
        }

        public g(Parcelable parcelable) {
            super(parcelable);
        }
    }
}

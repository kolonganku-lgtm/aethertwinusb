package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import java.util.ArrayList;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class c extends androidx.appcompat.view.menu.a {
    public final f A;
    public int B;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f596m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f597n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f598o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f599p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f600q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f601r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f602s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f603t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f604u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final SparseBooleanArray f605v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public e f606w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public a f607x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public RunnableC0009c f608y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public b f609z;

    public class a extends androidx.appcompat.view.menu.h {
        public a(Context context, androidx.appcompat.view.menu.l lVar, View view) {
            super(context, lVar, view, false, R.attr.actionOverflowMenuStyle, 0);
            if (!lVar.A.g()) {
                View view2 = c.this.f596m;
                this.f344f = view2 == null ? (View) c.this.f236k : view2;
            }
            d(c.this.A);
        }

        @Override // androidx.appcompat.view.menu.h
        public void c() {
            c cVar = c.this;
            cVar.f607x = null;
            cVar.B = 0;
            super.c();
        }
    }

    public class b extends ActionMenuItemView.b {
        public b() {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    public class RunnableC0009c implements Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public e f612d;

        public RunnableC0009c(e eVar) {
            this.f612d = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.appcompat.view.menu.e.a aVar;
            androidx.appcompat.view.menu.e eVar = c.this.f231f;
            if (eVar != null && (aVar = eVar.f289e) != null) {
                aVar.a(eVar);
            }
            View view = (View) c.this.f236k;
            if (view != null && view.getWindowToken() != null && this.f612d.f()) {
                c.this.f606w = this.f612d;
            }
            c.this.f608y = null;
        }
    }

    public class d extends n implements ActionMenuView.a {

        public class a extends i0 {
            public a(View view, c cVar) {
                super(view);
            }

            @Override // androidx.appcompat.widget.i0
            public j.f b() {
                e eVar = c.this.f606w;
                if (eVar == null) {
                    return null;
                }
                return eVar.a();
            }

            @Override // androidx.appcompat.widget.i0
            public boolean c() {
                c.this.q();
                return true;
            }

            @Override // androidx.appcompat.widget.i0
            public boolean d() {
                c cVar = c.this;
                if (cVar.f608y != null) {
                    return false;
                }
                cVar.i();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            setTooltipText(getContentDescription());
            setOnTouchListener(new a(this, c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            c.this.q();
            return true;
        }

        @Override // android.widget.ImageView
        public boolean setFrame(int i3, int i4, int i5, int i6) {
            boolean frame = super.setFrame(i3, i4, i5, i6);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                background.setHotspotBounds(paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    public class e extends androidx.appcompat.view.menu.h {
        public e(Context context, androidx.appcompat.view.menu.e eVar, View view, boolean z3) {
            super(context, eVar, view, z3, R.attr.actionOverflowMenuStyle, 0);
            this.f345g = 8388613;
            d(c.this.A);
        }

        @Override // androidx.appcompat.view.menu.h
        public void c() {
            androidx.appcompat.view.menu.e eVar = c.this.f231f;
            if (eVar != null) {
                eVar.c(true);
            }
            c.this.f606w = null;
            super.c();
        }
    }

    public class f implements androidx.appcompat.view.menu.i.a {
        public f() {
        }

        @Override // androidx.appcompat.view.menu.i.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z3) {
            if (eVar instanceof androidx.appcompat.view.menu.l) {
                eVar.k().c(false);
            }
            androidx.appcompat.view.menu.i.a aVar = c.this.f233h;
            if (aVar != null) {
                aVar.b(eVar, z3);
            }
        }

        @Override // androidx.appcompat.view.menu.i.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            c cVar = c.this;
            if (eVar == cVar.f231f) {
                return false;
            }
            cVar.B = ((androidx.appcompat.view.menu.l) eVar).A.f312a;
            androidx.appcompat.view.menu.i.a aVar = cVar.f233h;
            if (aVar != null) {
                return aVar.c(eVar);
            }
            return false;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class g implements Parcelable {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f618d;

        public class a implements Parcelable.Creator<g> {
            @Override // android.os.Parcelable.Creator
            public g createFromParcel(Parcel parcel) {
                return new g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public g[] newArray(int i3) {
                return new g[i3];
            }
        }

        public g() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.f618d);
        }

        public g(Parcel parcel) {
            this.f618d = parcel.readInt();
        }
    }

    public c(Context context) {
        super(context, R.layout.abc_action_menu_layout, R.layout.abc_action_menu_item_layout);
        this.f605v = new SparseBooleanArray();
        this.A = new f();
    }

    public boolean a() {
        return i() | o();
    }

    @Override // androidx.appcompat.view.menu.i
    public void b(androidx.appcompat.view.menu.e eVar, boolean z3) {
        a();
        androidx.appcompat.view.menu.i.a aVar = this.f233h;
        if (aVar != null) {
            aVar.b(eVar, z3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View e(androidx.appcompat.view.menu.g gVar, View view, ViewGroup viewGroup) {
        View actionView = gVar.getActionView();
        if (actionView == null || gVar.f()) {
            androidx.appcompat.view.menu.j.a aVar = view instanceof androidx.appcompat.view.menu.j.a ? (androidx.appcompat.view.menu.j.a) view : (androidx.appcompat.view.menu.j.a) this.f232g.inflate(this.f235j, viewGroup, false);
            aVar.d(gVar, 0);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.f236k);
            if (this.f609z == null) {
                this.f609z = new b();
            }
            actionMenuItemView.setPopupCallback(this.f609z);
            actionView = (View) aVar;
        }
        actionView.setVisibility(gVar.C ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.i
    public boolean g(androidx.appcompat.view.menu.l lVar) {
        boolean z3 = false;
        if (!lVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.l lVar2 = lVar;
        while (true) {
            androidx.appcompat.view.menu.e eVar = lVar2.f374z;
            if (eVar == this.f231f) {
                break;
            }
            lVar2 = (androidx.appcompat.view.menu.l) eVar;
        }
        androidx.appcompat.view.menu.g gVar = lVar2.A;
        ViewGroup viewGroup = (ViewGroup) this.f236k;
        View view = null;
        view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if ((childAt instanceof androidx.appcompat.view.menu.j.a) && ((androidx.appcompat.view.menu.j.a) childAt).getItemData() == gVar) {
                    view = childAt;
                    break;
                }
            }
        }
        if (view == null) {
            return false;
        }
        this.B = lVar.A.f312a;
        int size = lVar.size();
        for (int i4 = 0; i4 < size; i4++) {
            MenuItem item = lVar.getItem(i4);
            if (item.isVisible() && item.getIcon() != null) {
                z3 = true;
                break;
            }
        }
        a aVar = new a(this.f230e, lVar, view);
        this.f607x = aVar;
        aVar.f346h = z3;
        j.d dVar = aVar.f348j;
        if (dVar != null) {
            dVar.r(z3);
        }
        if (!this.f607x.f()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
        androidx.appcompat.view.menu.i.a aVar2 = this.f233h;
        if (aVar2 != null) {
            aVar2.c(lVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean h() {
        int size;
        ArrayList<androidx.appcompat.view.menu.g> arrayListL;
        int i3;
        boolean z3;
        androidx.appcompat.view.menu.e eVar = this.f231f;
        if (eVar != null) {
            arrayListL = eVar.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i4 = this.f603t;
        int i5 = this.f602s;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.f236k;
        int i6 = 0;
        boolean z4 = false;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            i3 = 2;
            z3 = true;
            if (i6 >= size) {
                break;
            }
            androidx.appcompat.view.menu.g gVar = arrayListL.get(i6);
            int i9 = gVar.f336y;
            if ((i9 & 2) == 2) {
                i8++;
            } else if ((i9 & 1) == 1) {
                i7++;
            } else {
                z4 = true;
            }
            if (this.f604u && gVar.C) {
                i4 = 0;
            }
            i6++;
        }
        if (this.f599p && (z4 || i7 + i8 > i4)) {
            i4--;
        }
        int i10 = i4 - i8;
        SparseBooleanArray sparseBooleanArray = this.f605v;
        sparseBooleanArray.clear();
        int i11 = 0;
        int i12 = 0;
        while (i11 < size) {
            androidx.appcompat.view.menu.g gVar2 = arrayListL.get(i11);
            int i13 = gVar2.f336y;
            if ((i13 & 2) == i3 ? z3 : false) {
                View viewE = e(gVar2, null, viewGroup);
                viewE.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewE.getMeasuredWidth();
                i5 -= measuredWidth;
                if (i12 == 0) {
                    i12 = measuredWidth;
                }
                int i14 = gVar2.f313b;
                if (i14 != 0) {
                    sparseBooleanArray.put(i14, z3);
                }
                gVar2.l(z3);
            } else {
                if ((i13 & 1) == z3 ? z3 : false) {
                    int i15 = gVar2.f313b;
                    boolean z5 = sparseBooleanArray.get(i15);
                    boolean z6 = ((i10 > 0 || z5) && i5 > 0) ? z3 : false;
                    if (z6) {
                        View viewE2 = e(gVar2, null, viewGroup);
                        viewE2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewE2.getMeasuredWidth();
                        i5 -= measuredWidth2;
                        if (i12 == 0) {
                            i12 = measuredWidth2;
                        }
                        z6 &= i5 + i12 > 0;
                    }
                    if (z6 && i15 != 0) {
                        sparseBooleanArray.put(i15, true);
                    } else if (z5) {
                        sparseBooleanArray.put(i15, false);
                        for (int i16 = 0; i16 < i11; i16++) {
                            androidx.appcompat.view.menu.g gVar3 = arrayListL.get(i16);
                            if (gVar3.f313b == i15) {
                                if (gVar3.g()) {
                                    i10++;
                                }
                                gVar3.l(false);
                            }
                        }
                    }
                    if (z6) {
                        i10--;
                    }
                    gVar2.l(z6);
                } else {
                    gVar2.l(false);
                }
                i11++;
                i3 = 2;
                z3 = true;
            }
            i11++;
            i3 = 2;
            z3 = true;
        }
        return z3;
    }

    public boolean i() {
        Object obj;
        RunnableC0009c runnableC0009c = this.f608y;
        if (runnableC0009c != null && (obj = this.f236k) != null) {
            ((View) obj).removeCallbacks(runnableC0009c);
            this.f608y = null;
            return true;
        }
        e eVar = this.f606w;
        if (eVar == null) {
            return false;
        }
        if (eVar.b()) {
            eVar.f348j.dismiss();
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.i
    public Parcelable j() {
        g gVar = new g();
        gVar.f618d = this.B;
        return gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.i
    public void k(boolean z3) {
        int i3;
        boolean z4;
        ViewGroup viewGroup = (ViewGroup) this.f236k;
        ArrayList<androidx.appcompat.view.menu.g> arrayList = null;
        boolean z5 = false;
        if (viewGroup != null) {
            androidx.appcompat.view.menu.e eVar = this.f231f;
            if (eVar != null) {
                eVar.i();
                ArrayList<androidx.appcompat.view.menu.g> arrayListL = this.f231f.l();
                int size = arrayListL.size();
                i3 = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    androidx.appcompat.view.menu.g gVar = arrayListL.get(i4);
                    if (gVar.g()) {
                        View childAt = viewGroup.getChildAt(i3);
                        androidx.appcompat.view.menu.g itemData = childAt instanceof androidx.appcompat.view.menu.j.a ? ((androidx.appcompat.view.menu.j.a) childAt).getItemData() : null;
                        View viewE = e(gVar, childAt, viewGroup);
                        if (gVar != itemData) {
                            viewE.setPressed(false);
                            viewE.jumpDrawablesToCurrentState();
                        }
                        if (viewE != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewE.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewE);
                            }
                            ((ViewGroup) this.f236k).addView(viewE, i3);
                        }
                        i3++;
                    }
                }
            } else {
                i3 = 0;
            }
            while (i3 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i3) == this.f596m) {
                    z4 = false;
                } else {
                    viewGroup.removeViewAt(i3);
                    z4 = true;
                }
                if (!z4) {
                    i3++;
                }
            }
        }
        ((View) this.f236k).requestLayout();
        androidx.appcompat.view.menu.e eVar2 = this.f231f;
        if (eVar2 != null) {
            eVar2.i();
            ArrayList<androidx.appcompat.view.menu.g> arrayList2 = eVar2.f293i;
            int size2 = arrayList2.size();
            for (int i5 = 0; i5 < size2; i5++) {
                i0.b bVar = arrayList2.get(i5).A;
            }
        }
        androidx.appcompat.view.menu.e eVar3 = this.f231f;
        if (eVar3 != null) {
            eVar3.i();
            arrayList = eVar3.f294j;
        }
        if (this.f599p && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z5 = !arrayList.get(0).C;
            } else if (size3 > 0) {
                z5 = true;
            }
        }
        if (z5) {
            if (this.f596m == null) {
                this.f596m = new d(this.f229d);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f596m.getParent();
            if (viewGroup3 != this.f236k) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f596m);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f236k;
                d dVar = this.f596m;
                ActionMenuView.c cVarGenerateDefaultLayoutParams = actionMenuView.generateDefaultLayoutParams();
                cVarGenerateDefaultLayoutParams.f432a = true;
                actionMenuView.addView(dVar, cVarGenerateDefaultLayoutParams);
            }
        } else {
            d dVar2 = this.f596m;
            if (dVar2 != null) {
                Object parent = dVar2.getParent();
                Object obj = this.f236k;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f596m);
                }
            }
        }
        ((ActionMenuView) this.f236k).setOverflowReserved(this.f599p);
    }

    @Override // androidx.appcompat.view.menu.i
    public void l(Context context, androidx.appcompat.view.menu.e eVar) {
        this.f230e = context;
        LayoutInflater.from(context);
        this.f231f = eVar;
        Resources resources = context.getResources();
        if (!this.f600q) {
            this.f599p = true;
        }
        int i3 = 2;
        this.f601r = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i4 = configuration.screenWidthDp;
        int i5 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i4 > 600 || ((i4 > 960 && i5 > 720) || (i4 > 720 && i5 > 960))) {
            i3 = 5;
        } else if (i4 >= 500 || ((i4 > 640 && i5 > 480) || (i4 > 480 && i5 > 640))) {
            i3 = 4;
        } else if (i4 >= 360) {
            i3 = 3;
        }
        this.f603t = i3;
        int measuredWidth = this.f601r;
        if (this.f599p) {
            if (this.f596m == null) {
                d dVar = new d(this.f229d);
                this.f596m = dVar;
                if (this.f598o) {
                    dVar.setImageDrawable(this.f597n);
                    this.f597n = null;
                    this.f598o = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f596m.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f596m.getMeasuredWidth();
        } else {
            this.f596m = null;
        }
        this.f602s = measuredWidth;
        float f4 = resources.getDisplayMetrics().density;
    }

    @Override // androidx.appcompat.view.menu.i
    public void m(Parcelable parcelable) {
        int i3;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof g) && (i3 = ((g) parcelable).f618d) > 0 && (menuItemFindItem = this.f231f.findItem(i3)) != null) {
            g((androidx.appcompat.view.menu.l) menuItemFindItem.getSubMenu());
        }
    }

    public boolean o() {
        a aVar = this.f607x;
        if (aVar == null) {
            return false;
        }
        if (!aVar.b()) {
            return true;
        }
        aVar.f348j.dismiss();
        return true;
    }

    public boolean p() {
        e eVar = this.f606w;
        return eVar != null && eVar.b();
    }

    public boolean q() {
        androidx.appcompat.view.menu.e eVar;
        if (!this.f599p || p() || (eVar = this.f231f) == null || this.f236k == null || this.f608y != null) {
            return false;
        }
        eVar.i();
        if (eVar.f294j.isEmpty()) {
            return false;
        }
        RunnableC0009c runnableC0009c = new RunnableC0009c(new e(this.f230e, this.f231f, this.f596m, true));
        this.f608y = runnableC0009c;
        ((View) this.f236k).post(runnableC0009c);
        return true;
    }
}

package androidx.viewpager2.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.fragment.app.i0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w;
import i0.o;
import i0.r;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f2314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f2315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.viewpager2.widget.a f2316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2318h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecyclerView.g f2319i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LinearLayoutManager f2320j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2321k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Parcelable f2322l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public RecyclerView f2323m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public w f2324n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.viewpager2.widget.c f2325o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public androidx.viewpager2.widget.a f2326p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public i0 f2327q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.viewpager2.widget.b f2328r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RecyclerView.j f2329s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2330t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2331u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2332v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public b f2333w;

    public class a extends c {
        public a() {
            super(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public void a() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f2318h = true;
            viewPager2.f2325o.f2362l = true;
        }
    }

    public abstract class b {
        public b(ViewPager2 viewPager2, a aVar) {
        }

        public abstract void a(androidx.viewpager2.widget.a aVar, RecyclerView recyclerView);

        public abstract void b();
    }

    public static abstract class c extends RecyclerView.g {
        public c(a aVar) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public final void b(int i3, int i4) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public final void c(int i3, int i4, Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public final void d(int i3, int i4) {
            a();
        }
    }

    public class d extends LinearLayoutManager {
        public d(Context context) {
            super(1, false);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void K0(RecyclerView.y yVar, int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.K0(yVar, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public void b0(RecyclerView.t tVar, RecyclerView.y yVar, j0.b bVar) {
            super.b0(tVar, yVar, bVar);
            Objects.requireNonNull(ViewPager2.this.f2333w);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public boolean o0(RecyclerView.t tVar, RecyclerView.y yVar, int i3, Bundle bundle) {
            Objects.requireNonNull(ViewPager2.this.f2333w);
            return super.o0(tVar, yVar, i3, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public boolean u0(RecyclerView recyclerView, View view, Rect rect, boolean z3, boolean z4) {
            return false;
        }
    }

    public static abstract class e {
        public void a(int i3) {
        }

        public void b(int i3, float f4, int i4) {
        }

        public void c(int i3) {
        }
    }

    public class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j0.d f2335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j0.d f2336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public RecyclerView.g f2337c;

        public class a implements j0.d {
            public a() {
            }

            @Override // j0.d
            public boolean a(View view, j0.d.a aVar) {
                f.this.c(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        public class b implements j0.d {
            public b() {
            }

            @Override // j0.d
            public boolean a(View view, j0.d.a aVar) {
                f.this.c(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        public class c extends c {
            public c() {
                super(null);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.g
            public void a() {
                f.this.d();
            }
        }

        public f() {
            super(ViewPager2.this, null);
            this.f2335a = new a();
            this.f2336b = new b();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.b
        public void a(androidx.viewpager2.widget.a aVar, RecyclerView recyclerView) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            recyclerView.setImportantForAccessibility(2);
            this.f2337c = new c();
            if (ViewPager2.this.getImportantForAccessibility() == 0) {
                ViewPager2.this.setImportantForAccessibility(1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.b
        public void b() {
            d();
        }

        public void c(int i3) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.f2331u) {
                viewPager2.d(i3, true);
            }
        }

        public void d() {
            int iC;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i3 = R.id.accessibilityActionPageLeft;
            o.l(viewPager2, R.id.accessibilityActionPageLeft);
            o.m(R.id.accessibilityActionPageRight, viewPager2);
            o.i(viewPager2, 0);
            o.m(R.id.accessibilityActionPageUp, viewPager2);
            o.i(viewPager2, 0);
            o.m(R.id.accessibilityActionPageDown, viewPager2);
            o.i(viewPager2, 0);
            if (ViewPager2.this.getAdapter() == null || (iC = ViewPager2.this.getAdapter().c()) == 0) {
                return;
            }
            ViewPager2 viewPager3 = ViewPager2.this;
            if (viewPager3.f2331u) {
                if (viewPager3.getOrientation() != 0) {
                    if (ViewPager2.this.f2317g < iC - 1) {
                        o.n(viewPager2, new j0.b.a(R.id.accessibilityActionPageDown, null), null, this.f2335a);
                    }
                    if (ViewPager2.this.f2317g > 0) {
                        o.n(viewPager2, new j0.b.a(R.id.accessibilityActionPageUp, null), null, this.f2336b);
                        return;
                    }
                    return;
                }
                boolean zA = ViewPager2.this.a();
                int i4 = zA ? 16908360 : 16908361;
                if (zA) {
                    i3 = 16908361;
                }
                if (ViewPager2.this.f2317g < iC - 1) {
                    o.n(viewPager2, new j0.b.a(i4, null), null, this.f2335a);
                }
                if (ViewPager2.this.f2317g > 0) {
                    o.n(viewPager2, new j0.b.a(i3, null), null, this.f2336b);
                }
            }
        }
    }

    public interface g {
        void a(View view, float f4);
    }

    public class h extends w {
        public h() {
        }

        @Override // androidx.recyclerview.widget.w, androidx.recyclerview.widget.c0
        public View c(RecyclerView.m mVar) {
            if (((androidx.viewpager2.widget.c) ViewPager2.this.f2327q.f1350c).f2363m) {
                return null;
            }
            return super.c(mVar);
        }
    }

    public class i extends RecyclerView {
        public i(Context context) {
            super(context, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            Objects.requireNonNull(ViewPager2.this.f2333w);
            return super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f2317g);
            accessibilityEvent.setToIndex(ViewPager2.this.f2317g);
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.f2331u && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.f2331u && super.onTouchEvent(motionEvent);
        }
    }

    public static class k implements Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f2346d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final RecyclerView f2347e;

        public k(int i3, RecyclerView recyclerView) {
            this.f2346d = i3;
            this.f2347e = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2347e.j0(this.f2346d);
        }
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2314d = new Rect();
        this.f2315e = new Rect();
        this.f2316f = new androidx.viewpager2.widget.a(3);
        this.f2318h = false;
        this.f2319i = new a();
        this.f2321k = -1;
        this.f2329s = null;
        this.f2330t = false;
        this.f2331u = true;
        this.f2332v = -1;
        this.f2333w = new f();
        i iVar = new i(context);
        this.f2323m = iVar;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        iVar.setId(View.generateViewId());
        this.f2323m.setDescendantFocusability(131072);
        d dVar = new d(context);
        this.f2320j = dVar;
        this.f2323m.setLayoutManager(dVar);
        this.f2323m.setScrollingTouchSlop(1);
        int[] iArr = f1.a.f3765a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            this.f2323m.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            RecyclerView recyclerView = this.f2323m;
            g1.c cVar = new g1.c(this);
            if (recyclerView.E == null) {
                recyclerView.E = new ArrayList();
            }
            recyclerView.E.add(cVar);
            androidx.viewpager2.widget.c cVar2 = new androidx.viewpager2.widget.c(this);
            this.f2325o = cVar2;
            this.f2327q = new i0(this, cVar2, this.f2323m);
            h hVar = new h();
            this.f2324n = hVar;
            hVar.a(this.f2323m);
            this.f2323m.h(this.f2325o);
            androidx.viewpager2.widget.a aVar = new androidx.viewpager2.widget.a(3);
            this.f2326p = aVar;
            this.f2325o.f2351a = aVar;
            androidx.viewpager2.widget.d dVar2 = new androidx.viewpager2.widget.d(this);
            androidx.viewpager2.widget.e eVar = new androidx.viewpager2.widget.e(this);
            aVar.f2348a.add(dVar2);
            this.f2326p.f2348a.add(eVar);
            this.f2333w.a(this.f2326p, this.f2323m);
            androidx.viewpager2.widget.a aVar2 = this.f2326p;
            aVar2.f2348a.add(this.f2316f);
            androidx.viewpager2.widget.b bVar = new androidx.viewpager2.widget.b(this.f2320j);
            this.f2328r = bVar;
            this.f2326p.f2348a.add(bVar);
            RecyclerView recyclerView2 = this.f2323m;
            attachViewToParent(recyclerView2, 0, recyclerView2.getLayoutParams());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public boolean a() {
        return this.f2320j.I() == 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        RecyclerView.e adapter;
        if (this.f2321k == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.f2322l;
        if (parcelable != null) {
            if (adapter instanceof androidx.viewpager2.adapter.g) {
                ((androidx.viewpager2.adapter.g) adapter).b(parcelable);
            }
            this.f2322l = null;
        }
        int iMax = Math.max(0, Math.min(this.f2321k, adapter.c() - 1));
        this.f2317g = iMax;
        this.f2321k = -1;
        this.f2323m.g0(iMax);
        ((f) this.f2333w).d();
    }

    public void c(int i3, boolean z3) {
        if (((androidx.viewpager2.widget.c) this.f2327q.f1350c).f2363m) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        d(i3, z3);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i3) {
        return this.f2323m.canScrollHorizontally(i3);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i3) {
        return this.f2323m.canScrollVertically(i3);
    }

    public void d(int i3, boolean z3) {
        RecyclerView.e adapter = getAdapter();
        if (adapter == null) {
            if (this.f2321k != -1) {
                this.f2321k = Math.max(i3, 0);
                return;
            }
            return;
        }
        if (adapter.c() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i3, 0), adapter.c() - 1);
        int i4 = this.f2317g;
        if (iMin == i4) {
            if (this.f2325o.f2356f == 0) {
                return;
            }
        }
        if (iMin == i4 && z3) {
            return;
        }
        double d4 = i4;
        this.f2317g = iMin;
        ((f) this.f2333w).d();
        androidx.viewpager2.widget.c cVar = this.f2325o;
        if (!(cVar.f2356f == 0)) {
            cVar.f();
            androidx.viewpager2.widget.c.a aVar = cVar.f2357g;
            d4 = ((double) aVar.f2364a) + ((double) aVar.f2365b);
        }
        androidx.viewpager2.widget.c cVar2 = this.f2325o;
        cVar2.f2355e = z3 ? 2 : 3;
        cVar2.f2363m = false;
        boolean z4 = cVar2.f2359i != iMin;
        cVar2.f2359i = iMin;
        cVar2.d(2);
        if (z4) {
            cVar2.c(iMin);
        }
        if (!z3) {
            this.f2323m.g0(iMin);
            return;
        }
        double d5 = iMin;
        if (Math.abs(d5 - d4) <= 3.0d) {
            this.f2323m.j0(iMin);
            return;
        }
        this.f2323m.g0(d5 > d4 ? iMin - 3 : iMin + 3);
        RecyclerView recyclerView = this.f2323m;
        recyclerView.post(new k(iMin, recyclerView));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof j) {
            int i3 = ((j) parcelable).f2343d;
            sparseArray.put(this.f2323m.getId(), sparseArray.get(i3));
            sparseArray.remove(i3);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        b();
    }

    public void e() {
        w wVar = this.f2324n;
        if (wVar == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewC = wVar.c(this.f2320j);
        if (viewC == null) {
            return;
        }
        int iP = this.f2320j.P(viewC);
        if (iP != this.f2317g && getScrollState() == 0) {
            this.f2326p.c(iP);
        }
        this.f2318h = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        b bVar = this.f2333w;
        Objects.requireNonNull(bVar);
        if (!(bVar instanceof f)) {
            return super.getAccessibilityClassName();
        }
        Objects.requireNonNull(this.f2333w);
        return "androidx.viewpager.widget.ViewPager";
    }

    public RecyclerView.e getAdapter() {
        return this.f2323m.getAdapter();
    }

    public int getCurrentItem() {
        return this.f2317g;
    }

    public int getItemDecorationCount() {
        return this.f2323m.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f2332v;
    }

    public int getOrientation() {
        return this.f2320j.f1843p;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f2323m;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f2325o.f2356f;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int iC;
        int iC2;
        int iC3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        f fVar = (f) this.f2333w;
        if (ViewPager2.this.getAdapter() == null) {
            iC = 0;
            iC2 = 0;
        } else if (ViewPager2.this.getOrientation() == 1) {
            iC = ViewPager2.this.getAdapter().c();
            iC2 = 0;
        } else {
            iC2 = ViewPager2.this.getAdapter().c();
            iC = 0;
        }
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) j0.b.C0057b.a(iC, iC2, false, 0).f4180a);
        RecyclerView.e adapter = ViewPager2.this.getAdapter();
        if (adapter == null || (iC3 = adapter.c()) == 0) {
            return;
        }
        ViewPager2 viewPager2 = ViewPager2.this;
        if (viewPager2.f2331u) {
            if (viewPager2.f2317g > 0) {
                accessibilityNodeInfo.addAction(8192);
            }
            if (ViewPager2.this.f2317g < iC3 - 1) {
                accessibilityNodeInfo.addAction(4096);
            }
            accessibilityNodeInfo.setScrollable(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        int measuredWidth = this.f2323m.getMeasuredWidth();
        int measuredHeight = this.f2323m.getMeasuredHeight();
        this.f2314d.left = getPaddingLeft();
        this.f2314d.right = (i5 - i3) - getPaddingRight();
        this.f2314d.top = getPaddingTop();
        this.f2314d.bottom = (i6 - i4) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f2314d, this.f2315e);
        RecyclerView recyclerView = this.f2323m;
        Rect rect = this.f2315e;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f2318h) {
            e();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        measureChild(this.f2323m, i3, i4);
        int measuredWidth = this.f2323m.getMeasuredWidth();
        int measuredHeight = this.f2323m.getMeasuredHeight();
        int measuredState = this.f2323m.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(ViewGroup.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i3, measuredState), ViewGroup.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i4, measuredState << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof j)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        j jVar = (j) parcelable;
        super.onRestoreInstanceState(jVar.getSuperState());
        this.f2321k = jVar.f2344e;
        this.f2322l = jVar.f2345f;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        j jVar = new j(super.onSaveInstanceState());
        jVar.f2343d = this.f2323m.getId();
        int i3 = this.f2321k;
        if (i3 == -1) {
            i3 = this.f2317g;
        }
        jVar.f2344e = i3;
        Parcelable parcelable = this.f2322l;
        if (parcelable != null) {
            jVar.f2345f = parcelable;
        } else {
            Object adapter = this.f2323m.getAdapter();
            if (adapter instanceof androidx.viewpager2.adapter.g) {
                jVar.f2345f = ((androidx.viewpager2.adapter.g) adapter).a();
            }
        }
        return jVar;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i3, Bundle bundle) {
        Objects.requireNonNull((f) this.f2333w);
        if (!(i3 == 8192 || i3 == 4096)) {
            return super.performAccessibilityAction(i3, bundle);
        }
        f fVar = (f) this.f2333w;
        Objects.requireNonNull(fVar);
        if (!(i3 == 8192 || i3 == 4096)) {
            throw new IllegalStateException();
        }
        fVar.c(i3 == 8192 ? ViewPager2.this.getCurrentItem() - 1 : ViewPager2.this.getCurrentItem() + 1);
        return true;
    }

    public void setAdapter(RecyclerView.e eVar) {
        RecyclerView.e adapter = this.f2323m.getAdapter();
        f fVar = (f) this.f2333w;
        Objects.requireNonNull(fVar);
        if (adapter != null) {
            adapter.f1956a.unregisterObserver(fVar.f2337c);
        }
        if (adapter != null) {
            adapter.f1956a.unregisterObserver(this.f2319i);
        }
        this.f2323m.setAdapter(eVar);
        this.f2317g = 0;
        b();
        f fVar2 = (f) this.f2333w;
        fVar2.d();
        if (eVar != null) {
            eVar.f1956a.registerObserver(fVar2.f2337c);
        }
        if (eVar != null) {
            eVar.f1956a.registerObserver(this.f2319i);
        }
    }

    public void setCurrentItem(int i3) {
        c(i3, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i3) {
        super.setLayoutDirection(i3);
        ((f) this.f2333w).d();
    }

    public void setOffscreenPageLimit(int i3) {
        if (i3 < 1 && i3 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f2332v = i3;
        this.f2323m.requestLayout();
    }

    public void setOrientation(int i3) {
        this.f2320j.n1(i3);
        ((f) this.f2333w).d();
    }

    public void setPageTransformer(g gVar) {
        if (gVar != null) {
            if (!this.f2330t) {
                this.f2329s = this.f2323m.getItemAnimator();
                this.f2330t = true;
            }
            this.f2323m.setItemAnimator(null);
        } else if (this.f2330t) {
            this.f2323m.setItemAnimator(this.f2329s);
            this.f2329s = null;
            this.f2330t = false;
        }
        androidx.viewpager2.widget.b bVar = this.f2328r;
        if (gVar == bVar.f2350b) {
            return;
        }
        bVar.f2350b = gVar;
        if (gVar == null) {
            return;
        }
        androidx.viewpager2.widget.c cVar = this.f2325o;
        cVar.f();
        androidx.viewpager2.widget.c.a aVar = cVar.f2357g;
        double d4 = ((double) aVar.f2364a) + ((double) aVar.f2365b);
        int i3 = (int) d4;
        float f4 = (float) (d4 - ((double) i3));
        this.f2328r.b(i3, f4, Math.round(getPageSize() * f4));
    }

    public void setUserInputEnabled(boolean z3) {
        this.f2331u = z3;
        ((f) this.f2333w).d();
    }

    public static class j extends View.BaseSavedState {
        public static final Parcelable.Creator<j> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2343d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2344e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Parcelable f2345f;

        public static class a implements Parcelable.ClassLoaderCreator<j> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new j(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new j[i3];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public j createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new j(parcel, classLoader);
            }
        }

        public j(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2343d = parcel.readInt();
            this.f2344e = parcel.readInt();
            this.f2345f = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f2343d);
            parcel.writeInt(this.f2344e);
            parcel.writeParcelable(this.f2345f, i3);
        }

        public j(Parcelable parcelable) {
            super(parcelable);
        }
    }
}

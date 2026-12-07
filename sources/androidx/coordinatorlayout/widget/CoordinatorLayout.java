package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import i0.j;
import i0.k;
import i0.o;
import i0.r;
import i0.v;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements i0.h, i0.i {
    public static final p.e<Rect> A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f1089w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Class<?>[] f1090x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final ThreadLocal<Map<String, Constructor<c>>> f1091y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Comparator<View> f1092z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<View> f1093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p.c f1094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<View> f1095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<View> f1096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f1097h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f1098i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1099j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1100k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int[] f1101l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f1102m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f1103n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public g f1104o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1105p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public v f1106q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1107r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Drawable f1108s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f1109t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public k f1110u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final j f1111v;

    public class a implements k {
        public a() {
        }

        @Override // i0.k
        public v a(View view, v vVar) {
            CoordinatorLayout coordinatorLayout = CoordinatorLayout.this;
            if (!Objects.equals(coordinatorLayout.f1106q, vVar)) {
                coordinatorLayout.f1106q = vVar;
                boolean z3 = vVar.e() > 0;
                coordinatorLayout.f1107r = z3;
                coordinatorLayout.setWillNotDraw(!z3 && coordinatorLayout.getBackground() == null);
                if (!vVar.g()) {
                    int childCount = coordinatorLayout.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = coordinatorLayout.getChildAt(i3);
                        WeakHashMap<View, r> weakHashMap = o.f4062a;
                        if (childAt.getFitsSystemWindows() && ((f) childAt.getLayoutParams()).f1114a != null && vVar.g()) {
                            break;
                        }
                    }
                }
                coordinatorLayout.requestLayout();
            }
            return vVar;
        }
    }

    public interface b {
        c getBehavior();
    }

    public static abstract class c<V extends View> {
        public c() {
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v3, Rect rect) {
            return false;
        }

        public boolean b(CoordinatorLayout coordinatorLayout, V v3, View view) {
            return false;
        }

        public void c(f fVar) {
        }

        public boolean d(CoordinatorLayout coordinatorLayout, V v3, View view) {
            return false;
        }

        public void e(CoordinatorLayout coordinatorLayout, V v3, View view) {
        }

        public void f() {
        }

        public boolean g(CoordinatorLayout coordinatorLayout, V v3, MotionEvent motionEvent) {
            return false;
        }

        public boolean h(CoordinatorLayout coordinatorLayout, V v3, int i3) {
            return false;
        }

        public boolean i(CoordinatorLayout coordinatorLayout, V v3, int i3, int i4, int i5, int i6) {
            return false;
        }

        public boolean j(CoordinatorLayout coordinatorLayout, V v3, View view, float f4, float f5) {
            return false;
        }

        public void k(CoordinatorLayout coordinatorLayout, V v3, View view, int i3, int i4, int[] iArr, int i5) {
        }

        public void l(CoordinatorLayout coordinatorLayout, V v3, View view, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
            iArr[0] = iArr[0] + i5;
            iArr[1] = iArr[1] + i6;
        }

        public boolean m(CoordinatorLayout coordinatorLayout, V v3, Rect rect, boolean z3) {
            return false;
        }

        public void n(CoordinatorLayout coordinatorLayout, V v3, Parcelable parcelable) {
        }

        public Parcelable o(CoordinatorLayout coordinatorLayout, V v3) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        public boolean p(CoordinatorLayout coordinatorLayout, V v3, View view, View view2, int i3, int i4) {
            return false;
        }

        public void q(CoordinatorLayout coordinatorLayout, V v3, View view, int i3) {
        }

        public boolean r(CoordinatorLayout coordinatorLayout, V v3, MotionEvent motionEvent) {
            return false;
        }

        public c(Context context, AttributeSet attributeSet) {
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface d {
        Class<? extends c> value();
    }

    public class e implements ViewGroup.OnHierarchyChangeListener {
        public e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f1109t;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.r(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f1109t;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public class g implements ViewTreeObserver.OnPreDrawListener {
        public g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.r(0);
            return true;
        }
    }

    public static class i implements Comparator<View> {
        @Override // java.util.Comparator
        public int compare(View view, View view2) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            float z3 = view.getZ();
            float z4 = view2.getZ();
            if (z3 > z4) {
                return -1;
            }
            return z3 < z4 ? 1 : 0;
        }
    }

    static {
        Package r3 = CoordinatorLayout.class.getPackage();
        f1089w = r3 != null ? r3.getName() : null;
        f1092z = new i();
        f1090x = new Class[]{Context.class, AttributeSet.class};
        f1091y = new ThreadLocal<>();
        A = new h0.c(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.coordinatorLayoutStyle);
        this.f1093d = new ArrayList();
        this.f1094e = new p.c(1);
        this.f1095f = new ArrayList();
        this.f1096g = new ArrayList();
        this.f1097h = new int[2];
        this.f1098i = new int[2];
        this.f1111v = new j();
        int[] iArr = v.a.f4905a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.coordinatorLayoutStyle, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, R.attr.coordinatorLayoutStyle, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.f1101l = resources.getIntArray(resourceId);
            float f4 = resources.getDisplayMetrics().density;
            int length = this.f1101l.length;
            for (int i3 = 0; i3 < length; i3++) {
                int[] iArr2 = this.f1101l;
                iArr2[i3] = (int) (iArr2[i3] * f4);
            }
        }
        this.f1108s = typedArrayObtainStyledAttributes.getDrawable(1);
        typedArrayObtainStyledAttributes.recycle();
        z();
        super.setOnHierarchyChangeListener(new e());
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static Rect a() {
        Rect rect = (Rect) A.a();
        return rect == null ? new Rect() : rect;
    }

    public final void b(f fVar, Rect rect, int i3, int i4) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i3) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i4) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(iMax, iMax2, i3 + iMax, i4 + iMax2);
    }

    public void c(View view) {
        List list = (List) ((o.h) this.f1094e.f4537b).getOrDefault(view, null);
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            View view2 = (View) list.get(i3);
            c cVar = ((f) view2.getLayoutParams()).f1114a;
            if (cVar != null) {
                cVar.d(this, view2, view);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    public void d(View view, boolean z3, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z3) {
            h(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j3) {
        c cVar = ((f) view.getLayoutParams()).f1114a;
        if (cVar != null) {
            Objects.requireNonNull(cVar);
        }
        return super.drawChild(canvas, view, j3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1108s;
        boolean state = false;
        if (drawable != null && drawable.isStateful()) {
            state = false | drawable.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    public List<View> e(View view) {
        p.c cVar = this.f1094e;
        int i3 = ((o.h) cVar.f4537b).f4451f;
        ArrayList arrayList = null;
        for (int i4 = 0; i4 < i3; i4++) {
            ArrayList arrayList2 = (ArrayList) ((o.h) cVar.f4537b).s(i4);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(((o.h) cVar.f4537b).p(i4));
            }
        }
        this.f1096g.clear();
        if (arrayList != null) {
            this.f1096g.addAll(arrayList);
        }
        return this.f1096g;
    }

    public List<View> f(View view) {
        List list = (List) ((o.h) this.f1094e.f4537b).getOrDefault(view, null);
        this.f1096g.clear();
        if (list != null) {
            this.f1096g.addAll(list);
        }
        return this.f1096g;
    }

    @Override // i0.h
    public void g(View view, View view2, int i3, int i4) {
        j jVar = this.f1111v;
        if (i4 == 1) {
            jVar.f4058b = i3;
        } else {
            jVar.f4057a = i3;
        }
        this.f1103n = view2;
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            ((f) getChildAt(i5).getLayoutParams()).a(i4);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        v();
        return Collections.unmodifiableList(this.f1093d);
    }

    public final v getLastWindowInsets() {
        return this.f1106q;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f1111v.a();
    }

    public Drawable getStatusBarBackground() {
        return this.f1108s;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public void h(View view, Rect rect) {
        ThreadLocal<Matrix> threadLocal = w.a.f4911a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal<Matrix> threadLocal2 = w.a.f4911a;
        Matrix matrix = threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        w.a.a(this, view, matrix);
        ThreadLocal<RectF> threadLocal3 = w.a.f4912b;
        RectF rectF = threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public final void i(int i3, Rect rect, Rect rect2, f fVar, int i4, int i5) {
        int iWidth;
        int iHeight;
        int i6 = fVar.f1116c;
        if (i6 == 0) {
            i6 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i6, i3);
        int i7 = fVar.f1117d;
        if ((i7 & 7) == 0) {
            i7 |= 8388611;
        }
        if ((i7 & 112) == 0) {
            i7 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i7, i3);
        int i8 = absoluteGravity & 7;
        int i9 = absoluteGravity & 112;
        int i10 = absoluteGravity2 & 7;
        int i11 = absoluteGravity2 & 112;
        if (i10 != 1) {
            iWidth = i10 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i11 != 16) {
            iHeight = i11 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i8 == 1) {
            iWidth -= i4 / 2;
        } else if (i8 != 5) {
            iWidth -= i4;
        }
        if (i9 == 16) {
            iHeight -= i5 / 2;
        } else if (i9 != 80) {
            iHeight -= i5;
        }
        rect2.set(iWidth, iHeight, i4 + iWidth, i5 + iHeight);
    }

    public final int j(int i3) {
        int[] iArr = this.f1101l;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i3);
            return 0;
        }
        if (i3 >= 0 && i3 < iArr.length) {
            return iArr[i3];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i3 + " out of range for " + this);
        return 0;
    }

    @Override // i0.i
    public void k(View view, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
        c cVar;
        boolean z3;
        int iMin;
        int childCount = getChildCount();
        boolean z4 = false;
        int iMax = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i7) && (cVar = fVar.f1114a) != null) {
                    int[] iArr2 = this.f1097h;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.l(this, childAt, view, i3, i4, i5, i6, i7, iArr2);
                    int[] iArr3 = this.f1097h;
                    iMax = i5 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    if (i6 > 0) {
                        z3 = true;
                        iMin = Math.max(i8, this.f1097h[1]);
                    } else {
                        z3 = true;
                        iMin = Math.min(i8, this.f1097h[1]);
                    }
                    i8 = iMin;
                    z4 = z3;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + i8;
        if (z4) {
            r(1);
        }
    }

    @Override // i0.h
    public void l(View view, int i3, int i4, int i5, int i6, int i7) {
        k(view, i3, i4, i5, i6, 0, this.f1098i);
    }

    @Override // i0.h
    public void m(View view, int i3) {
        j jVar = this.f1111v;
        if (i3 == 1) {
            jVar.f4058b = 0;
        } else {
            jVar.f4057a = 0;
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.a(i3)) {
                c cVar = fVar.f1114a;
                if (cVar != null) {
                    cVar.q(this, childAt, view, i3);
                }
                fVar.b(i3, false);
                fVar.f1129p = false;
            }
        }
        this.f1103n = null;
    }

    @Override // i0.h
    public void n(View view, int i3, int i4, int[] iArr, int i5) {
        c cVar;
        int childCount = getChildCount();
        boolean z3 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i5) && (cVar = fVar.f1114a) != null) {
                    int[] iArr2 = this.f1097h;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.k(this, childAt, view, i3, i4, iArr2, i5);
                    int[] iArr3 = this.f1097h;
                    iMax = i3 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f1097h;
                    iMax2 = i4 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z3 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z3) {
            r(1);
        }
    }

    @Override // i0.h
    public boolean o(View view, View view2, int i3, int i4) {
        int childCount = getChildCount();
        boolean z3 = false;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                c cVar = fVar.f1114a;
                if (cVar != null) {
                    boolean zP = cVar.p(this, childAt, view, view2, i3, i4);
                    z3 |= zP;
                    fVar.b(i4, zP);
                } else {
                    fVar.b(i4, false);
                }
            }
        }
        return z3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        w(false);
        if (this.f1105p) {
            if (this.f1104o == null) {
                this.f1104o = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1104o);
        }
        if (this.f1106q == null) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            if (getFitsSystemWindows()) {
                requestApplyInsets();
            }
        }
        this.f1100k = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        w(false);
        if (this.f1105p && this.f1104o != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1104o);
        }
        View view = this.f1103n;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f1100k = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f1107r || this.f1108s == null) {
            return;
        }
        v vVar = this.f1106q;
        int iE = vVar != null ? vVar.e() : 0;
        if (iE > 0) {
            this.f1108s.setBounds(0, 0, getWidth(), iE);
            this.f1108s.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            w(true);
        }
        boolean zU = u(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            w(true);
        }
        return zU;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        c cVar;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        int layoutDirection = getLayoutDirection();
        int size = this.f1093d.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = this.f1093d.get(i7);
            if (view.getVisibility() != 8 && ((cVar = ((f) view.getLayoutParams()).f1114a) == null || !cVar.h(this, view, layoutDirection))) {
                s(view, layoutDirection);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x015d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0165  */
    /* JADX WARN: Code duplicated, block: B:81:0x0187  */
    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        boolean z3;
        int i5;
        int iMax;
        int i6;
        int i7;
        c cVar;
        f fVar;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z4;
        v();
        int childCount = getChildCount();
        int i14 = 0;
        int i15 = 0;
        while (true) {
            if (i15 >= childCount) {
                z3 = false;
                break;
            }
            View childAt = getChildAt(i15);
            p.c cVar2 = this.f1094e;
            int i16 = ((o.h) cVar2.f4537b).f4451f;
            int i17 = 0;
            while (true) {
                if (i17 < i16) {
                    ArrayList arrayList = (ArrayList) ((o.h) cVar2.f4537b).s(i17);
                    if (arrayList != null && arrayList.contains(childAt)) {
                        z4 = true;
                        break;
                    }
                    i17++;
                } else {
                    z4 = false;
                    break;
                }
            }
            if (z4) {
                z3 = true;
                break;
            }
            i15++;
        }
        if (z3 != this.f1105p) {
            if (z3) {
                if (this.f1100k) {
                    if (this.f1104o == null) {
                        this.f1104o = new g();
                    }
                    getViewTreeObserver().addOnPreDrawListener(this.f1104o);
                }
                this.f1105p = true;
            } else {
                if (this.f1100k && this.f1104o != null) {
                    getViewTreeObserver().removeOnPreDrawListener(this.f1104o);
                }
                this.f1105p = false;
            }
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        int layoutDirection = getLayoutDirection();
        boolean z5 = layoutDirection == 1;
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        int i18 = paddingLeft + paddingRight;
        int i19 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        boolean z6 = this.f1106q != null && getFitsSystemWindows();
        int size3 = this.f1093d.size();
        int i20 = suggestedMinimumWidth;
        int i21 = suggestedMinimumHeight;
        int iCombineMeasuredStates = 0;
        int i22 = 0;
        while (i22 < size3) {
            View view = this.f1093d.get(i22);
            if (view.getVisibility() == 8) {
                i12 = i22;
                i9 = size3;
                i10 = paddingLeft;
            } else {
                f fVar2 = (f) view.getLayoutParams();
                int i23 = fVar2.f1118e;
                if (i23 < 0 || mode == 0) {
                    i5 = iCombineMeasuredStates;
                } else {
                    int iJ = j(i23);
                    int i24 = fVar2.f1116c;
                    if (i24 == 0) {
                        i24 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i24, layoutDirection) & 7;
                    i5 = iCombineMeasuredStates;
                    if ((absoluteGravity == 3 && !z5) || (absoluteGravity == 5 && z5)) {
                        iMax = Math.max(0, (size - paddingRight) - iJ);
                    } else if ((absoluteGravity != 5 || z5) && !(absoluteGravity == 3 && z5)) {
                        i14 = 0;
                    } else {
                        iMax = Math.max(0, iJ - paddingLeft);
                    }
                    if (z6 || view.getFitsSystemWindows()) {
                        i6 = i3;
                        i7 = i4;
                    } else {
                        int iD = this.f1106q.d() + this.f1106q.c();
                        int iB = this.f1106q.b() + this.f1106q.e();
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iD, mode);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iB, mode2);
                        i6 = iMakeMeasureSpec;
                        i7 = iMakeMeasureSpec2;
                    }
                    cVar = fVar2.f1114a;
                    if (cVar != null) {
                        fVar = fVar2;
                        i11 = i5;
                        i12 = i22;
                        i8 = i21;
                        i10 = paddingLeft;
                        i13 = i20;
                        i9 = size3;
                        if (!cVar.i(this, view, i6, iMax, i7, 0)) {
                        }
                        f fVar3 = fVar;
                        int iMax2 = Math.max(i13, view.getMeasuredWidth() + i18 + ((ViewGroup.MarginLayoutParams) fVar3).leftMargin + ((ViewGroup.MarginLayoutParams) fVar3).rightMargin);
                        int iMax3 = Math.max(i8, view.getMeasuredHeight() + i19 + ((ViewGroup.MarginLayoutParams) fVar3).topMargin + ((ViewGroup.MarginLayoutParams) fVar3).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i11, view.getMeasuredState());
                        i20 = iMax2;
                        i21 = iMax3;
                    } else {
                        fVar = fVar2;
                        i8 = i21;
                        i9 = size3;
                        i10 = paddingLeft;
                        i11 = i5;
                        i12 = i22;
                        i13 = i20;
                    }
                    measureChildWithMargins(view, i6, iMax, i7, 0);
                    f fVar4 = fVar;
                    int iMax4 = Math.max(i13, view.getMeasuredWidth() + i18 + ((ViewGroup.MarginLayoutParams) fVar4).leftMargin + ((ViewGroup.MarginLayoutParams) fVar4).rightMargin);
                    int iMax5 = Math.max(i8, view.getMeasuredHeight() + i19 + ((ViewGroup.MarginLayoutParams) fVar4).topMargin + ((ViewGroup.MarginLayoutParams) fVar4).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i11, view.getMeasuredState());
                    i20 = iMax4;
                    i21 = iMax5;
                }
                iMax = i14;
                if (z6) {
                    i6 = i3;
                    i7 = i4;
                } else {
                    i6 = i3;
                    i7 = i4;
                }
                cVar = fVar2.f1114a;
                if (cVar != null) {
                    fVar = fVar2;
                    i11 = i5;
                    i12 = i22;
                    i8 = i21;
                    i10 = paddingLeft;
                    i13 = i20;
                    i9 = size3;
                    if (!cVar.i(this, view, i6, iMax, i7, 0)) {
                    }
                    f fVar5 = fVar;
                    int iMax6 = Math.max(i13, view.getMeasuredWidth() + i18 + ((ViewGroup.MarginLayoutParams) fVar5).leftMargin + ((ViewGroup.MarginLayoutParams) fVar5).rightMargin);
                    int iMax7 = Math.max(i8, view.getMeasuredHeight() + i19 + ((ViewGroup.MarginLayoutParams) fVar5).topMargin + ((ViewGroup.MarginLayoutParams) fVar5).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i11, view.getMeasuredState());
                    i20 = iMax6;
                    i21 = iMax7;
                } else {
                    fVar = fVar2;
                    i8 = i21;
                    i9 = size3;
                    i10 = paddingLeft;
                    i11 = i5;
                    i12 = i22;
                    i13 = i20;
                }
                measureChildWithMargins(view, i6, iMax, i7, 0);
                f fVar6 = fVar;
                int iMax8 = Math.max(i13, view.getMeasuredWidth() + i18 + ((ViewGroup.MarginLayoutParams) fVar6).leftMargin + ((ViewGroup.MarginLayoutParams) fVar6).rightMargin);
                int iMax9 = Math.max(i8, view.getMeasuredHeight() + i19 + ((ViewGroup.MarginLayoutParams) fVar6).topMargin + ((ViewGroup.MarginLayoutParams) fVar6).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(i11, view.getMeasuredState());
                i20 = iMax8;
                i21 = iMax9;
            }
            i22 = i12 + 1;
            paddingLeft = i10;
            size3 = i9;
            i14 = 0;
        }
        int i25 = iCombineMeasuredStates;
        setMeasuredDimension(View.resolveSizeAndState(i20, i3, (-16777216) & i25), View.resolveSizeAndState(i21, i4, i25 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f4, float f5, boolean z3) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0)) {
                    c cVar = fVar.f1114a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f4, float f5) {
        c cVar;
        int childCount = getChildCount();
        boolean zJ = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0) && (cVar = fVar.f1114a) != null) {
                    zJ |= cVar.j(this, childAt, view, f4, f5);
                }
            }
        }
        return zJ;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i3, int i4, int[] iArr) {
        n(view, i3, i4, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i3, int i4, int i5, int i6) {
        k(view, i3, i4, i5, i6, 0, this.f1098i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i3) {
        g(view, view2, i3, 0);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f4394d);
        SparseArray<Parcelable> sparseArray = hVar.f1132f;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            c cVar = p(childAt).f1114a;
            if (id != -1 && cVar != null && (parcelable2 = sparseArray.get(id)) != null) {
                cVar.n(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableO;
        h hVar = new h(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            c cVar = ((f) childAt.getLayoutParams()).f1114a;
            if (id != -1 && cVar != null && (parcelableO = cVar.o(this, childAt)) != null) {
                sparseArray.append(id, parcelableO);
            }
        }
        hVar.f1132f = sparseArray;
        return hVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i3) {
        return o(view, view2, i3, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        m(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029 A[PHI: r3
      0x0029: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:9:0x0020, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0035 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zU;
        boolean zR;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f1102m == null) {
            zU = u(motionEvent, 1);
            if (!zU) {
                zR = false;
            }
            motionEventObtain = null;
            if (this.f1102m == null) {
                zR |= super.onTouchEvent(motionEvent);
            } else if (zU) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                w(false);
            }
            return zR;
        }
        zU = false;
        c cVar = ((f) this.f1102m.getLayoutParams()).f1114a;
        if (cVar != null) {
            zR = cVar.r(this, this.f1102m, motionEvent);
        } else {
            zR = false;
        }
        motionEventObtain = null;
        if (this.f1102m == null) {
            zR |= super.onTouchEvent(motionEvent);
        } else if (zU) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked != 1) {
            w(false);
        } else {
            w(false);
        }
        return zR;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f p(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f1115b) {
            if (view instanceof b) {
                c behavior = ((b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                c cVar = fVar.f1114a;
                if (cVar != behavior) {
                    if (cVar != null) {
                        cVar.f();
                    }
                    fVar.f1114a = behavior;
                    fVar.f1115b = true;
                    if (behavior != null) {
                        behavior.c(fVar);
                    }
                }
                fVar.f1115b = true;
            } else {
                d dVar = null;
                for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                    dVar = (d) superclass.getAnnotation(d.class);
                    if (dVar != null) {
                        break;
                    }
                }
                if (dVar != null) {
                    try {
                        c cVarNewInstance = dVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        c cVar2 = fVar.f1114a;
                        if (cVar2 != cVarNewInstance) {
                            if (cVar2 != null) {
                                cVar2.f();
                            }
                            fVar.f1114a = cVarNewInstance;
                            fVar.f1115b = true;
                            if (cVarNewInstance != null) {
                                cVarNewInstance.c(fVar);
                            }
                        }
                    } catch (Exception e4) {
                        StringBuilder sbA = android.support.v4.media.b.a("Default behavior class ");
                        sbA.append(dVar.value().getName());
                        sbA.append(" could not be instantiated. Did you forget a default constructor?");
                        Log.e("CoordinatorLayout", sbA.toString(), e4);
                    }
                }
                fVar.f1115b = true;
            }
        }
        return fVar;
    }

    public boolean q(View view, int i3, int i4) {
        Rect rectA = a();
        h(view, rectA);
        try {
            return rectA.contains(i3, i4);
        } finally {
            rectA.setEmpty();
            A.c(rectA);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00e9  */
    public final void r(int i3) {
        int i4;
        Rect rect;
        int i5;
        boolean zD;
        boolean z3;
        boolean z4;
        int width;
        int i6;
        int i7;
        int i8;
        int height;
        int i9;
        int i10;
        int i11;
        c cVar;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        int layoutDirection = getLayoutDirection();
        int size = this.f1093d.size();
        Rect rectA = a();
        Rect rectA2 = a();
        Rect rectA3 = a();
        int i12 = 0;
        while (i12 < size) {
            View view = this.f1093d.get(i12);
            f fVar = (f) view.getLayoutParams();
            if (i3 == 0 && view.getVisibility() == 8) {
                i5 = size;
                rect = rectA3;
                i4 = i12;
            } else {
                int i13 = 0;
                while (i13 < i12) {
                    if (fVar.f1125l == this.f1093d.get(i13)) {
                        f fVar2 = (f) view.getLayoutParams();
                        if (fVar2.f1124k != null) {
                            Rect rectA4 = a();
                            Rect rectA5 = a();
                            Rect rectA6 = a();
                            h(fVar2.f1124k, rectA4);
                            d(view, false, rectA5);
                            int measuredWidth = view.getMeasuredWidth();
                            int measuredHeight = view.getMeasuredHeight();
                            i(layoutDirection, rectA4, rectA6, fVar2, measuredWidth, measuredHeight);
                            boolean z5 = (rectA6.left == rectA5.left && rectA6.top == rectA5.top) ? false : true;
                            b(fVar2, rectA6, measuredWidth, measuredHeight);
                            int i14 = rectA6.left - rectA5.left;
                            int i15 = rectA6.top - rectA5.top;
                            if (i14 != 0) {
                                WeakHashMap<View, r> weakHashMap2 = o.f4062a;
                                view.offsetLeftAndRight(i14);
                            }
                            if (i15 != 0) {
                                WeakHashMap<View, r> weakHashMap3 = o.f4062a;
                                view.offsetTopAndBottom(i15);
                            }
                            if (z5 && (cVar = fVar2.f1114a) != null) {
                                cVar.d(this, view, fVar2.f1124k);
                            }
                            rectA4.setEmpty();
                            p.e<Rect> eVar = A;
                            eVar.c(rectA4);
                            rectA5.setEmpty();
                            eVar.c(rectA5);
                            rectA6.setEmpty();
                            eVar.c(rectA6);
                        }
                    }
                    i13++;
                    fVar = fVar;
                    size = size;
                    i12 = i12;
                    rectA3 = rectA3;
                }
                int i16 = size;
                Rect rect2 = rectA3;
                i4 = i12;
                f fVar3 = fVar;
                d(view, true, rectA2);
                if (fVar3.f1120g != 0 && !rectA2.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(fVar3.f1120g, layoutDirection);
                    int i17 = absoluteGravity & 112;
                    if (i17 == 48) {
                        rectA.top = Math.max(rectA.top, rectA2.bottom);
                    } else if (i17 == 80) {
                        rectA.bottom = Math.max(rectA.bottom, getHeight() - rectA2.top);
                    }
                    int i18 = absoluteGravity & 7;
                    if (i18 == 3) {
                        rectA.left = Math.max(rectA.left, rectA2.right);
                    } else if (i18 == 5) {
                        rectA.right = Math.max(rectA.right, getWidth() - rectA2.left);
                    }
                }
                if (fVar3.f1121h != 0 && view.getVisibility() == 0) {
                    WeakHashMap<View, r> weakHashMap4 = o.f4062a;
                    if (view.isLaidOut() && view.getWidth() > 0 && view.getHeight() > 0) {
                        f fVar4 = (f) view.getLayoutParams();
                        c cVar2 = fVar4.f1114a;
                        Rect rectA7 = a();
                        Rect rectA8 = a();
                        rectA8.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                        if (cVar2 == null || !cVar2.a(this, view, rectA7)) {
                            rectA7.set(rectA8);
                        } else if (!rectA8.contains(rectA7)) {
                            StringBuilder sbA = android.support.v4.media.b.a("Rect should be within the child's bounds. Rect:");
                            sbA.append(rectA7.toShortString());
                            sbA.append(" | Bounds:");
                            sbA.append(rectA8.toShortString());
                            throw new IllegalArgumentException(sbA.toString());
                        }
                        rectA8.setEmpty();
                        p.e<Rect> eVar2 = A;
                        eVar2.c(rectA8);
                        if (rectA7.isEmpty()) {
                            rectA7.setEmpty();
                            eVar2.c(rectA7);
                        } else {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(fVar4.f1121h, layoutDirection);
                            if ((absoluteGravity2 & 48) != 48 || (i10 = (rectA7.top - ((ViewGroup.MarginLayoutParams) fVar4).topMargin) - fVar4.f1123j) >= (i11 = rectA.top)) {
                                z3 = false;
                            } else {
                                y(view, i11 - i10);
                                z3 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - rectA7.bottom) - ((ViewGroup.MarginLayoutParams) fVar4).bottomMargin) + fVar4.f1123j) < (i9 = rectA.bottom)) {
                                y(view, height - i9);
                                z3 = true;
                            }
                            if (!z3) {
                                y(view, 0);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i7 = (rectA7.left - ((ViewGroup.MarginLayoutParams) fVar4).leftMargin) - fVar4.f1122i) >= (i8 = rectA.left)) {
                                z4 = false;
                            } else {
                                x(view, i8 - i7);
                                z4 = true;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - rectA7.right) - ((ViewGroup.MarginLayoutParams) fVar4).rightMargin) + fVar4.f1122i) < (i6 = rectA.right)) {
                                x(view, width - i6);
                                z4 = true;
                            }
                            if (!z4) {
                                x(view, 0);
                            }
                            rectA7.setEmpty();
                            eVar2.c(rectA7);
                        }
                    }
                }
                if (i3 != 2) {
                    rect = rect2;
                    rect.set(((f) view.getLayoutParams()).f1130q);
                    if (rect.equals(rectA2)) {
                        i5 = i16;
                    } else {
                        ((f) view.getLayoutParams()).f1130q.set(rectA2);
                    }
                } else {
                    rect = rect2;
                }
                i5 = i16;
                for (int i19 = i4 + 1; i19 < i5; i19++) {
                    View view2 = this.f1093d.get(i19);
                    f fVar5 = (f) view2.getLayoutParams();
                    c cVar3 = fVar5.f1114a;
                    if (cVar3 != null && cVar3.b(this, view2, view)) {
                        if (i3 == 0 && fVar5.f1129p) {
                            fVar5.f1129p = false;
                        } else {
                            if (i3 != 2) {
                                zD = cVar3.d(this, view2, view);
                            } else {
                                cVar3.e(this, view2, view);
                                zD = true;
                            }
                            if (i3 == 1) {
                                fVar5.f1129p = zD;
                            }
                        }
                    }
                }
            }
            i12 = i4 + 1;
            size = i5;
            rectA3 = rect;
        }
        Rect rect3 = rectA3;
        rectA.setEmpty();
        p.e<Rect> eVar3 = A;
        eVar3.c(rectA);
        rectA2.setEmpty();
        eVar3.c(rectA2);
        rect3.setEmpty();
        eVar3.c(rect3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z3) {
        c cVar = ((f) view.getLayoutParams()).f1114a;
        if (cVar == null || !cVar.m(this, view, rect, z3)) {
            return super.requestChildRectangleOnScreen(view, rect, z3);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z3) {
        super.requestDisallowInterceptTouchEvent(z3);
        if (!z3 || this.f1099j) {
            return;
        }
        w(false);
        this.f1099j = true;
    }

    public void s(View view, int i3) {
        f fVar = (f) view.getLayoutParams();
        View view2 = fVar.f1124k;
        int i4 = 0;
        if (view2 == null && fVar.f1119f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        if (view2 != null) {
            Rect rectA = a();
            Rect rectA2 = a();
            try {
                h(view2, rectA);
                f fVar2 = (f) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                i(i3, rectA, rectA2, fVar2, measuredWidth, measuredHeight);
                b(fVar2, rectA2, measuredWidth, measuredHeight);
                view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
                return;
            } finally {
                rectA.setEmpty();
                p.e<Rect> eVar = A;
                eVar.c(rectA);
                rectA2.setEmpty();
                eVar.c(rectA2);
            }
        }
        int i5 = fVar.f1118e;
        if (i5 < 0) {
            f fVar3 = (f) view.getLayoutParams();
            Rect rectA3 = a();
            rectA3.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar3).bottomMargin);
            if (this.f1106q != null) {
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    rectA3.left = this.f1106q.c() + rectA3.left;
                    rectA3.top = this.f1106q.e() + rectA3.top;
                    rectA3.right -= this.f1106q.d();
                    rectA3.bottom -= this.f1106q.b();
                }
            }
            Rect rectA4 = a();
            int i6 = fVar3.f1116c;
            if ((i6 & 7) == 0) {
                i6 |= 8388611;
            }
            if ((i6 & 112) == 0) {
                i6 |= 48;
            }
            Gravity.apply(i6, view.getMeasuredWidth(), view.getMeasuredHeight(), rectA3, rectA4, i3);
            view.layout(rectA4.left, rectA4.top, rectA4.right, rectA4.bottom);
            rectA3.setEmpty();
            p.e<Rect> eVar2 = A;
            eVar2.c(rectA3);
            rectA4.setEmpty();
            eVar2.c(rectA4);
            return;
        }
        f fVar4 = (f) view.getLayoutParams();
        int i7 = fVar4.f1116c;
        if (i7 == 0) {
            i7 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i7, i3);
        int i8 = absoluteGravity & 7;
        int i9 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i3 == 1) {
            i5 = width - i5;
        }
        int iJ = j(i5) - measuredWidth2;
        if (i8 == 1) {
            iJ += measuredWidth2 / 2;
        } else if (i8 == 5) {
            iJ += measuredWidth2;
        }
        if (i9 == 16) {
            i4 = 0 + (measuredHeight2 / 2);
        } else if (i9 == 80) {
            i4 = measuredHeight2 + 0;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar4).leftMargin, Math.min(iJ, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) fVar4).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar4).topMargin, Math.min(i4, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) fVar4).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z3) {
        super.setFitsSystemWindows(z3);
        z();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f1109t = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f1108s;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f1108s = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f1108s.setState(getDrawableState());
                }
                Drawable drawable3 = this.f1108s;
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                drawable3.setLayoutDirection(getLayoutDirection());
                this.f1108s.setVisible(getVisibility() == 0, false);
                this.f1108s.setCallback(this);
            }
            WeakHashMap<View, r> weakHashMap2 = o.f4062a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i3) {
        setStatusBarBackground(new ColorDrawable(i3));
    }

    public void setStatusBarBackgroundResource(int i3) {
        Drawable drawable;
        if (i3 != 0) {
            Context context = getContext();
            Object obj = z.a.f5284a;
            drawable = context.getDrawable(i3);
        } else {
            drawable = null;
        }
        setStatusBarBackground(drawable);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z3 = i3 == 0;
        Drawable drawable = this.f1108s;
        if (drawable == null || drawable.isVisible() == z3) {
            return;
        }
        this.f1108s.setVisible(z3, false);
    }

    public void t(View view, int i3, int i4, int i5, int i6) {
        measureChildWithMargins(view, i3, i4, i5, i6);
    }

    public final boolean u(MotionEvent motionEvent, int i3) {
        boolean z3;
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f1095f;
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i4) : i4));
        }
        Comparator<View> comparator = f1092z;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zG = false;
        boolean z4 = false;
        for (int i5 = 0; i5 < size; i5++) {
            View view = list.get(i5);
            f fVar = (f) view.getLayoutParams();
            c cVar = fVar.f1114a;
            if (!(zG || z4) || actionMasked == 0) {
                if (!zG && cVar != null) {
                    if (i3 == 0) {
                        zG = cVar.g(this, view, motionEvent);
                    } else if (i3 == 1) {
                        zG = cVar.r(this, view, motionEvent);
                    }
                    if (zG) {
                        this.f1102m = view;
                    }
                }
                if (fVar.f1114a == null) {
                    fVar.f1126m = false;
                }
                boolean z5 = fVar.f1126m;
                if (z5) {
                    z3 = true;
                } else {
                    z3 = z5 | false;
                    fVar.f1126m = z3;
                }
                z4 = z3 && !z5;
                if (z3 && !z4) {
                    break;
                }
            } else if (cVar != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i3 == 0) {
                    cVar.g(this, view, motionEventObtain);
                } else if (i3 == 1) {
                    cVar.r(this, view, motionEventObtain);
                }
            }
        }
        list.clear();
        return zG;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    /* JADX WARN: Code duplicated, block: B:33:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x0089  */
    /* JADX WARN: Code duplicated, block: B:39:0x0096  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:40:0x009a
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void v() {
        /*
            Method dump skipped, instruction units count: 469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.v():void");
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1108s;
    }

    public final void w(boolean z3) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            c cVar = ((f) childAt.getLayoutParams()).f1114a;
            if (cVar != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z3) {
                    cVar.g(this, childAt, motionEventObtain);
                } else {
                    cVar.r(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            ((f) getChildAt(i4).getLayoutParams()).f1126m = false;
        }
        this.f1102m = null;
        this.f1099j = false;
    }

    public final void x(View view, int i3) {
        f fVar = (f) view.getLayoutParams();
        int i4 = fVar.f1122i;
        if (i4 != i3) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            view.offsetLeftAndRight(i3 - i4);
            fVar.f1122i = i3;
        }
    }

    public final void y(View view, int i3) {
        f fVar = (f) view.getLayoutParams();
        int i4 = fVar.f1123j;
        if (i4 != i3) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            view.offsetTopAndBottom(i3 - i4);
            fVar.f1123j = i3;
        }
    }

    public final void z() {
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        if (!getFitsSystemWindows()) {
            o.c.c(this, null);
            return;
        }
        if (this.f1110u == null) {
            this.f1110u = new a();
        }
        o.c.c(this, this.f1110u);
        setSystemUiVisibility(1280);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof f) {
            return new f((f) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    public static class h extends n0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SparseArray<Parcelable> f1132f;

        public static class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new h[i3];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i3 = parcel.readInt();
            int[] iArr = new int[i3];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f1132f = new SparseArray<>(i3);
            for (int i4 = 0; i4 < i3; i4++) {
                this.f1132f.append(iArr[i4], parcelableArray[i4]);
            }
        }

        @Override // n0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f4394d, i3);
            SparseArray<Parcelable> sparseArray = this.f1132f;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i4 = 0; i4 < size; i4++) {
                iArr[i4] = this.f1132f.keyAt(i4);
                parcelableArr[i4] = this.f1132f.valueAt(i4);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i3);
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f1114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1116c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1117d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1118e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1119f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1120g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1121h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1122i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1123j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public View f1124k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public View f1125l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f1126m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f1127n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f1128o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f1129p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final Rect f1130q;

        public f(int i3, int i4) {
            super(i3, i4);
            this.f1115b = false;
            this.f1116c = 0;
            this.f1117d = 0;
            this.f1118e = -1;
            this.f1119f = -1;
            this.f1120g = 0;
            this.f1121h = 0;
            this.f1130q = new Rect();
        }

        public boolean a(int i3) {
            if (i3 == 0) {
                return this.f1127n;
            }
            if (i3 != 1) {
                return false;
            }
            return this.f1128o;
        }

        public void b(int i3, boolean z3) {
            if (i3 == 0) {
                this.f1127n = z3;
            } else {
                if (i3 != 1) {
                    return;
                }
                this.f1128o = z3;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f(Context context, AttributeSet attributeSet) {
            c cVarNewInstance;
            super(context, attributeSet);
            this.f1115b = false;
            this.f1116c = 0;
            this.f1117d = 0;
            this.f1118e = -1;
            this.f1119f = -1;
            this.f1120g = 0;
            this.f1121h = 0;
            this.f1130q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v.a.f4906b);
            this.f1116c = typedArrayObtainStyledAttributes.getInteger(0, 0);
            this.f1119f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            this.f1117d = typedArrayObtainStyledAttributes.getInteger(2, 0);
            this.f1118e = typedArrayObtainStyledAttributes.getInteger(6, -1);
            this.f1120g = typedArrayObtainStyledAttributes.getInt(5, 0);
            this.f1121h = typedArrayObtainStyledAttributes.getInt(4, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
            this.f1115b = zHasValue;
            if (zHasValue) {
                String string = typedArrayObtainStyledAttributes.getString(3);
                String str = CoordinatorLayout.f1089w;
                if (TextUtils.isEmpty(string)) {
                    cVarNewInstance = null;
                } else {
                    if (string.startsWith(".")) {
                        string = context.getPackageName() + string;
                    } else if (string.indexOf(46) < 0) {
                        String str2 = CoordinatorLayout.f1089w;
                        if (!TextUtils.isEmpty(str2)) {
                            string = str2 + '.' + string;
                        }
                    }
                    try {
                        ThreadLocal<Map<String, Constructor<c>>> threadLocal = CoordinatorLayout.f1091y;
                        Map<String, Constructor<c>> map = threadLocal.get();
                        if (map == null) {
                            map = new HashMap<>();
                            threadLocal.set(map);
                        }
                        Constructor<c> constructor = map.get(string);
                        if (constructor == null) {
                            constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f1090x);
                            constructor.setAccessible(true);
                            map.put(string, constructor);
                        }
                        cVarNewInstance = constructor.newInstance(context, attributeSet);
                    } catch (Exception e4) {
                        throw new RuntimeException(i.f.a("Could not inflate Behavior subclass ", string), e4);
                    }
                }
                this.f1114a = cVarNewInstance;
            }
            typedArrayObtainStyledAttributes.recycle();
            c cVar = this.f1114a;
            if (cVar != null) {
                cVar.c(this);
            }
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f1115b = false;
            this.f1116c = 0;
            this.f1117d = 0;
            this.f1118e = -1;
            this.f1119f = -1;
            this.f1120g = 0;
            this.f1121h = 0;
            this.f1130q = new Rect();
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1115b = false;
            this.f1116c = 0;
            this.f1117d = 0;
            this.f1118e = -1;
            this.f1119f = -1;
            this.f1120g = 0;
            this.f1121h = 0;
            this.f1130q = new Rect();
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1115b = false;
            this.f1116c = 0;
            this.f1117d = 0;
            this.f1118e = -1;
            this.f1119f = -1;
            this.f1120g = 0;
            this.f1121h = 0;
            this.f1130q = new Rect();
        }
    }
}

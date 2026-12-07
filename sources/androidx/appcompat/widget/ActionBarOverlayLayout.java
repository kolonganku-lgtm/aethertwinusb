package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import java.util.Objects;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements d0, i0.h, i0.i {
    public static final int[] E = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public final AnimatorListenerAdapter A;
    public final Runnable B;
    public final Runnable C;
    public final i0.j D;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ContentFrameLayout f400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ActionBarContainer f401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e0 f402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f403i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f404j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f405k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f406l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f407m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f408n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f409o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f410p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Rect f411q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Rect f412r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Rect f413s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i0.v f414t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public i0.v f415u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public i0.v f416v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public i0.v f417w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public d f418x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public OverScroller f419y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ViewPropertyAnimator f420z;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f420z = null;
            actionBarOverlayLayout.f408n = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f420z = null;
            actionBarOverlayLayout.f408n = false;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.q();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f420z = actionBarOverlayLayout.f401g.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.A);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.q();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f420z = actionBarOverlayLayout.f401g.animate().translationY(-ActionBarOverlayLayout.this.f401g.getHeight()).setListener(ActionBarOverlayLayout.this.A);
        }
    }

    public interface d {
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(int i3, int i4) {
            super(i3, i4);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f399e = 0;
        this.f411q = new Rect();
        this.f412r = new Rect();
        this.f413s = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        i0.v vVar = i0.v.f4082b;
        this.f414t = vVar;
        this.f415u = vVar;
        this.f416v = vVar;
        this.f417w = vVar;
        this.A = new a();
        this.B = new b();
        this.C = new c();
        r(context);
        this.D = new i0.j();
    }

    @Override // androidx.appcompat.widget.d0
    public boolean a() {
        s();
        return this.f402h.a();
    }

    @Override // androidx.appcompat.widget.d0
    public void b(Menu menu, androidx.appcompat.view.menu.i.a aVar) {
        s();
        this.f402h.b(menu, aVar);
    }

    @Override // androidx.appcompat.widget.d0
    public boolean c() {
        s();
        return this.f402h.c();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.d0
    public void d() {
        s();
        this.f402h.d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f403i == null || this.f404j) {
            return;
        }
        if (this.f401g.getVisibility() == 0) {
            translationY = (int) (this.f401g.getTranslationY() + this.f401g.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.f403i.setBounds(0, translationY, getWidth(), this.f403i.getIntrinsicHeight() + translationY);
        this.f403i.draw(canvas);
    }

    @Override // androidx.appcompat.widget.d0
    public boolean e() {
        s();
        return this.f402h.e();
    }

    @Override // androidx.appcompat.widget.d0
    public boolean f() {
        s();
        return this.f402h.f();
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // i0.h
    public void g(View view, View view2, int i3, int i4) {
        if (i4 == 0) {
            onNestedScrollAccepted(view, view2, i3);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f401g;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.D.a();
    }

    public CharSequence getTitle() {
        s();
        return this.f402h.getTitle();
    }

    @Override // androidx.appcompat.widget.d0
    public boolean h() {
        s();
        return this.f402h.h();
    }

    @Override // androidx.appcompat.widget.d0
    public void i(int i3) {
        s();
        if (i3 == 2) {
            this.f402h.n();
        } else if (i3 == 5) {
            this.f402h.u();
        } else {
            if (i3 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.d0
    public void j() {
        s();
        this.f402h.i();
    }

    @Override // i0.i
    public void k(View view, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
        if (i7 == 0) {
            onNestedScroll(view, i3, i4, i5, i6);
        }
    }

    @Override // i0.h
    public void l(View view, int i3, int i4, int i5, int i6, int i7) {
        if (i7 == 0) {
            onNestedScroll(view, i3, i4, i5, i6);
        }
    }

    @Override // i0.h
    public void m(View view, int i3) {
        if (i3 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // i0.h
    public void n(View view, int i3, int i4, int[] iArr, int i5) {
        if (i5 == 0) {
            onNestedPreScroll(view, i3, i4, iArr);
        }
    }

    @Override // i0.h
    public boolean o(View view, View view2, int i3, int i4) {
        return i4 == 0 && onStartNestedScroll(view, view2, i3);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        s();
        i0.v vVarJ = i0.v.j(windowInsets, this);
        boolean zP = p(this.f401g, new Rect(vVarJ.c(), vVarJ.e(), vVarJ.d(), vVarJ.b()), true, true, false, true);
        Rect rect = this.f411q;
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        i0.o.c.b(this, vVarJ, rect);
        Rect rect2 = this.f411q;
        i0.v vVarJ2 = vVarJ.f4083a.j(rect2.left, rect2.top, rect2.right, rect2.bottom);
        this.f414t = vVarJ2;
        boolean z3 = true;
        if (!this.f415u.equals(vVarJ2)) {
            this.f415u = this.f414t;
            zP = true;
        }
        if (this.f412r.equals(this.f411q)) {
            z3 = zP;
        } else {
            this.f412r.set(this.f411q);
        }
        if (z3) {
            requestLayout();
        }
        return vVarJ.f4083a.a().a().f4083a.b().h();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        r(getContext());
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i8 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i9 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i8, i9, measuredWidth + i8, measuredHeight + i9);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        int measuredHeight;
        i0.v.d bVar;
        s();
        measureChildWithMargins(this.f401g, i3, 0, i4, 0);
        e eVar = (e) this.f401g.getLayoutParams();
        int iMax = Math.max(0, this.f401g.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.f401g.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f401g.getMeasuredState());
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        boolean z3 = (getWindowSystemUiVisibility() & 256) != 0;
        if (z3) {
            measuredHeight = this.f398d;
            if (this.f406l && this.f401g.getTabContainer() != null) {
                measuredHeight += this.f398d;
            }
        } else {
            measuredHeight = this.f401g.getVisibility() != 8 ? this.f401g.getMeasuredHeight() : 0;
        }
        this.f413s.set(this.f411q);
        i0.v vVar = this.f414t;
        this.f416v = vVar;
        if (this.f405k || z3) {
            b0.b bVarA = b0.b.a(vVar.c(), this.f416v.e() + measuredHeight, this.f416v.d(), this.f416v.b() + 0);
            i0.v vVar2 = this.f416v;
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 30) {
                bVar = new i0.v.c(vVar2);
            } else {
                bVar = i5 >= 29 ? new i0.v.b(vVar2) : new i0.v.a(vVar2);
            }
            bVar.d(bVarA);
            this.f416v = bVar.b();
        } else {
            Rect rect = this.f413s;
            rect.top += measuredHeight;
            rect.bottom += 0;
            this.f416v = vVar.f4083a.j(0, measuredHeight, 0, 0);
        }
        p(this.f400f, this.f413s, true, true, true, true);
        if (!this.f417w.equals(this.f416v)) {
            i0.v vVar3 = this.f416v;
            this.f417w = vVar3;
            i0.o.c(this.f400f, vVar3);
        }
        measureChildWithMargins(this.f400f, i3, 0, i4, 0);
        e eVar2 = (e) this.f400f.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f400f.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f400f.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f400f.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i3, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i4, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f4, float f5, boolean z3) {
        if (!this.f407m || !z3) {
            return false;
        }
        this.f419y.fling(0, 0, 0, (int) f5, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f419y.getFinalY() > this.f401g.getHeight()) {
            q();
            this.C.run();
        } else {
            q();
            this.B.run();
        }
        this.f408n = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f4, float f5) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i3, int i4, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i3, int i4, int i5, int i6) {
        int i7 = this.f409o + i4;
        this.f409o = i7;
        setActionBarHideOffset(i7);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i3) {
        e.s sVar;
        i.h hVar;
        this.D.f4057a = i3;
        this.f409o = getActionBarHideOffset();
        q();
        d dVar = this.f418x;
        if (dVar == null || (hVar = (sVar = (e.s) dVar).f3493t) == null) {
            return;
        }
        hVar.a();
        sVar.f3493t = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i3) {
        if ((i3 & 2) == 0 || this.f401g.getVisibility() != 0) {
            return false;
        }
        return this.f407m;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f407m && !this.f408n) {
            if (this.f409o <= this.f401g.getHeight()) {
                q();
                postDelayed(this.B, 600L);
            } else {
                q();
                postDelayed(this.C, 600L);
            }
        }
        d dVar = this.f418x;
        if (dVar != null) {
            Objects.requireNonNull(dVar);
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i3) {
        super.onWindowSystemUiVisibilityChanged(i3);
        s();
        int i4 = this.f410p ^ i3;
        this.f410p = i3;
        boolean z3 = (i3 & 4) == 0;
        boolean z4 = (i3 & 256) != 0;
        d dVar = this.f418x;
        if (dVar != null) {
            ((e.s) dVar).f3489p = !z4;
            if (z3 || !z4) {
                e.s sVar = (e.s) dVar;
                if (sVar.f3490q) {
                    sVar.f3490q = false;
                    sVar.u(true);
                }
            } else {
                e.s sVar2 = (e.s) dVar;
                if (!sVar2.f3490q) {
                    sVar2.f3490q = true;
                    sVar2.u(true);
                }
            }
        }
        if ((i4 & 256) == 0 || this.f418x == null) {
            return;
        }
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        requestApplyInsets();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
        this.f399e = i3;
        d dVar = this.f418x;
        if (dVar != null) {
            ((e.s) dVar).f3488o = i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final boolean p(View view, Rect rect, boolean z3, boolean z4, boolean z5, boolean z6) {
        boolean z7;
        e eVar = (e) view.getLayoutParams();
        if (z3) {
            int i3 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
            int i4 = rect.left;
            if (i3 != i4) {
                ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i4;
                z7 = true;
            } else {
                z7 = false;
            }
        } else {
            z7 = false;
        }
        if (z4) {
            int i5 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
            int i6 = rect.top;
            if (i5 != i6) {
                ((ViewGroup.MarginLayoutParams) eVar).topMargin = i6;
                z7 = true;
            }
        }
        if (z6) {
            int i7 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
            int i8 = rect.right;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i8;
                z7 = true;
            }
        }
        if (z5) {
            int i9 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i10 = rect.bottom;
            if (i9 != i10) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i10;
                return true;
            }
        }
        return z7;
    }

    public void q() {
        removeCallbacks(this.B);
        removeCallbacks(this.C);
        ViewPropertyAnimator viewPropertyAnimator = this.f420z;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void r(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(E);
        this.f398d = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f403i = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f404j = context.getApplicationInfo().targetSdkVersion < 19;
        this.f419y = new OverScroller(context);
    }

    public void s() {
        e0 wrapper;
        if (this.f400f == null) {
            this.f400f = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f401g = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof e0) {
                wrapper = (e0) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    StringBuilder sbA = android.support.v4.media.b.a("Can't make a decor toolbar out of ");
                    sbA.append(callbackFindViewById.getClass().getSimpleName());
                    throw new IllegalStateException(sbA.toString());
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f402h = wrapper;
        }
    }

    public void setActionBarHideOffset(int i3) {
        q();
        this.f401g.setTranslationY(-Math.max(0, Math.min(i3, this.f401g.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f418x = dVar;
        if (getWindowToken() != null) {
            ((e.s) this.f418x).f3488o = this.f399e;
            int i3 = this.f410p;
            if (i3 != 0) {
                onWindowSystemUiVisibilityChanged(i3);
                WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                requestApplyInsets();
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z3) {
        this.f406l = z3;
    }

    public void setHideOnContentScrollEnabled(boolean z3) {
        if (z3 != this.f407m) {
            this.f407m = z3;
            if (z3) {
                return;
            }
            q();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i3) {
        s();
        this.f402h.setIcon(i3);
    }

    public void setLogo(int i3) {
        s();
        this.f402h.q(i3);
    }

    public void setOverlayMode(boolean z3) {
        this.f405k = z3;
        this.f404j = z3 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z3) {
    }

    public void setUiOptions(int i3) {
    }

    @Override // androidx.appcompat.widget.d0
    public void setWindowCallback(Window.Callback callback) {
        s();
        this.f402h.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.d0
    public void setWindowTitle(CharSequence charSequence) {
        s();
        this.f402h.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        s();
        this.f402h.setIcon(drawable);
    }
}

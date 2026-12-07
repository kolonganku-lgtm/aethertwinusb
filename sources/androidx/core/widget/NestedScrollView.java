package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.appcompat.app.AlertController;
import i0.f;
import i0.g;
import i0.i;
import i0.j;
import i0.o;
import i0.r;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements i, f {
    public static final a D = new a();
    public static final int[] E = {R.attr.fillViewport};
    public final g A;
    public float B;
    public b C;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f1151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public OverScroller f1152f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EdgeEffect f1153g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public EdgeEffect f1154h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1155i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1156j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1157k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f1158l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1159m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public VelocityTracker f1160n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1161o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1162p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1163q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1164r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1165s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1166t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int[] f1167u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int[] f1168v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1169w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1170x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public c f1171y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final j f1172z;

    public static class a extends i0.a {
        @Override // i0.a
        public void c(View view, AccessibilityEvent accessibilityEvent) {
            this.f4033a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            accessibilityEvent.setMaxScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setMaxScrollY(nestedScrollView.getScrollRange());
        }

        @Override // i0.a
        public void d(View view, j0.b bVar) {
            int scrollRange;
            this.f4033a.onInitializeAccessibilityNodeInfo(view, bVar.f4163a);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            bVar.f4163a.setClassName(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            bVar.f4163a.setScrollable(true);
            if (nestedScrollView.getScrollY() > 0) {
                bVar.a(j0.b.a.f4170i);
                bVar.a(j0.b.a.f4174m);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                bVar.a(j0.b.a.f4169h);
                bVar.a(j0.b.a.f4175n);
            }
        }

        @Override // i0.a
        public boolean g(View view, int i3, Bundle bundle) {
            if (super.g(view, i3, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            if (i3 != 4096) {
                if (i3 == 8192 || i3 == 16908344) {
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.B(0 - nestedScrollView.getScrollX(), iMax - nestedScrollView.getScrollY(), 250, true);
                    return true;
                }
                if (i3 != 16908346) {
                    return false;
                }
            }
            int iMin = Math.min(nestedScrollView.getScrollY() + ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (iMin == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.B(0 - nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), 250, true);
            return true;
        }
    }

    public interface b {
    }

    public static class c extends View.BaseSavedState {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1173d;

        public class a implements Parcelable.Creator<c> {
            @Override // android.os.Parcelable.Creator
            public c createFromParcel(Parcel parcel) {
                return new c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public c[] newArray(int i3) {
                return new c[i3];
            }
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder sbA = android.support.v4.media.b.a("HorizontalScrollView.SavedState{");
            sbA.append(Integer.toHexString(System.identityHashCode(this)));
            sbA.append(" scrollPosition=");
            sbA.append(this.f1173d);
            sbA.append("}");
            return sbA.toString();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f1173d);
        }

        public c(Parcel parcel) {
            super(parcel);
            this.f1173d = parcel.readInt();
        }
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f1151e = new Rect();
        this.f1156j = true;
        this.f1157k = false;
        this.f1158l = null;
        this.f1159m = false;
        this.f1162p = true;
        this.f1166t = -1;
        this.f1167u = new int[2];
        this.f1168v = new int[2];
        this.f1152f = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f1163q = viewConfiguration.getScaledTouchSlop();
        this.f1164r = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f1165s = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E, 0, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f1172z = new j();
        this.A = new g(this);
        setNestedScrollingEnabled(true);
        o.p(this, D);
    }

    public static int c(int i3, int i4, int i5) {
        if (i4 >= i5 || i3 < 0) {
            return 0;
        }
        return i4 + i3 > i5 ? i5 - i4 : i3;
    }

    private float getVerticalScrollFactorCompat() {
        if (this.B == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.B = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.B;
    }

    public static boolean s(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && s((View) parent, view2);
    }

    public final void A(View view) {
        view.getDrawingRect(this.f1151e);
        offsetDescendantRectToMyCoords(view, this.f1151e);
        int iD = d(this.f1151e);
        if (iD != 0) {
            scrollBy(0, iD);
        }
    }

    public final void B(int i3, int i4, int i5, boolean z3) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f1150d > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f1152f.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i4 + scrollY, Math.max(0, height - height2))) - scrollY, i5);
            y(z3);
        } else {
            if (!this.f1152f.isFinished()) {
                a();
            }
            scrollBy(i3, i4);
        }
        this.f1150d = AnimationUtils.currentAnimationTimeMillis();
    }

    public boolean C(int i3, int i4) {
        return this.A.i(i3, i4);
    }

    public void D(int i3) {
        this.A.j(i3);
    }

    public final void a() {
        this.f1152f.abortAnimation();
        this.A.j(1);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    public boolean b(int i3) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i3);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !t(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i3 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i3 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i3 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            f(maxScrollAmount);
        } else {
            viewFindNextFocus.getDrawingRect(this.f1151e);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.f1151e);
            f(d(this.f1151e));
            viewFindNextFocus.requestFocus(i3);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && (!t(viewFindFocus, 0, getHeight()))) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f1152f.isFinished()) {
            return;
        }
        this.f1152f.computeScrollOffset();
        int currY = this.f1152f.getCurrY();
        int i3 = currY - this.f1170x;
        this.f1170x = currY;
        int[] iArr = this.f1168v;
        boolean z3 = false;
        iArr[1] = 0;
        e(0, i3, iArr, null, 1);
        int i4 = i3 - this.f1168v[1];
        int scrollRange = getScrollRange();
        if (i4 != 0) {
            int scrollY = getScrollY();
            w(0, i4, getScrollX(), scrollY, 0, scrollRange, 0, 0);
            int scrollY2 = getScrollY() - scrollY;
            int i5 = i4 - scrollY2;
            int[] iArr2 = this.f1168v;
            iArr2[1] = 0;
            this.A.f(0, scrollY2, 0, i5, this.f1167u, 1, iArr2);
            i4 = i5 - this.f1168v[1];
        }
        if (i4 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                z3 = true;
            }
            if (z3) {
                i();
                if (i4 < 0) {
                    if (this.f1153g.isFinished()) {
                        this.f1153g.onAbsorb((int) this.f1152f.getCurrVelocity());
                    }
                } else if (this.f1154h.isFinished()) {
                    this.f1154h.onAbsorb((int) this.f1152f.getCurrVelocity());
                }
            }
            a();
        }
        if (this.f1152f.isFinished()) {
            this.A.j(1);
        } else {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    public int d(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i3 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i4 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i3 - verticalFadingEdgeLength : i3;
        int i5 = rect.bottom;
        if (i5 > i4 && rect.top > scrollY) {
            return Math.min((rect.height() > height ? rect.top - scrollY : rect.bottom - i4) + 0, (childAt.getBottom() + layoutParams.bottomMargin) - i3);
        }
        if (rect.top >= scrollY || i5 >= i4) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i4 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || j(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f4, float f5, boolean z3) {
        return this.A.a(f4, f5, z3);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f4, float f5) {
        return this.A.b(f4, f5);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i3, int i4, int[] iArr, int[] iArr2) {
        return e(i3, i4, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i3, int i4, int i5, int i6, int[] iArr) {
        return this.A.e(i3, i4, i5, i6, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        if (this.f1153g != null) {
            int scrollY = getScrollY();
            int paddingLeft2 = 0;
            if (!this.f1153g.isFinished()) {
                int iSave = canvas.save();
                int width = getWidth();
                int height = getHeight();
                int iMin = Math.min(0, scrollY);
                if (getClipToPadding()) {
                    width -= getPaddingRight() + getPaddingLeft();
                    paddingLeft = getPaddingLeft() + 0;
                } else {
                    paddingLeft = 0;
                }
                if (getClipToPadding()) {
                    height -= getPaddingBottom() + getPaddingTop();
                    iMin += getPaddingTop();
                }
                canvas.translate(paddingLeft, iMin);
                this.f1153g.setSize(width, height);
                if (this.f1153g.draw(canvas)) {
                    WeakHashMap<View, r> weakHashMap = o.f4062a;
                    postInvalidateOnAnimation();
                }
                canvas.restoreToCount(iSave);
            }
            if (this.f1154h.isFinished()) {
                return;
            }
            int iSave2 = canvas.save();
            int width2 = getWidth();
            int height2 = getHeight();
            int iMax = Math.max(getScrollRange(), scrollY) + height2;
            if (getClipToPadding()) {
                width2 -= getPaddingRight() + getPaddingLeft();
                paddingLeft2 = 0 + getPaddingLeft();
            }
            if (getClipToPadding()) {
                height2 -= getPaddingBottom() + getPaddingTop();
                iMax -= getPaddingBottom();
            }
            canvas.translate(paddingLeft2 - width2, iMax);
            canvas.rotate(180.0f, width2, 0.0f);
            this.f1154h.setSize(width2, height2);
            if (this.f1154h.draw(canvas)) {
                WeakHashMap<View, r> weakHashMap2 = o.f4062a;
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave2);
        }
    }

    public boolean e(int i3, int i4, int[] iArr, int[] iArr2, int i5) {
        return this.A.c(i3, i4, iArr, iArr2, i5);
    }

    public final void f(int i3) {
        if (i3 != 0) {
            if (this.f1162p) {
                B(0, i3, 250, false);
            } else {
                scrollBy(0, i3);
            }
        }
    }

    @Override // i0.h
    public void g(View view, View view2, int i3, int i4) {
        j jVar = this.f1172z;
        if (i4 == 1) {
            jVar.f4058b = i3;
        } else {
            jVar.f4057a = i3;
        }
        C(2, i4);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f1172z.a();
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public final void h() {
        this.f1159m = false;
        x();
        this.A.j(0);
        EdgeEffect edgeEffect = this.f1153g;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            this.f1154h.onRelease();
        }
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return r(0);
    }

    public final void i() {
        if (getOverScrollMode() == 2) {
            this.f1153g = null;
            this.f1154h = null;
        } else if (this.f1153g == null) {
            Context context = getContext();
            this.f1153g = new EdgeEffect(context);
            this.f1154h = new EdgeEffect(context);
        }
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.A.f4055d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0033  */
    public boolean j(KeyEvent keyEvent) {
        boolean z3;
        this.f1151e.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        if (!z3) {
            if (!isFocused() || keyEvent.getKeyCode() == 4) {
                return false;
            }
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
            return (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(130)) ? false : true;
        }
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 19) {
            return !keyEvent.isAltPressed() ? b(33) : q(33);
        }
        if (keyCode == 20) {
            return !keyEvent.isAltPressed() ? b(130) : q(130);
        }
        if (keyCode != 62) {
            return false;
        }
        int i3 = keyEvent.isShiftPressed() ? 33 : 130;
        boolean z4 = i3 == 130;
        int height = getHeight();
        if (z4) {
            this.f1151e.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt2 = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt2.getBottom() + ((FrameLayout.LayoutParams) childAt2.getLayoutParams()).bottomMargin;
                Rect rect = this.f1151e;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            this.f1151e.top = getScrollY() - height;
            Rect rect2 = this.f1151e;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f1151e;
        int i4 = rect3.top;
        int i5 = height + i4;
        rect3.bottom = i5;
        z(i3, i4, i5);
        return false;
    }

    @Override // i0.i
    public void k(View view, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
        u(i6, i7, iArr);
    }

    @Override // i0.h
    public void l(View view, int i3, int i4, int i5, int i6, int i7) {
        u(i6, i7, null);
    }

    @Override // i0.h
    public void m(View view, int i3) {
        j jVar = this.f1172z;
        if (i3 == 1) {
            jVar.f4058b = 0;
        } else {
            jVar.f4057a = 0;
        }
        D(i3);
    }

    @Override // android.view.ViewGroup
    public void measureChild(View view, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(FrameLayout.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i3, int i4, int i5, int i6) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(FrameLayout.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i4, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // i0.h
    public void n(View view, int i3, int i4, int[] iArr, int i5) {
        e(i3, i4, iArr, null, i5);
    }

    @Override // i0.h
    public boolean o(View view, View view2, int i3, int i4) {
        return (i3 & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1157k = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.f1159m) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                int verticalScrollFactorCompat = (int) (axisValue * getVerticalScrollFactorCompat());
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int i3 = scrollY - verticalScrollFactorCompat;
                if (i3 < 0) {
                    scrollRange = 0;
                } else if (i3 <= scrollRange) {
                    scrollRange = i3;
                }
                if (scrollRange != scrollY) {
                    super.scrollTo(getScrollX(), scrollRange);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e2  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        int action = motionEvent.getAction();
        if (action == 2 && this.f1159m) {
            return true;
        }
        int i3 = action & 255;
        if (i3 == 0) {
            int y3 = (int) motionEvent.getY();
            int x3 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y3 < childAt.getTop() - scrollY || y3 >= childAt.getBottom() - scrollY || x3 < childAt.getLeft() || x3 >= childAt.getRight()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
            } else {
                z3 = false;
            }
            if (z3) {
                this.f1155i = y3;
                this.f1166t = motionEvent.getPointerId(0);
                VelocityTracker velocityTracker = this.f1160n;
                if (velocityTracker == null) {
                    this.f1160n = VelocityTracker.obtain();
                } else {
                    velocityTracker.clear();
                }
                this.f1160n.addMovement(motionEvent);
                this.f1152f.computeScrollOffset();
                this.f1159m = !this.f1152f.isFinished();
                C(2, 0);
            } else {
                this.f1159m = false;
                x();
            }
        } else if (i3 == 1) {
            this.f1159m = false;
            this.f1166t = -1;
            x();
            if (this.f1152f.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                postInvalidateOnAnimation();
            }
            this.A.j(0);
        } else if (i3 == 2) {
            int i4 = this.f1166t;
            if (i4 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i4);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i4 + " in onInterceptTouchEvent");
                } else {
                    int y4 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y4 - this.f1155i) > this.f1163q && (2 & getNestedScrollAxes()) == 0) {
                        this.f1159m = true;
                        this.f1155i = y4;
                        if (this.f1160n == null) {
                            this.f1160n = VelocityTracker.obtain();
                        }
                        this.f1160n.addMovement(motionEvent);
                        this.f1169w = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i3 == 3) {
            this.f1159m = false;
            this.f1166t = -1;
            x();
            if (this.f1152f.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                WeakHashMap<View, r> weakHashMap2 = o.f4062a;
                postInvalidateOnAnimation();
            }
            this.A.j(0);
        } else if (i3 == 6) {
            v(motionEvent);
        }
        return this.f1159m;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        super.onLayout(z3, i3, i4, i5, i6);
        int measuredHeight = 0;
        this.f1156j = false;
        View view = this.f1158l;
        if (view != null && s(view, this)) {
            A(this.f1158l);
        }
        this.f1158l = null;
        if (!this.f1157k) {
            if (this.f1171y != null) {
                scrollTo(getScrollX(), this.f1171y.f1173d);
                this.f1171y = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i6 - i4) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iC = c(scrollY, paddingTop, measuredHeight);
            if (iC != scrollY) {
                scrollTo(getScrollX(), iC);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f1157k = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (this.f1161o && View.MeasureSpec.getMode(i4) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(FrameLayout.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f4, float f5, boolean z3) {
        if (z3) {
            return false;
        }
        dispatchNestedFling(0.0f, f5, true);
        p((int) f5);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f4, float f5) {
        return dispatchNestedPreFling(f4, f5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i3, int i4, int[] iArr) {
        e(i3, i4, iArr, null, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i3, int i4, int i5, int i6) {
        u(i6, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i3) {
        this.f1172z.f4057a = i3;
        C(2, 0);
    }

    @Override // android.view.View
    public void onOverScrolled(int i3, int i4, boolean z3, boolean z4) {
        super.scrollTo(i3, i4);
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i3, Rect rect) {
        if (i3 == 2) {
            i3 = 130;
        } else if (i3 == 1) {
            i3 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i3) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i3);
        if (viewFindNextFocus == null || (true ^ t(viewFindNextFocus, 0, getHeight()))) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i3, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.getSuperState());
        this.f1171y = cVar;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f1173d = getScrollY();
        return cVar;
    }

    @Override // android.view.View
    public void onScrollChanged(int i3, int i4, int i5, int i6) {
        super.onScrollChanged(i3, i4, i5, i6);
        b bVar = this.C;
        if (bVar != null) {
            e.b bVar2 = (e.b) bVar;
            AlertController.c(this, bVar2.f3366a, bVar2.f3367b);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !t(viewFindFocus, 0, i6)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.f1151e);
        offsetDescendantRectToMyCoords(viewFindFocus, this.f1151e);
        f(d(this.f1151e));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i3) {
        return (i3 & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f1172z.f4057a = 0;
        D(0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        if (this.f1160n == null) {
            this.f1160n = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1169w = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.f1169w);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f1160n;
                velocityTracker.computeCurrentVelocity(1000, this.f1165s);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f1166t);
                if (Math.abs(yVelocity) >= this.f1164r) {
                    int i3 = -yVelocity;
                    float f4 = i3;
                    if (!dispatchNestedPreFling(0.0f, f4)) {
                        dispatchNestedFling(0.0f, f4, true);
                        p(i3);
                    }
                } else if (this.f1152f.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap<View, r> weakHashMap = o.f4062a;
                    postInvalidateOnAnimation();
                }
                this.f1166t = -1;
                h();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f1166t);
                if (iFindPointerIndex == -1) {
                    StringBuilder sbA = android.support.v4.media.b.a("Invalid pointerId=");
                    sbA.append(this.f1166t);
                    sbA.append(" in onTouchEvent");
                    Log.e("NestedScrollView", sbA.toString());
                } else {
                    int y3 = (int) motionEvent.getY(iFindPointerIndex);
                    int i4 = this.f1155i - y3;
                    if (!this.f1159m && Math.abs(i4) > this.f1163q) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f1159m = true;
                        i4 = i4 > 0 ? i4 - this.f1163q : i4 + this.f1163q;
                    }
                    int i5 = i4;
                    if (this.f1159m) {
                        if (e(0, i5, this.f1168v, this.f1167u, 0)) {
                            i5 -= this.f1168v[1];
                            this.f1169w += this.f1167u[1];
                        }
                        int i6 = i5;
                        this.f1155i = y3 - this.f1167u[1];
                        int scrollY = getScrollY();
                        int scrollRange = getScrollRange();
                        int overScrollMode = getOverScrollMode();
                        boolean z3 = overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0);
                        if (w(0, i6, 0, getScrollY(), 0, scrollRange, 0, 0) && !r(0)) {
                            this.f1160n.clear();
                        }
                        int scrollY2 = getScrollY() - scrollY;
                        int[] iArr = this.f1168v;
                        iArr[1] = 0;
                        this.A.f(0, scrollY2, 0, i6 - scrollY2, this.f1167u, 0, iArr);
                        int i7 = this.f1155i;
                        int[] iArr2 = this.f1167u;
                        this.f1155i = i7 - iArr2[1];
                        this.f1169w += iArr2[1];
                        if (z3) {
                            int i8 = i6 - this.f1168v[1];
                            i();
                            int i9 = scrollY + i8;
                            if (i9 < 0) {
                                this.f1153g.onPull(i8 / getHeight(), motionEvent.getX(iFindPointerIndex) / getWidth());
                                if (!this.f1154h.isFinished()) {
                                    this.f1154h.onRelease();
                                }
                            } else if (i9 > scrollRange) {
                                this.f1154h.onPull(i8 / getHeight(), 1.0f - (motionEvent.getX(iFindPointerIndex) / getWidth()));
                                if (!this.f1153g.isFinished()) {
                                    this.f1153g.onRelease();
                                }
                            }
                            EdgeEffect edgeEffect = this.f1153g;
                            if (edgeEffect != null && (!edgeEffect.isFinished() || !this.f1154h.isFinished())) {
                                WeakHashMap<View, r> weakHashMap2 = o.f4062a;
                                postInvalidateOnAnimation();
                            }
                        }
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f1159m && getChildCount() > 0 && this.f1152f.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap<View, r> weakHashMap3 = o.f4062a;
                    postInvalidateOnAnimation();
                }
                this.f1166t = -1;
                h();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f1155i = (int) motionEvent.getY(actionIndex);
                this.f1166t = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                v(motionEvent);
                this.f1155i = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f1166t));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            boolean z4 = !this.f1152f.isFinished();
            this.f1159m = z4;
            if (z4 && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f1152f.isFinished()) {
                a();
            }
            this.f1155i = (int) motionEvent.getY();
            this.f1166t = motionEvent.getPointerId(0);
            C(2, 0);
        }
        VelocityTracker velocityTracker2 = this.f1160n;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public void p(int i3) {
        if (getChildCount() > 0) {
            this.f1152f.fling(getScrollX(), getScrollY(), 0, i3, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            y(true);
        }
    }

    public boolean q(int i3) {
        int childCount;
        boolean z3 = i3 == 130;
        int height = getHeight();
        Rect rect = this.f1151e;
        rect.top = 0;
        rect.bottom = height;
        if (z3 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f1151e.bottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            Rect rect2 = this.f1151e;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f1151e;
        return z(i3, rect3.top, rect3.bottom);
    }

    public boolean r(int i3) {
        return this.A.g(i3) != null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f1156j) {
            this.f1158l = view2;
        } else {
            A(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z3) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iD = d(rect);
        boolean z4 = iD != 0;
        if (z4) {
            if (z3) {
                scrollBy(0, iD);
            } else {
                B(0, iD, 250, false);
            }
        }
        return z4;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z3) {
        if (z3) {
            x();
        }
        super.requestDisallowInterceptTouchEvent(z3);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f1156j = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int i3, int i4) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int iC = c(i3, width, width2);
            int iC2 = c(i4, height, height2);
            if (iC == getScrollX() && iC2 == getScrollY()) {
                return;
            }
            super.scrollTo(iC, iC2);
        }
    }

    public void setFillViewport(boolean z3) {
        if (z3 != this.f1161o) {
            this.f1161o = z3;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z3) {
        g gVar = this.A;
        if (gVar.f4055d) {
            View view = gVar.f4054c;
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            view.stopNestedScroll();
        }
        gVar.f4055d = z3;
    }

    public void setOnScrollChangeListener(b bVar) {
        this.C = bVar;
    }

    public void setSmoothScrollingEnabled(boolean z3) {
        this.f1162p = z3;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i3) {
        return this.A.i(i3, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.A.j(0);
    }

    public final boolean t(View view, int i3, int i4) {
        view.getDrawingRect(this.f1151e);
        offsetDescendantRectToMyCoords(view, this.f1151e);
        return this.f1151e.bottom + i3 >= getScrollY() && this.f1151e.top - i3 <= getScrollY() + i4;
    }

    public final void u(int i3, int i4, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i3);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.A.d(0, scrollY2, 0, i3 - scrollY2, null, i4, iArr);
    }

    public final void v(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f1166t) {
            int i3 = actionIndex == 0 ? 1 : 0;
            this.f1155i = (int) motionEvent.getY(i3);
            this.f1166t = motionEvent.getPointerId(i3);
            VelocityTracker velocityTracker = this.f1160n;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public boolean w(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        boolean z3;
        boolean z4;
        int overScrollMode = getOverScrollMode();
        boolean z5 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z6 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z7 = overScrollMode == 0 || (overScrollMode == 1 && z5);
        boolean z8 = overScrollMode == 0 || (overScrollMode == 1 && z6);
        int i11 = i5 + i3;
        int i12 = !z7 ? 0 : i9;
        int i13 = i6 + i4;
        int i14 = !z8 ? 0 : i10;
        int i15 = -i12;
        int i16 = i12 + i7;
        int i17 = -i14;
        int i18 = i14 + i8;
        if (i11 > i16) {
            i11 = i16;
            z3 = true;
        } else if (i11 < i15) {
            z3 = true;
            i11 = i15;
        } else {
            z3 = false;
        }
        if (i13 > i18) {
            i13 = i18;
            z4 = true;
        } else if (i13 < i17) {
            z4 = true;
            i13 = i17;
        } else {
            z4 = false;
        }
        if (z4 && !r(1)) {
            this.f1152f.springBack(i11, i13, 0, 0, 0, getScrollRange());
        }
        onOverScrolled(i11, i13, z3, z4);
        return z3 || z4;
    }

    public final void x() {
        VelocityTracker velocityTracker = this.f1160n;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f1160n = null;
        }
    }

    public final void y(boolean z3) {
        if (z3) {
            C(2, 1);
        } else {
            this.A.j(1);
        }
        this.f1170x = getScrollY();
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        postInvalidateOnAnimation();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public final boolean z(int i3, int i4, int i5) {
        boolean z3;
        int height = getHeight();
        int scrollY = getScrollY();
        int i6 = height + scrollY;
        boolean z4 = i3 == 33;
        ArrayList focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z5 = false;
        for (int i7 = 0; i7 < size; i7++) {
            View view2 = (View) focusables.get(i7);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i4 < bottom && top < i5) {
                boolean z6 = i4 < top && bottom < i5;
                if (view == null) {
                    view = view2;
                    z5 = z6;
                } else {
                    boolean z7 = (z4 && top < view.getTop()) || (!z4 && bottom > view.getBottom());
                    if (z5) {
                        if (z6 && z7) {
                            view = view2;
                        }
                    } else if (z6) {
                        view = view2;
                        z5 = true;
                    } else if (z7) {
                        view = view2;
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i4 < scrollY || i5 > i6) {
            f(z4 ? i4 - scrollY : i5 - i6);
            z3 = true;
        } else {
            z3 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i3);
        }
        return z3;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3) {
        if (getChildCount() <= 0) {
            super.addView(view, i3);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i3, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}

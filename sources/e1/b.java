package e1;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b extends ViewGroup {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f3511y = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f3512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f3514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3517i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3518j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3519k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3520l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3521m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f3522n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f3523o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f3524p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3525q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public VelocityTracker f3526r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3527s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3528t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public List<d> f3529u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public d f3530v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public List<c> f3531w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f3532x;

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface a {
    }

    /* JADX INFO: renamed from: e1.b$b, reason: collision with other inner class name */
    public static class C0049b extends ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3534b;

        public C0049b() {
            super(-1, -1);
        }

        public C0049b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.f3511y);
            this.f3534b = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public interface c {
        void a(b bVar, e1.a aVar, e1.a aVar2);
    }

    public interface d {
        void a(int i3);
    }

    public static class e extends n0.a {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3535f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Parcelable f3536g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ClassLoader f3537h;

        public static class a implements Parcelable.ClassLoaderCreator<e> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new e(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new e[i3];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new e(parcel, null);
            }
        }

        public e(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder sbA = android.support.v4.media.b.a("FragmentPager.SavedState{");
            sbA.append(Integer.toHexString(System.identityHashCode(this)));
            sbA.append(" position=");
            sbA.append(this.f3535f);
            sbA.append("}");
            return sbA.toString();
        }

        @Override // n0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f4394d, i3);
            parcel.writeInt(this.f3535f);
            parcel.writeParcelable(this.f3536g, i3);
        }

        public e(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? e.class.getClassLoader() : classLoader;
            this.f3535f = parcel.readInt();
            this.f3536g = parcel.readParcelable(classLoader);
            this.f3537h = classLoader;
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z3) {
        if (this.f3517i != z3) {
            this.f3517i = z3;
        }
    }

    public boolean a(int i3) {
        boolean zRequestFocus;
        boolean z3;
        View viewFindFocus = findFocus();
        boolean zE = false;
        if (viewFindFocus == this) {
            viewFindFocus = null;
        } else if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    z3 = false;
                    break;
                }
                if (parent == this) {
                    z3 = true;
                    break;
                }
                parent = parent.getParent();
            }
            if (!z3) {
                StringBuilder sb = new StringBuilder();
                sb.append(viewFindFocus.getClass().getSimpleName());
                for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                    sb.append(" => ");
                    sb.append(parent2.getClass().getSimpleName());
                }
                StringBuilder sbA = android.support.v4.media.b.a("arrowScroll tried to find focus based on non-child current focused view ");
                sbA.append(sb.toString());
                Log.e("ViewPager", sbA.toString());
                viewFindFocus = null;
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i3);
        if (viewFindNextFocus != null && viewFindNextFocus != viewFindFocus) {
            if (i3 == 17) {
                zRequestFocus = (viewFindFocus == null || c(null, viewFindNextFocus).left < c(null, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : e();
            } else if (i3 == 66) {
                int i4 = c(null, viewFindNextFocus).left;
                int i5 = c(null, viewFindFocus).left;
                if (viewFindFocus == null || i4 > i5) {
                    zRequestFocus = viewFindNextFocus.requestFocus();
                }
            }
            zE = zRequestFocus;
        } else if (i3 == 17 || i3 == 1) {
            zE = e();
        }
        if (zE) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i3));
        }
        return zE;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i3, int i4) {
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                if (getChildAt(i5).getVisibility() == 0) {
                    throw null;
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i4 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            if (getChildAt(i3).getVisibility() == 0) {
                throw null;
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = new C0049b();
        }
        C0049b c0049b = (C0049b) layoutParams;
        boolean z3 = c0049b.f3533a | (view.getClass().getAnnotation(a.class) != null);
        c0049b.f3533a = z3;
        if (!this.f3516h) {
            super.addView(view, i3, layoutParams);
        } else {
            if (z3) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            addViewInLayout(view, i3, layoutParams);
        }
    }

    public boolean b(View view, boolean z3, int i3, int i4, int i5) {
        int i6;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i7 = i4 + scrollX;
                if (i7 >= childAt.getLeft() && i7 < childAt.getRight() && (i6 = i5 + scrollY) >= childAt.getTop() && i6 < childAt.getBottom() && b(childAt, true, i3, i7 - childAt.getLeft(), i6 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z3 && view.canScrollHorizontally(-i3);
    }

    public final Rect c(Rect rect, View view) {
        Rect rect2 = new Rect();
        if (view == null) {
            rect2.set(0, 0, 0, 0);
            return rect2;
        }
        rect2.left = view.getLeft();
        rect2.right = view.getRight();
        rect2.top = view.getTop();
        rect2.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect2.left = viewGroup.getLeft() + rect2.left;
            rect2.right = viewGroup.getRight() + rect2.right;
            rect2.top = viewGroup.getTop() + rect2.top;
            rect2.bottom = viewGroup.getBottom() + rect2.bottom;
            parent = viewGroup.getParent();
        }
        return rect2;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i3) {
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0049b) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        throw null;
    }

    public final void d(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3525q) {
            int i3 = actionIndex == 0 ? 1 : 0;
            this.f3522n = motionEvent.getX(i3);
            this.f3525q = motionEvent.getPointerId(i3);
            VelocityTracker velocityTracker = this.f3526r;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zE;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() != 0) {
                zE = false;
            } else {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 21) {
                    zE = keyEvent.hasModifiers(2) ? e() : a(17);
                } else if (keyCode != 22) {
                    if (keyCode != 61) {
                        zE = false;
                    } else if (keyEvent.hasNoModifiers()) {
                        zE = a(2);
                    } else if (keyEvent.hasModifiers(1)) {
                        zE = a(1);
                    } else {
                        zE = false;
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    zE = false;
                } else {
                    zE = a(66);
                }
            }
            if (!zE) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            if (getChildAt(i3).getVisibility() == 0) {
                throw null;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (getOverScrollMode() == 0) {
            throw null;
        }
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f3514f;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public boolean e() {
        return false;
    }

    public final void f(boolean z3) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z3);
        }
    }

    public final boolean g() {
        this.f3525q = -1;
        this.f3519k = false;
        this.f3520l = false;
        VelocityTracker velocityTracker = this.f3526r;
        if (velocityTracker == null) {
            throw null;
        }
        velocityTracker.recycle();
        this.f3526r = null;
        throw null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0049b();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0049b();
    }

    public e1.a getAdapter() {
        return null;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i3, int i4) {
        throw null;
    }

    public int getCurrentItem() {
        return 0;
    }

    public int getOffscreenPageLimit() {
        return this.f3518j;
    }

    public int getPageMargin() {
        return this.f3513e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3527s = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(null);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f3513e > 0 && this.f3514f != null) {
            throw null;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            g();
            throw null;
        }
        if (action != 0) {
            if (this.f3519k) {
                return true;
            }
            if (this.f3520l) {
                return false;
            }
        }
        if (action == 0) {
            float x3 = motionEvent.getX();
            this.f3523o = x3;
            this.f3522n = x3;
            this.f3524p = motionEvent.getY();
            this.f3525q = motionEvent.getPointerId(0);
            this.f3520l = false;
            throw null;
        }
        if (action == 2) {
            int i3 = this.f3525q;
            if (i3 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i3);
                float x4 = motionEvent.getX(iFindPointerIndex);
                float f4 = x4 - this.f3522n;
                float fAbs = Math.abs(f4);
                float y3 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y3 - this.f3524p);
                if (f4 != 0.0f) {
                    float f5 = this.f3522n;
                    if (!((f5 < ((float) this.f3521m) && f4 > 0.0f) || (f5 > ((float) (getWidth() - this.f3521m)) && f4 < 0.0f)) && b(this, false, (int) f4, (int) x4, (int) y3)) {
                        this.f3522n = x4;
                        this.f3520l = true;
                        return false;
                    }
                }
                float f6 = 0;
                if (fAbs > f6 && fAbs * 0.5f > fAbs2) {
                    this.f3519k = true;
                    f(true);
                    setScrollState(1);
                    float f7 = this.f3523o;
                    this.f3522n = f4 > 0.0f ? f7 + f6 : f7 - f6;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > f6) {
                    this.f3520l = true;
                }
                if (this.f3519k) {
                    this.f3522n = x4;
                    getScrollX();
                    getClientWidth();
                    throw null;
                }
            }
        } else if (action == 6) {
            d(motionEvent);
        }
        if (this.f3526r == null) {
            this.f3526r = VelocityTracker.obtain();
        }
        this.f3526r.addMovement(motionEvent);
        return this.f3519k;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0088  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i7 = i5 - i3;
        int i8 = i6 - i4;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                C0049b c0049b = (C0049b) childAt.getLayoutParams();
                if (c0049b.f3533a) {
                    int i11 = c0049b.f3534b;
                    int i12 = i11 & 7;
                    int i13 = i11 & 112;
                    if (i12 != 1) {
                        if (i12 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i12 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i7 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i13 != 16) {
                            if (i13 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i13 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i8 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i14 = paddingLeft + scrollX;
                            childAt.layout(i14, paddingTop, childAt.getMeasuredWidth() + i14, childAt.getMeasuredHeight() + paddingTop);
                            i9++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i8 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i15 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i15;
                        int i16 = paddingLeft + scrollX;
                        childAt.layout(i16, paddingTop, childAt.getMeasuredWidth() + i16, childAt.getMeasuredHeight() + paddingTop);
                        i9++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i7 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i17 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i17;
                    if (i13 != 16) {
                        if (i13 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i13 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i8 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i18 = paddingLeft + scrollX;
                        childAt.layout(i18, paddingTop, childAt.getMeasuredWidth() + i18, childAt.getMeasuredHeight() + paddingTop);
                        i9++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i8 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i19 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i19;
                    int i110 = paddingLeft + scrollX;
                    childAt.layout(i110, paddingTop, childAt.getMeasuredWidth() + i110, childAt.getMeasuredHeight() + paddingTop);
                    i9++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt2 = getChildAt(i20);
            if (childAt2.getVisibility() != 8 && !((C0049b) childAt2.getLayoutParams()).f3533a) {
                throw null;
            }
        }
        this.f3528t = i9;
        if (this.f3527s) {
            throw null;
        }
        this.f3527s = false;
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        C0049b c0049b;
        C0049b c0049b2;
        int i5;
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i3), ViewGroup.getDefaultSize(0, i4));
        int measuredWidth = getMeasuredWidth();
        this.f3521m = Math.min(measuredWidth / 10, 0);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i6 = 0;
        while (true) {
            int i7 = 1073741824;
            boolean z3 = true;
            if (i6 >= childCount) {
                break;
            }
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8 && (c0049b2 = (C0049b) childAt.getLayoutParams()) != null && c0049b2.f3533a) {
                int i8 = c0049b2.f3534b;
                int i9 = i8 & 7;
                int i10 = i8 & 112;
                boolean z4 = i10 == 48 || i10 == 80;
                if (i9 != 3 && i9 != 5) {
                    z3 = false;
                }
                int i11 = Integer.MIN_VALUE;
                if (z4) {
                    i5 = 1073741824;
                } else {
                    i5 = Integer.MIN_VALUE;
                    if (z3) {
                        i11 = 1073741824;
                    }
                }
                int i12 = ((ViewGroup.LayoutParams) c0049b2).width;
                if (i12 != -2) {
                    if (i12 == -1) {
                        i12 = paddingLeft;
                    }
                    i5 = 1073741824;
                } else {
                    i12 = paddingLeft;
                }
                int i13 = ((ViewGroup.LayoutParams) c0049b2).height;
                if (i13 == -2) {
                    i13 = measuredHeight;
                    i7 = i11;
                } else if (i13 == -1) {
                    i13 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, i5), View.MeasureSpec.makeMeasureSpec(i13, i7));
                if (z4) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z3) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i6++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f3515g = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f3516h = true;
        this.f3516h = false;
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            View childAt2 = getChildAt(i14);
            if (childAt2.getVisibility() != 8 && ((c0049b = (C0049b) childAt2.getLayoutParams()) == null || !c0049b.f3533a)) {
                Objects.requireNonNull(c0049b);
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * 0.0f), 1073741824), this.f3515g);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i3, Rect rect) {
        int i4;
        int i5;
        int childCount = getChildCount();
        int i6 = -1;
        if ((i3 & 2) != 0) {
            i5 = 1;
            i6 = childCount;
            i4 = 0;
        } else {
            i4 = childCount - 1;
            i5 = -1;
        }
        while (i4 != i6) {
            if (getChildAt(i4).getVisibility() == 0) {
                throw null;
            }
            i4 += i5;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof e)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        e eVar = (e) parcelable;
        super.onRestoreInstanceState(eVar.f4394d);
        this.f3512d = eVar.f3536g;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        e eVar = new e(super.onSaveInstanceState());
        eVar.f3535f = 0;
        return eVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        if (i3 != i5) {
            if (i5 <= 0) {
                throw null;
            }
            throw null;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return false;
        }
        motionEvent.getEdgeFlags();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f3516h) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(e1.a aVar) {
        List<c> list = this.f3531w;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.f3531w.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f3531w.get(i3).a(this, null, aVar);
        }
    }

    public void setCurrentItem(int i3) {
        setScrollingCacheEnabled(false);
    }

    public void setOffscreenPageLimit(int i3) {
        if (i3 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i3 + " too small; defaulting to 1");
            i3 = 1;
        }
        if (i3 != this.f3518j) {
            this.f3518j = i3;
        }
    }

    @Deprecated
    public void setOnPageChangeListener(d dVar) {
        this.f3530v = dVar;
    }

    public void setPageMargin(int i3) {
        this.f3513e = i3;
        if (getWidth() <= 0) {
            throw null;
        }
        throw null;
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f3514f = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i3) {
        if (this.f3532x == i3) {
            return;
        }
        this.f3532x = i3;
        d dVar = this.f3530v;
        if (dVar != null) {
            dVar.a(i3);
        }
        List<d> list = this.f3529u;
        if (list != null) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                d dVar2 = this.f3529u.get(i4);
                if (dVar2 != null) {
                    dVar2.a(i3);
                }
            }
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3514f;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0049b(getContext(), attributeSet);
    }

    public void setPageMarginDrawable(int i3) {
        Context context = getContext();
        Object obj = z.a.f5284a;
        setPageMarginDrawable(context.getDrawable(i3));
    }
}

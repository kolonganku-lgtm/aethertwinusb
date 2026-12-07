package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class j0 extends ViewGroup {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f710i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f711j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f712k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int[] f713l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f714m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f715n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f716o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f717p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f718q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f719r;

    public static class a extends LinearLayout.LayoutParams {
        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(int i3, int i4) {
            super(i3, i4);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public j0(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public void f(Canvas canvas, int i3) {
        this.f715n.setBounds(getPaddingLeft() + this.f719r, i3, (getWidth() - getPaddingRight()) - this.f719r, this.f717p + i3);
        this.f715n.draw(canvas);
    }

    public void g(Canvas canvas, int i3) {
        this.f715n.setBounds(i3, getPaddingTop() + this.f719r, this.f716o + i3, (getHeight() - getPaddingBottom()) - this.f719r);
        this.f715n.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i3;
        if (this.f706e < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i4 = this.f706e;
        if (childCount <= i4) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i4);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f706e == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f707f;
        if (this.f708g == 1 && (i3 = this.f709h & 112) != 48) {
            if (i3 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f710i) / 2;
            } else if (i3 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f710i;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f706e;
    }

    public Drawable getDividerDrawable() {
        return this.f715n;
    }

    public int getDividerPadding() {
        return this.f719r;
    }

    public int getDividerWidth() {
        return this.f716o;
    }

    public int getGravity() {
        return this.f709h;
    }

    public int getOrientation() {
        return this.f708g;
    }

    public int getShowDividers() {
        return this.f718q;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f711j;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        int i3 = this.f708g;
        if (i3 == 0) {
            return new a(-2, -2);
        }
        if (i3 == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public boolean k(int i3) {
        if (i3 == 0) {
            return (this.f718q & 1) != 0;
        }
        if (i3 == getChildCount()) {
            return (this.f718q & 4) != 0;
        }
        if ((this.f718q & 2) == 0) {
            return false;
        }
        for (int i4 = i3 - 1; i4 >= 0; i4--) {
            if (getChildAt(i4).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int right;
        int left;
        int i3;
        int bottom;
        if (this.f715n == null) {
            return;
        }
        int i4 = 0;
        if (this.f708g == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i4 < virtualChildCount) {
                View childAt = getChildAt(i4);
                if (childAt != null && childAt.getVisibility() != 8 && k(i4)) {
                    f(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin) - this.f717p);
                }
                i4++;
            }
            if (k(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                if (childAt2 == null) {
                    bottom = (getHeight() - getPaddingBottom()) - this.f717p;
                } else {
                    bottom = childAt2.getBottom() + ((LinearLayout.LayoutParams) ((a) childAt2.getLayoutParams())).bottomMargin;
                }
                f(canvas, bottom);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean zB = f1.b(this);
        while (i4 < virtualChildCount2) {
            View childAt3 = getChildAt(i4);
            if (childAt3 != null && childAt3.getVisibility() != 8 && k(i4)) {
                a aVar = (a) childAt3.getLayoutParams();
                g(canvas, zB ? childAt3.getRight() + ((LinearLayout.LayoutParams) aVar).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) aVar).leftMargin) - this.f716o);
            }
            i4++;
        }
        if (k(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                a aVar2 = (a) childAt4.getLayoutParams();
                if (zB) {
                    left = childAt4.getLeft() - ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    i3 = this.f716o;
                    right = left - i3;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                }
            } else if (zB) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i3 = this.f716o;
                right = left - i3;
            }
            g(canvas, right);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0160  */
    /* JADX WARN: Code duplicated, block: B:63:0x0169  */
    /* JADX WARN: Code duplicated, block: B:65:0x016d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0171  */
    /* JADX WARN: Code duplicated, block: B:68:0x0174  */
    /* JADX WARN: Code duplicated, block: B:70:0x017c  */
    /* JADX WARN: Code duplicated, block: B:71:0x018a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0190  */
    /* JADX WARN: Code duplicated, block: B:74:0x0199  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ab  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        int paddingLeft;
        int i7;
        int i8;
        int i9;
        int i10;
        int baseline;
        int i11;
        int i12;
        int measuredHeight;
        int paddingTop;
        int i13;
        int i14;
        int i15;
        int i16 = 8;
        int i17 = 5;
        if (this.f708g == 1) {
            int paddingLeft2 = getPaddingLeft();
            int i18 = i5 - i3;
            int paddingRight = i18 - getPaddingRight();
            int paddingRight2 = (i18 - paddingLeft2) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i19 = this.f709h;
            int i20 = i19 & 112;
            int i21 = 8388615 & i19;
            if (i20 != 16) {
                paddingTop = i20 != 80 ? getPaddingTop() : ((getPaddingTop() + i6) - i4) - this.f710i;
            } else {
                paddingTop = getPaddingTop() + (((i6 - i4) - this.f710i) / 2);
            }
            int i22 = 0;
            while (i22 < virtualChildCount) {
                View childAt = getChildAt(i22);
                if (childAt == null) {
                    paddingTop += 0;
                } else if (childAt.getVisibility() != i16) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    a aVar = (a) childAt.getLayoutParams();
                    int i23 = ((LinearLayout.LayoutParams) aVar).gravity;
                    if (i23 < 0) {
                        i23 = i21;
                    }
                    WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                    int absoluteGravity = Gravity.getAbsoluteGravity(i23, getLayoutDirection()) & 7;
                    if (absoluteGravity != 1) {
                        if (absoluteGravity != i17) {
                            i15 = ((LinearLayout.LayoutParams) aVar).leftMargin + paddingLeft2;
                        } else {
                            i13 = paddingRight - measuredWidth;
                            i14 = ((LinearLayout.LayoutParams) aVar).rightMargin;
                        }
                        if (k(i22)) {
                            paddingTop += this.f717p;
                        }
                        int i24 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                        int i25 = i24 + 0;
                        childAt.layout(i15, i25, measuredWidth + i15, measuredHeight2 + i25);
                        i22 += 0;
                        paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) aVar).bottomMargin + 0 + i24;
                    } else {
                        i13 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft2 + ((LinearLayout.LayoutParams) aVar).leftMargin;
                        i14 = ((LinearLayout.LayoutParams) aVar).rightMargin;
                    }
                    i15 = i13 - i14;
                    if (k(i22)) {
                        paddingTop += this.f717p;
                    }
                    int i26 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                    int i27 = i26 + 0;
                    childAt.layout(i15, i27, measuredWidth + i15, measuredHeight2 + i27);
                    i22 += 0;
                    paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) aVar).bottomMargin + 0 + i26;
                }
                i22++;
                i16 = 8;
                i17 = 5;
            }
            return;
        }
        boolean zB = f1.b(this);
        int paddingTop2 = getPaddingTop();
        int i28 = i6 - i4;
        int paddingBottom = i28 - getPaddingBottom();
        int paddingBottom2 = (i28 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i29 = this.f709h;
        int i30 = 8388615 & i29;
        int i31 = i29 & 112;
        boolean z4 = this.f705d;
        int[] iArr = this.f713l;
        int[] iArr2 = this.f714m;
        WeakHashMap<View, i0.r> weakHashMap2 = i0.o.f4062a;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i30, getLayoutDirection());
        if (absoluteGravity2 != 1) {
            paddingLeft = absoluteGravity2 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i5) - i3) - this.f710i;
        } else {
            paddingLeft = getPaddingLeft() + (((i5 - i3) - this.f710i) / 2);
        }
        if (zB) {
            i8 = virtualChildCount2 - 1;
            i7 = -1;
        } else {
            i7 = 1;
            i8 = 0;
        }
        int i32 = paddingLeft;
        int i33 = 0;
        while (i33 < virtualChildCount2) {
            int i34 = (i7 * i33) + i8;
            View childAt2 = getChildAt(i34);
            if (childAt2 == null) {
                i32 += 0;
            } else {
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight3 = childAt2.getMeasuredHeight();
                    a aVar2 = (a) childAt2.getLayoutParams();
                    if (z4) {
                        i9 = i8;
                        i10 = virtualChildCount2;
                        baseline = ((LinearLayout.LayoutParams) aVar2).height != -1 ? childAt2.getBaseline() : -1;
                        i11 = ((LinearLayout.LayoutParams) aVar2).gravity;
                        if (i11 < 0) {
                            i11 = i31;
                        }
                        i12 = i11 & 112;
                        if (i12 != 16) {
                            measuredHeight = ((((paddingBottom2 - measuredHeight3) / 2) + paddingTop2) + ((LinearLayout.LayoutParams) aVar2).topMargin) - ((LinearLayout.LayoutParams) aVar2).bottomMargin;
                        } else if (i12 != 48) {
                            measuredHeight = ((LinearLayout.LayoutParams) aVar2).topMargin + paddingTop2;
                            if (baseline != -1) {
                                measuredHeight = (iArr[1] - baseline) + measuredHeight;
                            }
                        } else if (i12 != 80) {
                            measuredHeight = paddingTop2;
                        } else {
                            measuredHeight = (paddingBottom - measuredHeight3) - ((LinearLayout.LayoutParams) aVar2).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight -= iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                            }
                        }
                        if (k(i34)) {
                            i32 += this.f716o;
                        }
                        int i35 = i32 + ((LinearLayout.LayoutParams) aVar2).leftMargin;
                        int i36 = i35 + 0;
                        childAt2.layout(i36, measuredHeight, measuredWidth2 + i36, measuredHeight3 + measuredHeight);
                        i32 = measuredWidth2 + ((LinearLayout.LayoutParams) aVar2).rightMargin + 0 + i35;
                        i33 += 0;
                    } else {
                        i9 = i8;
                        i10 = virtualChildCount2;
                    }
                    i11 = ((LinearLayout.LayoutParams) aVar2).gravity;
                    if (i11 < 0) {
                        i11 = i31;
                    }
                    i12 = i11 & 112;
                    if (i12 != 16) {
                        measuredHeight = ((((paddingBottom2 - measuredHeight3) / 2) + paddingTop2) + ((LinearLayout.LayoutParams) aVar2).topMargin) - ((LinearLayout.LayoutParams) aVar2).bottomMargin;
                    } else if (i12 != 48) {
                        measuredHeight = ((LinearLayout.LayoutParams) aVar2).topMargin + paddingTop2;
                        if (baseline != -1) {
                            measuredHeight = (iArr[1] - baseline) + measuredHeight;
                        }
                    } else if (i12 != 80) {
                        measuredHeight = paddingTop2;
                    } else {
                        measuredHeight = (paddingBottom - measuredHeight3) - ((LinearLayout.LayoutParams) aVar2).bottomMargin;
                        if (baseline != -1) {
                            measuredHeight -= iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                        }
                    }
                    if (k(i34)) {
                        i32 += this.f716o;
                    }
                    int i37 = i32 + ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    int i38 = i37 + 0;
                    childAt2.layout(i38, measuredHeight, measuredWidth2 + i38, measuredHeight3 + measuredHeight);
                    i32 = measuredWidth2 + ((LinearLayout.LayoutParams) aVar2).rightMargin + 0 + i37;
                    i33 += 0;
                }
                i33++;
                i8 = i9;
                virtualChildCount2 = i10;
                i31 = i31;
            }
            i9 = i8;
            i10 = virtualChildCount2;
            i33++;
            i8 = i9;
            virtualChildCount2 = i10;
            i31 = i31;
        }
    }

    /* JADX WARN: Code duplicated, block: B:152:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:158:0x0309  */
    /* JADX WARN: Code duplicated, block: B:219:0x049e  */
    /* JADX WARN: Code duplicated, block: B:220:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:223:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:224:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:227:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:228:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:230:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:236:0x050e  */
    /* JADX WARN: Code duplicated, block: B:245:0x0551  */
    /* JADX WARN: Code duplicated, block: B:251:0x0561  */
    /* JADX WARN: Code duplicated, block: B:254:0x0569 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:255:0x056b  */
    /* JADX WARN: Code duplicated, block: B:257:0x0574  */
    /* JADX WARN: Code duplicated, block: B:259:0x0578  */
    /* JADX WARN: Code duplicated, block: B:286:0x060b  */
    /* JADX WARN: Code duplicated, block: B:288:0x0611  */
    /* JADX WARN: Code duplicated, block: B:289:0x0617  */
    /* JADX WARN: Code duplicated, block: B:291:0x061f  */
    /* JADX WARN: Code duplicated, block: B:292:0x0622  */
    /* JADX WARN: Code duplicated, block: B:294:0x062a  */
    /* JADX WARN: Code duplicated, block: B:295:0x0638  */
    /* JADX WARN: Code duplicated, block: B:320:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:322:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:325:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:327:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:375:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:377:0x0805  */
    /* JADX WARN: Code duplicated, block: B:381:0x0833  */
    /* JADX WARN: Code duplicated, block: B:389:0x0845  */
    /* JADX WARN: Code duplicated, block: B:392:0x0877  */
    /* JADX WARN: Code duplicated, block: B:395:0x087c  */
    /* JADX WARN: Code duplicated, block: B:398:0x089e  */
    /* JADX WARN: Code duplicated, block: B:400:0x08ad  */
    /* JADX WARN: Code duplicated, block: B:402:0x08b9  */
    /* JADX WARN: Code duplicated, block: B:404:0x08c5  */
    /* JADX WARN: Code duplicated, block: B:405:0x08da  */
    /* JADX WARN: Code duplicated, block: B:443:0x08db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:448:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        char c4;
        int i5;
        float f4;
        int i6;
        int iCombineMeasuredStates;
        int i7;
        int i8;
        int i9;
        char c5;
        int i10;
        View childAt;
        int i11;
        int i12;
        int baseline;
        int i13;
        int iMakeMeasureSpec;
        int i14;
        int i15;
        View childAt2;
        a aVar;
        int i16;
        int i17;
        View childAt3;
        a aVar2;
        int i18;
        int i19;
        float f5;
        int i20;
        int i21;
        int i22;
        int iMax;
        int i23;
        int i24;
        boolean z3;
        boolean z4;
        a aVar3;
        int measuredWidth;
        boolean z5;
        int i25;
        boolean z6;
        int i26;
        int measuredHeight;
        boolean z7;
        int baseline2;
        int i27;
        int i28;
        boolean z8;
        boolean z9;
        int i29;
        int i30;
        a aVar4;
        boolean z10;
        boolean z11;
        int i31;
        boolean z12;
        int iMax2;
        int i32 = -2;
        int i33 = Integer.MIN_VALUE;
        int i34 = 8;
        float f6 = 0.0f;
        int i35 = 1073741824;
        boolean z13 = true;
        int i36 = 0;
        if (this.f708g == 1) {
            this.f710i = 0;
            int virtualChildCount = getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i3);
            int mode2 = View.MeasureSpec.getMode(i4);
            int i37 = this.f706e;
            boolean z14 = this.f712k;
            int i38 = 0;
            int i39 = 0;
            int iMax3 = 0;
            int iMax4 = 0;
            int iMax5 = 0;
            boolean z15 = false;
            boolean z16 = false;
            int i40 = 0;
            boolean z17 = true;
            float f7 = 0.0f;
            while (i38 < virtualChildCount) {
                View childAt4 = getChildAt(i38);
                if (childAt4 == null) {
                    this.f710i += i36;
                } else {
                    if (childAt4.getVisibility() == i34) {
                        i38 += 0;
                    } else {
                        if (k(i38)) {
                            this.f710i += this.f717p;
                        }
                        a aVar5 = (a) childAt4.getLayoutParams();
                        float f8 = ((LinearLayout.LayoutParams) aVar5).weight;
                        f7 += f8;
                        if (mode2 == i35 && ((LinearLayout.LayoutParams) aVar5).height == 0 && f8 > f6) {
                            int i41 = this.f710i;
                            this.f710i = Math.max(i41, ((LinearLayout.LayoutParams) aVar5).topMargin + i41 + ((LinearLayout.LayoutParams) aVar5).bottomMargin);
                            i37 = i37;
                            aVar4 = aVar5;
                            z11 = true;
                            z10 = true;
                        } else {
                            if (((LinearLayout.LayoutParams) aVar5).height != 0 || f8 <= f6) {
                                i30 = i33;
                            } else {
                                ((LinearLayout.LayoutParams) aVar5).height = i32;
                                i30 = 0;
                            }
                            int i42 = f7 == f6 ? this.f710i : 0;
                            aVar4 = aVar5;
                            z10 = true;
                            measureChildWithMargins(childAt4, i3, 0, i4, i42);
                            if (i30 != i33) {
                                ((LinearLayout.LayoutParams) aVar4).height = i30;
                            }
                            int measuredHeight2 = childAt4.getMeasuredHeight();
                            int i43 = this.f710i;
                            this.f710i = Math.max(i43, i43 + measuredHeight2 + ((LinearLayout.LayoutParams) aVar4).topMargin + ((LinearLayout.LayoutParams) aVar4).bottomMargin + 0);
                            if (z14) {
                                iMax3 = Math.max(measuredHeight2, iMax3);
                            }
                            z11 = z15;
                        }
                        if (i37 >= 0 && i37 == i38 + 1) {
                            this.f707f = this.f710i;
                        }
                        if (i38 < i37 && ((LinearLayout.LayoutParams) aVar4).weight > 0.0f) {
                            throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                        }
                        i31 = mode;
                        if (i31 == 1073741824 || ((LinearLayout.LayoutParams) aVar4).width != -1) {
                            z12 = false;
                        } else {
                            z12 = z10;
                            z16 = z12;
                        }
                        int i44 = ((LinearLayout.LayoutParams) aVar4).leftMargin + ((LinearLayout.LayoutParams) aVar4).rightMargin;
                        int measuredWidth2 = childAt4.getMeasuredWidth() + i44;
                        iMax2 = Math.max(i39, measuredWidth2);
                        int iCombineMeasuredStates2 = View.combineMeasuredStates(i40, childAt4.getMeasuredState());
                        boolean z18 = (z17 && ((LinearLayout.LayoutParams) aVar4).width == -1) ? z10 : false;
                        if (((LinearLayout.LayoutParams) aVar4).weight > 0.0f) {
                            if (!z12) {
                                i44 = measuredWidth2;
                            }
                            iMax5 = Math.max(iMax5, i44);
                        } else {
                            int i45 = iMax5;
                            if (!z12) {
                                i44 = measuredWidth2;
                            }
                            iMax4 = Math.max(iMax4, i44);
                            iMax5 = i45;
                        }
                        i38 += 0;
                        z15 = z11;
                        z17 = z18;
                        i40 = iCombineMeasuredStates2;
                    }
                    i38++;
                    mode = i31;
                    i39 = iMax2;
                    i37 = i37;
                    z13 = z10;
                    mode2 = mode2;
                    virtualChildCount = virtualChildCount;
                    i36 = 0;
                    i32 = -2;
                    i33 = Integer.MIN_VALUE;
                    i34 = 8;
                    f6 = 0.0f;
                    i35 = 1073741824;
                }
                i37 = i37;
                mode2 = mode2;
                i31 = mode;
                virtualChildCount = virtualChildCount;
                iMax2 = i39;
                z10 = true;
                i38++;
                mode = i31;
                i39 = iMax2;
                i37 = i37;
                z13 = z10;
                mode2 = mode2;
                virtualChildCount = virtualChildCount;
                i36 = 0;
                i32 = -2;
                i33 = Integer.MIN_VALUE;
                i34 = 8;
                f6 = 0.0f;
                i35 = 1073741824;
            }
            int i46 = mode2;
            int i47 = mode;
            int i48 = virtualChildCount;
            boolean z19 = z13;
            int iMax6 = i39;
            int i49 = iMax3;
            int iMax7 = iMax4;
            int i50 = iMax5;
            int iCombineMeasuredStates3 = i40;
            if (this.f710i > 0 && k(i48)) {
                this.f710i += this.f717p;
            }
            int i51 = i46;
            if (z14 && (i51 == Integer.MIN_VALUE || i51 == 0)) {
                int i52 = 0;
                this.f710i = 0;
                int i53 = 0;
                while (i53 < i48) {
                    View childAt5 = getChildAt(i53);
                    if (childAt5 == null) {
                        this.f710i += i52;
                    } else if (childAt5.getVisibility() == 8) {
                        i53 += 0;
                    } else {
                        a aVar6 = (a) childAt5.getLayoutParams();
                        int i54 = this.f710i;
                        this.f710i = Math.max(i54, i54 + i49 + ((LinearLayout.LayoutParams) aVar6).topMargin + ((LinearLayout.LayoutParams) aVar6).bottomMargin + 0);
                    }
                    i53++;
                    i52 = 0;
                }
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop() + this.f710i;
            this.f710i = paddingBottom;
            int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i4, 0);
            int i55 = (16777215 & iResolveSizeAndState) - this.f710i;
            if (z15 || (i55 != 0 && f7 > 0.0f)) {
                float f9 = this.f711j;
                if (f9 > 0.0f) {
                    f7 = f9;
                }
                this.f710i = 0;
                int i56 = 0;
                while (i56 < i48) {
                    View childAt6 = getChildAt(i56);
                    if (childAt6.getVisibility() != 8) {
                        a aVar7 = (a) childAt6.getLayoutParams();
                        float f10 = ((LinearLayout.LayoutParams) aVar7).weight;
                        if (f10 > 0.0f) {
                            int i57 = (int) ((i55 * f10) / f7);
                            f7 -= f10;
                            int i58 = i55 - i57;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + ((LinearLayout.LayoutParams) aVar7).leftMargin + ((LinearLayout.LayoutParams) aVar7).rightMargin, ((LinearLayout.LayoutParams) aVar7).width);
                            if (((LinearLayout.LayoutParams) aVar7).height == 0) {
                                i29 = 1073741824;
                                if (i51 == 1073741824) {
                                    if (i57 <= 0) {
                                        i57 = 0;
                                    }
                                    childAt6.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i57, 1073741824));
                                }
                                iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, childAt6.getMeasuredState() & (-256));
                                i55 = i58;
                            } else {
                                i29 = 1073741824;
                            }
                            int measuredHeight3 = childAt6.getMeasuredHeight() + i57;
                            if (measuredHeight3 < 0) {
                                measuredHeight3 = 0;
                            }
                            childAt6.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight3, i29));
                            iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, childAt6.getMeasuredState() & (-256));
                            i55 = i58;
                        }
                        int i59 = ((LinearLayout.LayoutParams) aVar7).leftMargin + ((LinearLayout.LayoutParams) aVar7).rightMargin;
                        int measuredWidth3 = childAt6.getMeasuredWidth() + i59;
                        iMax6 = Math.max(iMax6, measuredWidth3);
                        if (i47 != 1073741824) {
                            i27 = i55;
                            i28 = -1;
                            z8 = ((LinearLayout.LayoutParams) aVar7).width == -1 ? z19 : false;
                            if (!z8) {
                                i59 = measuredWidth3;
                            }
                            iMax7 = Math.max(iMax7, i59);
                            if (z17 || ((LinearLayout.LayoutParams) aVar7).width != i28) {
                                z9 = false;
                            } else {
                                z9 = z19;
                            }
                            int i60 = this.f710i;
                            this.f710i = Math.max(i60, childAt6.getMeasuredHeight() + i60 + ((LinearLayout.LayoutParams) aVar7).topMargin + ((LinearLayout.LayoutParams) aVar7).bottomMargin + 0);
                            z17 = z9;
                            i55 = i27;
                        } else {
                            i27 = i55;
                            i28 = -1;
                        }
                        if (!z8) {
                            i59 = measuredWidth3;
                        }
                        iMax7 = Math.max(iMax7, i59);
                        if (z17) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        int i61 = this.f710i;
                        this.f710i = Math.max(i61, childAt6.getMeasuredHeight() + i61 + ((LinearLayout.LayoutParams) aVar7).topMargin + ((LinearLayout.LayoutParams) aVar7).bottomMargin + 0);
                        z17 = z9;
                        i55 = i27;
                    }
                    i56++;
                    i51 = i51;
                }
                this.f710i = getPaddingBottom() + getPaddingTop() + this.f710i;
            } else {
                iMax7 = Math.max(iMax7, i50);
                if (z14 && i51 != 1073741824) {
                    for (int i62 = 0; i62 < i48; i62++) {
                        View childAt7 = getChildAt(i62);
                        if (childAt7 != null && childAt7.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) childAt7.getLayoutParams())).weight > 0.0f) {
                            childAt7.measure(View.MeasureSpec.makeMeasureSpec(childAt7.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i49, 1073741824));
                        }
                    }
                }
            }
            int i63 = iMax6;
            if (z17 || i47 == 1073741824) {
                iMax7 = i63;
            }
            setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax7, getSuggestedMinimumWidth()), i3, iCombineMeasuredStates3), iResolveSizeAndState);
            if (z16) {
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
                for (int i64 = 0; i64 < i48; i64++) {
                    View childAt8 = getChildAt(i64);
                    if (childAt8.getVisibility() != 8) {
                        a aVar8 = (a) childAt8.getLayoutParams();
                        if (((LinearLayout.LayoutParams) aVar8).width == -1) {
                            int i65 = ((LinearLayout.LayoutParams) aVar8).height;
                            ((LinearLayout.LayoutParams) aVar8).height = childAt8.getMeasuredHeight();
                            measureChildWithMargins(childAt8, iMakeMeasureSpec2, 0, i4, 0);
                            ((LinearLayout.LayoutParams) aVar8).height = i65;
                        }
                    }
                }
                return;
            }
            return;
        }
        this.f710i = 0;
        int virtualChildCount2 = getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i3);
        int mode4 = View.MeasureSpec.getMode(i4);
        if (this.f713l == null || this.f714m == null) {
            this.f713l = new int[4];
            this.f714m = new int[4];
        }
        int[] iArr = this.f713l;
        int[] iArr2 = this.f714m;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        boolean z20 = this.f705d;
        boolean z21 = this.f712k;
        boolean z22 = mode3 == 1073741824;
        boolean z23 = true;
        int iMax8 = 0;
        float f11 = 0.0f;
        int i66 = 0;
        int i67 = 0;
        int iMax9 = 0;
        int i68 = 0;
        int iMax10 = 0;
        boolean z24 = false;
        boolean z25 = false;
        while (i67 < virtualChildCount2) {
            View childAt9 = getChildAt(i67);
            if (childAt9 == null) {
                this.f710i += 0;
                i18 = iMax8;
                i19 = i66;
            } else {
                i18 = iMax8;
                i19 = i66;
                if (childAt9.getVisibility() == 8) {
                    i67 += 0;
                } else {
                    if (k(i67)) {
                        this.f710i += this.f716o;
                    }
                    a aVar9 = (a) childAt9.getLayoutParams();
                    float f12 = ((LinearLayout.LayoutParams) aVar9).weight;
                    float f13 = f11 + f12;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) aVar9).width == 0 && f12 > 0.0f) {
                        if (z22) {
                            this.f710i = ((LinearLayout.LayoutParams) aVar9).leftMargin + ((LinearLayout.LayoutParams) aVar9).rightMargin + this.f710i;
                        } else {
                            int i69 = this.f710i;
                            this.f710i = Math.max(i69, ((LinearLayout.LayoutParams) aVar9).leftMargin + i69 + ((LinearLayout.LayoutParams) aVar9).rightMargin);
                        }
                        if (z20) {
                            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt9.measure(iMakeMeasureSpec3, iMakeMeasureSpec3);
                            aVar3 = aVar9;
                            i22 = i18;
                            iMax = i19;
                            i24 = i67;
                            z3 = z21;
                            z4 = z20;
                        } else {
                            aVar3 = aVar9;
                            i22 = i18;
                            iMax = i19;
                            i24 = i67;
                            i25 = 1073741824;
                            z3 = z21;
                            z4 = z20;
                            z5 = true;
                        }
                        if (mode4 == i25 && ((LinearLayout.LayoutParams) aVar3).height == -1) {
                            z6 = true;
                            z25 = true;
                        } else {
                            z6 = false;
                        }
                        i26 = ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin;
                        measuredHeight = childAt9.getMeasuredHeight() + i26;
                        int iCombineMeasuredStates4 = View.combineMeasuredStates(i68, childAt9.getMeasuredState());
                        if (!z4 && (baseline2 = childAt9.getBaseline()) != -1) {
                            int i70 = ((LinearLayout.LayoutParams) aVar3).gravity;
                            if (i70 < 0) {
                                i70 = this.f709h;
                            }
                            int i71 = (((i70 & 112) >> 4) & (-2)) >> 1;
                            iArr[i71] = Math.max(iArr[i71], baseline2);
                            iArr2[i71] = Math.max(iArr2[i71], measuredHeight - baseline2);
                        }
                        int iMax11 = Math.max(iMax10, measuredHeight);
                        if (z23 || ((LinearLayout.LayoutParams) aVar3).height != -1) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        if (((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                            if (z6) {
                                measuredHeight = i26;
                            }
                            iMax8 = Math.max(i22, measuredHeight);
                        } else {
                            int i72 = i22;
                            if (z6) {
                                measuredHeight = i26;
                            }
                            iMax = Math.max(iMax, measuredHeight);
                            iMax8 = i72;
                        }
                        i67 = i24 + 0;
                        iMax10 = iMax11;
                        i68 = iCombineMeasuredStates4;
                        z24 = z5;
                        z23 = z7;
                        f11 = f13;
                        i66 = iMax;
                    } else {
                        int i73 = i67;
                        if (((LinearLayout.LayoutParams) aVar9).width == 0) {
                            f5 = 0.0f;
                            if (f12 > 0.0f) {
                                ((LinearLayout.LayoutParams) aVar9).width = -2;
                                i20 = 0;
                            }
                            if (f13 == f5) {
                                i21 = this.f710i;
                            } else {
                                i21 = 0;
                            }
                            i22 = i18;
                            iMax = i19;
                            i23 = i20;
                            i24 = i73;
                            z3 = z21;
                            z4 = z20;
                            measureChildWithMargins(childAt9, i3, i21, i4, 0);
                            if (i23 != Integer.MIN_VALUE) {
                                aVar3 = aVar9;
                                ((LinearLayout.LayoutParams) aVar3).width = i23;
                            } else {
                                aVar3 = aVar9;
                            }
                            measuredWidth = childAt9.getMeasuredWidth();
                            if (z22) {
                                this.f710i = ((LinearLayout.LayoutParams) aVar3).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) aVar3).rightMargin + 0 + this.f710i;
                            } else {
                                int i74 = this.f710i;
                                this.f710i = Math.max(i74, i74 + measuredWidth + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin + 0);
                            }
                            if (z3) {
                                iMax9 = Math.max(measuredWidth, iMax9);
                            }
                        } else {
                            f5 = 0.0f;
                        }
                        i20 = Integer.MIN_VALUE;
                        if (f13 == f5) {
                            i21 = this.f710i;
                        } else {
                            i21 = 0;
                        }
                        i22 = i18;
                        iMax = i19;
                        i23 = i20;
                        i24 = i73;
                        z3 = z21;
                        z4 = z20;
                        measureChildWithMargins(childAt9, i3, i21, i4, 0);
                        if (i23 != Integer.MIN_VALUE) {
                            aVar3 = aVar9;
                            ((LinearLayout.LayoutParams) aVar3).width = i23;
                        } else {
                            aVar3 = aVar9;
                        }
                        measuredWidth = childAt9.getMeasuredWidth();
                        if (z22) {
                            this.f710i = ((LinearLayout.LayoutParams) aVar3).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) aVar3).rightMargin + 0 + this.f710i;
                        } else {
                            int i75 = this.f710i;
                            this.f710i = Math.max(i75, i75 + measuredWidth + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin + 0);
                        }
                        if (z3) {
                            iMax9 = Math.max(measuredWidth, iMax9);
                        }
                    }
                    z5 = z24;
                    i25 = 1073741824;
                    if (mode4 == i25) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    i26 = ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin;
                    measuredHeight = childAt9.getMeasuredHeight() + i26;
                    int iCombineMeasuredStates5 = View.combineMeasuredStates(i68, childAt9.getMeasuredState());
                    if (!z4) {
                    }
                    int iMax12 = Math.max(iMax10, measuredHeight);
                    if (z23) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    if (((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                        if (z6) {
                            measuredHeight = i26;
                        }
                        iMax8 = Math.max(i22, measuredHeight);
                    } else {
                        int i76 = i22;
                        if (z6) {
                            measuredHeight = i26;
                        }
                        iMax = Math.max(iMax, measuredHeight);
                        iMax8 = i76;
                    }
                    i67 = i24 + 0;
                    iMax10 = iMax12;
                    i68 = iCombineMeasuredStates5;
                    z24 = z5;
                    z23 = z7;
                    f11 = f13;
                    i66 = iMax;
                }
                i67++;
                z21 = z3;
                z20 = z4;
            }
            z4 = z20;
            iMax8 = i18;
            i66 = i19;
            z3 = z21;
            i67++;
            z21 = z3;
            z20 = z4;
        }
        boolean z26 = z21;
        boolean z27 = z20;
        int i77 = i66;
        int i78 = iMax8;
        int iMax13 = i77;
        if (this.f710i > 0 && k(virtualChildCount2)) {
            this.f710i += this.f716o;
        }
        if (iArr[1] == -1 && iArr[0] == -1 && iArr[2] == -1) {
            c4 = 3;
            if (iArr[3] != -1) {
            }
            if (z26 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
                i16 = 0;
                this.f710i = 0;
                i17 = 0;
                while (i17 < virtualChildCount2) {
                    childAt3 = getChildAt(i17);
                    if (childAt3 == null) {
                        this.f710i += i16;
                    } else if (childAt3.getVisibility() == 8) {
                        i17 += 0;
                    } else {
                        aVar2 = (a) childAt3.getLayoutParams();
                        if (z22) {
                            this.f710i = ((LinearLayout.LayoutParams) aVar2).leftMargin + iMax9 + ((LinearLayout.LayoutParams) aVar2).rightMargin + 0 + this.f710i;
                        } else {
                            int i79 = this.f710i;
                            this.f710i = Math.max(i79, i79 + iMax9 + ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin + 0);
                        }
                    }
                    i17++;
                    i16 = 0;
                }
            }
            int paddingRight = getPaddingRight() + getPaddingLeft() + this.f710i;
            this.f710i = paddingRight;
            int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i3, 0);
            i5 = (16777215 & iResolveSizeAndState2) - this.f710i;
            if (!z24 || (i5 != 0 && f11 > 0.0f)) {
                f4 = this.f711j;
                if (f4 > 0.0f) {
                    f11 = f4;
                }
                iArr[3] = -1;
                iArr[2] = -1;
                iArr[1] = -1;
                iArr[0] = -1;
                iArr2[3] = -1;
                iArr2[2] = -1;
                iArr2[1] = -1;
                iArr2[0] = -1;
                this.f710i = 0;
                i6 = i5;
                iCombineMeasuredStates = i68;
                int iMax14 = -1;
                i7 = 0;
                while (i7 < virtualChildCount2) {
                    childAt = getChildAt(i7);
                    if (childAt != null || childAt.getVisibility() == 8) {
                        virtualChildCount2 = virtualChildCount2;
                        i11 = i6;
                    } else {
                        a aVar10 = (a) childAt.getLayoutParams();
                        float f14 = ((LinearLayout.LayoutParams) aVar10).weight;
                        if (f14 > 0.0f) {
                            int i80 = (int) ((i6 * f14) / f11);
                            float f15 = f11 - f14;
                            int i81 = i6 - i80;
                            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i4, getPaddingBottom() + getPaddingTop() + ((LinearLayout.LayoutParams) aVar10).topMargin + ((LinearLayout.LayoutParams) aVar10).bottomMargin, ((LinearLayout.LayoutParams) aVar10).height);
                            if (((LinearLayout.LayoutParams) aVar10).width == 0) {
                                i13 = 1073741824;
                                if (mode3 == 1073741824) {
                                    if (i80 <= 0) {
                                        i80 = 0;
                                    }
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i80, 1073741824), childMeasureSpec2);
                                }
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState() & (-16777216));
                                f11 = f15;
                                i11 = i81;
                            } else {
                                i13 = 1073741824;
                            }
                            int measuredWidth4 = childAt.getMeasuredWidth() + i80;
                            if (measuredWidth4 < 0) {
                                measuredWidth4 = 0;
                            }
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i13), childMeasureSpec2);
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState() & (-16777216));
                            f11 = f15;
                            i11 = i81;
                        } else {
                            i11 = i6;
                        }
                        if (z22) {
                            this.f710i = childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) aVar10).leftMargin + ((LinearLayout.LayoutParams) aVar10).rightMargin + 0 + this.f710i;
                        } else {
                            int i82 = this.f710i;
                            this.f710i = Math.max(i82, childAt.getMeasuredWidth() + i82 + ((LinearLayout.LayoutParams) aVar10).leftMargin + ((LinearLayout.LayoutParams) aVar10).rightMargin + 0);
                        }
                        boolean z28 = mode4 != 1073741824 && ((LinearLayout.LayoutParams) aVar10).height == -1;
                        int i83 = ((LinearLayout.LayoutParams) aVar10).topMargin + ((LinearLayout.LayoutParams) aVar10).bottomMargin;
                        int measuredHeight4 = childAt.getMeasuredHeight() + i83;
                        iMax14 = Math.max(iMax14, measuredHeight4);
                        if (!z28) {
                            i83 = measuredHeight4;
                        }
                        iMax13 = Math.max(iMax13, i83);
                        if (z23) {
                            i12 = -1;
                            boolean z29 = ((LinearLayout.LayoutParams) aVar10).height == -1;
                            if (!z27 && (baseline = childAt.getBaseline()) != i12) {
                                int i84 = ((LinearLayout.LayoutParams) aVar10).gravity;
                                if (i84 < 0) {
                                    i84 = this.f709h;
                                }
                                int i85 = (((i84 & 112) >> 4) & (-2)) >> 1;
                                iArr[i85] = Math.max(iArr[i85], baseline);
                                iArr2[i85] = Math.max(iArr2[i85], measuredHeight4 - baseline);
                            }
                            z23 = z29;
                            f11 = f11;
                        } else {
                            i12 = -1;
                        }
                        if (!z27) {
                        }
                        z23 = z29;
                        f11 = f11;
                    }
                    i7++;
                    virtualChildCount2 = virtualChildCount2;
                    i6 = i11;
                }
                i8 = i4;
                i9 = virtualChildCount2;
                this.f710i = getPaddingRight() + getPaddingLeft() + this.f710i;
                if (iArr[1] != -1 && iArr[0] == -1 && iArr[2] == -1) {
                    c5 = 3;
                    if (iArr[3] == -1) {
                        iMax10 = iMax14;
                    }
                    if (z23 || mode4 == 1073741824) {
                        iMax13 = iMax10;
                    }
                    setMeasuredDimension(((-16777216) & iCombineMeasuredStates) | iResolveSizeAndState2, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax13, getSuggestedMinimumHeight()), i8, iCombineMeasuredStates << 16));
                    if (z25) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                        i15 = i9;
                        for (i14 = i10; i14 < i15; i14++) {
                            childAt2 = getChildAt(i14);
                            if (childAt2.getVisibility() != 8) {
                                aVar = (a) childAt2.getLayoutParams();
                                if (((LinearLayout.LayoutParams) aVar).height == -1) {
                                    int i86 = ((LinearLayout.LayoutParams) aVar).width;
                                    ((LinearLayout.LayoutParams) aVar).width = childAt2.getMeasuredWidth();
                                    measureChildWithMargins(childAt2, i3, 0, iMakeMeasureSpec, 0);
                                    ((LinearLayout.LayoutParams) aVar).width = i86;
                                }
                            }
                        }
                    }
                }
                c5 = 3;
                i10 = 0;
                iMax10 = Math.max(iMax14, Math.max(iArr2[c5], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c5], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
                if (z23) {
                    iMax13 = iMax10;
                } else {
                    iMax13 = iMax10;
                }
                setMeasuredDimension(((-16777216) & iCombineMeasuredStates) | iResolveSizeAndState2, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax13, getSuggestedMinimumHeight()), i8, iCombineMeasuredStates << 16));
                if (z25) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                    i15 = i9;
                    while (i14 < i15) {
                        childAt2 = getChildAt(i14);
                        if (childAt2.getVisibility() != 8) {
                            aVar = (a) childAt2.getLayoutParams();
                            if (((LinearLayout.LayoutParams) aVar).height == -1) {
                                int i87 = ((LinearLayout.LayoutParams) aVar).width;
                                ((LinearLayout.LayoutParams) aVar).width = childAt2.getMeasuredWidth();
                                measureChildWithMargins(childAt2, i3, 0, iMakeMeasureSpec, 0);
                                ((LinearLayout.LayoutParams) aVar).width = i87;
                            }
                        }
                    }
                }
            }
            iMax13 = Math.max(iMax13, i78);
            if (z26 && mode3 != 1073741824) {
                for (int i88 = 0; i88 < virtualChildCount2; i88++) {
                    View childAt10 = getChildAt(i88);
                    if (childAt10 != null && childAt10.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) childAt10.getLayoutParams())).weight > 0.0f) {
                        childAt10.measure(View.MeasureSpec.makeMeasureSpec(iMax9, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt10.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i8 = i4;
            i9 = virtualChildCount2;
            iCombineMeasuredStates = i68;
            i10 = 0;
            if (z23) {
                iMax13 = iMax10;
            } else {
                iMax13 = iMax10;
            }
            setMeasuredDimension(((-16777216) & iCombineMeasuredStates) | iResolveSizeAndState2, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax13, getSuggestedMinimumHeight()), i8, iCombineMeasuredStates << 16));
            if (z25) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                i15 = i9;
                while (i14 < i15) {
                    childAt2 = getChildAt(i14);
                    if (childAt2.getVisibility() != 8) {
                        aVar = (a) childAt2.getLayoutParams();
                        if (((LinearLayout.LayoutParams) aVar).height == -1) {
                            int i89 = ((LinearLayout.LayoutParams) aVar).width;
                            ((LinearLayout.LayoutParams) aVar).width = childAt2.getMeasuredWidth();
                            measureChildWithMargins(childAt2, i3, 0, iMakeMeasureSpec, 0);
                            ((LinearLayout.LayoutParams) aVar).width = i89;
                        }
                    }
                }
            }
        }
        c4 = 3;
        iMax10 = Math.max(iMax10, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c4], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
        if (z26) {
            i16 = 0;
            this.f710i = 0;
            i17 = 0;
            while (i17 < virtualChildCount2) {
                childAt3 = getChildAt(i17);
                if (childAt3 == null) {
                    this.f710i += i16;
                } else if (childAt3.getVisibility() == 8) {
                    i17 += 0;
                } else {
                    aVar2 = (a) childAt3.getLayoutParams();
                    if (z22) {
                        this.f710i = ((LinearLayout.LayoutParams) aVar2).leftMargin + iMax9 + ((LinearLayout.LayoutParams) aVar2).rightMargin + 0 + this.f710i;
                    } else {
                        int i710 = this.f710i;
                        this.f710i = Math.max(i710, i710 + iMax9 + ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin + 0);
                    }
                }
                i17++;
                i16 = 0;
            }
        }
        int paddingRight2 = getPaddingRight() + getPaddingLeft() + this.f710i;
        this.f710i = paddingRight2;
        int iResolveSizeAndState3 = View.resolveSizeAndState(Math.max(paddingRight2, getSuggestedMinimumWidth()), i3, 0);
        i5 = (16777215 & iResolveSizeAndState3) - this.f710i;
        if (z24) {
            f4 = this.f711j;
            if (f4 > 0.0f) {
                f11 = f4;
            }
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            this.f710i = 0;
            i6 = i5;
            iCombineMeasuredStates = i68;
            int iMax15 = -1;
            i7 = 0;
            while (i7 < virtualChildCount2) {
                childAt = getChildAt(i7);
                if (childAt != null) {
                    virtualChildCount2 = virtualChildCount2;
                    i11 = i6;
                } else {
                    virtualChildCount2 = virtualChildCount2;
                    i11 = i6;
                }
                i7++;
                virtualChildCount2 = virtualChildCount2;
                i6 = i11;
            }
            i8 = i4;
            i9 = virtualChildCount2;
            this.f710i = getPaddingRight() + getPaddingLeft() + this.f710i;
            if (iArr[1] != -1) {
                c5 = 3;
            } else {
                c5 = 3;
            }
            i10 = 0;
            iMax10 = Math.max(iMax15, Math.max(iArr2[c5], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c5], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
        } else {
            f4 = this.f711j;
            if (f4 > 0.0f) {
                f11 = f4;
            }
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            this.f710i = 0;
            i6 = i5;
            iCombineMeasuredStates = i68;
            int iMax16 = -1;
            i7 = 0;
            while (i7 < virtualChildCount2) {
                childAt = getChildAt(i7);
                if (childAt != null) {
                    virtualChildCount2 = virtualChildCount2;
                    i11 = i6;
                } else {
                    virtualChildCount2 = virtualChildCount2;
                    i11 = i6;
                }
                i7++;
                virtualChildCount2 = virtualChildCount2;
                i6 = i11;
            }
            i8 = i4;
            i9 = virtualChildCount2;
            this.f710i = getPaddingRight() + getPaddingLeft() + this.f710i;
            if (iArr[1] != -1) {
                c5 = 3;
            } else {
                c5 = 3;
            }
            i10 = 0;
            iMax10 = Math.max(iMax16, Math.max(iArr2[c5], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c5], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
        }
        if (z23) {
            iMax13 = iMax10;
        } else {
            iMax13 = iMax10;
        }
        setMeasuredDimension(((-16777216) & iCombineMeasuredStates) | iResolveSizeAndState3, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax13, getSuggestedMinimumHeight()), i8, iCombineMeasuredStates << 16));
        if (z25) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
            i15 = i9;
            while (i14 < i15) {
                childAt2 = getChildAt(i14);
                if (childAt2.getVisibility() != 8) {
                    aVar = (a) childAt2.getLayoutParams();
                    if (((LinearLayout.LayoutParams) aVar).height == -1) {
                        int i810 = ((LinearLayout.LayoutParams) aVar).width;
                        ((LinearLayout.LayoutParams) aVar).width = childAt2.getMeasuredWidth();
                        measureChildWithMargins(childAt2, i3, 0, iMakeMeasureSpec, 0);
                        ((LinearLayout.LayoutParams) aVar).width = i810;
                    }
                }
            }
        }
    }

    public void setBaselineAligned(boolean z3) {
        this.f705d = z3;
    }

    public void setBaselineAlignedChildIndex(int i3) {
        if (i3 >= 0 && i3 < getChildCount()) {
            this.f706e = i3;
            return;
        }
        StringBuilder sbA = android.support.v4.media.b.a("base aligned child index out of range (0, ");
        sbA.append(getChildCount());
        sbA.append(")");
        throw new IllegalArgumentException(sbA.toString());
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f715n) {
            return;
        }
        this.f715n = drawable;
        if (drawable != null) {
            this.f716o = drawable.getIntrinsicWidth();
            this.f717p = drawable.getIntrinsicHeight();
        } else {
            this.f716o = 0;
            this.f717p = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i3) {
        this.f719r = i3;
    }

    public void setGravity(int i3) {
        if (this.f709h != i3) {
            if ((8388615 & i3) == 0) {
                i3 |= 8388611;
            }
            if ((i3 & 112) == 0) {
                i3 |= 48;
            }
            this.f709h = i3;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i3) {
        int i4 = i3 & 8388615;
        int i5 = this.f709h;
        if ((8388615 & i5) != i4) {
            this.f709h = i4 | ((-8388616) & i5);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z3) {
        this.f712k = z3;
    }

    public void setOrientation(int i3) {
        if (this.f708g != i3) {
            this.f708g = i3;
            requestLayout();
        }
    }

    public void setShowDividers(int i3) {
        if (i3 != this.f718q) {
            requestLayout();
        }
        this.f718q = i3;
    }

    public void setVerticalGravity(int i3) {
        int i4 = i3 & 112;
        int i5 = this.f709h;
        if ((i5 & 112) != i4) {
            this.f709h = i4 | (i5 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f4) {
        this.f711j = Math.max(0.0f, f4);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public j0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public j0(Context context, AttributeSet attributeSet, int i3) {
        Drawable drawable;
        int resourceId;
        super(context, attributeSet, i3);
        this.f705d = true;
        this.f706e = -1;
        this.f707f = 0;
        this.f709h = 8388659;
        int[] iArr = d.b.f3294m;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i3, 0);
        i0.o.o(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i3, 0);
        int i4 = typedArrayObtainStyledAttributes.getInt(1, -1);
        if (i4 >= 0) {
            setOrientation(i4);
        }
        int i5 = typedArrayObtainStyledAttributes.getInt(0, -1);
        if (i5 >= 0) {
            setGravity(i5);
        }
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(2, true);
        if (!z3) {
            setBaselineAligned(z3);
        }
        this.f711j = typedArrayObtainStyledAttributes.getFloat(4, -1.0f);
        this.f706e = typedArrayObtainStyledAttributes.getInt(3, -1);
        this.f712k = typedArrayObtainStyledAttributes.getBoolean(7, false);
        if (typedArrayObtainStyledAttributes.hasValue(5) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(5, 0)) != 0) {
            drawable = f.a.a(context, resourceId);
        } else {
            drawable = typedArrayObtainStyledAttributes.getDrawable(5);
        }
        setDividerDrawable(drawable);
        this.f718q = typedArrayObtainStyledAttributes.getInt(8, 0);
        this.f719r = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}

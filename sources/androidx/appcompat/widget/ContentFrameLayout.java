package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TypedValue f443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TypedValue f444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TypedValue f445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TypedValue f446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TypedValue f447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TypedValue f448i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f449j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f450k;

    public interface a {
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f449j = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f447h == null) {
            this.f447h = new TypedValue();
        }
        return this.f447h;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f448i == null) {
            this.f448i = new TypedValue();
        }
        return this.f448i;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f445f == null) {
            this.f445f = new TypedValue();
        }
        return this.f445f;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f446g == null) {
            this.f446g = new TypedValue();
        }
        return this.f446g;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f443d == null) {
            this.f443d = new TypedValue();
        }
        return this.f443d;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f444e == null) {
            this.f444e = new TypedValue();
        }
        return this.f444e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.f450k;
        if (aVar != null) {
            Objects.requireNonNull(aVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f450k;
        if (aVar != null) {
            e.h hVar = ((e.j) aVar).f3432a;
            d0 d0Var = hVar.f3388o;
            if (d0Var != null) {
                d0Var.j();
            }
            if (hVar.f3393t != null) {
                hVar.f3382i.getDecorView().removeCallbacks(hVar.f3394u);
                if (hVar.f3393t.isShowing()) {
                    try {
                        hVar.f3393t.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                hVar.f3393t = null;
            }
            hVar.K();
            androidx.appcompat.view.menu.e eVar = hVar.P(0).f3421h;
            if (eVar != null) {
                eVar.c(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00db  */
    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        boolean z3;
        int i5;
        int i6;
        float fraction;
        int i7;
        int i8;
        float fraction2;
        int i9;
        int i10;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z4 = true;
        boolean z5 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        if (mode != Integer.MIN_VALUE) {
            z3 = false;
        } else {
            TypedValue typedValue = z5 ? this.f446g : this.f445f;
            if (typedValue == null || (i9 = typedValue.type) == 0) {
                z3 = false;
            } else {
                if (i9 == 5) {
                    fraction3 = typedValue.getDimension(displayMetrics);
                } else {
                    if (i9 == 6) {
                        int i11 = displayMetrics.widthPixels;
                        fraction3 = typedValue.getFraction(i11, i11);
                    } else {
                        i10 = 0;
                    }
                    if (i10 > 0) {
                        Rect rect = this.f449j;
                        i3 = View.MeasureSpec.makeMeasureSpec(Math.min(i10 - (rect.left + rect.right), View.MeasureSpec.getSize(i3)), 1073741824);
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                i10 = (int) fraction3;
                if (i10 > 0) {
                    Rect rect2 = this.f449j;
                    i3 = View.MeasureSpec.makeMeasureSpec(Math.min(i10 - (rect2.left + rect2.right), View.MeasureSpec.getSize(i3)), 1073741824);
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
        }
        if (mode2 == Integer.MIN_VALUE) {
            TypedValue typedValue2 = z5 ? this.f447h : this.f448i;
            if (typedValue2 != null && (i7 = typedValue2.type) != 0) {
                if (i7 == 5) {
                    fraction2 = typedValue2.getDimension(displayMetrics);
                } else {
                    if (i7 == 6) {
                        int i12 = displayMetrics.heightPixels;
                        fraction2 = typedValue2.getFraction(i12, i12);
                    } else {
                        i8 = 0;
                    }
                    if (i8 > 0) {
                        Rect rect3 = this.f449j;
                        i4 = View.MeasureSpec.makeMeasureSpec(Math.min(i8 - (rect3.top + rect3.bottom), View.MeasureSpec.getSize(i4)), 1073741824);
                    }
                }
                i8 = (int) fraction2;
                if (i8 > 0) {
                    Rect rect4 = this.f449j;
                    i4 = View.MeasureSpec.makeMeasureSpec(Math.min(i8 - (rect4.top + rect4.bottom), View.MeasureSpec.getSize(i4)), 1073741824);
                }
            }
        }
        super.onMeasure(i3, i4);
        int measuredWidth = getMeasuredWidth();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (z3 || mode != Integer.MIN_VALUE) {
            z4 = false;
        } else {
            TypedValue typedValue3 = z5 ? this.f444e : this.f443d;
            if (typedValue3 == null || (i5 = typedValue3.type) == 0) {
                z4 = false;
            } else {
                if (i5 == 5) {
                    fraction = typedValue3.getDimension(displayMetrics);
                } else {
                    if (i5 == 6) {
                        int i13 = displayMetrics.widthPixels;
                        fraction = typedValue3.getFraction(i13, i13);
                    } else {
                        i6 = 0;
                    }
                    if (i6 > 0) {
                        Rect rect5 = this.f449j;
                        i6 -= rect5.left + rect5.right;
                    }
                    if (measuredWidth < i6) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                    } else {
                        z4 = false;
                    }
                }
                i6 = (int) fraction;
                if (i6 > 0) {
                    Rect rect6 = this.f449j;
                    i6 -= rect6.left + rect6.right;
                }
                if (measuredWidth < i6) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                } else {
                    z4 = false;
                }
            }
        }
        if (z4) {
            super.onMeasure(iMakeMeasureSpec, i4);
        }
    }

    public void setAttachListener(a aVar) {
        this.f450k = aVar;
    }
}

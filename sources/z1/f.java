package z1;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.j0;

/* JADX INFO: loaded from: classes.dex */
public class f extends j0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Drawable f5356s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Rect f5357t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Rect f5358u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5359v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5360w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f5361x;

    public f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f5356s;
        if (drawable != null) {
            if (this.f5361x) {
                this.f5361x = false;
                Rect rect = this.f5357t;
                Rect rect2 = this.f5358u;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f5360w) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f5359v, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    @TargetApi(21)
    public void drawableHotspotChanged(float f4, float f5) {
        super.drawableHotspotChanged(f4, f5);
        Drawable drawable = this.f5356s;
        if (drawable != null) {
            drawable.setHotspot(f4, f5);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f5356s;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f5356s.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f5356s;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f5359v;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f5356s;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.j0, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        super.onLayout(z3, i3, i4, i5, i6);
        this.f5361x = z3 | this.f5361x;
    }

    @Override // android.view.View
    public void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        this.f5361x = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f5356s;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f5356s);
            }
            this.f5356s = drawable;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f5359v == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i3) {
        if (this.f5359v != i3) {
            if ((8388615 & i3) == 0) {
                i3 |= 8388611;
            }
            if ((i3 & 112) == 0) {
                i3 |= 48;
            }
            this.f5359v = i3;
            if (i3 == 119 && this.f5356s != null) {
                this.f5356s.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f5356s;
    }

    public f(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f5357t = new Rect();
        this.f5358u = new Rect();
        this.f5359v = 119;
        this.f5360w = true;
        this.f5361x = false;
        int[] iArr = h1.a.f3943n;
        p.a(context, attributeSet, i3, 0);
        p.b(context, attributeSet, iArr, i3, 0, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i3, 0);
        this.f5359v = typedArrayObtainStyledAttributes.getInt(1, this.f5359v);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f5360w = typedArrayObtainStyledAttributes.getBoolean(2, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}

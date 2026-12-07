package n;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4381a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f4383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f4384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4385e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f4388h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f4389i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f4390j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4386f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4387g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f4391k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f4382b = new Paint(5);

    public d(ColorStateList colorStateList, float f4) {
        this.f4381a = f4;
        b(colorStateList);
        this.f4383c = new RectF();
        this.f4384d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final void b(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f4388h = colorStateList;
        this.f4382b.setColor(colorStateList.getColorForState(getState(), this.f4388h.getDefaultColor()));
    }

    public final void c(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f4383c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f4384d.set(rect);
        if (this.f4386f) {
            this.f4384d.inset((int) Math.ceil(e.a(this.f4385e, this.f4381a, this.f4387g)), (int) Math.ceil(e.b(this.f4385e, this.f4381a, this.f4387g)));
            this.f4383c.set(this.f4384d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z3;
        Paint paint = this.f4382b;
        if (this.f4389i == null || paint.getColorFilter() != null) {
            z3 = false;
        } else {
            paint.setColorFilter(this.f4389i);
            z3 = true;
        }
        RectF rectF = this.f4383c;
        float f4 = this.f4381a;
        canvas.drawRoundRect(rectF, f4, f4, paint);
        if (z3) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f4384d, this.f4381a);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f4390j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f4388h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        c(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f4388h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z3 = colorForState != this.f4382b.getColor();
        if (z3) {
            this.f4382b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f4390j;
        if (colorStateList2 == null || (mode = this.f4391k) == null) {
            return z3;
        }
        this.f4389i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        this.f4382b.setAlpha(i3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f4382b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f4390j = colorStateList;
        this.f4389i = a(colorStateList, this.f4391k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f4391k = mode;
        this.f4389i = a(this.f4390j, mode);
        invalidateSelf();
    }
}

package y1;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import g2.i;
import g2.j;

/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f5244b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5250h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5251i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5252j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5253k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5254l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5255m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public i f5257o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f5258p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f5243a = j.a.f3902a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f5245c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f5246d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f5247e = new RectF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f5248f = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f5249g = new b(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5256n = true;

    public class b extends Drawable.ConstantState {
        public b(C0086a c0086a) {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return a.this;
        }
    }

    public a(i iVar) {
        this.f5257o = iVar;
        Paint paint = new Paint(1);
        this.f5244b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    public RectF a() {
        this.f5248f.set(getBounds());
        return this.f5248f;
    }

    public void b(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f5255m = colorStateList.getColorForState(getState(), this.f5255m);
        }
        this.f5258p = colorStateList;
        this.f5256n = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f5256n) {
            Paint paint = this.f5244b;
            Rect rect = this.f5246d;
            copyBounds(rect);
            float fHeight = this.f5250h / rect.height();
            paint.setShader(new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{b0.a.a(this.f5251i, this.f5255m), b0.a.a(this.f5252j, this.f5255m), b0.a.a(b0.a.c(this.f5252j, 0), this.f5255m), b0.a.a(b0.a.c(this.f5254l, 0), this.f5255m), b0.a.a(this.f5254l, this.f5255m), b0.a.a(this.f5253k, this.f5255m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP));
            this.f5256n = false;
        }
        float strokeWidth = this.f5244b.getStrokeWidth() / 2.0f;
        copyBounds(this.f5246d);
        this.f5247e.set(this.f5246d);
        float fMin = Math.min(this.f5257o.f3870e.a(a()), this.f5247e.width() / 2.0f);
        if (this.f5257o.d(a())) {
            this.f5247e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f5247e, fMin, fMin, this.f5244b);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f5249g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f5250h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f5257o.d(a())) {
            outline.setRoundRect(getBounds(), this.f5257o.f3870e.a(a()));
            return;
        }
        copyBounds(this.f5246d);
        this.f5247e.set(this.f5246d);
        this.f5243a.a(this.f5257o, 1.0f, this.f5247e, null, this.f5245c);
        if (this.f5245c.isConvex()) {
            outline.setConvexPath(this.f5245c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (!this.f5257o.d(a())) {
            return true;
        }
        int iRound = Math.round(this.f5250h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f5258p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f5256n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f5258p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f5255m)) != this.f5255m) {
            this.f5256n = true;
            this.f5255m = colorForState;
        }
        if (this.f5256n) {
            invalidateSelf();
        }
        return this.f5256n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        this.f5244b.setAlpha(i3);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f5244b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}

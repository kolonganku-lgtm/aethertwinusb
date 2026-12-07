package z0;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class d extends Drawable implements Animatable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Interpolator f5291j = new LinearInterpolator();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Interpolator f5292k = new t0.b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f5293l = {-16777216};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f5294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f5295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Resources f5296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Animator f5297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5298h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5299i;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RectF f5300a = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Paint f5301b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Paint f5302c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Paint f5303d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f5304e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f5305f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f5306g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f5307h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int[] f5308i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f5309j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f5310k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f5311l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f5312m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f5313n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Path f5314o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f5315p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public float f5316q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f5317r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f5318s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f5319t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f5320u;

        public a() {
            Paint paint = new Paint();
            this.f5301b = paint;
            Paint paint2 = new Paint();
            this.f5302c = paint2;
            Paint paint3 = new Paint();
            this.f5303d = paint3;
            this.f5304e = 0.0f;
            this.f5305f = 0.0f;
            this.f5306g = 0.0f;
            this.f5307h = 5.0f;
            this.f5315p = 1.0f;
            this.f5319t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        public void a(int i3) {
            this.f5309j = i3;
            this.f5320u = this.f5308i[i3];
        }

        public void b(boolean z3) {
            if (this.f5313n != z3) {
                this.f5313n = z3;
            }
        }
    }

    public d(Context context) {
        Objects.requireNonNull(context);
        this.f5296f = context.getResources();
        a aVar = new a();
        this.f5294d = aVar;
        aVar.f5308i = f5293l;
        aVar.a(0);
        aVar.f5307h = 2.5f;
        aVar.f5301b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new b(this, aVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f5291j);
        valueAnimatorOfFloat.addListener(new c(this, aVar));
        this.f5297g = valueAnimatorOfFloat;
    }

    public void a(float f4, a aVar, boolean z3) {
        float interpolation;
        float interpolation2;
        if (this.f5299i) {
            d(f4, aVar);
            float fFloor = (float) (Math.floor(aVar.f5312m / 0.8f) + 1.0d);
            float f5 = aVar.f5310k;
            float f6 = aVar.f5311l;
            aVar.f5304e = (((f6 - 0.01f) - f5) * f4) + f5;
            aVar.f5305f = f6;
            float f7 = aVar.f5312m;
            aVar.f5306g = s.e.a(fFloor, f7, f4, f7);
            return;
        }
        if (f4 != 1.0f || z3) {
            float f8 = aVar.f5312m;
            if (f4 < 0.5f) {
                interpolation = aVar.f5310k;
                interpolation2 = (((t0.d) f5292k).getInterpolation(f4 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float f9 = aVar.f5310k + 0.79f;
                interpolation = f9 - (((1.0f - ((t0.d) f5292k).getInterpolation((f4 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = f9;
            }
            float f10 = (0.20999998f * f4) + f8;
            float f11 = (f4 + this.f5298h) * 216.0f;
            aVar.f5304e = interpolation;
            aVar.f5305f = interpolation2;
            aVar.f5306g = f10;
            this.f5295e = f11;
        }
    }

    public final void b(float f4, float f5, float f6, float f7) {
        a aVar = this.f5294d;
        float f8 = this.f5296f.getDisplayMetrics().density;
        float f9 = f5 * f8;
        aVar.f5307h = f9;
        aVar.f5301b.setStrokeWidth(f9);
        aVar.f5316q = f4 * f8;
        aVar.a(0);
        aVar.f5317r = (int) (f6 * f8);
        aVar.f5318s = (int) (f7 * f8);
    }

    public void c(int i3) {
        if (i3 == 0) {
            b(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            b(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    public void d(float f4, a aVar) {
        if (f4 <= 0.75f) {
            aVar.f5320u = aVar.f5308i[aVar.f5309j];
            return;
        }
        float f5 = (f4 - 0.75f) / 0.25f;
        int[] iArr = aVar.f5308i;
        int i3 = aVar.f5309j;
        int i4 = iArr[i3];
        int i5 = iArr[(i3 + 1) % iArr.length];
        int i6 = (i4 >> 24) & 255;
        int i7 = (i4 >> 16) & 255;
        int i8 = (i4 >> 8) & 255;
        int i9 = i4 & 255;
        aVar.f5320u = ((i6 + ((int) ((((i5 >> 24) & 255) - i6) * f5))) << 24) | ((i7 + ((int) ((((i5 >> 16) & 255) - i7) * f5))) << 16) | ((i8 + ((int) ((((i5 >> 8) & 255) - i8) * f5))) << 8) | (i9 + ((int) (f5 * ((i5 & 255) - i9))));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f5295e, bounds.exactCenterX(), bounds.exactCenterY());
        a aVar = this.f5294d;
        RectF rectF = aVar.f5300a;
        float f4 = aVar.f5316q;
        float fMin = (aVar.f5307h / 2.0f) + f4;
        if (f4 <= 0.0f) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((aVar.f5317r * aVar.f5315p) / 2.0f, aVar.f5307h / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f5 = aVar.f5304e;
        float f6 = aVar.f5306g;
        float f7 = (f5 + f6) * 360.0f;
        float f8 = ((aVar.f5305f + f6) * 360.0f) - f7;
        aVar.f5301b.setColor(aVar.f5320u);
        aVar.f5301b.setAlpha(aVar.f5319t);
        float f9 = aVar.f5307h / 2.0f;
        rectF.inset(f9, f9);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, aVar.f5303d);
        float f10 = -f9;
        rectF.inset(f10, f10);
        canvas.drawArc(rectF, f7, f8, false, aVar.f5301b);
        if (aVar.f5313n) {
            Path path = aVar.f5314o;
            if (path == null) {
                Path path2 = new Path();
                aVar.f5314o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f11 = (aVar.f5317r * aVar.f5315p) / 2.0f;
            aVar.f5314o.moveTo(0.0f, 0.0f);
            aVar.f5314o.lineTo(aVar.f5317r * aVar.f5315p, 0.0f);
            Path path3 = aVar.f5314o;
            float f12 = aVar.f5317r;
            float f13 = aVar.f5315p;
            path3.lineTo((f12 * f13) / 2.0f, aVar.f5318s * f13);
            aVar.f5314o.offset((rectF.centerX() + fMin2) - f11, (aVar.f5307h / 2.0f) + rectF.centerY());
            aVar.f5314o.close();
            aVar.f5302c.setColor(aVar.f5320u);
            aVar.f5302c.setAlpha(aVar.f5319t);
            canvas.save();
            canvas.rotate(f7 + f8, rectF.centerX(), rectF.centerY());
            canvas.drawPath(aVar.f5314o, aVar.f5302c);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f5294d.f5319t;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f5297g.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        this.f5294d.f5319t = i3;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f5294d.f5301b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f5297g.cancel();
        a aVar = this.f5294d;
        float f4 = aVar.f5304e;
        aVar.f5310k = f4;
        float f5 = aVar.f5305f;
        aVar.f5311l = f5;
        aVar.f5312m = aVar.f5306g;
        if (f5 != f4) {
            this.f5299i = true;
            this.f5297g.setDuration(666L);
            this.f5297g.start();
            return;
        }
        aVar.a(0);
        a aVar2 = this.f5294d;
        aVar2.f5310k = 0.0f;
        aVar2.f5311l = 0.0f;
        aVar2.f5312m = 0.0f;
        aVar2.f5304e = 0.0f;
        aVar2.f5305f = 0.0f;
        aVar2.f5306g = 0.0f;
        this.f5297g.setDuration(1332L);
        this.f5297g.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f5297g.cancel();
        this.f5295e = 0.0f;
        this.f5294d.b(false);
        this.f5294d.a(0);
        a aVar = this.f5294d;
        aVar.f5310k = 0.0f;
        aVar.f5311l = 0.0f;
        aVar.f5312m = 0.0f;
        aVar.f5304e = 0.0f;
        aVar.f5305f = 0.0f;
        aVar.f5306g = 0.0f;
        invalidateSelf();
    }
}

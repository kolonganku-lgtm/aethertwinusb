package b2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class j extends h<o> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f2535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2536e;

    public j(o oVar) {
        super(oVar);
        this.f2534c = 300.0f;
    }

    public static void e(Canvas canvas, Paint paint, float f4, float f5, float f6, boolean z3, RectF rectF) {
        canvas.save();
        canvas.translate(f6, 0.0f);
        if (!z3) {
            canvas.rotate(180.0f);
        }
        float f7 = ((-f4) / 2.0f) + f5;
        float f8 = (f4 / 2.0f) - f5;
        canvas.drawRect(-f5, f7, 0.0f, f8, paint);
        canvas.save();
        canvas.translate(0.0f, f7);
        canvas.drawArc(rectF, 180.0f, 90.0f, true, paint);
        canvas.restore();
        canvas.translate(0.0f, f8);
        canvas.drawArc(rectF, 180.0f, -90.0f, true, paint);
        canvas.restore();
    }

    @Override // b2.h
    public void a(Canvas canvas, Paint paint, float f4, float f5, int i3) {
        if (f4 == f5) {
            return;
        }
        float f6 = this.f2534c;
        float f7 = this.f2536e;
        float f8 = ((-f6) / 2.0f) + f7;
        float f9 = f6 - (f7 * 2.0f);
        float f10 = (f4 * f9) + f8;
        float f11 = (f9 * f5) + f8;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(i3);
        float f12 = this.f2535d;
        canvas.drawRect(f10, (-f12) / 2.0f, f11, f12 / 2.0f, paint);
        float f13 = this.f2536e;
        float f14 = -f13;
        RectF rectF = new RectF(f14, f14, f13, f13);
        e(canvas, paint, this.f2535d, this.f2536e, f10, true, rectF);
        e(canvas, paint, this.f2535d, this.f2536e, f11, false, rectF);
    }

    @Override // b2.h
    public void b(Canvas canvas, Paint paint) {
        int iA = u0.a.a(((o) this.f2530a).f2508d, this.f2531b.f2529m);
        float f4 = ((-this.f2534c) / 2.0f) + this.f2536e;
        float f5 = -f4;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(iA);
        float f6 = this.f2535d;
        canvas.drawRect(f4, (-f6) / 2.0f, f5, f6 / 2.0f, paint);
        float f7 = this.f2536e;
        float f8 = -f7;
        RectF rectF = new RectF(f8, f8, f7, f7);
        e(canvas, paint, this.f2535d, this.f2536e, f4, true, rectF);
        e(canvas, paint, this.f2535d, this.f2536e, f5, false, rectF);
    }

    @Override // b2.h
    public int c() {
        return ((o) this.f2530a).f2505a;
    }
}

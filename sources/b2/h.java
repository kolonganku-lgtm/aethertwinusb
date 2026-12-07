package b2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import b2.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class h<S extends c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public S f2530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f2531b;

    public h(S s3) {
        this.f2530a = s3;
    }

    public abstract void a(Canvas canvas, Paint paint, float f4, float f5, int i3);

    public abstract void b(Canvas canvas, Paint paint);

    public abstract int c();

    public void d(Canvas canvas, float f4) {
        this.f2530a.a();
        j jVar = (j) this;
        Rect clipBounds = canvas.getClipBounds();
        jVar.f2534c = clipBounds.width();
        float f5 = ((o) jVar.f2530a).f2505a;
        canvas.translate((clipBounds.width() / 2.0f) + clipBounds.left, Math.max(0.0f, (clipBounds.height() - ((o) jVar.f2530a).f2505a) / 2.0f) + (clipBounds.height() / 2.0f) + clipBounds.top);
        if (((o) jVar.f2530a).f2559i) {
            canvas.scale(-1.0f, 1.0f);
        }
        if ((jVar.f2531b.f() && ((o) jVar.f2530a).f2509e == 1) || (jVar.f2531b.e() && ((o) jVar.f2530a).f2510f == 2)) {
            canvas.scale(1.0f, -1.0f);
        }
        if (jVar.f2531b.f() || jVar.f2531b.e()) {
            canvas.translate(0.0f, ((f4 - 1.0f) * ((o) jVar.f2530a).f2505a) / 2.0f);
        }
        float f6 = jVar.f2534c;
        canvas.clipRect((-f6) / 2.0f, (-f5) / 2.0f, f6 / 2.0f, f5 / 2.0f);
        o oVar = (o) jVar.f2530a;
        jVar.f2535d = oVar.f2505a * f4;
        jVar.f2536e = oVar.f2506b * f4;
    }
}

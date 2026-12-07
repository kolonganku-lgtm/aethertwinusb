package b2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import b2.c;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d<S extends c> extends g {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final r0.c<d> f2511t = new a("indicatorLevel");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public h<S> f2512o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final r0.e f2513p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final r0.d f2514q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f2515r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2516s;

    public static class a extends r0.c<d> {
        public a(String str) {
            super(str);
        }

        @Override // r0.c
        public float a(d dVar) {
            return dVar.f2515r * 10000.0f;
        }

        @Override // r0.c
        public void b(d dVar, float f4) {
            d dVar2 = dVar;
            dVar2.f2515r = f4 / 10000.0f;
            dVar2.invalidateSelf();
        }
    }

    public d(Context context, c cVar, h<S> hVar) {
        super(context, cVar);
        this.f2516s = false;
        this.f2512o = hVar;
        hVar.f2531b = this;
        r0.e eVar = new r0.e();
        this.f2513p = eVar;
        eVar.f4737b = 1.0f;
        eVar.f4738c = false;
        eVar.a(50.0f);
        r0.d dVar = new r0.d(this, f2511t);
        this.f2514q = dVar;
        dVar.f4734r = eVar;
        if (this.f2527k != 1.0f) {
            this.f2527k = 1.0f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.f2512o.d(canvas, c());
            this.f2512o.b(canvas, this.f2528l);
            this.f2512o.a(canvas, this.f2528l, 0.0f, this.f2515r, u0.a.a(this.f2521e.f2507c[0], this.f2529m));
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f2512o.c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Objects.requireNonNull(this.f2512o);
        return -1;
    }

    @Override // b2.g
    public boolean i(boolean z3, boolean z4, boolean z5) {
        boolean zI = super.i(z3, z4, z5);
        float fA = this.f2522f.a(this.f2520d.getContentResolver());
        if (fA == 0.0f) {
            this.f2516s = true;
        } else {
            this.f2516s = false;
            this.f2513p.a(50.0f / fA);
        }
        return zI;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f2514q.b();
        this.f2515r = getLevel() / 10000.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i3) {
        if (this.f2516s) {
            this.f2514q.b();
            this.f2515r = i3 / 10000.0f;
            invalidateSelf();
        } else {
            r0.d dVar = this.f2514q;
            dVar.f4722b = this.f2515r * 10000.0f;
            dVar.f4723c = true;
            float f4 = i3;
            if (dVar.f4726f) {
                dVar.f4735s = f4;
            } else {
                if (dVar.f4734r == null) {
                    dVar.f4734r = new r0.e(f4);
                }
                r0.e eVar = dVar.f4734r;
                double d4 = f4;
                eVar.f4744i = d4;
                double d5 = (float) d4;
                if (d5 > Float.MAX_VALUE) {
                    throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
                }
                if (d5 < dVar.f4727g) {
                    throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
                }
                double dAbs = Math.abs(dVar.f4729i * 0.75f);
                eVar.f4739d = dAbs;
                eVar.f4740e = dAbs * 62.5d;
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                boolean z3 = dVar.f4726f;
                if (!z3 && !z3) {
                    dVar.f4726f = true;
                    if (!dVar.f4723c) {
                        dVar.f4722b = dVar.f4725e.a(dVar.f4724d);
                    }
                    float f5 = dVar.f4722b;
                    if (f5 > Float.MAX_VALUE || f5 < dVar.f4727g) {
                        throw new IllegalArgumentException("Starting value need to be in between min value and max value");
                    }
                    r0.a aVarA = r0.a.a();
                    if (aVarA.f4705b.size() == 0) {
                        if (aVarA.f4707d == null) {
                            aVarA.f4707d = new r0.a.d(aVarA.f4706c);
                        }
                        r0.a.d dVar2 = (r0.a.d) aVarA.f4707d;
                        dVar2.f4712b.postFrameCallback(dVar2.f4713c);
                    }
                    if (!aVarA.f4705b.contains(dVar)) {
                        aVarA.f4705b.add(dVar);
                    }
                }
            }
        }
        return true;
    }
}

package b2;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends Drawable implements Animatable {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Property<g, Float> f2519n = new a(Float.class, "growFraction");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f2520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f2521e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ValueAnimator f2523g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ValueAnimator f2524h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<c1.a> f2525i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2526j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f2527k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Paint f2528l = new Paint();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b2.a f2522f = new b2.a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2529m = 255;

    public static class a extends Property<g, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(g gVar) {
            return Float.valueOf(gVar.c());
        }

        @Override // android.util.Property
        public void set(g gVar, Float f4) {
            g gVar2 = gVar;
            float fFloatValue = f4.floatValue();
            if (gVar2.f2527k != fFloatValue) {
                gVar2.f2527k = fFloatValue;
                gVar2.invalidateSelf();
            }
        }
    }

    public g(Context context, c cVar) {
        this.f2520d = context;
        this.f2521e = cVar;
        invalidateSelf();
    }

    public final void b(ValueAnimator... valueAnimatorArr) {
        boolean z3 = this.f2526j;
        this.f2526j = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.end();
        }
        this.f2526j = z3;
    }

    public float c() {
        c cVar = this.f2521e;
        if (!(cVar.f2509e != 0)) {
            if (!(cVar.f2510f != 0)) {
                return 1.0f;
            }
        }
        return this.f2527k;
    }

    public boolean d() {
        return h(false, false, false);
    }

    public boolean e() {
        ValueAnimator valueAnimator = this.f2524h;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    public boolean f() {
        ValueAnimator valueAnimator = this.f2523g;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    public void g(c1.a aVar) {
        if (this.f2525i == null) {
            this.f2525i = new ArrayList();
        }
        if (this.f2525i.contains(aVar)) {
            return;
        }
        this.f2525i.add(aVar);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f2529m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public boolean h(boolean z3, boolean z4, boolean z5) {
        return i(z3, z4, z5 && this.f2522f.a(this.f2520d.getContentResolver()) > 0.0f);
    }

    public boolean i(boolean z3, boolean z4, boolean z5) {
        if (this.f2523g == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f2519n, 0.0f, 1.0f);
            this.f2523g = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f2523g.setInterpolator(i1.a.f4109b);
            ValueAnimator valueAnimator = this.f2523g;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
            }
            this.f2523g = valueAnimator;
            valueAnimator.addListener(new e(this));
        }
        if (this.f2524h == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f2519n, 1.0f, 0.0f);
            this.f2524h = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f2524h.setInterpolator(i1.a.f4109b);
            ValueAnimator valueAnimator2 = this.f2524h;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
            }
            this.f2524h = valueAnimator2;
            valueAnimator2.addListener(new f(this));
        }
        if (!isVisible() && !z3) {
            return false;
        }
        ValueAnimator valueAnimator3 = z3 ? this.f2523g : this.f2524h;
        if (!z5) {
            if (valueAnimator3.isRunning()) {
                valueAnimator3.end();
            } else {
                b(valueAnimator3);
            }
            return super.setVisible(z3, false);
        }
        if (z5 && valueAnimator3.isRunning()) {
            return false;
        }
        boolean z6 = !z3 || super.setVisible(z3, false);
        if (!(!z3 ? this.f2521e.f2510f == 0 : this.f2521e.f2509e == 0)) {
            b(valueAnimator3);
            return z6;
        }
        if (z4 || !valueAnimator3.isPaused()) {
            valueAnimator3.start();
        } else {
            valueAnimator3.resume();
        }
        return z6;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return f() || e();
    }

    public boolean j(c1.a aVar) {
        List<c1.a> list = this.f2525i;
        if (list == null || !list.contains(aVar)) {
            return false;
        }
        this.f2525i.remove(aVar);
        if (!this.f2525i.isEmpty()) {
            return true;
        }
        this.f2525i = null;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        this.f2529m = i3;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2528l.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z3, boolean z4) {
        return h(z3, z4, true);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        i(true, true, false);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        i(false, true, false);
    }
}

package l0;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.ListView;
import i0.o;
import i0.r;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f4305t = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0063a f4306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Interpolator f4307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f4308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f4309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float[] f4310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float[] f4311i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4312j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4313k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float[] f4314l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float[] f4315m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float[] f4316n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4317o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4318p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4319q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4320r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4321s;

    /* JADX INFO: renamed from: l0.a$a, reason: collision with other inner class name */
    public static class C0063a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4323b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f4324c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f4325d;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f4331j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f4332k;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f4326e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f4330i = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f4327f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f4328g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f4329h = 0;

        public final float a(long j3) {
            long j4 = this.f4326e;
            if (j3 < j4) {
                return 0.0f;
            }
            long j5 = this.f4330i;
            if (j5 < 0 || j3 < j5) {
                return a.b((j3 - j4) / this.f4322a, 0.0f, 1.0f) * 0.5f;
            }
            float f4 = this.f4331j;
            return (a.b((j3 - j5) / this.f4332k, 0.0f, 1.0f) * f4) + (1.0f - f4);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f4320r) {
                if (aVar.f4318p) {
                    aVar.f4318p = false;
                    C0063a c0063a = aVar.f4306d;
                    Objects.requireNonNull(c0063a);
                    long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    c0063a.f4326e = jCurrentAnimationTimeMillis;
                    c0063a.f4330i = -1L;
                    c0063a.f4327f = jCurrentAnimationTimeMillis;
                    c0063a.f4331j = 0.5f;
                    c0063a.f4328g = 0;
                    c0063a.f4329h = 0;
                }
                C0063a c0063a2 = a.this.f4306d;
                if ((c0063a2.f4330i > 0 && AnimationUtils.currentAnimationTimeMillis() > c0063a2.f4330i + ((long) c0063a2.f4332k)) || !a.this.e()) {
                    a.this.f4320r = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f4319q) {
                    aVar2.f4319q = false;
                    Objects.requireNonNull(aVar2);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    aVar2.f4308f.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (c0063a2.f4327f == 0) {
                    throw new RuntimeException("Cannot compute scroll delta before calling start()");
                }
                long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                float fA = c0063a2.a(jCurrentAnimationTimeMillis2);
                long j3 = jCurrentAnimationTimeMillis2 - c0063a2.f4327f;
                c0063a2.f4327f = jCurrentAnimationTimeMillis2;
                float f4 = j3 * ((fA * 4.0f) + ((-4.0f) * fA * fA));
                c0063a2.f4328g = (int) (c0063a2.f4324c * f4);
                int i3 = (int) (f4 * c0063a2.f4325d);
                c0063a2.f4329h = i3;
                ((c) a.this).f4335u.scrollListBy(i3);
                View view = a.this.f4308f;
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                view.postOnAnimation(this);
            }
        }
    }

    public a(View view) {
        C0063a c0063a = new C0063a();
        this.f4306d = c0063a;
        this.f4307e = new AccelerateInterpolator();
        this.f4310h = new float[]{0.0f, 0.0f};
        this.f4311i = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
        this.f4314l = new float[]{0.0f, 0.0f};
        this.f4315m = new float[]{0.0f, 0.0f};
        this.f4316n = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
        this.f4308f = view;
        float f4 = Resources.getSystem().getDisplayMetrics().density;
        float[] fArr = this.f4316n;
        float f5 = ((int) ((1575.0f * f4) + 0.5f)) / 1000.0f;
        fArr[0] = f5;
        fArr[1] = f5;
        float[] fArr2 = this.f4315m;
        float f6 = ((int) ((f4 * 315.0f) + 0.5f)) / 1000.0f;
        fArr2[0] = f6;
        fArr2[1] = f6;
        this.f4312j = 1;
        float[] fArr3 = this.f4311i;
        fArr3[0] = Float.MAX_VALUE;
        fArr3[1] = Float.MAX_VALUE;
        float[] fArr4 = this.f4310h;
        fArr4[0] = 0.2f;
        fArr4[1] = 0.2f;
        float[] fArr5 = this.f4314l;
        fArr5[0] = 0.001f;
        fArr5[1] = 0.001f;
        this.f4313k = f4305t;
        c0063a.f4322a = 500;
        c0063a.f4323b = 500;
    }

    public static float b(float f4, float f5, float f6) {
        if (f4 > f6) {
            return f6;
        }
        return f4 < f5 ? f5 : f4;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003e  */
    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0053  */
    public final float a(int i3, float f4, float f5, float f6) {
        float fB;
        float interpolation;
        float fB2 = b(this.f4310h[i3] * f5, 0.0f, this.f4311i[i3]);
        float fC = c(f5 - f4, fB2) - c(f4, fB2);
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = this.f4307e.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f7 = this.f4314l[i3];
            float f8 = this.f4315m[i3];
            float f9 = this.f4316n[i3];
            float f10 = f7 * f6;
            return fB > 0.0f ? b(fB * f10, f8, f9) : -b((-fB) * f10, f8, f9);
        }
        interpolation = -this.f4307e.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f11 = this.f4314l[i3];
        float f12 = this.f4315m[i3];
        float f13 = this.f4316n[i3];
        float f14 = f11 * f6;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f4, float f5) {
        if (f5 == 0.0f) {
            return 0.0f;
        }
        int i3 = this.f4312j;
        if (i3 == 0 || i3 == 1) {
            if (f4 < f5) {
                if (f4 >= 0.0f) {
                    return 1.0f - (f4 / f5);
                }
                if (this.f4320r && i3 == 1) {
                    return 1.0f;
                }
            }
        } else if (i3 == 2 && f4 < 0.0f) {
            return f4 / (-f5);
        }
        return 0.0f;
    }

    public final void d() {
        int i3 = 0;
        if (this.f4318p) {
            this.f4320r = false;
            return;
        }
        C0063a c0063a = this.f4306d;
        Objects.requireNonNull(c0063a);
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i4 = (int) (jCurrentAnimationTimeMillis - c0063a.f4326e);
        int i5 = c0063a.f4323b;
        if (i4 > i5) {
            i3 = i5;
        } else if (i4 >= 0) {
            i3 = i4;
        }
        c0063a.f4332k = i3;
        c0063a.f4331j = c0063a.a(jCurrentAnimationTimeMillis);
        c0063a.f4330i = jCurrentAnimationTimeMillis;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0021  */
    public boolean e() {
        boolean z3;
        C0063a c0063a = this.f4306d;
        float f4 = c0063a.f4325d;
        int iAbs = (int) (f4 / Math.abs(f4));
        float f5 = c0063a.f4324c;
        if (iAbs != 0) {
            ListView listView = ((c) this).f4335u;
            int count = listView.getCount();
            if (count == 0) {
                z3 = false;
            } else {
                int childCount = listView.getChildCount();
                int firstVisiblePosition = listView.getFirstVisiblePosition();
                int i3 = firstVisiblePosition + childCount;
                if (iAbs <= 0 ? iAbs >= 0 || (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) : i3 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
            }
            if (z3) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i3;
        if (!this.f4321s) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                d();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    d();
                }
            }
            return false;
        }
        this.f4319q = true;
        this.f4317o = false;
        float fA = a(0, motionEvent.getX(), view.getWidth(), this.f4308f.getWidth());
        float fA2 = a(1, motionEvent.getY(), view.getHeight(), this.f4308f.getHeight());
        C0063a c0063a = this.f4306d;
        c0063a.f4324c = fA;
        c0063a.f4325d = fA2;
        if (!this.f4320r && e()) {
            if (this.f4309g == null) {
                this.f4309g = new b();
            }
            this.f4320r = true;
            this.f4318p = true;
            if (this.f4317o || (i3 = this.f4313k) <= 0) {
                this.f4309g.run();
            } else {
                View view2 = this.f4308f;
                Runnable runnable = this.f4309g;
                long j3 = i3;
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                view2.postOnAnimationDelayed(runnable, j3);
            }
            this.f4317o = true;
        }
        return false;
    }
}

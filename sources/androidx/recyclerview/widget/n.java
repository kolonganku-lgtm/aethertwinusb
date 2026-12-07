package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class n extends RecyclerView.l implements RecyclerView.q {
    public static final int[] D = {R.attr.state_pressed};
    public static final int[] E = new int[0];
    public int A;
    public final Runnable B;
    public final RecyclerView.r C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StateListDrawable f2169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Drawable f2170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final StateListDrawable f2173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f2174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2175i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2176j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2177k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2178l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f2179m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2180n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2181o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f2182p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RecyclerView f2185s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ValueAnimator f2192z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2183q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2184r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2186t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2187u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2188v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2189w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f2190x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int[] f2191y = new int[2];

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n nVar = n.this;
            int i3 = nVar.A;
            if (i3 == 1) {
                nVar.f2192z.cancel();
            } else if (i3 != 2) {
                return;
            }
            nVar.A = 3;
            ValueAnimator valueAnimator = nVar.f2192z;
            valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
            nVar.f2192z.setDuration(500);
            nVar.f2192z.start();
        }
    }

    public class b extends RecyclerView.r {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public void b(RecyclerView recyclerView, int i3, int i4) {
            n nVar = n.this;
            int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            int iComputeVerticalScrollRange = nVar.f2185s.computeVerticalScrollRange();
            int i5 = nVar.f2184r;
            nVar.f2186t = iComputeVerticalScrollRange - i5 > 0 && i5 >= nVar.f2167a;
            int iComputeHorizontalScrollRange = nVar.f2185s.computeHorizontalScrollRange();
            int i6 = nVar.f2183q;
            boolean z3 = iComputeHorizontalScrollRange - i6 > 0 && i6 >= nVar.f2167a;
            nVar.f2187u = z3;
            boolean z4 = nVar.f2186t;
            if (!z4 && !z3) {
                if (nVar.f2188v != 0) {
                    nVar.k(0);
                    return;
                }
                return;
            }
            if (z4) {
                float f4 = i5;
                nVar.f2178l = (int) ((((f4 / 2.0f) + iComputeVerticalScrollOffset) * f4) / iComputeVerticalScrollRange);
                nVar.f2177k = Math.min(i5, (i5 * i5) / iComputeVerticalScrollRange);
            }
            if (nVar.f2187u) {
                float f5 = iComputeHorizontalScrollOffset;
                float f6 = i6;
                nVar.f2181o = (int) ((((f6 / 2.0f) + f5) * f6) / iComputeHorizontalScrollRange);
                nVar.f2180n = Math.min(i6, (i6 * i6) / iComputeHorizontalScrollRange);
            }
            int i7 = nVar.f2188v;
            if (i7 == 0 || i7 == 1) {
                nVar.k(1);
            }
        }
    }

    public class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2195a = false;

        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f2195a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f2195a) {
                this.f2195a = false;
                return;
            }
            if (((Float) n.this.f2192z.getAnimatedValue()).floatValue() == 0.0f) {
                n nVar = n.this;
                nVar.A = 0;
                nVar.k(0);
            } else {
                n nVar2 = n.this;
                nVar2.A = 2;
                nVar2.f2185s.invalidate();
            }
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            n.this.f2169c.setAlpha(iFloatValue);
            n.this.f2170d.setAlpha(iFloatValue);
            n.this.f2185s.invalidate();
        }
    }

    public n(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i3, int i4, int i5) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f2192z = valueAnimatorOfFloat;
        this.A = 0;
        this.B = new a();
        b bVar = new b();
        this.C = bVar;
        this.f2169c = stateListDrawable;
        this.f2170d = drawable;
        this.f2173g = stateListDrawable2;
        this.f2174h = drawable2;
        this.f2171e = Math.max(i3, stateListDrawable.getIntrinsicWidth());
        this.f2172f = Math.max(i3, drawable.getIntrinsicWidth());
        this.f2175i = Math.max(i3, stateListDrawable2.getIntrinsicWidth());
        this.f2176j = Math.max(i3, drawable2.getIntrinsicWidth());
        this.f2167a = i4;
        this.f2168b = i5;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new d());
        RecyclerView recyclerView2 = this.f2185s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            RecyclerView.m mVar = recyclerView2.f1905p;
            if (mVar != null) {
                mVar.d("Cannot remove item decoration during a scroll  or layout");
            }
            recyclerView2.f1909r.remove(this);
            if (recyclerView2.f1909r.isEmpty()) {
                recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
            }
            recyclerView2.S();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.f2185s;
            recyclerView3.f1911s.remove(this);
            if (recyclerView3.f1913t == this) {
                recyclerView3.f1913t = null;
            }
            List<RecyclerView.r> list = this.f2185s.f1898l0;
            if (list != null) {
                list.remove(bVar);
            }
            g();
        }
        this.f2185s = recyclerView;
        recyclerView.g(this);
        this.f2185s.f1911s.add(this);
        this.f2185s.h(bVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void a(boolean z3) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i3 = this.f2188v;
        if (i3 == 1) {
            boolean zI = i(motionEvent.getX(), motionEvent.getY());
            boolean zH = h(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0 && (zI || zH)) {
                if (zH) {
                    this.f2189w = 1;
                    this.f2182p = (int) motionEvent.getX();
                } else if (zI) {
                    this.f2189w = 2;
                    this.f2179m = (int) motionEvent.getY();
                }
                k(2);
                return true;
            }
        } else if (i3 == 2) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void c(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f2188v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zI = i(motionEvent.getX(), motionEvent.getY());
            boolean zH = h(motionEvent.getX(), motionEvent.getY());
            if (zI || zH) {
                if (zH) {
                    this.f2189w = 1;
                    this.f2182p = (int) motionEvent.getX();
                } else if (zI) {
                    this.f2189w = 2;
                    this.f2179m = (int) motionEvent.getY();
                }
                k(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f2188v == 2) {
            this.f2179m = 0.0f;
            this.f2182p = 0.0f;
            k(1);
            this.f2189w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f2188v == 2) {
            l();
            if (this.f2189w == 1) {
                float x3 = motionEvent.getX();
                int[] iArr = this.f2191y;
                int i3 = this.f2168b;
                iArr[0] = i3;
                iArr[1] = this.f2183q - i3;
                float fMax = Math.max(iArr[0], Math.min(iArr[1], x3));
                if (Math.abs(this.f2181o - fMax) >= 2.0f) {
                    int iJ = j(this.f2182p, fMax, iArr, this.f2185s.computeHorizontalScrollRange(), this.f2185s.computeHorizontalScrollOffset(), this.f2183q);
                    if (iJ != 0) {
                        this.f2185s.scrollBy(iJ, 0);
                    }
                    this.f2182p = fMax;
                }
            }
            if (this.f2189w == 2) {
                float y3 = motionEvent.getY();
                int[] iArr2 = this.f2190x;
                int i4 = this.f2168b;
                iArr2[0] = i4;
                iArr2[1] = this.f2184r - i4;
                float fMax2 = Math.max(iArr2[0], Math.min(iArr2[1], y3));
                if (Math.abs(this.f2178l - fMax2) < 2.0f) {
                    return;
                }
                int iJ2 = j(this.f2179m, fMax2, iArr2, this.f2185s.computeVerticalScrollRange(), this.f2185s.computeVerticalScrollOffset(), this.f2184r);
                if (iJ2 != 0) {
                    this.f2185s.scrollBy(0, iJ2);
                }
                this.f2179m = fMax2;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void f(Canvas canvas, RecyclerView recyclerView, RecyclerView.y yVar) {
        if (this.f2183q != this.f2185s.getWidth() || this.f2184r != this.f2185s.getHeight()) {
            this.f2183q = this.f2185s.getWidth();
            this.f2184r = this.f2185s.getHeight();
            k(0);
            return;
        }
        if (this.A != 0) {
            if (this.f2186t) {
                int i3 = this.f2183q;
                int i4 = this.f2171e;
                int i5 = i3 - i4;
                int i6 = this.f2178l;
                int i7 = this.f2177k;
                int i8 = i6 - (i7 / 2);
                this.f2169c.setBounds(0, 0, i4, i7);
                this.f2170d.setBounds(0, 0, this.f2172f, this.f2184r);
                RecyclerView recyclerView2 = this.f2185s;
                WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                if (recyclerView2.getLayoutDirection() == 1) {
                    this.f2170d.draw(canvas);
                    canvas.translate(this.f2171e, i8);
                    canvas.scale(-1.0f, 1.0f);
                    this.f2169c.draw(canvas);
                    canvas.scale(1.0f, 1.0f);
                    canvas.translate(-this.f2171e, -i8);
                } else {
                    canvas.translate(i5, 0.0f);
                    this.f2170d.draw(canvas);
                    canvas.translate(0.0f, i8);
                    this.f2169c.draw(canvas);
                    canvas.translate(-i5, -i8);
                }
            }
            if (this.f2187u) {
                int i9 = this.f2184r;
                int i10 = this.f2175i;
                int i11 = i9 - i10;
                int i12 = this.f2181o;
                int i13 = this.f2180n;
                int i14 = i12 - (i13 / 2);
                this.f2173g.setBounds(0, 0, i13, i10);
                this.f2174h.setBounds(0, 0, this.f2183q, this.f2176j);
                canvas.translate(0.0f, i11);
                this.f2174h.draw(canvas);
                canvas.translate(i14, 0.0f);
                this.f2173g.draw(canvas);
                canvas.translate(-i14, -i11);
            }
        }
    }

    public final void g() {
        this.f2185s.removeCallbacks(this.B);
    }

    public boolean h(float f4, float f5) {
        if (f5 >= this.f2184r - this.f2175i) {
            int i3 = this.f2181o;
            int i4 = this.f2180n;
            if (f4 >= i3 - (i4 / 2) && f4 <= (i4 / 2) + i3) {
                return true;
            }
        }
        return false;
    }

    public boolean i(float f4, float f5) {
        RecyclerView recyclerView = this.f2185s;
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        if (recyclerView.getLayoutDirection() == 1) {
            if (f4 > this.f2171e / 2) {
                return false;
            }
        } else if (f4 < this.f2183q - this.f2171e) {
            return false;
        }
        int i3 = this.f2178l;
        int i4 = this.f2177k / 2;
        return f5 >= ((float) (i3 - i4)) && f5 <= ((float) (i4 + i3));
    }

    public final int j(float f4, float f5, int[] iArr, int i3, int i4, int i5) {
        int i6 = iArr[1] - iArr[0];
        if (i6 == 0) {
            return 0;
        }
        int i7 = i3 - i5;
        int i8 = (int) (((f5 - f4) / i6) * i7);
        int i9 = i4 + i8;
        if (i9 >= i7 || i9 < 0) {
            return 0;
        }
        return i8;
    }

    public void k(int i3) {
        if (i3 == 2 && this.f2188v != 2) {
            this.f2169c.setState(D);
            g();
        }
        if (i3 == 0) {
            this.f2185s.invalidate();
        } else {
            l();
        }
        if (this.f2188v == 2 && i3 != 2) {
            this.f2169c.setState(E);
            g();
            this.f2185s.postDelayed(this.B, 1200);
        } else if (i3 == 1) {
            g();
            this.f2185s.postDelayed(this.B, 1500);
        }
        this.f2188v = i3;
    }

    public void l() {
        int i3 = this.A;
        if (i3 != 0) {
            if (i3 != 3) {
                return;
            } else {
                this.f2192z.cancel();
            }
        }
        this.A = 1;
        ValueAnimator valueAnimator = this.f2192z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f2192z.setDuration(500L);
        this.f2192z.setStartDelay(0L);
        this.f2192z.start();
    }
}

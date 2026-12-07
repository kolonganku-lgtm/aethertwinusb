package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import i0.o;
import i0.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f3224r = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ValueAnimator f3225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f3227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<c> f3229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3230i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f3231j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint f3232k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RectF f3233l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f3234m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f3235n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3236o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public double f3237p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3238q;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            ClockHandView clockHandView = ClockHandView.this;
            int i3 = ClockHandView.f3224r;
            clockHandView.c(fFloatValue, true);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b(ClockHandView clockHandView) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    public interface c {
        void a(float f4, boolean z3);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.f3229h = new ArrayList();
        Paint paint = new Paint();
        this.f3232k = paint;
        this.f3233l = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h1.a.f3938i, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        this.f3238q = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f3230i = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.f3234m = resources.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.f3231j = resources.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(0.0f, false);
        this.f3228g = ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int a(float f4, float f5) {
        int degrees = ((int) Math.toDegrees(Math.atan2(f5 - (getHeight() / 2), f4 - (getWidth() / 2)))) + 90;
        return degrees < 0 ? degrees + 360 : degrees;
    }

    public void b(float f4, boolean z3) {
        ValueAnimator valueAnimator = this.f3225d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z3) {
            c(f4, false);
            return;
        }
        float f5 = this.f3235n;
        if (Math.abs(f5 - f4) > 180.0f) {
            if (f5 > 180.0f && f4 < 180.0f) {
                f4 += 360.0f;
            }
            if (f5 < 180.0f && f4 > 180.0f) {
                f5 += 360.0f;
            }
        }
        Pair pair = new Pair(Float.valueOf(f5), Float.valueOf(f4));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(((Float) pair.first).floatValue(), ((Float) pair.second).floatValue());
        this.f3225d = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L);
        this.f3225d.addUpdateListener(new a());
        this.f3225d.addListener(new b(this));
        this.f3225d.start();
    }

    public final void c(float f4, boolean z3) {
        float f5 = f4 % 360.0f;
        this.f3235n = f5;
        this.f3237p = Math.toRadians(f5 - 90.0f);
        int height = getHeight() / 2;
        float fCos = (this.f3238q * ((float) Math.cos(this.f3237p))) + (getWidth() / 2);
        float fSin = (this.f3238q * ((float) Math.sin(this.f3237p))) + height;
        RectF rectF = this.f3233l;
        int i3 = this.f3230i;
        rectF.set(fCos - i3, fSin - i3, fCos + i3, fSin + i3);
        Iterator<c> it = this.f3229h.iterator();
        while (it.hasNext()) {
            it.next().a(f5, z3);
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f4 = width;
        float fCos = (this.f3238q * ((float) Math.cos(this.f3237p))) + f4;
        float f5 = height;
        float fSin = (this.f3238q * ((float) Math.sin(this.f3237p))) + f5;
        this.f3232k.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f3230i, this.f3232k);
        double dSin = Math.sin(this.f3237p);
        double dCos = Math.cos(this.f3237p);
        double d4 = this.f3238q - this.f3230i;
        this.f3232k.setStrokeWidth(this.f3234m);
        canvas.drawLine(f4, f5, width + ((int) (dCos * d4)), height + ((int) (d4 * dSin)), this.f3232k);
        canvas.drawCircle(f4, f5, this.f3231j, this.f3232k);
    }

    @Override // android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        super.onLayout(z3, i3, i4, i5, i6);
        b(this.f3235n, false);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        boolean z4;
        int actionMasked = motionEvent.getActionMasked();
        float x3 = motionEvent.getX();
        float y3 = motionEvent.getY();
        boolean z5 = false;
        if (actionMasked == 0) {
            this.f3226e = x3;
            this.f3227f = y3;
            this.f3236o = false;
            z3 = false;
            z4 = true;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z3 = this.f3236o;
            z4 = false;
        } else {
            z3 = false;
            z4 = false;
        }
        boolean z6 = this.f3236o;
        float fA = a(x3, y3);
        boolean z7 = this.f3235n != fA;
        if (z4 && z7) {
            z5 = true;
        } else if (z7 || z3) {
            b(fA, false);
            z5 = true;
        }
        this.f3236o = z6 | z5;
        return true;
    }
}

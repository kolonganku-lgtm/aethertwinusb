package com.google.android.material.chip;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import g2.f;
import g2.i;
import i1.g;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import z1.n;
import z1.t;

/* JADX INFO: loaded from: classes.dex */
public class a extends f implements Drawable.Callback, n.b {
    public static final int[] K0 = {R.attr.state_enabled};
    public static final ShapeDrawable L0 = new ShapeDrawable(new OvalShape());
    public ColorStateList A0;
    public ColorStateList B;
    public PorterDuff.Mode B0;
    public ColorStateList C;
    public int[] C0;
    public float D;
    public boolean D0;
    public float E;
    public ColorStateList E0;
    public ColorStateList F;
    public WeakReference<InterfaceC0035a> F0;
    public float G;
    public TextUtils.TruncateAt G0;
    public ColorStateList H;
    public boolean H0;
    public CharSequence I;
    public int I0;
    public boolean J;
    public boolean J0;
    public Drawable K;
    public ColorStateList L;
    public float M;
    public boolean N;
    public boolean O;
    public Drawable P;
    public Drawable Q;
    public ColorStateList R;
    public float S;
    public CharSequence T;
    public boolean U;
    public boolean V;
    public Drawable W;
    public ColorStateList X;
    public g Y;
    public g Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f2819a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f2820b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f2821c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f2822d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f2823e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f2824f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f2825g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f2826h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final Context f2827i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final Paint f2828j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final Paint.FontMetrics f2829k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final RectF f2830l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final PointF f2831m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final Path f2832n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final n f2833o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f2834p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f2835q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f2836r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f2837s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f2838t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f2839u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f2840v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f2841w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f2842x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public ColorFilter f2843y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public PorterDuffColorFilter f2844z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    public interface InterfaceC0035a {
        void a();
    }

    public a(Context context, AttributeSet attributeSet, int i3, int i4) {
        super(i.b(context, attributeSet, i3, i4, new g2.a(0)).a());
        this.E = -1.0f;
        this.f2828j0 = new Paint(1);
        this.f2829k0 = new Paint.FontMetrics();
        this.f2830l0 = new RectF();
        this.f2831m0 = new PointF();
        this.f2832n0 = new Path();
        this.f2842x0 = 255;
        this.B0 = PorterDuff.Mode.SRC_IN;
        this.F0 = new WeakReference<>(null);
        this.f3819d.f3843b = new w1.a(context);
        w();
        this.f2827i0 = context;
        n nVar = new n(this);
        this.f2833o0 = nVar;
        this.I = "";
        nVar.f5406a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = K0;
        setState(iArr);
        d0(iArr);
        this.H0 = true;
        int[] iArr2 = e2.a.f3538a;
        L0.setTint(-1);
    }

    public static boolean G(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean H(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public final void A(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (p0()) {
            float f4 = this.f2826h0 + this.f2825g0;
            if (getLayoutDirection() == 0) {
                float f5 = rect.right - f4;
                rectF.right = f5;
                rectF.left = f5 - this.S;
            } else {
                float f6 = rect.left + f4;
                rectF.left = f6;
                rectF.right = f6 + this.S;
            }
            float fExactCenterY = rect.exactCenterY();
            float f7 = this.S;
            float f8 = fExactCenterY - (f7 / 2.0f);
            rectF.top = f8;
            rectF.bottom = f8 + f7;
        }
    }

    public final void B(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (p0()) {
            float f4 = this.f2826h0 + this.f2825g0 + this.S + this.f2824f0 + this.f2823e0;
            if (getLayoutDirection() == 0) {
                float f5 = rect.right;
                rectF.right = f5;
                rectF.left = f5 - f4;
            } else {
                int i3 = rect.left;
                rectF.left = i3;
                rectF.right = i3 + f4;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    public float C() {
        if (p0()) {
            return this.f2824f0 + this.S + this.f2825g0;
        }
        return 0.0f;
    }

    public float D() {
        return this.J0 ? l() : this.E;
    }

    public Drawable E() {
        Drawable drawable = this.P;
        if (drawable != null) {
            return c0.a.a(drawable);
        }
        return null;
    }

    public final float F() {
        Drawable drawable = this.f2840v0 ? this.W : this.K;
        float f4 = this.M;
        return (f4 > 0.0f || drawable == null) ? f4 : drawable.getIntrinsicWidth();
    }

    public void I() {
        InterfaceC0035a interfaceC0035a = this.F0.get();
        if (interfaceC0035a != null) {
            interfaceC0035a.a();
        }
    }

    public final boolean J(int[] iArr, int[] iArr2) {
        boolean z3;
        boolean z4;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.B;
        int iE = e(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f2834p0) : 0);
        boolean state = true;
        if (this.f2834p0 != iE) {
            this.f2834p0 = iE;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.C;
        int iE2 = e(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f2835q0) : 0);
        if (this.f2835q0 != iE2) {
            this.f2835q0 = iE2;
            zOnStateChange = true;
        }
        int iA = b0.a.a(iE2, iE);
        if ((this.f2836r0 != iA) | (this.f3819d.f3845d == null)) {
            this.f2836r0 = iA;
            p(ColorStateList.valueOf(iA));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.F;
        int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f2837s0) : 0;
        if (this.f2837s0 != colorForState) {
            this.f2837s0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.E0 == null || !e2.a.c(iArr)) ? 0 : this.E0.getColorForState(iArr, this.f2838t0);
        if (this.f2838t0 != colorForState2) {
            this.f2838t0 = colorForState2;
            if (this.D0) {
                zOnStateChange = true;
            }
        }
        d2.f fVar = this.f2833o0.f5411f;
        int colorForState3 = (fVar == null || (colorStateList = fVar.f3327a) == null) ? 0 : colorStateList.getColorForState(iArr, this.f2839u0);
        if (this.f2839u0 != colorForState3) {
            this.f2839u0 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 != null) {
            int length = state2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    z3 = false;
                    break;
                }
                if (state2[i3] == 16842912) {
                    z3 = true;
                    break;
                }
                i3++;
            }
        } else {
            z3 = false;
            break;
        }
        boolean z5 = z3 && this.U;
        if (this.f2840v0 == z5 || this.W == null) {
            z4 = false;
        } else {
            float fZ = z();
            this.f2840v0 = z5;
            if (fZ != z()) {
                zOnStateChange = true;
                z4 = true;
            } else {
                z4 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList5 = this.A0;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.f2841w0) : 0;
        if (this.f2841w0 != colorForState4) {
            this.f2841w0 = colorForState4;
            this.f2844z0 = v1.a.a(this, this.A0, this.B0);
        } else {
            state = zOnStateChange;
        }
        if (H(this.K)) {
            state |= this.K.setState(iArr);
        }
        if (H(this.W)) {
            state |= this.W.setState(iArr);
        }
        if (H(this.P)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.P.setState(iArr3);
        }
        int[] iArr4 = e2.a.f3538a;
        if (H(this.Q)) {
            state |= this.Q.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z4) {
            I();
        }
        return state;
    }

    public void K(boolean z3) {
        if (this.U != z3) {
            this.U = z3;
            float fZ = z();
            if (!z3 && this.f2840v0) {
                this.f2840v0 = false;
            }
            float fZ2 = z();
            invalidateSelf();
            if (fZ != fZ2) {
                I();
            }
        }
    }

    public void L(Drawable drawable) {
        if (this.W != drawable) {
            float fZ = z();
            this.W = drawable;
            float fZ2 = z();
            q0(this.W);
            x(this.W);
            invalidateSelf();
            if (fZ != fZ2) {
                I();
            }
        }
    }

    public void M(ColorStateList colorStateList) {
        if (this.X != colorStateList) {
            this.X = colorStateList;
            if (this.V && this.W != null && this.U) {
                this.W.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void N(boolean z3) {
        if (this.V != z3) {
            boolean zN0 = n0();
            this.V = z3;
            boolean zN1 = n0();
            if (zN0 != zN1) {
                if (zN1) {
                    x(this.W);
                } else {
                    q0(this.W);
                }
                invalidateSelf();
                I();
            }
        }
    }

    public void O(ColorStateList colorStateList) {
        if (this.C != colorStateList) {
            this.C = colorStateList;
            onStateChange(getState());
        }
    }

    @Deprecated
    public void P(float f4) {
        if (this.E != f4) {
            this.E = f4;
            this.f3819d.f3842a = this.f3819d.f3842a.e(f4);
            invalidateSelf();
        }
    }

    public void Q(float f4) {
        if (this.f2826h0 != f4) {
            this.f2826h0 = f4;
            invalidateSelf();
            I();
        }
    }

    public void R(Drawable drawable) {
        Drawable drawable2 = this.K;
        Drawable drawableA = drawable2 != null ? c0.a.a(drawable2) : null;
        if (drawableA != drawable) {
            float fZ = z();
            this.K = drawable != null ? drawable.mutate() : null;
            float fZ2 = z();
            q0(drawableA);
            if (o0()) {
                x(this.K);
            }
            invalidateSelf();
            if (fZ != fZ2) {
                I();
            }
        }
    }

    public void S(float f4) {
        if (this.M != f4) {
            float fZ = z();
            this.M = f4;
            float fZ2 = z();
            invalidateSelf();
            if (fZ != fZ2) {
                I();
            }
        }
    }

    public void T(ColorStateList colorStateList) {
        this.N = true;
        if (this.L != colorStateList) {
            this.L = colorStateList;
            if (o0()) {
                this.K.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void U(boolean z3) {
        if (this.J != z3) {
            boolean zO0 = o0();
            this.J = z3;
            boolean zO1 = o0();
            if (zO0 != zO1) {
                if (zO1) {
                    x(this.K);
                } else {
                    q0(this.K);
                }
                invalidateSelf();
                I();
            }
        }
    }

    public void V(float f4) {
        if (this.D != f4) {
            this.D = f4;
            invalidateSelf();
            I();
        }
    }

    public void W(float f4) {
        if (this.f2819a0 != f4) {
            this.f2819a0 = f4;
            invalidateSelf();
            I();
        }
    }

    public void X(ColorStateList colorStateList) {
        if (this.F != colorStateList) {
            this.F = colorStateList;
            if (this.J0) {
                t(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void Y(float f4) {
        if (this.G != f4) {
            this.G = f4;
            this.f2828j0.setStrokeWidth(f4);
            if (this.J0) {
                this.f3819d.f3853l = f4;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    public void Z(Drawable drawable) {
        Drawable drawableE = E();
        if (drawableE != drawable) {
            float fC = C();
            this.P = drawable != null ? drawable.mutate() : null;
            int[] iArr = e2.a.f3538a;
            this.Q = new RippleDrawable(e2.a.b(this.H), this.P, L0);
            float fC2 = C();
            q0(drawableE);
            if (p0()) {
                x(this.P);
            }
            invalidateSelf();
            if (fC != fC2) {
                I();
            }
        }
    }

    @Override // z1.n.b
    public void a() {
        I();
        invalidateSelf();
    }

    public void a0(float f4) {
        if (this.f2825g0 != f4) {
            this.f2825g0 = f4;
            invalidateSelf();
            if (p0()) {
                I();
            }
        }
    }

    public void b0(float f4) {
        if (this.S != f4) {
            this.S = f4;
            invalidateSelf();
            if (p0()) {
                I();
            }
        }
    }

    public void c0(float f4) {
        if (this.f2824f0 != f4) {
            this.f2824f0 = f4;
            invalidateSelf();
            if (p0()) {
                I();
            }
        }
    }

    public boolean d0(int[] iArr) {
        if (Arrays.equals(this.C0, iArr)) {
            return false;
        }
        this.C0 = iArr;
        if (p0()) {
            return J(getState(), iArr);
        }
        return false;
    }

    @Override // g2.f, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i3;
        int i4;
        int i5;
        int i6;
        int iSave;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i3 = this.f2842x0) == 0) {
            return;
        }
        int iSaveLayerAlpha = i3 < 255 ? canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i3) : 0;
        if (!this.J0) {
            this.f2828j0.setColor(this.f2834p0);
            this.f2828j0.setStyle(Paint.Style.FILL);
            this.f2830l0.set(bounds);
            canvas.drawRoundRect(this.f2830l0, D(), D(), this.f2828j0);
        }
        if (!this.J0) {
            this.f2828j0.setColor(this.f2835q0);
            this.f2828j0.setStyle(Paint.Style.FILL);
            Paint paint = this.f2828j0;
            ColorFilter colorFilter = this.f2843y0;
            if (colorFilter == null) {
                colorFilter = this.f2844z0;
            }
            paint.setColorFilter(colorFilter);
            this.f2830l0.set(bounds);
            canvas.drawRoundRect(this.f2830l0, D(), D(), this.f2828j0);
        }
        if (this.J0) {
            super.draw(canvas);
        }
        if (this.G > 0.0f && !this.J0) {
            this.f2828j0.setColor(this.f2837s0);
            this.f2828j0.setStyle(Paint.Style.STROKE);
            if (!this.J0) {
                Paint paint2 = this.f2828j0;
                ColorFilter colorFilter2 = this.f2843y0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.f2844z0;
                }
                paint2.setColorFilter(colorFilter2);
            }
            RectF rectF = this.f2830l0;
            float f4 = bounds.left;
            float f5 = this.G / 2.0f;
            rectF.set(f4 + f5, bounds.top + f5, bounds.right - f5, bounds.bottom - f5);
            float f6 = this.E - (this.G / 2.0f);
            canvas.drawRoundRect(this.f2830l0, f6, f6, this.f2828j0);
        }
        this.f2828j0.setColor(this.f2838t0);
        this.f2828j0.setStyle(Paint.Style.FILL);
        this.f2830l0.set(bounds);
        if (this.J0) {
            c(new RectF(bounds), this.f2832n0);
            g(canvas, this.f2828j0, this.f2832n0, this.f3819d.f3842a, h());
        } else {
            canvas.drawRoundRect(this.f2830l0, D(), D(), this.f2828j0);
        }
        if (o0()) {
            y(bounds, this.f2830l0);
            RectF rectF2 = this.f2830l0;
            float f7 = rectF2.left;
            float f8 = rectF2.top;
            canvas.translate(f7, f8);
            this.K.setBounds(0, 0, (int) this.f2830l0.width(), (int) this.f2830l0.height());
            this.K.draw(canvas);
            canvas.translate(-f7, -f8);
        }
        if (n0()) {
            y(bounds, this.f2830l0);
            RectF rectF3 = this.f2830l0;
            float f9 = rectF3.left;
            float f10 = rectF3.top;
            canvas.translate(f9, f10);
            this.W.setBounds(0, 0, (int) this.f2830l0.width(), (int) this.f2830l0.height());
            this.W.draw(canvas);
            canvas.translate(-f9, -f10);
        }
        if (!this.H0 || this.I == null) {
            i4 = iSaveLayerAlpha;
            i5 = 0;
            i6 = 255;
        } else {
            PointF pointF = this.f2831m0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            if (this.I != null) {
                float fZ = z() + this.f2819a0 + this.f2822d0;
                if (getLayoutDirection() == 0) {
                    pointF.x = bounds.left + fZ;
                    align = Paint.Align.LEFT;
                } else {
                    pointF.x = bounds.right - fZ;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                this.f2833o0.f5406a.getFontMetrics(this.f2829k0);
                Paint.FontMetrics fontMetrics = this.f2829k0;
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            RectF rectF4 = this.f2830l0;
            rectF4.setEmpty();
            if (this.I != null) {
                float fZ2 = z() + this.f2819a0 + this.f2822d0;
                float fC = C() + this.f2826h0 + this.f2823e0;
                if (getLayoutDirection() == 0) {
                    rectF4.left = bounds.left + fZ2;
                    rectF4.right = bounds.right - fC;
                } else {
                    rectF4.left = bounds.left + fC;
                    rectF4.right = bounds.right - fZ2;
                }
                rectF4.top = bounds.top;
                rectF4.bottom = bounds.bottom;
            }
            n nVar = this.f2833o0;
            if (nVar.f5411f != null) {
                nVar.f5406a.drawableState = getState();
                n nVar2 = this.f2833o0;
                nVar2.f5411f.e(this.f2827i0, nVar2.f5406a, nVar2.f5407b);
            }
            this.f2833o0.f5406a.setTextAlign(align);
            boolean z3 = Math.round(this.f2833o0.a(this.I.toString())) > Math.round(this.f2830l0.width());
            if (z3) {
                iSave = canvas.save();
                canvas.clipRect(this.f2830l0);
            } else {
                iSave = 0;
            }
            CharSequence charSequenceEllipsize = this.I;
            if (z3 && this.G0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f2833o0.f5406a, this.f2830l0.width(), this.G0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF2 = this.f2831m0;
            i4 = iSaveLayerAlpha;
            i5 = 0;
            i6 = 255;
            canvas.drawText(charSequence, 0, length, pointF2.x, pointF2.y, this.f2833o0.f5406a);
            if (z3) {
                canvas.restoreToCount(iSave);
            }
        }
        if (p0()) {
            A(bounds, this.f2830l0);
            RectF rectF5 = this.f2830l0;
            float f11 = rectF5.left;
            float f12 = rectF5.top;
            canvas.translate(f11, f12);
            this.P.setBounds(i5, i5, (int) this.f2830l0.width(), (int) this.f2830l0.height());
            int[] iArr = e2.a.f3538a;
            this.Q.setBounds(this.P.getBounds());
            this.Q.jumpToCurrentState();
            this.Q.draw(canvas);
            canvas.translate(-f11, -f12);
        }
        if (this.f2842x0 < i6) {
            canvas.restoreToCount(i4);
        }
    }

    public void e0(ColorStateList colorStateList) {
        if (this.R != colorStateList) {
            this.R = colorStateList;
            if (p0()) {
                this.P.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void f0(boolean z3) {
        if (this.O != z3) {
            boolean zP0 = p0();
            this.O = z3;
            boolean zP1 = p0();
            if (zP0 != zP1) {
                if (zP1) {
                    x(this.P);
                } else {
                    q0(this.P);
                }
                invalidateSelf();
                I();
            }
        }
    }

    public void g0(float f4) {
        if (this.f2821c0 != f4) {
            float fZ = z();
            this.f2821c0 = f4;
            float fZ2 = z();
            invalidateSelf();
            if (fZ != fZ2) {
                I();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f2842x0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f2843y0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.D;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(C() + this.f2833o0.a(this.I.toString()) + z() + this.f2819a0 + this.f2822d0 + this.f2823e0 + this.f2826h0), this.I0);
    }

    @Override // g2.f, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // g2.f, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.J0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.D, this.E);
        } else {
            outline.setRoundRect(bounds, this.E);
        }
        outline.setAlpha(this.f2842x0 / 255.0f);
    }

    public void h0(float f4) {
        if (this.f2820b0 != f4) {
            float fZ = z();
            this.f2820b0 = f4;
            float fZ2 = z();
            invalidateSelf();
            if (fZ != fZ2) {
                I();
            }
        }
    }

    public void i0(ColorStateList colorStateList) {
        if (this.H != colorStateList) {
            this.H = colorStateList;
            this.E0 = this.D0 ? e2.a.b(colorStateList) : null;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // g2.f, android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        if (!G(this.B) && !G(this.C) && !G(this.F) && (!this.D0 || !G(this.E0))) {
            d2.f fVar = this.f2833o0.f5411f;
            if (!((fVar == null || (colorStateList = fVar.f3327a) == null || !colorStateList.isStateful()) ? false : true)) {
                if (!(this.V && this.W != null && this.U) && !H(this.K) && !H(this.W) && !G(this.A0)) {
                    return false;
                }
            }
        }
        return true;
    }

    public void j0(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.I, charSequence)) {
            return;
        }
        this.I = charSequence;
        this.f2833o0.f5409d = true;
        invalidateSelf();
        I();
    }

    public void k0(float f4) {
        if (this.f2823e0 != f4) {
            this.f2823e0 = f4;
            invalidateSelf();
            I();
        }
    }

    public void l0(float f4) {
        if (this.f2822d0 != f4) {
            this.f2822d0 = f4;
            invalidateSelf();
            I();
        }
    }

    public void m0(boolean z3) {
        if (this.D0 != z3) {
            this.D0 = z3;
            this.E0 = z3 ? e2.a.b(this.H) : null;
            onStateChange(getState());
        }
    }

    public final boolean n0() {
        return this.V && this.W != null && this.f2840v0;
    }

    public final boolean o0() {
        return this.J && this.K != null;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i3) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i3);
        if (o0()) {
            zOnLayoutDirectionChanged |= this.K.setLayoutDirection(i3);
        }
        if (n0()) {
            zOnLayoutDirectionChanged |= this.W.setLayoutDirection(i3);
        }
        if (p0()) {
            zOnLayoutDirectionChanged |= this.P.setLayoutDirection(i3);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i3) {
        boolean zOnLevelChange = super.onLevelChange(i3);
        if (o0()) {
            zOnLevelChange |= this.K.setLevel(i3);
        }
        if (n0()) {
            zOnLevelChange |= this.W.setLevel(i3);
        }
        if (p0()) {
            zOnLevelChange |= this.P.setLevel(i3);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // g2.f, android.graphics.drawable.Drawable, z1.n.b
    public boolean onStateChange(int[] iArr) {
        if (this.J0) {
            super.onStateChange(iArr);
        }
        return J(iArr, this.C0);
    }

    public final boolean p0() {
        return this.O && this.P != null;
    }

    public final void q0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j3) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j3);
        }
    }

    @Override // g2.f, android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        if (this.f2842x0 != i3) {
            this.f2842x0 = i3;
            invalidateSelf();
        }
    }

    @Override // g2.f, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f2843y0 != colorFilter) {
            this.f2843y0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // g2.f, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.A0 != colorStateList) {
            this.A0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // g2.f, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.B0 != mode) {
            this.B0 = mode;
            this.f2844z0 = v1.a.a(this, this.A0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z3, boolean z4) {
        boolean visible = super.setVisible(z3, z4);
        if (o0()) {
            visible |= this.K.setVisible(z3, z4);
        }
        if (n0()) {
            visible |= this.W.setVisible(z3, z4);
        }
        if (p0()) {
            visible |= this.P.setVisible(z3, z4);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void x(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        drawable.setLayoutDirection(getLayoutDirection());
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.P) {
            if (drawable.isStateful()) {
                drawable.setState(this.C0);
            }
            drawable.setTintList(this.R);
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
        Drawable drawable2 = this.K;
        if (drawable == drawable2 && this.N) {
            drawable2.setTintList(this.L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0060 A[PHI: r1
      0x0060: PHI (r1v3 float) = (r1v2 float), (r1v2 float), (r1v10 float) binds: [B:15:0x003f, B:16:0x0041, B:18:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    public final void y(Rect rect, RectF rectF) {
        float intrinsicHeight;
        rectF.setEmpty();
        if (o0() || n0()) {
            float f4 = this.f2819a0 + this.f2820b0;
            float F = F();
            if (getLayoutDirection() == 0) {
                float f5 = rect.left + f4;
                rectF.left = f5;
                rectF.right = f5 + F;
            } else {
                float f6 = rect.right - f4;
                rectF.right = f6;
                rectF.left = f6 - F;
            }
            Drawable drawable = this.f2840v0 ? this.W : this.K;
            float fCeil = this.M;
            if (fCeil > 0.0f || drawable == null) {
                intrinsicHeight = fCeil;
            } else {
                fCeil = (float) Math.ceil(t.a(this.f2827i0, 24));
                if (drawable.getIntrinsicHeight() <= fCeil) {
                    intrinsicHeight = drawable.getIntrinsicHeight();
                } else {
                    intrinsicHeight = fCeil;
                }
            }
            float fExactCenterY = rect.exactCenterY() - (intrinsicHeight / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + intrinsicHeight;
        }
    }

    public float z() {
        if (!o0() && !n0()) {
            return 0.0f;
        }
        return F() + this.f2820b0 + this.f2821c0;
    }
}

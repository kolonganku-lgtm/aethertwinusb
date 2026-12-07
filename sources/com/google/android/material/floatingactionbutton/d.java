package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import g2.i;
import g2.m;
import i0.o;
import i0.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import z1.l;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public static final TimeInterpolator F = i1.a.f4110c;
    public static final int[] G = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] H = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] I = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] J = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] K = {R.attr.state_enabled};
    public static final int[] L = new int[0];
    public ViewTreeObserver.OnPreDrawListener E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f2982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g2.f f2983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f2984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y1.a f2985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f2986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2987f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2990i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f2991j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2992k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final l f2993l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public i1.g f2994m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public i1.g f2995n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Animator f2996o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public i1.g f2997p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public i1.g f2998q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f2999r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3001t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ArrayList<Animator.AnimatorListener> f3003v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayList<Animator.AnimatorListener> f3004w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ArrayList<e> f3005x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final FloatingActionButton f3006y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final f2.b f3007z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2988g = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f3000s = 1.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3002u = 0;
    public final Rect A = new Rect();
    public final RectF B = new RectF();
    public final RectF C = new RectF();
    public final Matrix D = new Matrix();

    public class a extends i1.f {
        public a() {
        }

        @Override // android.animation.TypeEvaluator
        public Matrix evaluate(float f4, Matrix matrix, Matrix matrix2) {
            d.this.f3000s = f4;
            matrix.getValues(this.f4117a);
            matrix2.getValues(this.f4118b);
            for (int i3 = 0; i3 < 9; i3++) {
                float[] fArr = this.f4118b;
                float f5 = fArr[i3];
                float[] fArr2 = this.f4117a;
                fArr[i3] = ((f5 - fArr2[i3]) * f4) + fArr2[i3];
            }
            this.f4119c.setValues(this.f4118b);
            return this.f4119c;
        }
    }

    public class b extends h {
        public b(d dVar) {
            super(null);
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public float a() {
            return 0.0f;
        }
    }

    public class c extends h {
        public c() {
            super(null);
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public float a() {
            d dVar = d.this;
            return dVar.f2989h + dVar.f2990i;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.d$d, reason: collision with other inner class name */
    public class C0037d extends h {
        public C0037d() {
            super(null);
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public float a() {
            d dVar = d.this;
            return dVar.f2989h + dVar.f2991j;
        }
    }

    public interface e {
        void a();

        void b();
    }

    public interface f {
    }

    public class g extends h {
        public g() {
            super(null);
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public float a() {
            return d.this.f2989h;
        }
    }

    public abstract class h extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3014c;

        public h(com.google.android.material.floatingactionbutton.b bVar) {
        }

        public abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            d.this.w((int) this.f3014c);
            this.f3012a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f3012a) {
                g2.f fVar = d.this.f2983b;
                this.f3013b = fVar == null ? 0.0f : fVar.f3819d.f3856o;
                this.f3014c = a();
                this.f3012a = true;
            }
            d dVar = d.this;
            float f4 = this.f3013b;
            dVar.w((int) ((valueAnimator.getAnimatedFraction() * (this.f3014c - f4)) + f4));
        }
    }

    public d(FloatingActionButton floatingActionButton, f2.b bVar) {
        this.f3006y = floatingActionButton;
        this.f3007z = bVar;
        l lVar = new l();
        this.f2993l = lVar;
        lVar.a(G, c(new C0037d()));
        lVar.a(H, c(new c()));
        lVar.a(I, c(new c()));
        lVar.a(J, c(new c()));
        lVar.a(K, c(new g()));
        lVar.a(L, c(new b(this)));
        this.f2999r = floatingActionButton.getRotation();
    }

    public final void a(float f4, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f3006y.getDrawable();
        if (drawable == null || this.f3001t == 0) {
            return;
        }
        RectF rectF = this.B;
        RectF rectF2 = this.C;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i3 = this.f3001t;
        rectF2.set(0.0f, 0.0f, i3, i3);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i4 = this.f3001t;
        matrix.postScale(f4, f4, i4 / 2.0f, i4 / 2.0f);
    }

    public final AnimatorSet b(i1.g gVar, float f4, float f5, float f6) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f3006y, (Property<FloatingActionButton, Float>) View.ALPHA, f4);
        gVar.d("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f3006y, (Property<FloatingActionButton, Float>) View.SCALE_X, f5);
        gVar.d("scale").a(objectAnimatorOfFloat2);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 == 26) {
            objectAnimatorOfFloat2.setEvaluator(new y1.b(this));
        }
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f3006y, (Property<FloatingActionButton, Float>) View.SCALE_Y, f5);
        gVar.d("scale").a(objectAnimatorOfFloat3);
        if (i3 == 26) {
            objectAnimatorOfFloat3.setEvaluator(new y1.b(this));
        }
        arrayList.add(objectAnimatorOfFloat3);
        a(f6, this.D);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.f3006y, new i1.e(), new a(), new Matrix(this.D));
        gVar.d("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        u0.a.f(animatorSet, arrayList);
        return animatorSet;
    }

    public final ValueAnimator c(h hVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(F);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(hVar);
        valueAnimator.addUpdateListener(hVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public float d() {
        throw null;
    }

    public void e(Rect rect) {
        int sizeDimension = this.f2987f ? (this.f2992k - this.f3006y.getSizeDimension()) / 2 : 0;
        float fD = this.f2988g ? d() + this.f2991j : 0.0f;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(fD));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(fD * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    public void f(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i3) {
        throw null;
    }

    public boolean g() {
        if (this.f3006y.getVisibility() == 0) {
            return this.f3002u == 1;
        }
        return this.f3002u != 2;
    }

    public boolean h() {
        if (this.f3006y.getVisibility() != 0) {
            return this.f3002u == 2;
        }
        return this.f3002u != 1;
    }

    public void i() {
        throw null;
    }

    public void j() {
        throw null;
    }

    public void k(int[] iArr) {
        throw null;
    }

    public void l(float f4, float f5, float f6) {
        throw null;
    }

    public void m() {
        ArrayList<e> arrayList = this.f3005x;
        if (arrayList != null) {
            Iterator<e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public void n() {
        ArrayList<e> arrayList = this.f3005x;
        if (arrayList != null) {
            Iterator<e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    public final void o(float f4) {
        this.f3000s = f4;
        Matrix matrix = this.D;
        a(f4, matrix);
        this.f3006y.setImageMatrix(matrix);
    }

    public void p(ColorStateList colorStateList) {
        throw null;
    }

    public final void q(i iVar) {
        this.f2982a = iVar;
        g2.f fVar = this.f2983b;
        if (fVar != null) {
            fVar.f3819d.f3842a = iVar;
            fVar.invalidateSelf();
        }
        Object obj = this.f2984c;
        if (obj instanceof m) {
            ((m) obj).setShapeAppearanceModel(iVar);
        }
        y1.a aVar = this.f2985d;
        if (aVar != null) {
            aVar.f5257o = iVar;
            aVar.invalidateSelf();
        }
    }

    public boolean r() {
        throw null;
    }

    public final boolean s() {
        FloatingActionButton floatingActionButton = this.f3006y;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        return floatingActionButton.isLaidOut() && !this.f3006y.isInEditMode();
    }

    public final boolean t() {
        return !this.f2987f || this.f3006y.getSizeDimension() >= this.f2992k;
    }

    public void u() {
        throw null;
    }

    public final void v() {
        Rect rect = this.A;
        e(rect);
        d.a.c(this.f2986e, "Didn't initialize content background");
        if (r()) {
            InsetDrawable insetDrawable = new InsetDrawable(this.f2986e, rect.left, rect.top, rect.right, rect.bottom);
            FloatingActionButton.b bVar = (FloatingActionButton.b) this.f3007z;
            Objects.requireNonNull(bVar);
            super/*android.view.View*/.setBackgroundDrawable(insetDrawable);
        } else {
            f2.b bVar2 = this.f3007z;
            Drawable drawable = this.f2986e;
            FloatingActionButton.b bVar3 = (FloatingActionButton.b) bVar2;
            Objects.requireNonNull(bVar3);
            if (drawable != null) {
                super/*android.view.View*/.setBackgroundDrawable(drawable);
            }
        }
        f2.b bVar4 = this.f3007z;
        int i3 = rect.left;
        int i4 = rect.top;
        int i5 = rect.right;
        int i6 = rect.bottom;
        FloatingActionButton.b bVar5 = (FloatingActionButton.b) bVar4;
        FloatingActionButton.this.f2963p.set(i3, i4, i5, i6);
        FloatingActionButton floatingActionButton = FloatingActionButton.this;
        int i7 = floatingActionButton.f2960m;
        floatingActionButton.setPadding(i3 + i7, i4 + i7, i5 + i7, i6 + i7);
    }

    public void w(float f4) {
        g2.f fVar = this.f2983b;
        if (fVar != null) {
            g2.f.b bVar = fVar.f3819d;
            if (bVar.f3856o != f4) {
                bVar.f3856o = f4;
                fVar.w();
            }
        }
    }
}

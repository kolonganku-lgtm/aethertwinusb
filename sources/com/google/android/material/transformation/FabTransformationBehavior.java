package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import i0.o;
import i0.r;
import i1.g;
import i1.h;
import i1.i;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import s1.d;
import xyz.aethersx2.custom.R;
import z1.q;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f3262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f3263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f3264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f3265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3267h;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f3268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f3269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f3270c;

        public a(FabTransformationBehavior fabTransformationBehavior, boolean z3, View view, View view2) {
            this.f3268a = z3;
            this.f3269b = view;
            this.f3270c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f3268a) {
                return;
            }
            this.f3269b.setVisibility(4);
            this.f3270c.setAlpha(1.0f);
            this.f3270c.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f3268a) {
                this.f3269b.setVisibility(0);
                this.f3270c.setAlpha(0.0f);
                this.f3270c.setVisibility(4);
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g f3271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public i f3272b;
    }

    public FabTransformationBehavior() {
        this.f3262c = new Rect();
        this.f3263d = new RectF();
        this.f3264e = new RectF();
        this.f3265f = new int[2];
    }

    public abstract b A(Context context, boolean z3);

    public final ViewGroup B(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void c(CoordinatorLayout.f fVar) {
        if (fVar.f1121h == 0) {
            fVar.f1121h = 80;
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x03de A[LOOP:0: B:117:0x03dc->B:118:0x03de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x018c  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public AnimatorSet u(View view, View view2, boolean z3, boolean z4) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ArrayList arrayList;
        d dVar;
        ArrayList arrayList2;
        Animator animatorA;
        h hVar;
        ArrayList arrayList3;
        boolean z5;
        ObjectAnimator objectAnimatorOfInt;
        b bVar;
        FabTransformationBehavior fabTransformationBehavior;
        ViewGroup viewGroupB;
        int i3;
        ObjectAnimator objectAnimatorOfFloat4;
        AnimatorSet animatorSet;
        int size;
        ObjectAnimator objectAnimatorOfInt2;
        b bVarA = A(view2.getContext(), z3);
        if (z3) {
            this.f3266g = view.getTranslationX();
            this.f3267h = view.getTranslationY();
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        float elevation = view2.getElevation() - view.getElevation();
        if (z3) {
            if (!z4) {
                view2.setTranslationZ(-elevation);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -elevation);
        }
        bVarA.f3271a.d("elevation").a(objectAnimatorOfFloat);
        arrayList4.add(objectAnimatorOfFloat);
        RectF rectF = this.f3263d;
        float fW = w(view, view2, bVarA.f3272b);
        float fX = x(view, view2, bVarA.f3272b);
        Pair<h, h> pairV = v(fW, fX, z3, bVarA);
        h hVar2 = (h) pairV.first;
        h hVar3 = (h) pairV.second;
        if (z3) {
            if (!z4) {
                view2.setTranslationX(-fW);
                view2.setTranslationY(-fX);
            }
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            float fY = y(bVarA, hVar2, -fW, 0.0f);
            float fY2 = y(bVarA, hVar3, -fX, 0.0f);
            Rect rect = this.f3262c;
            view2.getWindowVisibleDisplayFrame(rect);
            RectF rectF2 = this.f3263d;
            rectF2.set(rect);
            RectF rectF3 = this.f3264e;
            z(view2, rectF3);
            rectF3.offset(fY, fY2);
            rectF3.intersect(rectF2);
            rectF.set(rectF3);
            objectAnimatorOfFloat3 = objectAnimatorOfFloat6;
            objectAnimatorOfFloat2 = objectAnimatorOfFloat5;
        } else {
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fW);
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fX);
        }
        hVar2.a(objectAnimatorOfFloat2);
        hVar3.a(objectAnimatorOfFloat3);
        arrayList4.add(objectAnimatorOfFloat2);
        arrayList4.add(objectAnimatorOfFloat3);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fW2 = w(view, view2, bVarA.f3272b);
        float fX2 = x(view, view2, bVarA.f3272b);
        Pair<h, h> pairV2 = v(fW2, fX2, z3, bVarA);
        h hVar4 = (h) pairV2.first;
        h hVar5 = (h) pairV2.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (!z3) {
            fW2 = this.f3266g;
        }
        fArr[0] = fW2;
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (!z3) {
            fX2 = this.f3267h;
        }
        fArr2[0] = fX2;
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fArr2);
        hVar4.a(objectAnimatorOfFloat7);
        hVar5.a(objectAnimatorOfFloat8);
        arrayList4.add(objectAnimatorOfFloat7);
        arrayList4.add(objectAnimatorOfFloat8);
        boolean z6 = view2 instanceof d;
        if (z6 && (view instanceof ImageView)) {
            d dVar2 = (d) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                arrayList = arrayList5;
            } else {
                drawable.mutate();
                if (z3) {
                    if (!z4) {
                        drawable.setAlpha(255);
                    }
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, i1.d.f4115a, 0);
                } else {
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, i1.d.f4115a, 255);
                }
                objectAnimatorOfInt2.addUpdateListener(new com.google.android.material.transformation.a(this, view2));
                bVarA.f3271a.d("iconFade").a(objectAnimatorOfInt2);
                arrayList4.add(objectAnimatorOfInt2);
                com.google.android.material.transformation.b bVar2 = new com.google.android.material.transformation.b(this, dVar2, drawable);
                arrayList = arrayList5;
                arrayList.add(bVar2);
            }
        } else {
            arrayList = arrayList5;
        }
        if (z6) {
            d dVar3 = (d) view2;
            i iVar = bVarA.f3272b;
            RectF rectF4 = this.f3263d;
            RectF rectF5 = this.f3264e;
            z(view, rectF4);
            rectF4.offset(this.f3266g, this.f3267h);
            z(view2, rectF5);
            rectF5.offset(-w(view, view2, iVar), 0.0f);
            float fCenterX = rectF4.centerX() - rectF5.left;
            i iVar2 = bVarA.f3272b;
            RectF rectF6 = this.f3263d;
            RectF rectF7 = this.f3264e;
            z(view, rectF6);
            rectF6.offset(this.f3266g, this.f3267h);
            z(view2, rectF7);
            rectF7.offset(0.0f, -x(view, view2, iVar2));
            float fCenterY = rectF6.centerY() - rectF7.top;
            ((FloatingActionButton) view).g(this.f3262c);
            float fWidth2 = this.f3262c.width() / 2.0f;
            h hVarD = bVarA.f3271a.d("expansion");
            if (z3) {
                if (!z4) {
                    dVar3.setRevealInfo(new d.e(fCenterX, fCenterY, fWidth2));
                }
                if (z4) {
                    fWidth2 = dVar3.getRevealInfo().f4826c;
                }
                float f4 = q.f(fCenterX, fCenterY, 0.0f, 0.0f);
                float f5 = q.f(fCenterX, fCenterY, fWidth, 0.0f);
                float f6 = q.f(fCenterX, fCenterY, fWidth, fHeight);
                float f7 = q.f(fCenterX, fCenterY, 0.0f, fHeight);
                if (f4 <= f5 || f4 <= f6 || f4 <= f7) {
                    if (f5 <= f6 || f5 <= f7) {
                        f4 = f6 > f7 ? f6 : f7;
                    } else {
                        f4 = f5;
                    }
                }
                animatorA = s1.b.a(dVar3, fCenterX, fCenterY, f4);
                animatorA.addListener(new c(this, dVar3));
                long j3 = hVarD.f4122a;
                int i4 = (int) fCenterX;
                int i5 = (int) fCenterY;
                if (j3 > 0) {
                    Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view2, i4, i5, fWidth2, fWidth2);
                    animatorCreateCircularReveal.setStartDelay(0L);
                    animatorCreateCircularReveal.setDuration(j3);
                    arrayList4.add(animatorCreateCircularReveal);
                }
                arrayList2 = arrayList4;
                dVar = dVar3;
                hVar = hVarD;
            } else {
                float f8 = dVar3.getRevealInfo().f4826c;
                Animator animatorA2 = s1.b.a(dVar3, fCenterX, fCenterY, fWidth2);
                long j4 = hVarD.f4122a;
                int i6 = (int) fCenterX;
                int i7 = (int) fCenterY;
                if (j4 > 0) {
                    Animator animatorCreateCircularReveal2 = ViewAnimationUtils.createCircularReveal(view2, i6, i7, f8, f8);
                    animatorCreateCircularReveal2.setStartDelay(0L);
                    animatorCreateCircularReveal2.setDuration(j4);
                    arrayList4.add(animatorCreateCircularReveal2);
                }
                long j5 = hVarD.f4122a;
                long j6 = hVarD.f4123b;
                g gVar = bVarA.f3271a;
                int i8 = gVar.f4120a.f4451f;
                long jMax = 0;
                int i9 = 0;
                while (i9 < i8) {
                    int i10 = i8;
                    h hVarS = gVar.f4120a.s(i9);
                    jMax = Math.max(jMax, hVarS.f4122a + hVarS.f4123b);
                    i9++;
                    i8 = i10;
                    dVar3 = dVar3;
                    hVarD = hVarD;
                    arrayList4 = arrayList4;
                }
                ArrayList arrayList6 = arrayList4;
                dVar = dVar3;
                h hVar6 = hVarD;
                long j7 = j5 + j6;
                if (j7 < jMax) {
                    Animator animatorCreateCircularReveal3 = ViewAnimationUtils.createCircularReveal(view2, i6, i7, fWidth2, fWidth2);
                    animatorCreateCircularReveal3.setStartDelay(j7);
                    animatorCreateCircularReveal3.setDuration(jMax - j7);
                    arrayList2 = arrayList6;
                    arrayList2.add(animatorCreateCircularReveal3);
                } else {
                    arrayList2 = arrayList6;
                }
                animatorA = animatorA2;
                hVar = hVar6;
            }
            hVar.a(animatorA);
            arrayList2.add(animatorA);
            arrayList3 = arrayList;
            arrayList3.add(new s1.a(dVar));
        } else {
            bVarA = bVarA;
            arrayList2 = arrayList4;
            arrayList3 = arrayList;
        }
        if (z6) {
            d dVar4 = (d) view2;
            WeakHashMap<View, r> weakHashMap2 = o.f4062a;
            ColorStateList backgroundTintList = view.getBackgroundTintList();
            int colorForState = backgroundTintList != null ? backgroundTintList.getColorForState(view.getDrawableState(), backgroundTintList.getDefaultColor()) : 0;
            int i11 = 16777215 & colorForState;
            z5 = z3;
            if (z5) {
                if (!z4) {
                    dVar4.setCircularRevealScrimColor(colorForState);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(dVar4, d.C0078d.f4823a, i11);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(dVar4, d.C0078d.f4823a, colorForState);
            }
            objectAnimatorOfInt.setEvaluator(i1.b.f4113a);
            bVar = bVarA;
            bVar.f3271a.d("color").a(objectAnimatorOfInt);
            arrayList2.add(objectAnimatorOfInt);
        } else {
            z5 = z3;
            bVar = bVarA;
        }
        if (view2 instanceof ViewGroup) {
            View viewFindViewById = view2.findViewById(R.id.mtrl_child_content_container);
            if (viewFindViewById != null) {
                fabTransformationBehavior = this;
                viewGroupB = fabTransformationBehavior.B(viewFindViewById);
            } else {
                fabTransformationBehavior = this;
                viewGroupB = ((view2 instanceof m2.b) || (view2 instanceof m2.a)) ? fabTransformationBehavior.B(((ViewGroup) view2).getChildAt(0)) : fabTransformationBehavior.B(view2);
            }
            if (viewGroupB != null) {
                if (z5) {
                    if (!z4) {
                        i1.c.f4114a.set(viewGroupB, Float.valueOf(0.0f));
                    }
                    i3 = 0;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroupB, i1.c.f4114a, 1.0f);
                } else {
                    i3 = 0;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroupB, i1.c.f4114a, 0.0f);
                }
                bVar.f3271a.d("contentFade").a(objectAnimatorOfFloat4);
                arrayList2.add(objectAnimatorOfFloat4);
            }
            animatorSet = new AnimatorSet();
            u0.a.f(animatorSet, arrayList2);
            animatorSet.addListener(new a(fabTransformationBehavior, z5, view2, view));
            size = arrayList3.size();
            while (i3 < size) {
                animatorSet.addListener((Animator.AnimatorListener) arrayList3.get(i3));
                i3++;
            }
            return animatorSet;
        }
        fabTransformationBehavior = this;
        i3 = 0;
        animatorSet = new AnimatorSet();
        u0.a.f(animatorSet, arrayList2);
        animatorSet.addListener(new a(fabTransformationBehavior, z5, view2, view));
        size = arrayList3.size();
        while (i3 < size) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList3.get(i3));
            i3++;
        }
        return animatorSet;
    }

    public final Pair<h, h> v(float f4, float f5, boolean z3, b bVar) {
        h hVarD;
        h hVarD2;
        if (f4 == 0.0f || f5 == 0.0f) {
            hVarD = bVar.f3271a.d("translationXLinear");
            hVarD2 = bVar.f3271a.d("translationYLinear");
        } else if ((!z3 || f5 >= 0.0f) && (z3 || f5 <= 0.0f)) {
            hVarD = bVar.f3271a.d("translationXCurveDownwards");
            hVarD2 = bVar.f3271a.d("translationYCurveDownwards");
        } else {
            hVarD = bVar.f3271a.d("translationXCurveUpwards");
            hVarD2 = bVar.f3271a.d("translationYCurveUpwards");
        }
        return new Pair<>(hVarD, hVarD2);
    }

    public final float w(View view, View view2, i iVar) {
        RectF rectF = this.f3263d;
        RectF rectF2 = this.f3264e;
        z(view, rectF);
        rectF.offset(this.f3266g, this.f3267h);
        z(view2, rectF2);
        Objects.requireNonNull(iVar);
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public final float x(View view, View view2, i iVar) {
        RectF rectF = this.f3263d;
        RectF rectF2 = this.f3264e;
        z(view, rectF);
        rectF.offset(this.f3266g, this.f3267h);
        z(view2, rectF2);
        Objects.requireNonNull(iVar);
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public final float y(b bVar, h hVar, float f4, float f5) {
        long j3 = hVar.f4122a;
        long j4 = hVar.f4123b;
        h hVarD = bVar.f3271a.d("expansion");
        return i1.a.a(f4, f5, hVar.b().getInterpolation((((hVarD.f4122a + hVarD.f4123b) + 17) - j3) / j4));
    }

    public final void z(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f3265f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3262c = new Rect();
        this.f3263d = new RectF();
        this.f3264e = new RectF();
        this.f3265f = new int[2];
    }
}

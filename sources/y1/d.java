package y1;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import g2.f;
import g2.i;
import java.util.ArrayList;
import java.util.Objects;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class d extends com.google.android.material.floatingactionbutton.d {

    public static class a extends f {
        public a(i iVar) {
            super(iVar);
        }

        @Override // g2.f, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    public d(FloatingActionButton floatingActionButton, f2.b bVar) {
        super(floatingActionButton, bVar);
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public float d() {
        return this.f3006y.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public void e(Rect rect) {
        if (FloatingActionButton.this.f2962o) {
            super.e(rect);
        } else if (t()) {
            rect.set(0, 0, 0, 0);
        } else {
            int sizeDimension = (this.f2992k - this.f3006y.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public void f(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i3) {
        Drawable layerDrawable;
        i iVar = this.f2982a;
        Objects.requireNonNull(iVar);
        a aVar = new a(iVar);
        this.f2983b = aVar;
        aVar.setTintList(colorStateList);
        if (mode != null) {
            this.f2983b.setTintMode(mode);
        }
        this.f2983b.n(this.f3006y.getContext());
        if (i3 > 0) {
            Context context = this.f3006y.getContext();
            i iVar2 = this.f2982a;
            Objects.requireNonNull(iVar2);
            y1.a aVar2 = new y1.a(iVar2);
            Object obj = z.a.f5284a;
            int color = context.getColor(R.color.design_fab_stroke_top_outer_color);
            int color2 = context.getColor(R.color.design_fab_stroke_top_inner_color);
            int color3 = context.getColor(R.color.design_fab_stroke_end_inner_color);
            int color4 = context.getColor(R.color.design_fab_stroke_end_outer_color);
            aVar2.f5251i = color;
            aVar2.f5252j = color2;
            aVar2.f5253k = color3;
            aVar2.f5254l = color4;
            float f4 = i3;
            if (aVar2.f5250h != f4) {
                aVar2.f5250h = f4;
                aVar2.f5244b.setStrokeWidth(f4 * 1.3333f);
                aVar2.f5256n = true;
                aVar2.invalidateSelf();
            }
            aVar2.b(colorStateList);
            this.f2985d = aVar2;
            y1.a aVar3 = this.f2985d;
            Objects.requireNonNull(aVar3);
            f fVar = this.f2983b;
            Objects.requireNonNull(fVar);
            layerDrawable = new LayerDrawable(new Drawable[]{aVar3, fVar});
        } else {
            this.f2985d = null;
            layerDrawable = this.f2983b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(e2.a.b(colorStateList2), layerDrawable, null);
        this.f2984c = rippleDrawable;
        this.f2986e = rippleDrawable;
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public void i() {
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public void j() {
        v();
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public void k(int[] iArr) {
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public void l(float f4, float f5, float f6) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.d.G, x(f4, f6));
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.d.H, x(f4, f5));
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.d.I, x(f4, f5));
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.d.J, x(f4, f5));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f3006y, "elevation", f4).setDuration(0L));
        arrayList.add(ObjectAnimator.ofFloat(this.f3006y, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(com.google.android.material.floatingactionbutton.d.F);
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.d.K, animatorSet);
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.d.L, x(0.0f, 0.0f));
        this.f3006y.setStateListAnimator(stateListAnimator);
        if (r()) {
            v();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public void p(ColorStateList colorStateList) {
        Drawable drawable = this.f2984c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(e2.a.b(colorStateList));
        } else if (drawable != null) {
            drawable.setTintList(e2.a.b(colorStateList));
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public boolean r() {
        return FloatingActionButton.this.f2962o || !t();
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public void u() {
    }

    public final Animator x(float f4, float f5) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f3006y, "elevation", f4).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f3006y, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f5).setDuration(100L));
        animatorSet.setInterpolator(com.google.android.material.floatingactionbutton.d.F);
        return animatorSet;
    }
}

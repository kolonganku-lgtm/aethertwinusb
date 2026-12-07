package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.SeekBar;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class u extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SeekBar f798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f801g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f802h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f803i;

    public u(SeekBar seekBar) {
        super(seekBar);
        this.f800f = null;
        this.f801g = null;
        this.f802h = false;
        this.f803i = false;
        this.f798d = seekBar;
    }

    @Override // androidx.appcompat.widget.q
    public void a(AttributeSet attributeSet, int i3) {
        super.a(attributeSet, i3);
        Context context = this.f798d.getContext();
        int[] iArr = d.b.f3288g;
        b1 b1VarQ = b1.q(context, attributeSet, iArr, i3, 0);
        SeekBar seekBar = this.f798d;
        i0.o.o(seekBar, seekBar.getContext(), iArr, attributeSet, b1VarQ.f594b, i3, 0);
        Drawable drawableH = b1VarQ.h(0);
        if (drawableH != null) {
            this.f798d.setThumb(drawableH);
        }
        Drawable drawableG = b1VarQ.g(1);
        Drawable drawable = this.f799e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f799e = drawableG;
        if (drawableG != null) {
            drawableG.setCallback(this.f798d);
            SeekBar seekBar2 = this.f798d;
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            drawableG.setLayoutDirection(seekBar2.getLayoutDirection());
            if (drawableG.isStateful()) {
                drawableG.setState(this.f798d.getDrawableState());
            }
            c();
        }
        this.f798d.invalidate();
        if (b1VarQ.o(3)) {
            this.f801g = f0.c(b1VarQ.j(3, -1), this.f801g);
            this.f803i = true;
        }
        if (b1VarQ.o(2)) {
            this.f800f = b1VarQ.c(2);
            this.f802h = true;
        }
        b1VarQ.f594b.recycle();
        c();
    }

    public final void c() {
        Drawable drawable = this.f799e;
        if (drawable != null) {
            if (this.f802h || this.f803i) {
                Drawable drawableMutate = drawable.mutate();
                this.f799e = drawableMutate;
                if (this.f802h) {
                    drawableMutate.setTintList(this.f800f);
                }
                if (this.f803i) {
                    this.f799e.setTintMode(this.f801g);
                }
                if (this.f799e.isStateful()) {
                    this.f799e.setState(this.f798d.getDrawableState());
                }
            }
        }
    }

    public void d(Canvas canvas) {
        if (this.f799e != null) {
            int max = this.f798d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f799e.getIntrinsicWidth();
                int intrinsicHeight = this.f799e.getIntrinsicHeight();
                int i3 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i4 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f799e.setBounds(-i3, -i4, i3, i4);
                float width = ((this.f798d.getWidth() - this.f798d.getPaddingLeft()) - this.f798d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f798d.getPaddingLeft(), this.f798d.getHeight() / 2);
                for (int i5 = 0; i5 <= max; i5++) {
                    this.f799e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}

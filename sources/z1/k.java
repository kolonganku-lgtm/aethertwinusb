package z1;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import i0.v;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class k extends FrameLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f5393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Rect f5394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Rect f5395f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5396g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5397h;

    public class a implements i0.k {
        public a() {
        }

        @Override // i0.k
        public v a(View view, v vVar) {
            k kVar = k.this;
            if (kVar.f5394e == null) {
                kVar.f5394e = new Rect();
            }
            k.this.f5394e.set(vVar.c(), vVar.e(), vVar.d(), vVar.b());
            k.this.a(vVar);
            k kVar2 = k.this;
            boolean z3 = true;
            if ((!vVar.f4083a.i().equals(b0.b.f2371e)) && k.this.f5393d != null) {
                z3 = false;
            }
            kVar2.setWillNotDraw(z3);
            k kVar3 = k.this;
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            kVar3.postInvalidateOnAnimation();
            return vVar.a();
        }
    }

    public k(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(v vVar) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f5394e == null || this.f5393d == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.f5396g) {
            this.f5395f.set(0, 0, width, this.f5394e.top);
            this.f5393d.setBounds(this.f5395f);
            this.f5393d.draw(canvas);
        }
        if (this.f5397h) {
            this.f5395f.set(0, height - this.f5394e.bottom, width, height);
            this.f5393d.setBounds(this.f5395f);
            this.f5393d.draw(canvas);
        }
        Rect rect = this.f5395f;
        Rect rect2 = this.f5394e;
        rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
        this.f5393d.setBounds(this.f5395f);
        this.f5393d.draw(canvas);
        Rect rect3 = this.f5395f;
        Rect rect4 = this.f5394e;
        rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
        this.f5393d.setBounds(this.f5395f);
        this.f5393d.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f5393d;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f5393d;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z3) {
        this.f5397h = z3;
    }

    public void setDrawTopInsetForeground(boolean z3) {
        this.f5396g = z3;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.f5393d = drawable;
    }

    public k(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f5395f = new Rect();
        this.f5396g = true;
        this.f5397h = true;
        int[] iArr = h1.a.C;
        p.a(context, attributeSet, i3, R.style.Widget_Design_ScrimInsetsFrameLayout);
        p.b(context, attributeSet, iArr, i3, R.style.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i3, R.style.Widget_Design_ScrimInsetsFrameLayout);
        this.f5393d = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(true);
        a aVar = new a();
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        i0.o.c.c(this, aVar);
    }
}

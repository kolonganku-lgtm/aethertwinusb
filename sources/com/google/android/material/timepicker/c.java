package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import g2.g;
import g2.i;
import i0.o;
import i0.r;
import java.util.Objects;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class c extends ConstraintLayout {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Runnable f3248v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f3249w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public g2.f f3250x;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.s();
        }
    }

    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i3, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f3248v);
            handler.post(this.f3248v);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        s();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f3248v);
            handler.post(this.f3248v);
        }
    }

    public void s() {
        int childCount = getChildCount();
        int i3 = 1;
        for (int i4 = 0; i4 < childCount; i4++) {
            if ("skip".equals(getChildAt(i4).getTag())) {
                i3++;
            }
        }
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        bVar.c(this);
        float f4 = 0.0f;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getId() != R.id.circle_center && !"skip".equals(childAt.getTag())) {
                int id = childAt.getId();
                int i6 = this.f3249w;
                if (!bVar.f978c.containsKey(Integer.valueOf(id))) {
                    bVar.f978c.put(Integer.valueOf(id), new androidx.constraintlayout.widget.b.a());
                }
                androidx.constraintlayout.widget.b.C0012b c0012b = bVar.f978c.get(Integer.valueOf(id)).f982d;
                c0012b.f1039z = R.id.circle_center;
                c0012b.A = i6;
                c0012b.B = f4;
                f4 = (360.0f / (childCount - i3)) + f4;
            }
        }
        bVar.b(this, true);
        setConstraintSet(null);
        requestLayout();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        this.f3250x.p(ColorStateList.valueOf(i3));
    }

    public c(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        g2.f fVar = new g2.f();
        this.f3250x = fVar;
        g gVar = new g(0.5f);
        i iVar = fVar.f3819d.f3842a;
        Objects.requireNonNull(iVar);
        i.b bVar = new i.b(iVar);
        bVar.f3882e = gVar;
        bVar.f3883f = gVar;
        bVar.f3884g = gVar;
        bVar.f3885h = gVar;
        fVar.f3819d.f3842a = bVar.a();
        fVar.invalidateSelf();
        this.f3250x.p(ColorStateList.valueOf(-1));
        g2.f fVar2 = this.f3250x;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        setBackground(fVar2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h1.a.B, i3, 0);
        this.f3249w = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f3248v = new a();
        typedArrayObtainStyledAttributes.recycle();
    }
}

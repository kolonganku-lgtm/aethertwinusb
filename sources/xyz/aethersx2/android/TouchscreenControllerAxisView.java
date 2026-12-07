package xyz.aethersx2.android;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final class TouchscreenControllerAxisView extends View {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f5070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f5071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5073g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5074h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f5075i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5076j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5077k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f5078l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5079m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5080n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5081o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5082p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5083q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5084r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5085s;

    public TouchscreenControllerAxisView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5072f = false;
        this.f5073g = -1;
        this.f5074h = 0.0f;
        this.f5075i = 0.0f;
        this.f5076j = 0;
        this.f5077k = 0;
        this.f5079m = true;
        this.f5080n = -1;
        this.f5081o = -1;
        this.f5082p = -1;
        this.f5083q = -1;
        this.f5084r = -1;
        this.f5085s = false;
        Drawable drawable = getContext().getDrawable(R.drawable.ic_controller_analog_base);
        this.f5070d = drawable;
        drawable.setCallback(this);
        Drawable drawable2 = getContext().getDrawable(R.drawable.ic_controller_analog_stick);
        this.f5071e = drawable2;
        drawable2.setCallback(this);
    }

    public void a() {
        if (!this.f5072f && this.f5074h == 0.0f && this.f5075i == 0.0f) {
            return;
        }
        this.f5072f = false;
        this.f5074h = 0.0f;
        this.f5075i = 0.0f;
        this.f5076j = 0;
        this.f5077k = 0;
        this.f5073g = -1;
        invalidate();
        b();
    }

    public final void b() {
        float f4;
        float fMax;
        float f5;
        int i3 = this.f5081o;
        float fMax2 = 1.0f;
        if (i3 >= 0) {
            int i4 = this.f5080n;
            if (this.f5085s) {
                f5 = -Math.min(this.f5074h, 0.0f);
            } else {
                f5 = this.f5074h <= -0.33f ? 1.0f : 0.0f;
            }
            NativeLibrary.setPadValue(i4, i3, f5);
        }
        int i5 = this.f5082p;
        if (i5 >= 0) {
            int i6 = this.f5080n;
            if (this.f5085s) {
                fMax = Math.max(this.f5074h, 0.0f);
            } else {
                fMax = this.f5074h >= 0.33f ? 1.0f : 0.0f;
            }
            NativeLibrary.setPadValue(i6, i5, fMax);
        }
        int i7 = this.f5083q;
        if (i7 >= 0) {
            int i8 = this.f5080n;
            if (this.f5085s) {
                f4 = -Math.min(this.f5075i, 0.0f);
            } else {
                f4 = this.f5075i <= -0.33f ? 1.0f : 0.0f;
            }
            NativeLibrary.setPadValue(i8, i7, f4);
        }
        int i9 = this.f5084r;
        if (i9 >= 0) {
            int i10 = this.f5080n;
            if (this.f5085s) {
                fMax2 = Math.max(this.f5075i, 0.0f);
            } else if (this.f5075i < 0.33f) {
                fMax2 = 0.0f;
            }
            NativeLibrary.setPadValue(i10, i9, fMax2);
        }
    }

    public String getConfigName() {
        return this.f5078l;
    }

    public boolean getDefaultVisibility() {
        return this.f5079m;
    }

    public int getPointerId() {
        return this.f5073g;
    }

    @Override // android.view.View
    public boolean isPressed() {
        return this.f5072f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int width = (getWidth() - paddingLeft) - paddingRight;
        int height = (getHeight() - paddingTop) - paddingBottom;
        this.f5070d.setBounds(paddingLeft, paddingTop, paddingLeft + width, paddingTop + height);
        this.f5070d.draw(canvas);
        int i3 = ((width * 3) / 5) / 2;
        int i4 = ((height * 3) / 5) / 2;
        int width2 = getWidth() / 2;
        int height2 = getHeight() / 2;
        int i5 = width2 + this.f5076j;
        int i6 = height2 + this.f5077k;
        Drawable drawable = this.f5071e;
        drawable.setBounds(i5 - i3, i6 - i4, i5 + i3, i6 + i4);
        drawable.draw(canvas);
    }

    public void setConfigName(String str) {
        this.f5078l = str;
    }

    public void setDefaultVisibility(boolean z3) {
        this.f5079m = z3;
    }

    public void setPointerId(int i3) {
        this.f5073g = i3;
    }
}

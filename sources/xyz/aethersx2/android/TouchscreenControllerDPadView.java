package xyz.aethersx2.android;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final class TouchscreenControllerDPadView extends View {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f5106o = {R.drawable.ic_controller_up_button, R.drawable.ic_controller_right_button, R.drawable.ic_controller_down_button, R.drawable.ic_controller_left_button};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Drawable[] f5107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f5108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f5109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5110g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5112i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5113j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f5114k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5115l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5116m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5117n;

    public TouchscreenControllerDPadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5107d = new Drawable[4];
        this.f5108e = new int[]{-1, -1, -1, -1};
        this.f5109f = new boolean[4];
        this.f5110g = false;
        this.f5111h = -1;
        this.f5112i = 0;
        this.f5113j = 0;
        this.f5115l = true;
        this.f5116m = false;
        this.f5117n = -1;
        for (int i3 = 0; i3 < 4; i3++) {
            this.f5107d[i3] = getContext().getDrawable(f5106o[i3]);
        }
    }

    public final void a(int i3, int i4, int i5, Canvas canvas, int i6, int i7) {
        int i8 = i4 * i6;
        int i9 = i6 + i8;
        int i10 = i5 * i7;
        int i11 = i7 + i10;
        if (this.f5109f[i3]) {
            int iApplyDimension = (int) TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics());
            i8 -= iApplyDimension;
            i9 += iApplyDimension;
            i10 -= iApplyDimension;
            i11 += iApplyDimension;
        }
        Drawable drawable = this.f5107d[i3];
        drawable.setBounds(i8, i10, i9, i11);
        drawable.draw(canvas);
    }

    public void b() {
        if (!this.f5110g && this.f5112i == 0 && this.f5113j == 0) {
            return;
        }
        this.f5110g = false;
        this.f5111h = -1;
        this.f5112i = 0;
        this.f5113j = 0;
        c();
        invalidate();
    }

    public final void c() {
        int i3 = this.f5112i;
        int width = getWidth();
        if (i3 < 0) {
            i3 = 0;
        } else if (i3 > width) {
            i3 = width;
        }
        int width2 = i3 / (getWidth() / 3);
        int i4 = this.f5113j;
        int height = getHeight();
        if (i4 < 0) {
            i4 = 0;
        } else if (i4 > height) {
            i4 = height;
        }
        int height2 = i4 / (getHeight() / 3);
        boolean[] zArr = this.f5109f;
        boolean z3 = zArr[0];
        boolean z4 = zArr[1];
        boolean z5 = zArr[2];
        boolean z6 = zArr[3];
        boolean z7 = this.f5110g;
        zArr[0] = z7 && height2 == 0;
        zArr[1] = z7 && width2 >= 2;
        zArr[2] = z7 && height2 >= 2;
        zArr[3] = z7 && width2 == 0;
        for (int i5 = 0; i5 < 4; i5++) {
            int[] iArr = this.f5108e;
            if (iArr[i5] >= 0) {
                NativeLibrary.setPadValue(this.f5117n, iArr[i5], this.f5109f[i5] ? 1.0f : 0.0f);
            }
        }
        if (this.f5116m) {
            boolean[] zArr2 = this.f5109f;
            if (z3 != zArr2[0]) {
                performHapticFeedback(zArr2[0] ? 1 : 8);
            }
            boolean[] zArr3 = this.f5109f;
            if (z4 != zArr3[1]) {
                performHapticFeedback(zArr3[1] ? 1 : 8);
            }
            boolean[] zArr4 = this.f5109f;
            if (z5 != zArr4[2]) {
                performHapticFeedback(zArr4[2] ? 1 : 8);
            }
            boolean[] zArr5 = this.f5109f;
            if (z6 != zArr5[3]) {
                performHapticFeedback(zArr5[3] ? 1 : 8);
            }
        }
    }

    public String getConfigName() {
        return this.f5114k;
    }

    public boolean getDefaultVisibility() {
        return this.f5115l;
    }

    public int getPointerId() {
        return this.f5111h;
    }

    @Override // android.view.View
    public boolean isPressed() {
        return this.f5110g;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth() / 3;
        int height = getHeight() / 3;
        a(0, 1, 0, canvas, width, height);
        a(1, 2, 1, canvas, width, height);
        a(2, 1, 2, canvas, width, height);
        a(3, 0, 1, canvas, width, height);
    }

    public void setConfigName(String str) {
        this.f5114k = str;
    }

    public void setDefaultVisibility(boolean z3) {
        this.f5115l = z3;
    }

    public void setHapticFeedback(boolean z3) {
        this.f5116m = z3;
    }

    public void setPointerId(int i3) {
        this.f5111h = i3;
    }
}

package xyz.aethersx2.android;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import e3.c1;
import e3.d0;

/* JADX INFO: loaded from: classes.dex */
public final class TouchscreenControllerButtonView extends View {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f5086n = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f5087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f5088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5091h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5092i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f5093j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f5094k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5095l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5096m;

    public enum a {
        NONE,
        TOGGLE_TURBO,
        TOGGLE_SLOWMO,
        TOGGLE_SPEED_LIMIT,
        ANALOG_TOGGLE,
        OPEN_PAUSE_MENU,
        QUICK_LOAD,
        QUICK_SAVE
    }

    public TouchscreenControllerButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5089f = false;
        this.f5090g = false;
        this.f5091h = -1;
        this.f5092i = -1;
        this.f5093j = a.NONE;
        this.f5095l = true;
        this.f5096m = true;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, c1.f3566d, 0, 0);
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
            this.f5087d = drawable;
            drawable.setCallback(this);
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(0);
            this.f5088e = drawable2;
            drawable2.setCallback(this);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public String getConfigName() {
        return this.f5094k;
    }

    public boolean getDefaultVisibility() {
        return this.f5095l;
    }

    public boolean getIsGlidable() {
        return this.f5096m;
    }

    public Drawable getPressedDrawable() {
        return this.f5088e;
    }

    public Drawable getUnpressedDrawable() {
        return this.f5087d;
    }

    @Override // android.view.View
    public boolean isPressed() {
        return this.f5089f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i3;
        super.onDraw(canvas);
        int i4 = 0;
        int width = getWidth() + 0;
        int height = getHeight() + 0;
        if (this.f5089f) {
            int iApplyDimension = (int) TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics());
            i3 = 0 - iApplyDimension;
            width += iApplyDimension;
            height += iApplyDimension;
            i4 = i3;
        } else {
            i3 = 0;
        }
        Drawable drawable = this.f5089f ? this.f5088e : this.f5087d;
        if (drawable != null) {
            drawable.setBounds(i4, i3, width, height);
            drawable.draw(canvas);
        }
    }

    public void setConfigName(String str) {
        this.f5094k = str;
    }

    public void setDefaultVisibility(boolean z3) {
        this.f5095l = z3;
    }

    public void setHapticFeedback(boolean z3) {
        this.f5090g = z3;
    }

    public void setHotkey(a aVar) {
        this.f5093j = aVar;
    }

    public void setIsGlidable(boolean z3) {
        this.f5096m = z3;
    }

    @Override // android.view.View
    public void setPressed(boolean z3) {
        if (z3 == this.f5089f) {
            return;
        }
        this.f5089f = z3;
        invalidate();
        int i3 = this.f5092i;
        if (i3 >= 0) {
            NativeLibrary.setPadValue(this.f5091h, i3, this.f5089f ? 1.0f : 0.0f);
        }
        EmulationActivity emulationActivity = NativeLibrary.getEmulationActivity();
        int i4 = 1;
        if (emulationActivity != null) {
            switch (this.f5093j.ordinal()) {
                case 1:
                    if (!this.f5089f) {
                        NativeLibrary.toggleLimiterMode(1);
                    }
                    break;
                case 2:
                    if (!this.f5089f) {
                        NativeLibrary.toggleLimiterMode(2);
                    }
                    break;
                case 3:
                    if (!this.f5089f) {
                        NativeLibrary.toggleLimiterMode(3);
                    }
                    break;
                case 4:
                    if (!this.f5089f) {
                        new Handler(emulationActivity.getMainLooper()).post(new d0(emulationActivity, i4));
                    }
                    break;
                case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                    if (!this.f5089f) {
                        emulationActivity.A();
                    }
                    break;
                case 6:
                    if (!this.f5089f) {
                        NativeLibrary.loadStateSlot(0);
                    }
                    break;
                case 7:
                    if (!this.f5089f) {
                        NativeLibrary.saveStateSlot(0);
                    }
                    break;
            }
        }
        if (this.f5090g) {
            performHapticFeedback(z3 ? 1 : 8);
        }
    }

    public void setPressedDrawable(Drawable drawable) {
        this.f5088e = drawable;
    }

    public void setUnpressedDrawable(Drawable drawable) {
        this.f5087d = drawable;
    }
}

package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {
    public static final Property<SwitchCompat, Float> P = new a(Float.class, "thumbPos");
    public static final int[] Q = {R.attr.state_checked};
    public float A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public final TextPaint I;
    public ColorStateList J;
    public Layout K;
    public Layout L;
    public TransformationMethod M;
    public ObjectAnimator N;
    public final Rect O;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f505g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f507i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f508j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f509k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f510l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f511m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f512n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f513o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f514p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f515q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f516r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f517s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f518t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f519u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f520v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f521w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f522x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public VelocityTracker f523y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f524z;

    public class a extends Property<SwitchCompat, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.A);
        }

        @Override // android.util.Property
        public void set(SwitchCompat switchCompat, Float f4) {
            switchCompat.setThumbPosition(f4.floatValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0122  */
    public SwitchCompat(Context context, AttributeSet attributeSet) {
        ColorStateList colorStateList;
        Typeface typeface;
        int resourceId;
        super(context, attributeSet, xyz.aethersx2.custom.R.attr.switchStyle);
        this.f503e = null;
        this.f504f = null;
        this.f505g = false;
        this.f506h = false;
        this.f508j = null;
        this.f509k = null;
        this.f510l = false;
        this.f511m = false;
        this.f523y = VelocityTracker.obtain();
        this.O = new Rect();
        w0.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = d.b.f3303v;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, xyz.aethersx2.custom.R.attr.switchStyle, 0);
        b1 b1Var = new b1(context, typedArrayObtainStyledAttributes);
        i0.o.o(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, xyz.aethersx2.custom.R.attr.switchStyle, 0);
        Drawable drawableG = b1Var.g(2);
        this.f502d = drawableG;
        if (drawableG != null) {
            drawableG.setCallback(this);
        }
        Drawable drawableG2 = b1Var.g(11);
        this.f507i = drawableG2;
        if (drawableG2 != null) {
            drawableG2.setCallback(this);
        }
        this.f516r = b1Var.n(0);
        this.f517s = b1Var.n(1);
        this.f518t = b1Var.a(3, true);
        this.f512n = b1Var.f(8, 0);
        this.f513o = b1Var.f(5, 0);
        this.f514p = b1Var.f(6, 0);
        this.f515q = b1Var.a(4, false);
        ColorStateList colorStateListC = b1Var.c(9);
        if (colorStateListC != null) {
            this.f503e = colorStateListC;
            this.f505g = true;
        }
        PorterDuff.Mode modeC = f0.c(b1Var.j(10, -1), null);
        if (this.f504f != modeC) {
            this.f504f = modeC;
            this.f506h = true;
        }
        if (this.f505g || this.f506h) {
            a();
        }
        ColorStateList colorStateListC2 = b1Var.c(12);
        if (colorStateListC2 != null) {
            this.f508j = colorStateListC2;
            this.f510l = true;
        }
        PorterDuff.Mode modeC2 = f0.c(b1Var.j(13, -1), null);
        if (this.f509k != modeC2) {
            this.f509k = modeC2;
            this.f511m = true;
        }
        if (this.f510l || this.f511m) {
            b();
        }
        int iL = b1Var.l(7, 0);
        if (iL != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iL, d.b.f3304w);
            if (typedArrayObtainStyledAttributes2.hasValue(3) && (resourceId = typedArrayObtainStyledAttributes2.getResourceId(3, 0)) != 0) {
                ThreadLocal<TypedValue> threadLocal = f.a.f3719a;
                colorStateList = context.getColorStateList(resourceId);
                colorStateList = colorStateList == null ? typedArrayObtainStyledAttributes2.getColorStateList(3) : colorStateList;
            }
            if (colorStateList != null) {
                this.J = colorStateList;
            } else {
                this.J = getTextColors();
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f4 = dimensionPixelSize;
                if (f4 != textPaint.getTextSize()) {
                    textPaint.setTextSize(f4);
                    requestLayout();
                }
            }
            int i3 = typedArrayObtainStyledAttributes2.getInt(1, -1);
            int i4 = typedArrayObtainStyledAttributes2.getInt(2, -1);
            if (i3 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i3 != 2) {
                typeface = i3 != 3 ? null : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            if (i4 > 0) {
                Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i4) : Typeface.create(typeface, i4);
                setSwitchTypeface(typefaceDefaultFromStyle);
                int i5 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i4;
                textPaint.setFakeBoldText((i5 & 1) != 0);
                textPaint.setTextSkewX((2 & i5) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (typedArrayObtainStyledAttributes2.getBoolean(14, false)) {
                this.M = new h.a(getContext());
            } else {
                this.M = null;
            }
            typedArrayObtainStyledAttributes2.recycle();
        }
        new y(this).e(attributeSet, xyz.aethersx2.custom.R.attr.switchStyle);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f520v = viewConfiguration.getScaledTouchSlop();
        this.f524z = viewConfiguration.getScaledMinimumFlingVelocity();
        refreshDrawableState();
        setChecked(isChecked());
    }

    private boolean getTargetCheckedState() {
        return this.A > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((f1.b(this) ? 1.0f - this.A : this.A) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f507i;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.O;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f502d;
        Rect rectB = drawable2 != null ? f0.b(drawable2) : f0.f656c;
        return ((((this.B - this.D) - rect.left) - rect.right) - rectB.left) - rectB.right;
    }

    public final void a() {
        Drawable drawable = this.f502d;
        if (drawable != null) {
            if (this.f505g || this.f506h) {
                Drawable drawableMutate = drawable.mutate();
                this.f502d = drawableMutate;
                if (this.f505g) {
                    drawableMutate.setTintList(this.f503e);
                }
                if (this.f506h) {
                    this.f502d.setTintMode(this.f504f);
                }
                if (this.f502d.isStateful()) {
                    this.f502d.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f507i;
        if (drawable != null) {
            if (this.f510l || this.f511m) {
                Drawable drawableMutate = drawable.mutate();
                this.f507i = drawableMutate;
                if (this.f510l) {
                    drawableMutate.setTintList(this.f508j);
                }
                if (this.f511m) {
                    this.f507i.setTintMode(this.f509k);
                }
                if (this.f507i.isStateful()) {
                    this.f507i.setState(getDrawableState());
                }
            }
        }
    }

    public final Layout c(CharSequence charSequence) {
        TransformationMethod transformationMethod = this.M;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, this);
        }
        CharSequence charSequence2 = charSequence;
        TextPaint textPaint = this.I;
        return new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    public final void d() {
        if (Build.VERSION.SDK_INT >= 30) {
            Object string = this.f517s;
            if (string == null) {
                string = getResources().getString(xyz.aethersx2.custom.R.string.abc_capital_off);
            }
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            new i0.p(xyz.aethersx2.custom.R.id.tag_state_description, CharSequence.class, 64, 30).e(this, string);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i3;
        int i4;
        Rect rect = this.O;
        int i5 = this.E;
        int i6 = this.F;
        int i7 = this.G;
        int i8 = this.H;
        int thumbOffset = getThumbOffset() + i5;
        Drawable drawable = this.f502d;
        Rect rectB = drawable != null ? f0.b(drawable) : f0.f656c;
        Drawable drawable2 = this.f507i;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i9 = rect.left;
            thumbOffset += i9;
            if (rectB != null) {
                int i10 = rectB.left;
                if (i10 > i9) {
                    i5 += i10 - i9;
                }
                int i11 = rectB.top;
                int i12 = rect.top;
                i3 = i11 > i12 ? (i11 - i12) + i6 : i6;
                int i13 = rectB.right;
                int i14 = rect.right;
                if (i13 > i14) {
                    i7 -= i13 - i14;
                }
                int i15 = rectB.bottom;
                int i16 = rect.bottom;
                if (i15 > i16) {
                    i4 = i8 - (i15 - i16);
                }
                this.f507i.setBounds(i5, i3, i7, i4);
            } else {
                i3 = i6;
            }
            i4 = i8;
            this.f507i.setBounds(i5, i3, i7, i4);
        }
        Drawable drawable3 = this.f502d;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i17 = thumbOffset - rect.left;
            int i18 = thumbOffset + this.D + rect.right;
            this.f502d.setBounds(i17, i6, i18, i8);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i17, i6, i18, i8);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f4, float f5) {
        super.drawableHotspotChanged(f4, f5);
        Drawable drawable = this.f502d;
        if (drawable != null) {
            drawable.setHotspot(f4, f5);
        }
        Drawable drawable2 = this.f507i;
        if (drawable2 != null) {
            drawable2.setHotspot(f4, f5);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f502d;
        boolean state = false;
        if (drawable != null && drawable.isStateful()) {
            state = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f507i;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    public final void e() {
        if (Build.VERSION.SDK_INT >= 30) {
            Object string = this.f516r;
            if (string == null) {
                string = getResources().getString(xyz.aethersx2.custom.R.string.abc_capital_on);
            }
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            new i0.p(xyz.aethersx2.custom.R.id.tag_state_description, CharSequence.class, 64, 30).e(this, string);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!f1.b(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.B;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f514p : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (f1.b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.B;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f514p : compoundPaddingRight;
    }

    public boolean getShowText() {
        return this.f518t;
    }

    public boolean getSplitTrack() {
        return this.f515q;
    }

    public int getSwitchMinWidth() {
        return this.f513o;
    }

    public int getSwitchPadding() {
        return this.f514p;
    }

    public CharSequence getTextOff() {
        return this.f517s;
    }

    public CharSequence getTextOn() {
        return this.f516r;
    }

    public Drawable getThumbDrawable() {
        return this.f502d;
    }

    public int getThumbTextPadding() {
        return this.f512n;
    }

    public ColorStateList getThumbTintList() {
        return this.f503e;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f504f;
    }

    public Drawable getTrackDrawable() {
        return this.f507i;
    }

    public ColorStateList getTrackTintList() {
        return this.f508j;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f509k;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f502d;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f507i;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.N;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.N.end();
        this.N = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 1);
        if (isChecked()) {
            CompoundButton.mergeDrawableStates(iArrOnCreateDrawableState, Q);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.O;
        Drawable drawable = this.f507i;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i3 = this.F;
        int i4 = this.H;
        int i5 = i3 + rect.top;
        int i6 = i4 - rect.bottom;
        Drawable drawable2 = this.f502d;
        if (drawable != null) {
            if (!this.f515q || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectB = f0.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectB.left;
                rect.right -= rectB.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.K : this.L;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.J;
            if (colorStateList != null) {
                this.I.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.I.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i5 + i6) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f516r : this.f517s;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        int iMax;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z3, i3, i4, i5, i6);
        int iMax2 = 0;
        if (this.f502d != null) {
            Rect rect = this.O;
            Drawable drawable = this.f507i;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectB = f0.b(this.f502d);
            iMax = Math.max(0, rectB.left - rect.left);
            iMax2 = Math.max(0, rectB.right - rect.right);
        } else {
            iMax = 0;
        }
        if (f1.b(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.B + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.B) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i7 = this.C;
            int i8 = height2 - (i7 / 2);
            height = i7 + i8;
            paddingTop = i8;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.C + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.C;
        }
        this.E = paddingLeft;
        this.F = paddingTop;
        this.H = height;
        this.G = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i3, int i4) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        if (this.f518t) {
            if (this.K == null) {
                this.K = c(this.f516r);
            }
            if (this.L == null) {
                this.L = c(this.f517s);
            }
        }
        Rect rect = this.O;
        Drawable drawable = this.f502d;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f502d.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f502d.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.f518t) {
            iMax = (this.f512n * 2) + Math.max(this.K.getWidth(), this.L.getWidth());
        } else {
            iMax = 0;
        }
        this.D = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.f507i;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f507i.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        Drawable drawable3 = this.f502d;
        if (drawable3 != null) {
            Rect rectB = f0.b(drawable3);
            iMax2 = Math.max(iMax2, rectB.left);
            iMax3 = Math.max(iMax3, rectB.right);
        }
        int iMax4 = Math.max(this.f513o, (this.D * 2) + iMax2 + iMax3);
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.B = iMax4;
        this.C = iMax5;
        super.onMeasure(i3, i4);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f516r : this.f517s;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0090  */
    /* JADX WARN: Code duplicated, block: B:42:0x0094  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00db  */
    /* JADX WARN: Code duplicated, block: B:64:0x00de  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f5  */
    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        boolean zIsChecked;
        boolean targetCheckedState;
        float xVelocity;
        float f4;
        this.f523y.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        boolean z4 = false;
        if (actionMasked != 0) {
            float f5 = 0.0f;
            if (actionMasked == 1) {
                if (this.f519u == 2) {
                    this.f519u = 0;
                    if (motionEvent.getAction() == 1 || !isEnabled()) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    zIsChecked = isChecked();
                    if (z3) {
                        this.f523y.computeCurrentVelocity(1000);
                        xVelocity = this.f523y.getXVelocity();
                        if (Math.abs(xVelocity) <= this.f524z) {
                            targetCheckedState = f1.b(this) ? xVelocity > 0.0f : xVelocity < 0.0f;
                        } else {
                            targetCheckedState = getTargetCheckedState();
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    super.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f519u = 0;
                this.f523y.clear();
            } else if (actionMasked == 2) {
                int i3 = this.f519u;
                if (i3 == 1) {
                    float x3 = motionEvent.getX();
                    float y3 = motionEvent.getY();
                    if (Math.abs(x3 - this.f521w) > this.f520v || Math.abs(y3 - this.f522x) > this.f520v) {
                        this.f519u = 2;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.f521w = x3;
                        this.f522x = y3;
                        return true;
                    }
                } else if (i3 == 2) {
                    float x4 = motionEvent.getX();
                    int thumbScrollRange = getThumbScrollRange();
                    float f6 = x4 - this.f521w;
                    if (thumbScrollRange != 0) {
                        f4 = f6 / thumbScrollRange;
                    } else {
                        f4 = f6 > 0.0f ? 1.0f : -1.0f;
                    }
                    if (f1.b(this)) {
                        f4 = -f4;
                    }
                    float f7 = this.A;
                    float f8 = f4 + f7;
                    if (f8 >= 0.0f) {
                        f5 = f8 > 1.0f ? 1.0f : f8;
                    }
                    if (f5 != f7) {
                        this.f521w = x4;
                        setThumbPosition(f5);
                    }
                    return true;
                }
            } else if (actionMasked == 3) {
                if (this.f519u == 2) {
                    this.f519u = 0;
                    if (motionEvent.getAction() == 1) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    zIsChecked = isChecked();
                    if (z3) {
                        this.f523y.computeCurrentVelocity(1000);
                        xVelocity = this.f523y.getXVelocity();
                        if (Math.abs(xVelocity) <= this.f524z) {
                            targetCheckedState = getTargetCheckedState();
                        } else if (f1.b(this)) {
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                    motionEventObtain2.setAction(3);
                    super.onTouchEvent(motionEventObtain2);
                    motionEventObtain2.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f519u = 0;
                this.f523y.clear();
            }
        } else {
            float x5 = motionEvent.getX();
            float y4 = motionEvent.getY();
            if (isEnabled()) {
                if (this.f502d != null) {
                    int thumbOffset = getThumbOffset();
                    this.f502d.getPadding(this.O);
                    int i4 = this.F;
                    int i5 = this.f520v;
                    int i6 = i4 - i5;
                    int i7 = (this.E + thumbOffset) - i5;
                    int i8 = this.D + i7;
                    Rect rect = this.O;
                    int i9 = i8 + rect.left + rect.right + i5;
                    int i10 = this.H + i5;
                    if (x5 > i7 && x5 < i9 && y4 > i6 && y4 < i10) {
                        z4 = true;
                    }
                }
                if (z4) {
                    this.f519u = 1;
                    this.f521w = x5;
                    this.f522x = y4;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z3) {
        super.setChecked(z3);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            e();
        } else {
            d();
        }
        if (getWindowToken() != null) {
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            if (isLaidOut()) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, P, zIsChecked ? 1.0f : 0.0f);
                this.N = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(250L);
                this.N.setAutoCancel(true);
                this.N.start();
                return;
            }
        }
        ObjectAnimator objectAnimator = this.N;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        setThumbPosition(zIsChecked ? 1.0f : 0.0f);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(l0.d.f(this, callback));
    }

    public void setShowText(boolean z3) {
        if (this.f518t != z3) {
            this.f518t = z3;
            requestLayout();
        }
    }

    public void setSplitTrack(boolean z3) {
        this.f515q = z3;
        invalidate();
    }

    public void setSwitchMinWidth(int i3) {
        this.f513o = i3;
        requestLayout();
    }

    public void setSwitchPadding(int i3) {
        this.f514p = i3;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.I.getTypeface() == null || this.I.getTypeface().equals(typeface)) && (this.I.getTypeface() != null || typeface == null)) {
            return;
        }
        this.I.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        this.f517s = charSequence;
        requestLayout();
        if (isChecked()) {
            return;
        }
        d();
    }

    public void setTextOn(CharSequence charSequence) {
        this.f516r = charSequence;
        requestLayout();
        if (isChecked()) {
            e();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f502d;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f502d = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f4) {
        this.A = f4;
        invalidate();
    }

    public void setThumbResource(int i3) {
        setThumbDrawable(f.a.a(getContext(), i3));
    }

    public void setThumbTextPadding(int i3) {
        this.f512n = i3;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f503e = colorStateList;
        this.f505g = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f504f = mode;
        this.f506h = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f507i;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f507i = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i3) {
        setTrackDrawable(f.a.a(getContext(), i3));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f508j = colorStateList;
        this.f510l = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f509k = mode;
        this.f511m = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f502d || drawable == this.f507i;
    }
}

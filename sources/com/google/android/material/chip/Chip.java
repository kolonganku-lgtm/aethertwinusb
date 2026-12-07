package com.google.android.material.chip;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.g;
import d2.f;
import g2.i;
import g2.m;
import i0.o;
import i0.r;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import k.c;
import z1.p;
import z1.q;
import z1.t;

/* JADX INFO: loaded from: classes.dex */
public class Chip extends g implements com.google.android.material.chip.a.InterfaceC0035a, m {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Rect f2786w = new Rect();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f2787x = {R.attr.state_selected};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f2788y = {R.attr.state_checkable};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.material.chip.a f2789g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InsetDrawable f2790h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RippleDrawable f2791i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View.OnClickListener f2792j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f2793k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2794l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2795m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2796n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f2797o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2798p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2799q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2800r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b f2801s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Rect f2802t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RectF f2803u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final c f2804v;

    public class a extends c {
        public a() {
            super(2);
        }

        @Override // k.c
        public void c(int i3) {
        }

        @Override // k.c
        public void d(Typeface typeface, boolean z3) {
            Chip chip = Chip.this;
            com.google.android.material.chip.a aVar = chip.f2789g;
            chip.setText(aVar.H0 ? aVar.I : chip.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    public class b extends o0.a {
        public b(Chip chip) {
            super(chip);
        }

        @Override // o0.a
        public void m(List<Integer> list) {
            boolean z3 = false;
            list.add(0);
            Chip chip = Chip.this;
            Rect rect = Chip.f2786w;
            if (chip.e()) {
                Chip chip2 = Chip.this;
                com.google.android.material.chip.a aVar = chip2.f2789g;
                if (aVar != null && aVar.O) {
                    z3 = true;
                }
                if (!z3 || chip2.f2792j == null) {
                    return;
                }
                list.add(1);
            }
        }

        @Override // o0.a
        public boolean p(int i3, int i4, Bundle bundle) {
            boolean z3 = false;
            if (i4 == 16) {
                if (i3 == 0) {
                    return Chip.this.performClick();
                }
                if (i3 == 1) {
                    Chip chip = Chip.this;
                    chip.playSoundEffect(0);
                    View.OnClickListener onClickListener = chip.f2792j;
                    if (onClickListener != null) {
                        onClickListener.onClick(chip);
                        z3 = true;
                    }
                    chip.f2801s.u(1, 1);
                }
            }
            return z3;
        }

        @Override // o0.a
        public void q(j0.b bVar) {
            bVar.f4163a.setCheckable(Chip.this.f());
            bVar.f4163a.setClickable(Chip.this.isClickable());
            if (Chip.this.f() || Chip.this.isClickable()) {
                bVar.f4163a.setClassName(Chip.this.f() ? "android.widget.CompoundButton" : "android.widget.Button");
            } else {
                bVar.f4163a.setClassName("android.view.View");
            }
            bVar.f4163a.setText(Chip.this.getText());
        }

        @Override // o0.a
        public void r(int i3, j0.b bVar) {
            if (i3 != 1) {
                bVar.f4163a.setContentDescription("");
                bVar.f4163a.setBoundsInParent(Chip.f2786w);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                bVar.f4163a.setContentDescription(closeIconContentDescription);
            } else {
                CharSequence text = Chip.this.getText();
                Context context = Chip.this.getContext();
                Object[] objArr = new Object[1];
                objArr[0] = TextUtils.isEmpty(text) ? "" : text;
                bVar.f4163a.setContentDescription(context.getString(xyz.aethersx2.custom.R.string.mtrl_chip_close_icon_content_description, objArr).trim());
            }
            bVar.f4163a.setBoundsInParent(Chip.this.getCloseIconTouchBoundsInt());
            bVar.a(j0.b.a.f4168g);
            bVar.f4163a.setEnabled(Chip.this.isEnabled());
        }

        @Override // o0.a
        public void s(int i3, boolean z3) {
            if (i3 == 1) {
                Chip chip = Chip.this;
                chip.f2797o = z3;
                chip.refreshDrawableState();
            }
        }

        public int w(float f4, float f5) {
            Chip chip = Chip.this;
            Rect rect = Chip.f2786w;
            return (chip.e() && Chip.this.getCloseIconTouchBounds().contains(f4, f5)) ? 1 : 0;
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        int resourceId;
        super(l2.a.a(context, attributeSet, xyz.aethersx2.custom.R.attr.chipStyle, xyz.aethersx2.custom.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, xyz.aethersx2.custom.R.attr.chipStyle);
        this.f2802t = new Rect();
        this.f2803u = new RectF();
        this.f2804v = new a();
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        com.google.android.material.chip.a aVar = new com.google.android.material.chip.a(context2, attributeSet, xyz.aethersx2.custom.R.attr.chipStyle, xyz.aethersx2.custom.R.style.Widget_MaterialComponents_Chip_Action);
        Context context3 = aVar.f2827i0;
        int[] iArr = h1.a.f3935f;
        TypedArray typedArrayD = p.d(context3, attributeSet, iArr, xyz.aethersx2.custom.R.attr.chipStyle, xyz.aethersx2.custom.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        aVar.J0 = typedArrayD.hasValue(37);
        ColorStateList colorStateListA = d2.c.a(aVar.f2827i0, typedArrayD, 24);
        if (aVar.B != colorStateListA) {
            aVar.B = colorStateListA;
            aVar.onStateChange(aVar.getState());
        }
        aVar.O(d2.c.a(aVar.f2827i0, typedArrayD, 11));
        aVar.V(typedArrayD.getDimension(19, 0.0f));
        if (typedArrayD.hasValue(12)) {
            aVar.P(typedArrayD.getDimension(12, 0.0f));
        }
        aVar.X(d2.c.a(aVar.f2827i0, typedArrayD, 22));
        aVar.Y(typedArrayD.getDimension(23, 0.0f));
        aVar.i0(d2.c.a(aVar.f2827i0, typedArrayD, 36));
        aVar.j0(typedArrayD.getText(5));
        f fVar = (!typedArrayD.hasValue(0) || (resourceId = typedArrayD.getResourceId(0, 0)) == 0) ? null : new f(aVar.f2827i0, resourceId);
        fVar.f3337k = typedArrayD.getDimension(1, fVar.f3337k);
        aVar.f2833o0.b(fVar, aVar.f2827i0);
        int i3 = typedArrayD.getInt(3, 0);
        if (i3 == 1) {
            aVar.G0 = TextUtils.TruncateAt.START;
        } else if (i3 == 2) {
            aVar.G0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i3 == 3) {
            aVar.G0 = TextUtils.TruncateAt.END;
        }
        aVar.U(typedArrayD.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            aVar.U(typedArrayD.getBoolean(15, false));
        }
        aVar.R(d2.c.d(aVar.f2827i0, typedArrayD, 14));
        if (typedArrayD.hasValue(17)) {
            aVar.T(d2.c.a(aVar.f2827i0, typedArrayD, 17));
        }
        aVar.S(typedArrayD.getDimension(16, -1.0f));
        aVar.f0(typedArrayD.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            aVar.f0(typedArrayD.getBoolean(26, false));
        }
        aVar.Z(d2.c.d(aVar.f2827i0, typedArrayD, 25));
        aVar.e0(d2.c.a(aVar.f2827i0, typedArrayD, 30));
        aVar.b0(typedArrayD.getDimension(28, 0.0f));
        aVar.K(typedArrayD.getBoolean(6, false));
        aVar.N(typedArrayD.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            aVar.N(typedArrayD.getBoolean(8, false));
        }
        aVar.L(d2.c.d(aVar.f2827i0, typedArrayD, 7));
        if (typedArrayD.hasValue(9)) {
            aVar.M(d2.c.a(aVar.f2827i0, typedArrayD, 9));
        }
        aVar.Y = i1.g.a(aVar.f2827i0, typedArrayD, 39);
        aVar.Z = i1.g.a(aVar.f2827i0, typedArrayD, 33);
        aVar.W(typedArrayD.getDimension(21, 0.0f));
        aVar.h0(typedArrayD.getDimension(35, 0.0f));
        aVar.g0(typedArrayD.getDimension(34, 0.0f));
        aVar.l0(typedArrayD.getDimension(41, 0.0f));
        aVar.k0(typedArrayD.getDimension(40, 0.0f));
        aVar.c0(typedArrayD.getDimension(29, 0.0f));
        aVar.a0(typedArrayD.getDimension(27, 0.0f));
        aVar.Q(typedArrayD.getDimension(13, 0.0f));
        aVar.I0 = typedArrayD.getDimensionPixelSize(4, Integer.MAX_VALUE);
        typedArrayD.recycle();
        p.a(context2, attributeSet, xyz.aethersx2.custom.R.attr.chipStyle, xyz.aethersx2.custom.R.style.Widget_MaterialComponents_Chip_Action);
        p.b(context2, attributeSet, iArr, xyz.aethersx2.custom.R.attr.chipStyle, xyz.aethersx2.custom.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, xyz.aethersx2.custom.R.attr.chipStyle, xyz.aethersx2.custom.R.style.Widget_MaterialComponents_Chip_Action);
        this.f2798p = typedArrayObtainStyledAttributes.getBoolean(32, false);
        this.f2800r = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(20, (float) Math.ceil(t.a(getContext(), 48))));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(aVar);
        aVar.o(getElevation());
        p.a(context2, attributeSet, xyz.aethersx2.custom.R.attr.chipStyle, xyz.aethersx2.custom.R.style.Widget_MaterialComponents_Chip_Action);
        p.b(context2, attributeSet, iArr, xyz.aethersx2.custom.R.attr.chipStyle, xyz.aethersx2.custom.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, xyz.aethersx2.custom.R.attr.chipStyle, xyz.aethersx2.custom.R.style.Widget_MaterialComponents_Chip_Action);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(37);
        typedArrayObtainStyledAttributes2.recycle();
        this.f2801s = new b(this);
        h();
        if (!zHasValue) {
            setOutlineProvider(new r1.a(this));
        }
        setChecked(this.f2794l);
        setText(aVar.I);
        setEllipsize(aVar.G0);
        k();
        if (!this.f2789g.H0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        j();
        if (this.f2798p) {
            setMinHeight(this.f2800r);
        }
        this.f2799q = getLayoutDirection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.f2803u.setEmpty();
        if (e() && this.f2792j != null) {
            com.google.android.material.chip.a aVar = this.f2789g;
            aVar.B(aVar.getBounds(), this.f2803u);
        }
        return this.f2803u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f2802t.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f2802t;
    }

    private f getTextAppearance() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.f2833o0.f5411f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z3) {
        if (this.f2796n != z3) {
            this.f2796n = z3;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z3) {
        if (this.f2795m != z3) {
            this.f2795m = z3;
            refreshDrawableState();
        }
    }

    @Override // com.google.android.material.chip.a.InterfaceC0035a
    public void a() {
        d(this.f2800r);
        requestLayout();
        invalidateOutline();
    }

    public boolean d(int i3) {
        this.f2800r = i3;
        if (!this.f2798p) {
            if (this.f2790h != null) {
                g();
            } else {
                int[] iArr = e2.a.f3538a;
                i();
            }
            return false;
        }
        int iMax = Math.max(0, i3 - ((int) this.f2789g.D));
        int iMax2 = Math.max(0, i3 - this.f2789g.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.f2790h != null) {
                g();
            } else {
                int[] iArr2 = e2.a.f3538a;
                i();
            }
            return false;
        }
        int i4 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i5 = iMax > 0 ? iMax / 2 : 0;
        if (this.f2790h != null) {
            Rect rect = new Rect();
            this.f2790h.getPadding(rect);
            if (rect.top == i5 && rect.bottom == i5 && rect.left == i4 && rect.right == i4) {
                int[] iArr3 = e2.a.f3538a;
                i();
                return true;
            }
        }
        if (getMinHeight() != i3) {
            setMinHeight(i3);
        }
        if (getMinWidth() != i3) {
            setMinWidth(i3);
        }
        this.f2790h = new InsetDrawable((Drawable) this.f2789g, i4, i5, i4, i5);
        int[] iArr4 = e2.a.f3538a;
        i();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005a  */
    /* JADX WARN: Code duplicated, block: B:40:0x00af  */
    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        boolean z3;
        boolean z4;
        int i3;
        if (motionEvent.getAction() == 10) {
            try {
                Field declaredField = o0.a.class.getDeclaredField("m");
                declaredField.setAccessible(true);
                if (((Integer) declaredField.get(this.f2801s)).intValue() != Integer.MIN_VALUE) {
                    Method declaredMethod = o0.a.class.getDeclaredMethod("v", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(this.f2801s, Integer.MIN_VALUE);
                    z3 = true;
                } else {
                    z3 = false;
                }
            } catch (IllegalAccessException e4) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e4);
            } catch (NoSuchFieldException e5) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e5);
            } catch (NoSuchMethodException e6) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e6);
            } catch (InvocationTargetException e7) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e7);
            }
        } else {
            z3 = false;
        }
        if (z3) {
            return true;
        }
        b bVar = this.f2801s;
        if (bVar.f4464h.isEnabled() && bVar.f4464h.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                int iW = bVar.w(motionEvent.getX(), motionEvent.getY());
                int i4 = bVar.f4469m;
                if (i4 != iW) {
                    bVar.f4469m = iW;
                    bVar.u(iW, 128);
                    bVar.u(i4, 256);
                }
                if (iW != Integer.MIN_VALUE) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            } else if (action == 10 && (i3 = bVar.f4469m) != Integer.MIN_VALUE) {
                if (i3 != Integer.MIN_VALUE) {
                    bVar.f4469m = Integer.MIN_VALUE;
                    bVar.u(Integer.MIN_VALUE, 128);
                    bVar.u(i3, 256);
                }
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        return z4 || super.dispatchHoverEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i3;
        b bVar = this.f2801s;
        Objects.requireNonNull(bVar);
        boolean zN = false;
        int i4 = 0;
        zN = false;
        zN = false;
        zN = false;
        zN = false;
        zN = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i5 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i5 = 33;
                                } else if (keyCode == 21) {
                                    i5 = 17;
                                } else if (keyCode != 22) {
                                    i5 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z3 = false;
                                while (i4 < repeatCount && bVar.n(i5, null)) {
                                    i4++;
                                    z3 = true;
                                }
                                zN = z3;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i3 = bVar.f4468l;
                                if (i3 != Integer.MIN_VALUE) {
                                    bVar.p(i3, 16, null);
                                }
                                zN = true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i3 = bVar.f4468l;
                    if (i3 != Integer.MIN_VALUE) {
                        bVar.p(i3, 16, null);
                    }
                    zN = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                zN = bVar.n(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                zN = bVar.n(1, null);
            }
        }
        if (!zN || this.f2801s.f4468l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.g, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        int i3;
        super.drawableStateChanged();
        com.google.android.material.chip.a aVar = this.f2789g;
        boolean zD0 = false;
        int i4 = 0;
        zD0 = false;
        if (aVar != null && com.google.android.material.chip.a.H(aVar.P)) {
            com.google.android.material.chip.a aVar2 = this.f2789g;
            ?? IsEnabled = isEnabled();
            if (this.f2797o) {
                i3 = IsEnabled;
                i3 = IsEnabled + 1;
            }
            i3 = IsEnabled;
            int i5 = i3;
            if (this.f2796n) {
                i5 = i3 + 1;
            }
            int i6 = i5;
            if (this.f2795m) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (isChecked()) {
                i7 = i6 + 1;
            }
            int[] iArr = new int[i7];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i4 = 1;
            }
            if (this.f2797o) {
                iArr[i4] = 16842908;
                i4++;
            }
            if (this.f2796n) {
                iArr[i4] = 16843623;
                i4++;
            }
            if (this.f2795m) {
                iArr[i4] = 16842919;
                i4++;
            }
            if (isChecked()) {
                iArr[i4] = 16842913;
            }
            zD0 = aVar2.d0(iArr);
        }
        if (zD0) {
            invalidate();
        }
    }

    public final boolean e() {
        com.google.android.material.chip.a aVar = this.f2789g;
        return (aVar == null || aVar.E() == null) ? false : true;
    }

    public boolean f() {
        com.google.android.material.chip.a aVar = this.f2789g;
        return aVar != null && aVar.U;
    }

    public final void g() {
        if (this.f2790h != null) {
            this.f2790h = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            int[] iArr = e2.a.f3538a;
            i();
        }
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f2790h;
        return insetDrawable == null ? this.f2789g : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.W;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.X;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.C;
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return Math.max(0.0f, aVar.D());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f2789g;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.f2826h0;
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar == null || (drawable = aVar.K) == null) {
            return null;
        }
        return c0.a.a(drawable);
    }

    public float getChipIconSize() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.M;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.L;
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.D;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.f2819a0;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.F;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.G;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.E();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.T;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.f2825g0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.S;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.f2824f0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.R;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.G0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        b bVar = this.f2801s;
        if (bVar.f4468l == 1 || bVar.f4467k == 1) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public i1.g getHideMotionSpec() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.Z;
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.f2821c0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.f2820b0;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.H;
        }
        return null;
    }

    public i getShapeAppearanceModel() {
        return this.f2789g.f3819d.f3842a;
    }

    public i1.g getShowMotionSpec() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.Y;
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.f2823e0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            return aVar.f2822d0;
        }
        return 0.0f;
    }

    public final void h() {
        if (e()) {
            com.google.android.material.chip.a aVar = this.f2789g;
            if ((aVar != null && aVar.O) && this.f2792j != null) {
                o.p(this, this.f2801s);
                return;
            }
        }
        o.p(this, null);
    }

    public final void i() {
        this.f2791i = new RippleDrawable(e2.a.b(this.f2789g.H), getBackgroundDrawable(), null);
        this.f2789g.m0(false);
        RippleDrawable rippleDrawable = this.f2791i;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        setBackground(rippleDrawable);
        j();
    }

    public final void j() {
        com.google.android.material.chip.a aVar;
        if (TextUtils.isEmpty(getText()) || (aVar = this.f2789g) == null) {
            return;
        }
        int iC = (int) (aVar.C() + aVar.f2826h0 + aVar.f2823e0);
        com.google.android.material.chip.a aVar2 = this.f2789g;
        int iZ = (int) (aVar2.z() + aVar2.f2819a0 + aVar2.f2822d0);
        if (this.f2790h != null) {
            Rect rect = new Rect();
            this.f2790h.getPadding(rect);
            iZ += rect.left;
            iC += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        setPaddingRelative(iZ, paddingTop, iC, paddingBottom);
    }

    public final void k() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            paint.drawableState = aVar.getState();
        }
        f textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.f2804v);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        q.q(this, this.f2789g);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 2);
        if (isChecked()) {
            CheckBox.mergeDrawableStates(iArrOnCreateDrawableState, f2787x);
        }
        if (f()) {
            CheckBox.mergeDrawableStates(iArrOnCreateDrawableState, f2788y);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z3, int i3, Rect rect) {
        super.onFocusChanged(z3, i3, rect);
        b bVar = this.f2801s;
        int i4 = bVar.f4468l;
        if (i4 != Integer.MIN_VALUE) {
            bVar.k(i4);
        }
        if (z3) {
            bVar.n(i3, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (f() || isClickable()) {
            accessibilityNodeInfo.setClassName(f() ? "android.widget.CompoundButton" : "android.widget.Button");
        } else {
            accessibilityNodeInfo.setClassName("android.view.View");
        }
        accessibilityNodeInfo.setCheckable(f());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            if (chipGroup.f5354f) {
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    if (i4 >= chipGroup.getChildCount()) {
                        i5 = -1;
                        break;
                    }
                    if (chipGroup.getChildAt(i4) instanceof Chip) {
                        if (((Chip) chipGroup.getChildAt(i4)) == this) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                    i4++;
                }
                i3 = i5;
            } else {
                i3 = -1;
            }
            Object tag = getTag(xyz.aethersx2.custom.R.id.row_index_key);
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) j0.b.c.a(tag instanceof Integer ? ((Integer) tag).intValue() : -1, 1, i3, 1, false, isChecked()).f4181a);
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i3) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public void onRtlPropertiesChanged(int i3) {
        super.onRtlPropertiesChanged(i3);
        if (this.f2799q != i3) {
            this.f2799q = i3;
            j();
        }
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.f2795m) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z3 = true;
                }
                z3 = false;
            } else {
                if (this.f2795m) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.f2792j;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    this.f2801s.u(1, 1);
                    z3 = true;
                }
                setCloseIconPressed(false);
            }
            z3 = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z3 = true;
        } else {
            z3 = false;
        }
        return z3 || super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f2791i) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.g, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f2791i) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.g, android.view.View
    public void setBackgroundResource(int i3) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.K(z3);
        }
    }

    public void setCheckableResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.K(aVar.f2827i0.getResources().getBoolean(i3));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z3) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar == null) {
            this.f2794l = z3;
            return;
        }
        if (aVar.U) {
            boolean zIsChecked = isChecked();
            super.setChecked(z3);
            if (zIsChecked == z3 || (onCheckedChangeListener = this.f2793k) == null) {
                return;
            }
            onCheckedChangeListener.onCheckedChanged(this, z3);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.L(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z3) {
        setCheckedIconVisible(z3);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i3) {
        setCheckedIconVisible(i3);
    }

    public void setCheckedIconResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.L(f.a.a(aVar.f2827i0, i3));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.M(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            Context context = aVar.f2827i0;
            ThreadLocal<TypedValue> threadLocal = f.a.f3719a;
            aVar.M(context.getColorStateList(i3));
        }
    }

    public void setCheckedIconVisible(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.N(aVar.f2827i0.getResources().getBoolean(i3));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar == null || aVar.C == colorStateList) {
            return;
        }
        aVar.C = colorStateList;
        aVar.onStateChange(aVar.getState());
    }

    public void setChipBackgroundColorResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            Context context = aVar.f2827i0;
            ThreadLocal<TypedValue> threadLocal = f.a.f3719a;
            aVar.O(context.getColorStateList(i3));
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f4) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.P(f4);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.P(aVar.f2827i0.getResources().getDimension(i3));
        }
    }

    public void setChipDrawable(com.google.android.material.chip.a aVar) {
        com.google.android.material.chip.a aVar2 = this.f2789g;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.F0 = new WeakReference<>(null);
            }
            this.f2789g = aVar;
            aVar.H0 = false;
            Objects.requireNonNull(aVar);
            aVar.F0 = new WeakReference<>(this);
            d(this.f2800r);
        }
    }

    public void setChipEndPadding(float f4) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar == null || aVar.f2826h0 == f4) {
            return;
        }
        aVar.f2826h0 = f4;
        aVar.invalidateSelf();
        aVar.I();
    }

    public void setChipEndPaddingResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.Q(aVar.f2827i0.getResources().getDimension(i3));
        }
    }

    public void setChipIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.R(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z3) {
        setChipIconVisible(z3);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i3) {
        setChipIconVisible(i3);
    }

    public void setChipIconResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.R(f.a.a(aVar.f2827i0, i3));
        }
    }

    public void setChipIconSize(float f4) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.S(f4);
        }
    }

    public void setChipIconSizeResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.S(aVar.f2827i0.getResources().getDimension(i3));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.T(colorStateList);
        }
    }

    public void setChipIconTintResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            Context context = aVar.f2827i0;
            ThreadLocal<TypedValue> threadLocal = f.a.f3719a;
            aVar.T(context.getColorStateList(i3));
        }
    }

    public void setChipIconVisible(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.U(aVar.f2827i0.getResources().getBoolean(i3));
        }
    }

    public void setChipMinHeight(float f4) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar == null || aVar.D == f4) {
            return;
        }
        aVar.D = f4;
        aVar.invalidateSelf();
        aVar.I();
    }

    public void setChipMinHeightResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.V(aVar.f2827i0.getResources().getDimension(i3));
        }
    }

    public void setChipStartPadding(float f4) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar == null || aVar.f2819a0 == f4) {
            return;
        }
        aVar.f2819a0 = f4;
        aVar.invalidateSelf();
        aVar.I();
    }

    public void setChipStartPaddingResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.W(aVar.f2827i0.getResources().getDimension(i3));
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.X(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            Context context = aVar.f2827i0;
            ThreadLocal<TypedValue> threadLocal = f.a.f3719a;
            aVar.X(context.getColorStateList(i3));
        }
    }

    public void setChipStrokeWidth(float f4) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.Y(f4);
        }
    }

    public void setChipStrokeWidthResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.Y(aVar.f2827i0.getResources().getDimension(i3));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i3) {
        setText(getResources().getString(i3));
    }

    public void setCloseIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.Z(drawable);
        }
        h();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar == null || aVar.T == charSequence) {
            return;
        }
        g0.a aVarC = g0.a.c();
        aVar.T = aVarC.d(charSequence, aVarC.f3795c, true);
        aVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z3) {
        setCloseIconVisible(z3);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i3) {
        setCloseIconVisible(i3);
    }

    public void setCloseIconEndPadding(float f4) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.a0(f4);
        }
    }

    public void setCloseIconEndPaddingResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.a0(aVar.f2827i0.getResources().getDimension(i3));
        }
    }

    public void setCloseIconResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.Z(f.a.a(aVar.f2827i0, i3));
        }
        h();
    }

    public void setCloseIconSize(float f4) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.b0(f4);
        }
    }

    public void setCloseIconSizeResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.b0(aVar.f2827i0.getResources().getDimension(i3));
        }
    }

    public void setCloseIconStartPadding(float f4) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.c0(f4);
        }
    }

    public void setCloseIconStartPaddingResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.c0(aVar.f2827i0.getResources().getDimension(i3));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.e0(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            Context context = aVar.f2827i0;
            ThreadLocal<TypedValue> threadLocal = f.a.f3719a;
            aVar.e0(context.getColorStateList(i3));
        }
    }

    public void setCloseIconVisible(int i3) {
        setCloseIconVisible(getResources().getBoolean(i3));
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i3, int i4, int i5, int i6) {
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i5 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i3, i4, i5, i6);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i3, int i4, int i5, int i6) {
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i5 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i3, i4, i5, i6);
    }

    @Override // android.view.View
    public void setElevation(float f4) {
        super.setElevation(f4);
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            g2.f.b bVar = aVar.f3819d;
            if (bVar.f3856o != f4) {
                bVar.f3856o = f4;
                aVar.w();
            }
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f2789g == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.G0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z3) {
        this.f2798p = z3;
        d(this.f2800r);
    }

    @Override // android.widget.TextView
    public void setGravity(int i3) {
        if (i3 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i3);
        }
    }

    public void setHideMotionSpec(i1.g gVar) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.Z = gVar;
        }
    }

    public void setHideMotionSpecResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.Z = i1.g.b(aVar.f2827i0, i3);
        }
    }

    public void setIconEndPadding(float f4) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.g0(f4);
        }
    }

    public void setIconEndPaddingResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.g0(aVar.f2827i0.getResources().getDimension(i3));
        }
    }

    public void setIconStartPadding(float f4) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.h0(f4);
        }
    }

    public void setIconStartPaddingResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.h0(aVar.f2827i0.getResources().getDimension(i3));
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i3) {
        if (this.f2789g == null) {
            return;
        }
        super.setLayoutDirection(i3);
    }

    @Override // android.widget.TextView
    public void setLines(int i3) {
        if (i3 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i3);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i3) {
        if (i3 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i3);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i3) {
        super.setMaxWidth(i3);
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.I0 = i3;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i3) {
        if (i3 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i3);
    }

    public void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f2793k = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f2792j = onClickListener;
        h();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.i0(colorStateList);
        }
        if (this.f2789g.D0) {
            return;
        }
        i();
    }

    public void setRippleColorResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            Context context = aVar.f2827i0;
            ThreadLocal<TypedValue> threadLocal = f.a.f3719a;
            aVar.i0(context.getColorStateList(i3));
            if (this.f2789g.D0) {
                return;
            }
            i();
        }
    }

    @Override // g2.m
    public void setShapeAppearanceModel(i iVar) {
        com.google.android.material.chip.a aVar = this.f2789g;
        aVar.f3819d.f3842a = iVar;
        aVar.invalidateSelf();
    }

    public void setShowMotionSpec(i1.g gVar) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.Y = gVar;
        }
    }

    public void setShowMotionSpecResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.Y = i1.g.b(aVar.f2827i0, i3);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z3) {
        if (!z3) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z3);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(aVar.H0 ? null : charSequence, bufferType);
        com.google.android.material.chip.a aVar2 = this.f2789g;
        if (aVar2 != null) {
            aVar2.j0(charSequence);
        }
    }

    public void setTextAppearance(f fVar) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.f2833o0.b(fVar, aVar.f2827i0);
        }
        k();
    }

    public void setTextAppearanceResource(int i3) {
        setTextAppearance(getContext(), i3);
    }

    public void setTextEndPadding(float f4) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar == null || aVar.f2823e0 == f4) {
            return;
        }
        aVar.f2823e0 = f4;
        aVar.invalidateSelf();
        aVar.I();
    }

    public void setTextEndPaddingResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.k0(aVar.f2827i0.getResources().getDimension(i3));
        }
    }

    public void setTextStartPadding(float f4) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar == null || aVar.f2822d0 == f4) {
            return;
        }
        aVar.f2822d0 = f4;
        aVar.invalidateSelf();
        aVar.I();
    }

    public void setTextStartPaddingResource(int i3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.l0(aVar.f2827i0.getResources().getDimension(i3));
        }
    }

    public void setCloseIconVisible(boolean z3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.f0(z3);
        }
        h();
    }

    public void setCheckedIconVisible(boolean z3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.N(z3);
        }
    }

    public void setChipIconVisible(boolean z3) {
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.U(z3);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.f2833o0.b(new f(aVar.f2827i0, i3), aVar.f2827i0);
        }
        k();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i3) {
        super.setTextAppearance(i3);
        com.google.android.material.chip.a aVar = this.f2789g;
        if (aVar != null) {
            aVar.f2833o0.b(new f(aVar.f2827i0, i3), aVar.f2827i0);
        }
        k();
    }
}

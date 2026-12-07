package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z0 f858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z0 f859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z0 f860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public z0 f861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public z0 f862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public z0 f863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public z0 f864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b0 f865i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f866j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f867k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Typeface f868l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f869m;

    public class a extends a0.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f871b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ WeakReference f872c;

        public a(int i3, int i4, WeakReference weakReference) {
            this.f870a = i3;
            this.f871b = i4;
            this.f872c = weakReference;
        }

        @Override // a0.b.a
        public void d(int i3) {
        }

        @Override // a0.b.a
        public void e(Typeface typeface) {
            int i3;
            if (Build.VERSION.SDK_INT >= 28 && (i3 = this.f870a) != -1) {
                typeface = Typeface.create(typeface, i3, (this.f871b & 2) != 0);
            }
            y yVar = y.this;
            WeakReference weakReference = this.f872c;
            if (yVar.f869m) {
                yVar.f868l = typeface;
                TextView textView = (TextView) weakReference.get();
                if (textView != null) {
                    WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                    if (textView.isAttachedToWindow()) {
                        textView.post(new z(yVar, textView, typeface, yVar.f866j));
                    } else {
                        textView.setTypeface(typeface, yVar.f866j);
                    }
                }
            }
        }
    }

    public y(TextView textView) {
        this.f857a = textView;
        this.f865i = new b0(textView);
    }

    public static z0 c(Context context, j jVar, int i3) {
        ColorStateList colorStateListD = jVar.d(context, i3);
        if (colorStateListD == null) {
            return null;
        }
        z0 z0Var = new z0();
        z0Var.f881d = true;
        z0Var.f878a = colorStateListD;
        return z0Var;
    }

    public final void a(Drawable drawable, z0 z0Var) {
        if (drawable == null || z0Var == null) {
            return;
        }
        j.f(drawable, z0Var, this.f857a.getDrawableState());
    }

    public void b() {
        if (this.f858b != null || this.f859c != null || this.f860d != null || this.f861e != null) {
            Drawable[] compoundDrawables = this.f857a.getCompoundDrawables();
            a(compoundDrawables[0], this.f858b);
            a(compoundDrawables[1], this.f859c);
            a(compoundDrawables[2], this.f860d);
            a(compoundDrawables[3], this.f861e);
        }
        if (this.f862f == null && this.f863g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f857a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f862f);
        a(compoundDrawablesRelative[2], this.f863g);
    }

    public boolean d() {
        b0 b0Var = this.f865i;
        return b0Var.i() && b0Var.f582a != 0;
    }

    /* JADX WARN: Code duplicated, block: B:207:0x036a  */
    @SuppressLint({"NewApi"})
    public void e(AttributeSet attributeSet, int i3) {
        boolean zA;
        boolean z3;
        String strM;
        String strM2;
        int i4;
        Drawable drawableB;
        int i5;
        ColorStateList colorStateList;
        int resourceId;
        int i6;
        int resourceId2;
        int i7;
        Context context = this.f857a.getContext();
        j jVarA = j.a();
        int[] iArr = d.b.f3289h;
        b1 b1VarQ = b1.q(context, attributeSet, iArr, i3, 0);
        TextView textView = this.f857a;
        i0.o.o(textView, textView.getContext(), iArr, attributeSet, b1VarQ.f594b, i3, 0);
        int iL = b1VarQ.l(0, -1);
        if (b1VarQ.o(3)) {
            this.f858b = c(context, jVarA, b1VarQ.l(3, 0));
        }
        if (b1VarQ.o(1)) {
            this.f859c = c(context, jVarA, b1VarQ.l(1, 0));
        }
        if (b1VarQ.o(4)) {
            this.f860d = c(context, jVarA, b1VarQ.l(4, 0));
        }
        if (b1VarQ.o(2)) {
            this.f861e = c(context, jVarA, b1VarQ.l(2, 0));
        }
        int i8 = Build.VERSION.SDK_INT;
        if (b1VarQ.o(5)) {
            this.f862f = c(context, jVarA, b1VarQ.l(5, 0));
        }
        if (b1VarQ.o(6)) {
            this.f863g = c(context, jVarA, b1VarQ.l(6, 0));
        }
        b1VarQ.f594b.recycle();
        boolean z4 = this.f857a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iL != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iL, d.b.f3304w);
            b1 b1Var = new b1(context, typedArrayObtainStyledAttributes);
            if (z4 || !b1Var.o(14)) {
                zA = false;
                z3 = false;
            } else {
                zA = b1Var.a(14, false);
                z3 = true;
            }
            m(context, b1Var);
            if (b1Var.o(15)) {
                strM2 = b1Var.m(15);
                i7 = 13;
            } else {
                i7 = 13;
                strM2 = null;
            }
            strM = b1Var.o(i7) ? b1Var.m(i7) : null;
            typedArrayObtainStyledAttributes.recycle();
        } else {
            zA = false;
            z3 = false;
            strM = null;
            strM2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, d.b.f3304w, i3, 0);
        b1 b1Var2 = new b1(context, typedArrayObtainStyledAttributes2);
        if (!z4 && b1Var2.o(14)) {
            zA = b1Var2.a(14, false);
            z3 = true;
        }
        if (b1Var2.o(15)) {
            strM2 = b1Var2.m(15);
        }
        if (b1Var2.o(13)) {
            strM = b1Var2.m(13);
        }
        if (i8 >= 28 && b1Var2.o(0) && b1Var2.f(0, -1) == 0) {
            this.f857a.setTextSize(0, 0.0f);
        }
        m(context, b1Var2);
        typedArrayObtainStyledAttributes2.recycle();
        if (!z4 && z3) {
            this.f857a.setAllCaps(zA);
        }
        Typeface typeface = this.f868l;
        if (typeface != null) {
            if (this.f867k == -1) {
                this.f857a.setTypeface(typeface, this.f866j);
            } else {
                this.f857a.setTypeface(typeface);
            }
        }
        if (strM != null) {
            this.f857a.setFontVariationSettings(strM);
        }
        if (strM2 != null) {
            this.f857a.setTextLocales(LocaleList.forLanguageTags(strM2));
        }
        b0 b0Var = this.f865i;
        Context context2 = b0Var.f591j;
        int[] iArr2 = d.b.f3290i;
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr2, i3, 0);
        TextView textView2 = b0Var.f590i;
        i0.o.o(textView2, textView2.getContext(), iArr2, attributeSet, typedArrayObtainStyledAttributes3, i3, 0);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            b0Var.f582a = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(1) ? typedArrayObtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes3.hasValue(3) && (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr3 = new int[length];
            if (length > 0) {
                for (int i9 = 0; i9 < length; i9++) {
                    iArr3[i9] = typedArrayObtainTypedArray.getDimensionPixelSize(i9, -1);
                }
                b0Var.f587f = b0Var.b(iArr3);
                b0Var.h();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!b0Var.i()) {
            b0Var.f582a = 0;
        } else if (b0Var.f582a == 1) {
            if (!b0Var.f588g) {
                DisplayMetrics displayMetrics = b0Var.f591j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i6 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i6 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i6, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                b0Var.j(dimension2, dimension3, dimension);
            }
            b0Var.g();
        }
        if (l0.b.f4334b) {
            b0 b0Var2 = this.f865i;
            if (b0Var2.f582a != 0) {
                int[] iArr4 = b0Var2.f587f;
                if (iArr4.length > 0) {
                    if (this.f857a.getAutoSizeStepGranularity() != -1.0f) {
                        this.f857a.setAutoSizeTextTypeUniformWithConfiguration(Math.round(this.f865i.f585d), Math.round(this.f865i.f586e), Math.round(this.f865i.f584c), 0);
                    } else {
                        this.f857a.setAutoSizeTextTypeUniformWithPresetSizes(iArr4, 0);
                    }
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, d.b.f3290i);
        int resourceId3 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        if (resourceId3 != -1) {
            drawableB = jVarA.b(context, resourceId3);
            i4 = 13;
        } else {
            i4 = 13;
            drawableB = null;
        }
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(i4, -1);
        Drawable drawableB2 = resourceId4 != -1 ? jVarA.b(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableB3 = resourceId5 != -1 ? jVarA.b(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableB4 = resourceId6 != -1 ? jVarA.b(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableB5 = resourceId7 != -1 ? jVarA.b(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableB6 = resourceId8 != -1 ? jVarA.b(context, resourceId8) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] compoundDrawablesRelative = this.f857a.getCompoundDrawablesRelative();
            TextView textView3 = this.f857a;
            if (drawableB5 == null) {
                drawableB5 = compoundDrawablesRelative[0];
            }
            if (drawableB2 == null) {
                drawableB2 = compoundDrawablesRelative[1];
            }
            if (drawableB6 == null) {
                drawableB6 = compoundDrawablesRelative[2];
            }
            if (drawableB4 == null) {
                drawableB4 = compoundDrawablesRelative[3];
            }
            textView3.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] compoundDrawablesRelative2 = this.f857a.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative2[0] == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = this.f857a.getCompoundDrawables();
                TextView textView4 = this.f857a;
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView4.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                TextView textView5 = this.f857a;
                Drawable drawable = compoundDrawablesRelative2[0];
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawablesRelative2[1];
                }
                Drawable drawable2 = compoundDrawablesRelative2[2];
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawablesRelative2[3];
                }
                textView5.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableB2, drawable2, drawableB4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            } else {
                ThreadLocal<TypedValue> threadLocal = f.a.f3719a;
                colorStateList = context.getColorStateList(resourceId);
                if (colorStateList == null) {
                    colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
                }
            }
            TextView textView6 = this.f857a;
            Objects.requireNonNull(textView6);
            textView6.setCompoundDrawableTintList(colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            i5 = -1;
            PorterDuff.Mode modeC = f0.c(typedArrayObtainStyledAttributes4.getInt(12, -1), null);
            TextView textView7 = this.f857a;
            Objects.requireNonNull(textView7);
            textView7.setCompoundDrawableTintMode(modeC);
        } else {
            i5 = -1;
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(14, i5);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(17, i5);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, i5);
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize != i5) {
            l0.d.b(this.f857a, dimensionPixelSize);
        }
        if (dimensionPixelSize2 != i5) {
            l0.d.c(this.f857a, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != i5) {
            l0.d.d(this.f857a, dimensionPixelSize3);
        }
    }

    public void f(Context context, int i3) {
        String strM;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, d.b.f3304w);
        b1 b1Var = new b1(context, typedArrayObtainStyledAttributes);
        if (b1Var.o(14)) {
            this.f857a.setAllCaps(b1Var.a(14, false));
        }
        if (b1Var.o(0) && b1Var.f(0, -1) == 0) {
            this.f857a.setTextSize(0, 0.0f);
        }
        m(context, b1Var);
        if (b1Var.o(13) && (strM = b1Var.m(13)) != null) {
            this.f857a.setFontVariationSettings(strM);
        }
        typedArrayObtainStyledAttributes.recycle();
        Typeface typeface = this.f868l;
        if (typeface != null) {
            this.f857a.setTypeface(typeface, this.f866j);
        }
    }

    public void g(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i3 >= 30) {
            editorInfo.setInitialSurroundingSubText(text, 0);
            return;
        }
        Objects.requireNonNull(text);
        if (i3 >= 30) {
            editorInfo.setInitialSurroundingSubText(text, 0);
            return;
        }
        int i4 = editorInfo.initialSelStart;
        int i5 = editorInfo.initialSelEnd;
        int i6 = i4 > i5 ? i5 + 0 : i4 + 0;
        int i7 = i4 > i5 ? i4 - 0 : i5 + 0;
        int length = text.length();
        if (i6 < 0 || i7 > length) {
            k0.a.b(editorInfo, null, 0, 0);
            return;
        }
        int i8 = editorInfo.inputType & 4095;
        if (i8 == 129 || i8 == 225 || i8 == 18) {
            k0.a.b(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            k0.a.b(editorInfo, text, i6, i7);
            return;
        }
        int i9 = i7 - i6;
        int i10 = i9 > 1024 ? 0 : i9;
        int i11 = 2048 - i10;
        int iMin = Math.min(text.length() - i7, i11 - Math.min(i6, (int) (((double) i11) * 0.8d)));
        int iMin2 = Math.min(i6, i11 - iMin);
        int i12 = i6 - iMin2;
        if (k0.a.a(text, i12, 0)) {
            i12++;
            iMin2--;
        }
        if (k0.a.a(text, (i7 + iMin) - 1, 1)) {
            iMin--;
        }
        CharSequence charSequenceConcat = i10 != i9 ? TextUtils.concat(text.subSequence(i12, i12 + iMin2), text.subSequence(i7, iMin + i7)) : text.subSequence(i12, iMin2 + i10 + iMin + i12);
        int i13 = iMin2 + 0;
        k0.a.b(editorInfo, charSequenceConcat, i13, i10 + i13);
    }

    public void h(int i3, int i4, int i5, int i6) {
        b0 b0Var = this.f865i;
        if (b0Var.i()) {
            DisplayMetrics displayMetrics = b0Var.f591j.getResources().getDisplayMetrics();
            b0Var.j(TypedValue.applyDimension(i6, i3, displayMetrics), TypedValue.applyDimension(i6, i4, displayMetrics), TypedValue.applyDimension(i6, i5, displayMetrics));
            if (b0Var.g()) {
                b0Var.a();
            }
        }
    }

    public void i(int[] iArr, int i3) {
        b0 b0Var = this.f865i;
        if (b0Var.i()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i3 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = b0Var.f591j.getResources().getDisplayMetrics();
                    for (int i4 = 0; i4 < length; i4++) {
                        iArrCopyOf[i4] = Math.round(TypedValue.applyDimension(i3, iArr[i4], displayMetrics));
                    }
                }
                b0Var.f587f = b0Var.b(iArrCopyOf);
                if (!b0Var.h()) {
                    StringBuilder sbA = android.support.v4.media.b.a("None of the preset sizes is valid: ");
                    sbA.append(Arrays.toString(iArr));
                    throw new IllegalArgumentException(sbA.toString());
                }
            } else {
                b0Var.f588g = false;
            }
            if (b0Var.g()) {
                b0Var.a();
            }
        }
    }

    public void j(int i3) {
        b0 b0Var = this.f865i;
        if (b0Var.i()) {
            if (i3 == 0) {
                b0Var.f582a = 0;
                b0Var.f585d = -1.0f;
                b0Var.f586e = -1.0f;
                b0Var.f584c = -1.0f;
                b0Var.f587f = new int[0];
                b0Var.f583b = false;
                return;
            }
            if (i3 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i3);
            }
            DisplayMetrics displayMetrics = b0Var.f591j.getResources().getDisplayMetrics();
            b0Var.j(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (b0Var.g()) {
                b0Var.a();
            }
        }
    }

    public void k(ColorStateList colorStateList) {
        if (this.f864h == null) {
            this.f864h = new z0();
        }
        z0 z0Var = this.f864h;
        z0Var.f878a = colorStateList;
        z0Var.f881d = colorStateList != null;
        this.f858b = z0Var;
        this.f859c = z0Var;
        this.f860d = z0Var;
        this.f861e = z0Var;
        this.f862f = z0Var;
        this.f863g = z0Var;
    }

    public void l(PorterDuff.Mode mode) {
        if (this.f864h == null) {
            this.f864h = new z0();
        }
        z0 z0Var = this.f864h;
        z0Var.f879b = mode;
        z0Var.f880c = mode != null;
        this.f858b = z0Var;
        this.f859c = z0Var;
        this.f860d = z0Var;
        this.f861e = z0Var;
        this.f862f = z0Var;
        this.f863g = z0Var;
    }

    public final void m(Context context, b1 b1Var) {
        String strM;
        this.f866j = b1Var.j(2, this.f866j);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            int iJ = b1Var.j(11, -1);
            this.f867k = iJ;
            if (iJ != -1) {
                this.f866j = (this.f866j & 2) | 0;
            }
        }
        if (!b1Var.o(10) && !b1Var.o(12)) {
            if (b1Var.o(1)) {
                this.f869m = false;
                int iJ2 = b1Var.j(1, 1);
                if (iJ2 == 1) {
                    this.f868l = Typeface.SANS_SERIF;
                    return;
                } else if (iJ2 == 2) {
                    this.f868l = Typeface.SERIF;
                    return;
                } else {
                    if (iJ2 != 3) {
                        return;
                    }
                    this.f868l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f868l = null;
        int i4 = b1Var.o(12) ? 12 : 10;
        int i5 = this.f867k;
        int i6 = this.f866j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceI = b1Var.i(i4, this.f866j, new a(i5, i6, new WeakReference(this.f857a)));
                if (typefaceI != null) {
                    if (i3 < 28 || this.f867k == -1) {
                        this.f868l = typefaceI;
                    } else {
                        this.f868l = Typeface.create(Typeface.create(typefaceI, 0), this.f867k, (this.f866j & 2) != 0);
                    }
                }
                this.f869m = this.f868l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f868l != null || (strM = b1Var.m(i4)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f867k == -1) {
            this.f868l = Typeface.create(strM, this.f866j);
        } else {
            this.f868l = Typeface.create(Typeface.create(strM, 0), this.f867k, (this.f866j & 2) != 0);
        }
    }
}

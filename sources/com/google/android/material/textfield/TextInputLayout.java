package com.google.android.material.textfield;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.a0;
import androidx.appcompat.widget.b1;
import androidx.appcompat.widget.f0;
import androidx.appcompat.widget.j;
import com.google.android.material.internal.CheckableImageButton;
import g2.i;
import i0.o;
import i0.r;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.WeakHashMap;
import k2.k;
import k2.l;
import xyz.aethersx2.custom.R;
import z1.p;
import z1.t;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {
    public final TextView A;
    public int A0;
    public CharSequence B;
    public int B0;
    public final TextView C;
    public ColorStateList C0;
    public boolean D;
    public int D0;
    public CharSequence E;
    public int E0;
    public boolean F;
    public int F0;
    public g2.f G;
    public int G0;
    public g2.f H;
    public int H0;
    public i I;
    public boolean I0;
    public final int J;
    public final z1.c J0;
    public int K;
    public boolean K0;
    public int L;
    public boolean L0;
    public int M;
    public ValueAnimator M0;
    public int N;
    public boolean N0;
    public int O;
    public boolean O0;
    public int P;
    public int Q;
    public int R;
    public final Rect S;
    public final Rect T;
    public final RectF U;
    public Typeface V;
    public final CheckableImageButton W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ColorStateList f3115a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f3116b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public PorterDuff.Mode f3117c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FrameLayout f3118d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f3119d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f3120e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Drawable f3121e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f3122f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f3123f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final FrameLayout f3124g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public View.OnLongClickListener f3125g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public EditText f3126h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final LinkedHashSet<f> f3127h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f3128i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f3129i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3130j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final SparseArray<k> f3131j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3132k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final CheckableImageButton f3133k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final l f3134l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final LinkedHashSet<g> f3135l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3136m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public ColorStateList f3137m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3138n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f3139n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3140o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public PorterDuff.Mode f3141o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TextView f3142p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f3143p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3144q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public Drawable f3145q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3146r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f3147r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f3148s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public Drawable f3149s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3150t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public View.OnLongClickListener f3151t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public TextView f3152u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public View.OnLongClickListener f3153u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ColorStateList f3154v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final CheckableImageButton f3155v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f3156w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public ColorStateList f3157w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ColorStateList f3158x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public ColorStateList f3159x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f3160y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public ColorStateList f3161y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CharSequence f3162z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f3163z0;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.y(!textInputLayout.O0, false);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f3136m) {
                textInputLayout2.t(editable.length());
            }
            TextInputLayout textInputLayout3 = TextInputLayout.this;
            if (textInputLayout3.f3150t) {
                textInputLayout3.z(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f3133k0.performClick();
            TextInputLayout.this.f3133k0.jumpDrawablesToCurrentState();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f3126h.requestLayout();
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.J0.o(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends i0.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final TextInputLayout f3168d;

        public e(TextInputLayout textInputLayout) {
            this.f3168d = textInputLayout;
        }

        @Override // i0.a
        public void d(View view, j0.b bVar) {
            this.f4033a.onInitializeAccessibilityNodeInfo(view, bVar.f4163a);
            EditText editText = this.f3168d.getEditText();
            Editable text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f3168d.getHint();
            CharSequence error = this.f3168d.getError();
            CharSequence placeholderText = this.f3168d.getPlaceholderText();
            int counterMaxLength = this.f3168d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f3168d.getCounterOverflowDescription();
            boolean z3 = !TextUtils.isEmpty(text);
            boolean z4 = !TextUtils.isEmpty(hint);
            boolean z5 = !this.f3168d.I0;
            boolean z6 = !TextUtils.isEmpty(error);
            boolean z7 = z6 || !TextUtils.isEmpty(counterOverflowDescription);
            String string = z4 ? hint.toString() : "";
            if (z3) {
                bVar.f4163a.setText(text);
            } else if (!TextUtils.isEmpty(string)) {
                bVar.f4163a.setText(string);
                if (z5 && placeholderText != null) {
                    bVar.f4163a.setText(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                bVar.f4163a.setText(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                bVar.f4163a.setHintText(string);
                bVar.f4163a.setShowingHintText(!z3);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            bVar.f4163a.setMaxTextLength(counterMaxLength);
            if (z7) {
                if (!z6) {
                    error = counterOverflowDescription;
                }
                bVar.f4163a.setError(error);
            }
            if (editText != null) {
                editText.setLabelFor(R.id.textinput_helper_text);
            }
        }
    }

    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    public interface g {
        void a(TextInputLayout textInputLayout, int i3);
    }

    public static class h extends n0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CharSequence f3169f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f3170g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public CharSequence f3171h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public CharSequence f3172i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public CharSequence f3173j;

        public static class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new h[i3];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder sbA = android.support.v4.media.b.a("TextInputLayout.SavedState{");
            sbA.append(Integer.toHexString(System.identityHashCode(this)));
            sbA.append(" error=");
            sbA.append((Object) this.f3169f);
            sbA.append(" hint=");
            sbA.append((Object) this.f3171h);
            sbA.append(" helperText=");
            sbA.append((Object) this.f3172i);
            sbA.append(" placeholderText=");
            sbA.append((Object) this.f3173j);
            sbA.append("}");
            return sbA.toString();
        }

        @Override // n0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f4394d, i3);
            TextUtils.writeToParcel(this.f3169f, parcel, i3);
            parcel.writeInt(this.f3170g ? 1 : 0);
            TextUtils.writeToParcel(this.f3171h, parcel, i3);
            TextUtils.writeToParcel(this.f3172i, parcel, i3);
            TextUtils.writeToParcel(this.f3173j, parcel, i3);
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3169f = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f3170g = parcel.readInt() == 1;
            this.f3171h = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f3172i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f3173j = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        }
    }

    /* JADX WARN: Code duplicated, block: B:94:0x0505  */
    public TextInputLayout(Context context, AttributeSet attributeSet) {
        AttributeSet attributeSet2;
        super(l2.a.a(context, attributeSet, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout), attributeSet, R.attr.textInputStyle);
        this.f3130j = -1;
        this.f3132k = -1;
        this.f3134l = new l(this);
        this.S = new Rect();
        this.T = new Rect();
        this.U = new RectF();
        this.f3127h0 = new LinkedHashSet<>();
        this.f3129i0 = 0;
        SparseArray<k> sparseArray = new SparseArray<>();
        this.f3131j0 = sparseArray;
        this.f3135l0 = new LinkedHashSet<>();
        z1.c cVar = new z1.c(this);
        this.J0 = cVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f3118d = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(frameLayout);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.f3120e = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        frameLayout.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        this.f3122f = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.f3124g = frameLayout2;
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        TimeInterpolator timeInterpolator = i1.a.f4108a;
        cVar.I = timeInterpolator;
        cVar.k();
        cVar.H = timeInterpolator;
        cVar.k();
        cVar.n(8388659);
        int[] iArr = h1.a.J;
        p.a(context2, attributeSet, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout);
        p.b(context2, attributeSet, iArr, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout, 20, 18, 33, 38, 42);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout);
        b1 b1Var = new b1(context2, typedArrayObtainStyledAttributes);
        this.D = b1Var.a(41, true);
        setHint(b1Var.n(4));
        this.L0 = b1Var.a(40, true);
        this.K0 = b1Var.a(35, true);
        if (b1Var.o(3)) {
            setMinWidth(b1Var.f(3, -1));
        }
        if (b1Var.o(2)) {
            setMaxWidth(b1Var.f(2, -1));
        }
        this.I = i.b(context2, attributeSet, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout, new g2.a(0)).a();
        this.J = context2.getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.M = b1Var.e(7, 0);
        this.O = b1Var.f(14, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_default));
        this.P = b1Var.f(15, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.N = this.O;
        float fD = b1Var.d(11, -1.0f);
        float fD2 = b1Var.d(10, -1.0f);
        float fD3 = b1Var.d(8, -1.0f);
        float fD4 = b1Var.d(9, -1.0f);
        i iVar = this.I;
        Objects.requireNonNull(iVar);
        i.b bVar = new i.b(iVar);
        if (fD >= 0.0f) {
            bVar.f(fD);
        }
        if (fD2 >= 0.0f) {
            bVar.g(fD2);
        }
        if (fD3 >= 0.0f) {
            bVar.e(fD3);
        }
        if (fD4 >= 0.0f) {
            bVar.d(fD4);
        }
        this.I = bVar.a();
        ColorStateList colorStateListB = d2.c.b(context2, b1Var, 5);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.D0 = defaultColor;
            this.R = defaultColor;
            if (colorStateListB.isStateful()) {
                this.E0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.F0 = colorStateListB.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
                this.G0 = colorStateListB.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            } else {
                this.F0 = this.D0;
                ThreadLocal<TypedValue> threadLocal = f.a.f3719a;
                ColorStateList colorStateList = context2.getColorStateList(R.color.mtrl_filled_background_color);
                this.E0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
                this.G0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered}, -1);
            }
        } else {
            this.R = 0;
            this.D0 = 0;
            this.E0 = 0;
            this.F0 = 0;
            this.G0 = 0;
        }
        if (b1Var.o(1)) {
            ColorStateList colorStateListC = b1Var.c(1);
            this.f3161y0 = colorStateListC;
            this.f3159x0 = colorStateListC;
        }
        ColorStateList colorStateListB2 = d2.c.b(context2, b1Var, 12);
        this.B0 = b1Var.b(12, 0);
        Object obj = z.a.f5284a;
        this.f3163z0 = context2.getColor(R.color.mtrl_textinput_default_box_stroke_color);
        this.H0 = context2.getColor(R.color.mtrl_textinput_disabled_color);
        this.A0 = context2.getColor(R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListB2 != null) {
            setBoxStrokeColorStateList(colorStateListB2);
        }
        if (b1Var.o(13)) {
            setBoxStrokeErrorColor(d2.c.b(context2, b1Var, 13));
        }
        if (b1Var.l(42, -1) != -1) {
            setHintTextAppearance(b1Var.l(42, 0));
        }
        int iL = b1Var.l(33, 0);
        CharSequence charSequenceN = b1Var.n(28);
        boolean zA = b1Var.a(29, false);
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_end_icon, (ViewGroup) linearLayout2, false);
        this.f3155v0 = checkableImageButton;
        checkableImageButton.setId(R.id.text_input_error_icon);
        checkableImageButton.setVisibility(8);
        if (d2.c.e(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        if (b1Var.o(30)) {
            setErrorIconDrawable(b1Var.g(30));
        }
        if (b1Var.o(31)) {
            setErrorIconTintList(d2.c.b(context2, b1Var, 31));
        }
        if (b1Var.o(32)) {
            setErrorIconTintMode(t.c(b1Var.j(32, -1), null));
        }
        checkableImageButton.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        checkableImageButton.setImportantForAccessibility(2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int iL2 = b1Var.l(38, 0);
        boolean zA2 = b1Var.a(37, false);
        CharSequence charSequenceN2 = b1Var.n(36);
        int iL3 = b1Var.l(50, 0);
        CharSequence charSequenceN3 = b1Var.n(49);
        int iL4 = b1Var.l(53, 0);
        CharSequence charSequenceN4 = b1Var.n(52);
        int iL5 = b1Var.l(63, 0);
        CharSequence charSequenceN5 = b1Var.n(62);
        boolean zA3 = b1Var.a(16, false);
        setCounterMaxLength(b1Var.j(17, -1));
        this.f3146r = b1Var.l(20, 0);
        this.f3144q = b1Var.l(18, 0);
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) linearLayout, false);
        this.W = checkableImageButton2;
        checkableImageButton2.setVisibility(8);
        if (d2.c.e(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams()).setMarginEnd(0);
        }
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        if (b1Var.o(59)) {
            setStartIconDrawable(b1Var.g(59));
            if (b1Var.o(58)) {
                setStartIconContentDescription(b1Var.n(58));
            }
            setStartIconCheckable(b1Var.a(57, true));
        }
        if (b1Var.o(60)) {
            setStartIconTintList(d2.c.b(context2, b1Var, 60));
        }
        if (b1Var.o(61)) {
            setStartIconTintMode(t.c(b1Var.j(61, -1), null));
        }
        setBoxBackgroundMode(b1Var.j(6, 0));
        CheckableImageButton checkableImageButton3 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_end_icon, (ViewGroup) frameLayout2, false);
        this.f3133k0 = checkableImageButton3;
        frameLayout2.addView(checkableImageButton3);
        checkableImageButton3.setVisibility(8);
        if (d2.c.e(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton3.getLayoutParams()).setMarginStart(0);
        }
        sparseArray.append(-1, new k2.e(this));
        sparseArray.append(0, new k2.o(this));
        sparseArray.append(1, new com.google.android.material.textfield.c(this));
        sparseArray.append(2, new com.google.android.material.textfield.a(this));
        sparseArray.append(3, new com.google.android.material.textfield.b(this));
        if (b1Var.o(25)) {
            setEndIconMode(b1Var.j(25, 0));
            if (b1Var.o(24)) {
                setEndIconDrawable(b1Var.g(24));
            }
            if (b1Var.o(23)) {
                setEndIconContentDescription(b1Var.n(23));
            }
            setEndIconCheckable(b1Var.a(22, true));
        } else if (b1Var.o(46)) {
            setEndIconMode(b1Var.a(46, false) ? 1 : 0);
            setEndIconDrawable(b1Var.g(45));
            setEndIconContentDescription(b1Var.n(44));
            if (b1Var.o(47)) {
                setEndIconTintList(d2.c.b(context2, b1Var, 47));
            }
            if (b1Var.o(48)) {
                setEndIconTintMode(t.c(b1Var.j(48, -1), null));
            }
        }
        if (b1Var.o(46)) {
            attributeSet2 = null;
        } else {
            if (b1Var.o(26)) {
                setEndIconTintList(d2.c.b(context2, b1Var, 26));
            }
            if (b1Var.o(27)) {
                attributeSet2 = null;
                setEndIconTintMode(t.c(b1Var.j(27, -1), null));
            } else {
                attributeSet2 = null;
            }
        }
        a0 a0Var = new a0(context2, attributeSet2);
        this.A = a0Var;
        a0Var.setId(R.id.textinput_prefix_text);
        a0Var.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        a0Var.setAccessibilityLiveRegion(1);
        linearLayout.addView(checkableImageButton2);
        linearLayout.addView(a0Var);
        a0 a0Var2 = new a0(context2, attributeSet2);
        this.C = a0Var2;
        a0Var2.setId(R.id.textinput_suffix_text);
        a0Var2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        a0Var2.setAccessibilityLiveRegion(1);
        linearLayout2.addView(a0Var2);
        linearLayout2.addView(checkableImageButton);
        linearLayout2.addView(frameLayout2);
        setHelperTextEnabled(zA2);
        setHelperText(charSequenceN2);
        setHelperTextTextAppearance(iL2);
        setErrorEnabled(zA);
        setErrorTextAppearance(iL);
        setErrorContentDescription(charSequenceN);
        setCounterTextAppearance(this.f3146r);
        setCounterOverflowTextAppearance(this.f3144q);
        setPlaceholderText(charSequenceN3);
        setPlaceholderTextAppearance(iL3);
        setPrefixText(charSequenceN4);
        setPrefixTextAppearance(iL4);
        setSuffixText(charSequenceN5);
        setSuffixTextAppearance(iL5);
        if (b1Var.o(34)) {
            setErrorTextColor(b1Var.c(34));
        }
        if (b1Var.o(39)) {
            setHelperTextColor(b1Var.c(39));
        }
        if (b1Var.o(43)) {
            setHintTextColor(b1Var.c(43));
        }
        if (b1Var.o(21)) {
            setCounterTextColor(b1Var.c(21));
        }
        if (b1Var.o(19)) {
            setCounterOverflowTextColor(b1Var.c(19));
        }
        if (b1Var.o(51)) {
            setPlaceholderTextColor(b1Var.c(51));
        }
        if (b1Var.o(54)) {
            setPrefixTextColor(b1Var.c(54));
        }
        if (b1Var.o(64)) {
            setSuffixTextColor(b1Var.c(64));
        }
        setCounterEnabled(zA3);
        setEnabled(b1Var.a(0, true));
        typedArrayObtainStyledAttributes.recycle();
        setImportantForAccessibility(2);
        setImportantForAutofill(1);
    }

    private k getEndIconDelegate() {
        k kVar = this.f3131j0.get(this.f3129i0);
        return kVar != null ? kVar : this.f3131j0.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.f3155v0.getVisibility() == 0) {
            return this.f3155v0;
        }
        if (j() && k()) {
            return this.f3133k0;
        }
        return null;
    }

    public static void n(ViewGroup viewGroup, boolean z3) {
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            childAt.setEnabled(z3);
            if (childAt instanceof ViewGroup) {
                n((ViewGroup) childAt, z3);
            }
        }
    }

    public static void q(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z3 = onLongClickListener != null;
        boolean z4 = zHasOnClickListeners || z3;
        checkableImageButton.setFocusable(z4);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        checkableImageButton.setLongClickable(z3);
        checkableImageButton.setImportantForAccessibility(z4 ? 1 : 2);
    }

    private void setEditText(EditText editText) {
        if (this.f3126h != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.f3129i0 != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f3126h = editText;
        setMinWidth(this.f3130j);
        setMaxWidth(this.f3132k);
        l();
        setTextInputAccessibilityDelegate(new e(this));
        this.J0.q(this.f3126h.getTypeface());
        z1.c cVar = this.J0;
        float textSize = this.f3126h.getTextSize();
        if (cVar.f5333j != textSize) {
            cVar.f5333j = textSize;
            cVar.k();
        }
        int gravity = this.f3126h.getGravity();
        this.J0.n((gravity & (-113)) | 48);
        z1.c cVar2 = this.J0;
        if (cVar2.f5331h != gravity) {
            cVar2.f5331h = gravity;
            cVar2.k();
        }
        this.f3126h.addTextChangedListener(new a());
        if (this.f3159x0 == null) {
            this.f3159x0 = this.f3126h.getHintTextColors();
        }
        if (this.D) {
            if (TextUtils.isEmpty(this.E)) {
                CharSequence hint = this.f3126h.getHint();
                this.f3128i = hint;
                setHint(hint);
                this.f3126h.setHint((CharSequence) null);
            }
            this.F = true;
        }
        if (this.f3142p != null) {
            t(this.f3126h.getText().length());
        }
        w();
        this.f3134l.b();
        this.f3120e.bringToFront();
        this.f3122f.bringToFront();
        this.f3124g.bringToFront();
        this.f3155v0.bringToFront();
        Iterator<f> it = this.f3127h0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
        A();
        D();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        y(false, true);
    }

    private void setErrorIconVisible(boolean z3) {
        this.f3155v0.setVisibility(z3 ? 0 : 8);
        this.f3124g.setVisibility(z3 ? 8 : 0);
        D();
        if (j()) {
            return;
        }
        v();
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.E)) {
            return;
        }
        this.E = charSequence;
        z1.c cVar = this.J0;
        if (charSequence == null || !TextUtils.equals(cVar.f5347x, charSequence)) {
            cVar.f5347x = charSequence;
            cVar.f5348y = null;
            Bitmap bitmap = cVar.A;
            if (bitmap != null) {
                bitmap.recycle();
                cVar.A = null;
            }
            cVar.k();
        }
        if (this.I0) {
            return;
        }
        m();
    }

    private void setPlaceholderTextEnabled(boolean z3) {
        if (this.f3150t == z3) {
            return;
        }
        if (z3) {
            a0 a0Var = new a0(getContext(), null);
            this.f3152u = a0Var;
            a0Var.setId(R.id.textinput_placeholder);
            TextView textView = this.f3152u;
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            textView.setAccessibilityLiveRegion(1);
            setPlaceholderTextAppearance(this.f3156w);
            setPlaceholderTextColor(this.f3154v);
            TextView textView2 = this.f3152u;
            if (textView2 != null) {
                this.f3118d.addView(textView2);
                this.f3152u.setVisibility(0);
            }
        } else {
            TextView textView3 = this.f3152u;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            this.f3152u = null;
        }
        this.f3150t = z3;
    }

    public final void A() {
        if (this.f3126h == null) {
            return;
        }
        int paddingStart = 0;
        if (!(this.W.getVisibility() == 0)) {
            EditText editText = this.f3126h;
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            paddingStart = editText.getPaddingStart();
        }
        TextView textView = this.A;
        int compoundPaddingTop = this.f3126h.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = this.f3126h.getCompoundPaddingBottom();
        WeakHashMap<View, r> weakHashMap2 = o.f4062a;
        textView.setPaddingRelative(paddingStart, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void B() {
        this.A.setVisibility((this.f3162z == null || this.I0) ? 8 : 0);
        v();
    }

    public final void C(boolean z3, boolean z4) {
        int defaultColor = this.C0.getDefaultColor();
        int colorForState = this.C0.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.C0.getColorForState(new int[]{android.R.attr.state_activated, android.R.attr.state_enabled}, defaultColor);
        if (z3) {
            this.Q = colorForState2;
        } else if (z4) {
            this.Q = colorForState;
        } else {
            this.Q = defaultColor;
        }
    }

    public final void D() {
        if (this.f3126h == null) {
            return;
        }
        int paddingEnd = 0;
        if (!k()) {
            if (!(this.f3155v0.getVisibility() == 0)) {
                EditText editText = this.f3126h;
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                paddingEnd = editText.getPaddingEnd();
            }
        }
        TextView textView = this.C;
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = this.f3126h.getPaddingTop();
        int paddingBottom = this.f3126h.getPaddingBottom();
        WeakHashMap<View, r> weakHashMap2 = o.f4062a;
        textView.setPaddingRelative(dimensionPixelSize, paddingTop, paddingEnd, paddingBottom);
    }

    public final void E() {
        int visibility = this.C.getVisibility();
        boolean z3 = (this.B == null || this.I0) ? false : true;
        this.C.setVisibility(z3 ? 0 : 8);
        if (visibility != this.C.getVisibility()) {
            getEndIconDelegate().c(z3);
        }
        v();
    }

    public void F() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.G == null || this.L == 0) {
            return;
        }
        boolean z3 = false;
        boolean z4 = isFocused() || ((editText2 = this.f3126h) != null && editText2.hasFocus());
        boolean z5 = isHovered() || ((editText = this.f3126h) != null && editText.isHovered());
        if (!isEnabled()) {
            this.Q = this.H0;
        } else if (this.f3134l.e()) {
            if (this.C0 != null) {
                C(z4, z5);
            } else {
                this.Q = this.f3134l.g();
            }
        } else if (!this.f3140o || (textView = this.f3142p) == null) {
            if (z4) {
                this.Q = this.B0;
            } else if (z5) {
                this.Q = this.A0;
            } else {
                this.Q = this.f3163z0;
            }
        } else if (this.C0 != null) {
            C(z4, z5);
        } else {
            this.Q = textView.getCurrentTextColor();
        }
        if (getErrorIconDrawable() != null) {
            l lVar = this.f3134l;
            if (lVar.f4269k && lVar.e()) {
                z3 = true;
            }
        }
        setErrorIconVisible(z3);
        p(this.f3155v0, this.f3157w0);
        p(this.W, this.f3115a0);
        o();
        k endIconDelegate = getEndIconDelegate();
        Objects.requireNonNull(endIconDelegate);
        if (endIconDelegate instanceof com.google.android.material.textfield.b) {
            if (!this.f3134l.e() || getEndIconDrawable() == null) {
                d();
            } else {
                Drawable drawableMutate = getEndIconDrawable().mutate();
                drawableMutate.setTint(this.f3134l.g());
                this.f3133k0.setImageDrawable(drawableMutate);
            }
        }
        if (z4 && isEnabled()) {
            this.N = this.P;
        } else {
            this.N = this.O;
        }
        if (this.L == 2 && g() && !this.I0 && this.K != this.N) {
            if (g()) {
                ((k2.f) this.G).x(0.0f, 0.0f, 0.0f, 0.0f);
            }
            m();
        }
        if (this.L == 1) {
            if (!isEnabled()) {
                this.R = this.E0;
            } else if (z5 && !z4) {
                this.R = this.G0;
            } else if (z4) {
                this.R = this.F0;
            } else {
                this.R = this.D0;
            }
        }
        c();
    }

    public void a(f fVar) {
        this.f3127h0.add(fVar);
        if (this.f3126h != null) {
            fVar.a(this);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i3, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f3118d.addView(view, layoutParams2);
        this.f3118d.setLayoutParams(layoutParams);
        x();
        setEditText((EditText) view);
    }

    public void b(float f4) {
        if (this.J0.f5326c == f4) {
            return;
        }
        if (this.M0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.M0 = valueAnimator;
            valueAnimator.setInterpolator(i1.a.f4109b);
            this.M0.setDuration(167L);
            this.M0.addUpdateListener(new d());
        }
        this.M0.setFloatValues(this.J0.f5326c, f4);
        this.M0.start();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0021  */
    public final void c() {
        boolean z3;
        g2.f fVar = this.G;
        if (fVar == null) {
            return;
        }
        fVar.setShapeAppearanceModel(this.I);
        boolean z4 = false;
        if (this.L != 2) {
            z3 = false;
        } else {
            if (this.N > -1 && this.Q != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        if (z3) {
            this.G.r(this.N, this.Q);
        }
        int iA = this.R;
        if (this.L == 1) {
            iA = b0.a.a(this.R, u0.a.c(getContext(), R.attr.colorSurface, 0));
        }
        this.R = iA;
        this.G.p(ColorStateList.valueOf(iA));
        if (this.f3129i0 == 3) {
            this.f3126h.getBackground().invalidateSelf();
        }
        g2.f fVar2 = this.H;
        if (fVar2 != null) {
            if (this.N > -1 && this.Q != 0) {
                z4 = true;
            }
            if (z4) {
                fVar2.p(ColorStateList.valueOf(this.Q));
            }
            invalidate();
        }
        invalidate();
    }

    public final void d() {
        e(this.f3133k0, this.f3139n0, this.f3137m0, this.f3143p0, this.f3141o0);
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i3) {
        EditText editText = this.f3126h;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i3);
            return;
        }
        if (this.f3128i != null) {
            boolean z3 = this.F;
            this.F = false;
            CharSequence hint = editText.getHint();
            this.f3126h.setHint(this.f3128i);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i3);
                return;
            } finally {
                this.f3126h.setHint(hint);
                this.F = z3;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i3);
        onProvideAutofillVirtualStructure(viewStructure, i3);
        viewStructure.setChildCount(this.f3118d.getChildCount());
        for (int i4 = 0; i4 < this.f3118d.getChildCount(); i4++) {
            View childAt = this.f3118d.getChildAt(i4);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i4);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i3);
            if (childAt == this.f3126h) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.O0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.O0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.D) {
            z1.c cVar = this.J0;
            Objects.requireNonNull(cVar);
            int iSave = canvas.save();
            if (cVar.f5348y != null && cVar.f5325b) {
                cVar.O.getLineLeft(0);
                cVar.F.setTextSize(cVar.C);
                float f4 = cVar.f5341r;
                float f5 = cVar.f5342s;
                float f6 = cVar.B;
                if (f6 != 1.0f) {
                    canvas.scale(f6, f6, f4, f5);
                }
                canvas.translate(f4, f5);
                cVar.O.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        g2.f fVar = this.H;
        if (fVar != null) {
            Rect bounds = fVar.getBounds();
            bounds.top = bounds.bottom - this.N;
            this.H.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        boolean z3;
        ColorStateList colorStateList;
        boolean z4;
        if (this.N0) {
            return;
        }
        this.N0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        z1.c cVar = this.J0;
        if (cVar != null) {
            cVar.D = drawableState;
            ColorStateList colorStateList2 = cVar.f5336m;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = cVar.f5335l) != null && colorStateList.isStateful())) {
                cVar.k();
                z4 = true;
            } else {
                z4 = false;
            }
            z3 = z4 | false;
        } else {
            z3 = false;
        }
        if (this.f3126h != null) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            y(isLaidOut() && isEnabled(), false);
        }
        w();
        F();
        if (z3) {
            invalidate();
        }
        this.N0 = false;
    }

    public final void e(CheckableImageButton checkableImageButton, boolean z3, ColorStateList colorStateList, boolean z4, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z3 || z4)) {
            drawable = drawable.mutate();
            if (z3) {
                drawable.setTintList(colorStateList);
            }
            if (z4) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public final int f() {
        float f4;
        if (!this.D) {
            return 0;
        }
        int i3 = this.L;
        if (i3 == 0 || i3 == 1) {
            f4 = this.J0.f();
        } else {
            if (i3 != 2) {
                return 0;
            }
            f4 = this.J0.f() / 2.0f;
        }
        return (int) f4;
    }

    public final boolean g() {
        return this.D && !TextUtils.isEmpty(this.E) && (this.G instanceof k2.f);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f3126h;
        if (editText == null) {
            return super.getBaseline();
        }
        return f() + getPaddingTop() + editText.getBaseline();
    }

    public g2.f getBoxBackground() {
        int i3 = this.L;
        if (i3 == 1 || i3 == 2) {
            return this.G;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.R;
    }

    public int getBoxBackgroundMode() {
        return this.L;
    }

    public float getBoxCornerRadiusBottomEnd() {
        g2.f fVar = this.G;
        return fVar.f3819d.f3842a.f3873h.a(fVar.h());
    }

    public float getBoxCornerRadiusBottomStart() {
        g2.f fVar = this.G;
        return fVar.f3819d.f3842a.f3872g.a(fVar.h());
    }

    public float getBoxCornerRadiusTopEnd() {
        g2.f fVar = this.G;
        return fVar.f3819d.f3842a.f3871f.a(fVar.h());
    }

    public float getBoxCornerRadiusTopStart() {
        return this.G.l();
    }

    public int getBoxStrokeColor() {
        return this.B0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.C0;
    }

    public int getBoxStrokeWidth() {
        return this.O;
    }

    public int getBoxStrokeWidthFocused() {
        return this.P;
    }

    public int getCounterMaxLength() {
        return this.f3138n;
    }

    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f3136m && this.f3140o && (textView = this.f3142p) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f3158x;
    }

    public ColorStateList getCounterTextColor() {
        return this.f3158x;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f3159x0;
    }

    public EditText getEditText() {
        return this.f3126h;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f3133k0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f3133k0.getDrawable();
    }

    public int getEndIconMode() {
        return this.f3129i0;
    }

    public CheckableImageButton getEndIconView() {
        return this.f3133k0;
    }

    public CharSequence getError() {
        l lVar = this.f3134l;
        if (lVar.f4269k) {
            return lVar.f4268j;
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.f3134l.f4271m;
    }

    public int getErrorCurrentTextColors() {
        return this.f3134l.g();
    }

    public Drawable getErrorIconDrawable() {
        return this.f3155v0.getDrawable();
    }

    public final int getErrorTextCurrentColor() {
        return this.f3134l.g();
    }

    public CharSequence getHelperText() {
        l lVar = this.f3134l;
        if (lVar.f4275q) {
            return lVar.f4274p;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        TextView textView = this.f3134l.f4276r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.D) {
            return this.E;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.J0.f();
    }

    public final int getHintCurrentCollapsedTextColor() {
        return this.J0.g();
    }

    public ColorStateList getHintTextColor() {
        return this.f3161y0;
    }

    public int getMaxWidth() {
        return this.f3132k;
    }

    public int getMinWidth() {
        return this.f3130j;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f3133k0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f3133k0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f3150t) {
            return this.f3148s;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f3156w;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f3154v;
    }

    public CharSequence getPrefixText() {
        return this.f3162z;
    }

    public ColorStateList getPrefixTextColor() {
        return this.A.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.A;
    }

    public CharSequence getStartIconContentDescription() {
        return this.W.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.W.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.B;
    }

    public ColorStateList getSuffixTextColor() {
        return this.C.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.C;
    }

    public Typeface getTypeface() {
        return this.V;
    }

    public final int h(int i3, boolean z3) {
        int compoundPaddingLeft = this.f3126h.getCompoundPaddingLeft() + i3;
        return (this.f3162z == null || z3) ? compoundPaddingLeft : (compoundPaddingLeft - this.A.getMeasuredWidth()) + this.A.getPaddingLeft();
    }

    public final int i(int i3, boolean z3) {
        int compoundPaddingRight = i3 - this.f3126h.getCompoundPaddingRight();
        return (this.f3162z == null || !z3) ? compoundPaddingRight : compoundPaddingRight + (this.A.getMeasuredWidth() - this.A.getPaddingRight());
    }

    public final boolean j() {
        return this.f3129i0 != 0;
    }

    public boolean k() {
        return this.f3124g.getVisibility() == 0 && this.f3133k0.getVisibility() == 0;
    }

    public final void l() {
        int i3 = this.L;
        if (i3 == 0) {
            this.G = null;
            this.H = null;
        } else if (i3 == 1) {
            this.G = new g2.f(this.I);
            this.H = new g2.f();
        } else {
            if (i3 != 2) {
                throw new IllegalArgumentException(this.L + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.D || (this.G instanceof k2.f)) {
                this.G = new g2.f(this.I);
            } else {
                this.G = new k2.f(this.I);
            }
            this.H = null;
        }
        EditText editText = this.f3126h;
        if ((editText == null || this.G == null || editText.getBackground() != null || this.L == 0) ? false : true) {
            EditText editText2 = this.f3126h;
            g2.f fVar = this.G;
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            editText2.setBackground(fVar);
        }
        F();
        if (this.L == 1) {
            if (d2.c.f(getContext())) {
                this.M = getResources().getDimensionPixelSize(R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (d2.c.e(getContext())) {
                this.M = getResources().getDimensionPixelSize(R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f3126h != null && this.L == 1) {
            if (d2.c.f(getContext())) {
                EditText editText3 = this.f3126h;
                WeakHashMap<View, r> weakHashMap2 = o.f4062a;
                editText3.setPaddingRelative(editText3.getPaddingStart(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_top), this.f3126h.getPaddingEnd(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (d2.c.e(getContext())) {
                EditText editText4 = this.f3126h;
                WeakHashMap<View, r> weakHashMap3 = o.f4062a;
                editText4.setPaddingRelative(editText4.getPaddingStart(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_top), this.f3126h.getPaddingEnd(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.L != 0) {
            x();
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0096  */
    public final void m() {
        float f4;
        float fB;
        float f5;
        float fB2;
        int i3;
        float fB3;
        int i4;
        if (g()) {
            RectF rectF = this.U;
            z1.c cVar = this.J0;
            int width = this.f3126h.getWidth();
            int gravity = this.f3126h.getGravity();
            boolean zC = cVar.c(cVar.f5347x);
            cVar.f5349z = zC;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (zC) {
                        i4 = cVar.f5329f.left;
                        f5 = i4;
                    } else {
                        f4 = cVar.f5329f.right;
                        fB = cVar.b();
                    }
                } else if (zC) {
                    f4 = cVar.f5329f.right;
                    fB = cVar.b();
                } else {
                    i4 = cVar.f5329f.left;
                    f5 = i4;
                }
                rectF.left = f5;
                Rect rect = cVar.f5329f;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    fB2 = (width / 2.0f) + (cVar.b() / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (cVar.f5349z) {
                        fB3 = cVar.b();
                        fB2 = fB3 + f5;
                    } else {
                        i3 = rect.right;
                        fB2 = i3;
                    }
                } else if (cVar.f5349z) {
                    i3 = rect.right;
                    fB2 = i3;
                } else {
                    fB3 = cVar.b();
                    fB2 = fB3 + f5;
                }
                rectF.right = fB2;
                rectF.bottom = cVar.f() + cVar.f5329f.top;
                float f6 = rectF.left;
                float f7 = this.J;
                rectF.left = f6 - f7;
                rectF.right += f7;
                int i5 = this.N;
                this.K = i5;
                rectF.top = 0.0f;
                rectF.bottom = i5;
                rectF.offset(-getPaddingLeft(), 0.0f);
                k2.f fVar = (k2.f) this.G;
                Objects.requireNonNull(fVar);
                fVar.x(rectF.left, rectF.top, rectF.right, rectF.bottom);
            }
            f4 = width / 2.0f;
            fB = cVar.b() / 2.0f;
            f5 = f4 - fB;
            rectF.left = f5;
            Rect rect2 = cVar.f5329f;
            rectF.top = rect2.top;
            if (gravity != 17) {
                fB2 = (width / 2.0f) + (cVar.b() / 2.0f);
            } else {
                fB2 = (width / 2.0f) + (cVar.b() / 2.0f);
            }
            rectF.right = fB2;
            rectF.bottom = cVar.f() + cVar.f5329f.top;
            float f8 = rectF.left;
            float f9 = this.J;
            rectF.left = f8 - f9;
            rectF.right += f9;
            int i6 = this.N;
            this.K = i6;
            rectF.top = 0.0f;
            rectF.bottom = i6;
            rectF.offset(-getPaddingLeft(), 0.0f);
            k2.f fVar2 = (k2.f) this.G;
            Objects.requireNonNull(fVar2);
            fVar2.x(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
    }

    public void o() {
        p(this.f3133k0, this.f3137m0);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        super.onLayout(z3, i3, i4, i5, i6);
        EditText editText = this.f3126h;
        if (editText != null) {
            Rect rect = this.S;
            z1.d.a(this, editText, rect);
            g2.f fVar = this.H;
            if (fVar != null) {
                int i7 = rect.bottom;
                fVar.setBounds(rect.left, i7 - this.P, rect.right, i7);
            }
            if (this.D) {
                z1.c cVar = this.J0;
                float textSize = this.f3126h.getTextSize();
                if (cVar.f5333j != textSize) {
                    cVar.f5333j = textSize;
                    cVar.k();
                }
                int gravity = this.f3126h.getGravity();
                this.J0.n((gravity & (-113)) | 48);
                z1.c cVar2 = this.J0;
                if (cVar2.f5331h != gravity) {
                    cVar2.f5331h = gravity;
                    cVar2.k();
                }
                z1.c cVar3 = this.J0;
                if (this.f3126h == null) {
                    throw new IllegalStateException();
                }
                Rect rect2 = this.T;
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                boolean z4 = false;
                boolean z5 = getLayoutDirection() == 1;
                rect2.bottom = rect.bottom;
                int i8 = this.L;
                if (i8 == 1) {
                    rect2.left = h(rect.left, z5);
                    rect2.top = rect.top + this.M;
                    rect2.right = i(rect.right, z5);
                } else if (i8 != 2) {
                    rect2.left = h(rect.left, z5);
                    rect2.top = getPaddingTop();
                    rect2.right = i(rect.right, z5);
                } else {
                    rect2.left = this.f3126h.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - f();
                    rect2.right = rect.right - this.f3126h.getPaddingRight();
                }
                Objects.requireNonNull(cVar3);
                int i9 = rect2.left;
                int i10 = rect2.top;
                int i11 = rect2.right;
                int i12 = rect2.bottom;
                if (!z1.c.l(cVar3.f5329f, i9, i10, i11, i12)) {
                    cVar3.f5329f.set(i9, i10, i11, i12);
                    cVar3.E = true;
                    cVar3.j();
                }
                z1.c cVar4 = this.J0;
                if (this.f3126h == null) {
                    throw new IllegalStateException();
                }
                Rect rect3 = this.T;
                TextPaint textPaint = cVar4.G;
                textPaint.setTextSize(cVar4.f5333j);
                textPaint.setTypeface(cVar4.f5344u);
                textPaint.setLetterSpacing(0.0f);
                float f4 = -cVar4.G.ascent();
                rect3.left = this.f3126h.getCompoundPaddingLeft() + rect.left;
                rect3.top = this.L == 1 && this.f3126h.getMinLines() <= 1 ? (int) (rect.centerY() - (f4 / 2.0f)) : rect.top + this.f3126h.getCompoundPaddingTop();
                rect3.right = rect.right - this.f3126h.getCompoundPaddingRight();
                if (this.L == 1 && this.f3126h.getMinLines() <= 1) {
                    z4 = true;
                }
                int compoundPaddingBottom = z4 ? (int) (rect3.top + f4) : rect.bottom - this.f3126h.getCompoundPaddingBottom();
                rect3.bottom = compoundPaddingBottom;
                int i13 = rect3.left;
                int i14 = rect3.top;
                int i15 = rect3.right;
                if (!z1.c.l(cVar4.f5328e, i13, i14, i15, compoundPaddingBottom)) {
                    cVar4.f5328e.set(i13, i14, i15, compoundPaddingBottom);
                    cVar4.E = true;
                    cVar4.j();
                }
                this.J0.k();
                if (!g() || this.I0) {
                    return;
                }
                m();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        EditText editText;
        int iMax;
        super.onMeasure(i3, i4);
        boolean z3 = false;
        if (this.f3126h != null && this.f3126h.getMeasuredHeight() < (iMax = Math.max(this.f3122f.getMeasuredHeight(), this.f3120e.getMeasuredHeight()))) {
            this.f3126h.setMinimumHeight(iMax);
            z3 = true;
        }
        boolean zV = v();
        if (z3 || zV) {
            this.f3126h.post(new c());
        }
        if (this.f3152u != null && (editText = this.f3126h) != null) {
            this.f3152u.setGravity(editText.getGravity());
            this.f3152u.setPadding(this.f3126h.getCompoundPaddingLeft(), this.f3126h.getCompoundPaddingTop(), this.f3126h.getCompoundPaddingRight(), this.f3126h.getCompoundPaddingBottom());
        }
        A();
        D();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f4394d);
        setError(hVar.f3169f);
        if (hVar.f3170g) {
            this.f3133k0.post(new b());
        }
        setHint(hVar.f3171h);
        setHelperText(hVar.f3172i);
        setPlaceholderText(hVar.f3173j);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        if (this.f3134l.e()) {
            hVar.f3169f = getError();
        }
        hVar.f3170g = j() && this.f3133k0.isChecked();
        hVar.f3171h = getHint();
        hVar.f3172i = getHelperText();
        hVar.f3173j = getPlaceholderText();
        return hVar;
    }

    public final void p(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setTintList(ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public void r(TextView textView, int i3) {
        boolean z3 = true;
        try {
            textView.setTextAppearance(i3);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                z3 = false;
            }
        } catch (Exception unused) {
        }
        if (z3) {
            textView.setTextAppearance(R.style.TextAppearance_AppCompat_Caption);
            Context context = getContext();
            Object obj = z.a.f5284a;
            textView.setTextColor(context.getColor(R.color.design_error));
        }
    }

    public final void s() {
        if (this.f3142p != null) {
            EditText editText = this.f3126h;
            t(editText == null ? 0 : editText.getText().length());
        }
    }

    public void setBoxBackgroundColor(int i3) {
        if (this.R != i3) {
            this.R = i3;
            this.D0 = i3;
            this.F0 = i3;
            this.G0 = i3;
            c();
        }
    }

    public void setBoxBackgroundColorResource(int i3) {
        Context context = getContext();
        Object obj = z.a.f5284a;
        setBoxBackgroundColor(context.getColor(i3));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.D0 = defaultColor;
        this.R = defaultColor;
        this.E0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.F0 = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        this.G0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
        c();
    }

    public void setBoxBackgroundMode(int i3) {
        if (i3 == this.L) {
            return;
        }
        this.L = i3;
        if (this.f3126h != null) {
            l();
        }
    }

    public void setBoxStrokeColor(int i3) {
        if (this.B0 != i3) {
            this.B0 = i3;
            F();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f3163z0 = colorStateList.getDefaultColor();
            this.H0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.A0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            this.B0 = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        } else if (this.B0 != colorStateList.getDefaultColor()) {
            this.B0 = colorStateList.getDefaultColor();
        }
        F();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.C0 != colorStateList) {
            this.C0 = colorStateList;
            F();
        }
    }

    public void setBoxStrokeWidth(int i3) {
        this.O = i3;
        F();
    }

    public void setBoxStrokeWidthFocused(int i3) {
        this.P = i3;
        F();
    }

    public void setBoxStrokeWidthFocusedResource(int i3) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i3));
    }

    public void setBoxStrokeWidthResource(int i3) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i3));
    }

    public void setCounterEnabled(boolean z3) {
        if (this.f3136m != z3) {
            if (z3) {
                a0 a0Var = new a0(getContext(), null);
                this.f3142p = a0Var;
                a0Var.setId(R.id.textinput_counter);
                Typeface typeface = this.V;
                if (typeface != null) {
                    this.f3142p.setTypeface(typeface);
                }
                this.f3142p.setMaxLines(1);
                this.f3134l.a(this.f3142p, 2);
                ((ViewGroup.MarginLayoutParams) this.f3142p.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_counter_margin_start));
                u();
                s();
            } else {
                this.f3134l.j(this.f3142p, 2);
                this.f3142p = null;
            }
            this.f3136m = z3;
        }
    }

    public void setCounterMaxLength(int i3) {
        if (this.f3138n != i3) {
            if (i3 > 0) {
                this.f3138n = i3;
            } else {
                this.f3138n = -1;
            }
            if (this.f3136m) {
                s();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i3) {
        if (this.f3144q != i3) {
            this.f3144q = i3;
            u();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f3160y != colorStateList) {
            this.f3160y = colorStateList;
            u();
        }
    }

    public void setCounterTextAppearance(int i3) {
        if (this.f3146r != i3) {
            this.f3146r = i3;
            u();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f3158x != colorStateList) {
            this.f3158x = colorStateList;
            u();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f3159x0 = colorStateList;
        this.f3161y0 = colorStateList;
        if (this.f3126h != null) {
            y(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z3) {
        n(this, z3);
        super.setEnabled(z3);
    }

    public void setEndIconActivated(boolean z3) {
        this.f3133k0.setActivated(z3);
    }

    public void setEndIconCheckable(boolean z3) {
        this.f3133k0.setCheckable(z3);
    }

    public void setEndIconContentDescription(int i3) {
        setEndIconContentDescription(i3 != 0 ? getResources().getText(i3) : null);
    }

    public void setEndIconDrawable(int i3) {
        setEndIconDrawable(i3 != 0 ? f.a.a(getContext(), i3) : null);
    }

    public void setEndIconMode(int i3) {
        int i4 = this.f3129i0;
        this.f3129i0 = i3;
        Iterator<g> it = this.f3135l0.iterator();
        while (it.hasNext()) {
            it.next().a(this, i4);
        }
        setEndIconVisible(i3 != 0);
        if (getEndIconDelegate().b(this.L)) {
            getEndIconDelegate().a();
            d();
        } else {
            StringBuilder sbA = android.support.v4.media.b.a("The current box background mode ");
            sbA.append(this.L);
            sbA.append(" is not supported by the end icon mode ");
            sbA.append(i3);
            throw new IllegalStateException(sbA.toString());
        }
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.f3133k0;
        View.OnLongClickListener onLongClickListener = this.f3151t0;
        checkableImageButton.setOnClickListener(onClickListener);
        q(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f3151t0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f3133k0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        q(checkableImageButton, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.f3137m0 != colorStateList) {
            this.f3137m0 = colorStateList;
            this.f3139n0 = true;
            d();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.f3141o0 != mode) {
            this.f3141o0 = mode;
            this.f3143p0 = true;
            d();
        }
    }

    public void setEndIconVisible(boolean z3) {
        if (k() != z3) {
            this.f3133k0.setVisibility(z3 ? 0 : 8);
            D();
            v();
        }
    }

    public void setError(CharSequence charSequence) {
        if (!this.f3134l.f4269k) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f3134l.i();
            return;
        }
        l lVar = this.f3134l;
        lVar.c();
        lVar.f4268j = charSequence;
        lVar.f4270l.setText(charSequence);
        int i3 = lVar.f4266h;
        if (i3 != 1) {
            lVar.f4267i = 1;
        }
        lVar.l(i3, lVar.f4267i, lVar.k(lVar.f4270l, charSequence));
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        l lVar = this.f3134l;
        lVar.f4271m = charSequence;
        TextView textView = lVar.f4270l;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z3) {
        l lVar = this.f3134l;
        if (lVar.f4269k == z3) {
            return;
        }
        lVar.c();
        if (z3) {
            a0 a0Var = new a0(lVar.f4259a, null);
            lVar.f4270l = a0Var;
            a0Var.setId(R.id.textinput_error);
            lVar.f4270l.setTextAlignment(5);
            Typeface typeface = lVar.f4279u;
            if (typeface != null) {
                lVar.f4270l.setTypeface(typeface);
            }
            int i3 = lVar.f4272n;
            lVar.f4272n = i3;
            TextView textView = lVar.f4270l;
            if (textView != null) {
                lVar.f4260b.r(textView, i3);
            }
            ColorStateList colorStateList = lVar.f4273o;
            lVar.f4273o = colorStateList;
            TextView textView2 = lVar.f4270l;
            if (textView2 != null && colorStateList != null) {
                textView2.setTextColor(colorStateList);
            }
            CharSequence charSequence = lVar.f4271m;
            lVar.f4271m = charSequence;
            TextView textView3 = lVar.f4270l;
            if (textView3 != null) {
                textView3.setContentDescription(charSequence);
            }
            lVar.f4270l.setVisibility(4);
            TextView textView4 = lVar.f4270l;
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            textView4.setAccessibilityLiveRegion(1);
            lVar.a(lVar.f4270l, 0);
        } else {
            lVar.i();
            lVar.j(lVar.f4270l, 0);
            lVar.f4270l = null;
            lVar.f4260b.w();
            lVar.f4260b.F();
        }
        lVar.f4269k = z3;
    }

    public void setErrorIconDrawable(int i3) {
        setErrorIconDrawable(i3 != 0 ? f.a.a(getContext(), i3) : null);
        p(this.f3155v0, this.f3157w0);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.f3155v0;
        View.OnLongClickListener onLongClickListener = this.f3153u0;
        checkableImageButton.setOnClickListener(onClickListener);
        q(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f3153u0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f3155v0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        q(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f3157w0 = colorStateList;
        Drawable drawable = this.f3155v0.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            drawable.setTintList(colorStateList);
        }
        if (this.f3155v0.getDrawable() != drawable) {
            this.f3155v0.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f3155v0.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            drawable.setTintMode(mode);
        }
        if (this.f3155v0.getDrawable() != drawable) {
            this.f3155v0.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(int i3) {
        l lVar = this.f3134l;
        lVar.f4272n = i3;
        TextView textView = lVar.f4270l;
        if (textView != null) {
            lVar.f4260b.r(textView, i3);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        l lVar = this.f3134l;
        lVar.f4273o = colorStateList;
        TextView textView = lVar.f4270l;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z3) {
        if (this.K0 != z3) {
            this.K0 = z3;
            y(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (this.f3134l.f4275q) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!this.f3134l.f4275q) {
            setHelperTextEnabled(true);
        }
        l lVar = this.f3134l;
        lVar.c();
        lVar.f4274p = charSequence;
        lVar.f4276r.setText(charSequence);
        int i3 = lVar.f4266h;
        if (i3 != 2) {
            lVar.f4267i = 2;
        }
        lVar.l(i3, lVar.f4267i, lVar.k(lVar.f4276r, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        l lVar = this.f3134l;
        lVar.f4278t = colorStateList;
        TextView textView = lVar.f4276r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z3) {
        l lVar = this.f3134l;
        if (lVar.f4275q == z3) {
            return;
        }
        lVar.c();
        if (z3) {
            a0 a0Var = new a0(lVar.f4259a, null);
            lVar.f4276r = a0Var;
            a0Var.setId(R.id.textinput_helper_text);
            lVar.f4276r.setTextAlignment(5);
            Typeface typeface = lVar.f4279u;
            if (typeface != null) {
                lVar.f4276r.setTypeface(typeface);
            }
            lVar.f4276r.setVisibility(4);
            TextView textView = lVar.f4276r;
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            textView.setAccessibilityLiveRegion(1);
            int i3 = lVar.f4277s;
            lVar.f4277s = i3;
            TextView textView2 = lVar.f4276r;
            if (textView2 != null) {
                textView2.setTextAppearance(i3);
            }
            ColorStateList colorStateList = lVar.f4278t;
            lVar.f4278t = colorStateList;
            TextView textView3 = lVar.f4276r;
            if (textView3 != null && colorStateList != null) {
                textView3.setTextColor(colorStateList);
            }
            lVar.a(lVar.f4276r, 1);
        } else {
            lVar.c();
            int i4 = lVar.f4266h;
            if (i4 == 2) {
                lVar.f4267i = 0;
            }
            lVar.l(i4, lVar.f4267i, lVar.k(lVar.f4276r, null));
            lVar.j(lVar.f4276r, 1);
            lVar.f4276r = null;
            lVar.f4260b.w();
            lVar.f4260b.F();
        }
        lVar.f4275q = z3;
    }

    public void setHelperTextTextAppearance(int i3) {
        l lVar = this.f3134l;
        lVar.f4277s = i3;
        TextView textView = lVar.f4276r;
        if (textView != null) {
            textView.setTextAppearance(i3);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.D) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z3) {
        this.L0 = z3;
    }

    public void setHintEnabled(boolean z3) {
        if (z3 != this.D) {
            this.D = z3;
            if (z3) {
                CharSequence hint = this.f3126h.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.E)) {
                        setHint(hint);
                    }
                    this.f3126h.setHint((CharSequence) null);
                }
                this.F = true;
            } else {
                this.F = false;
                if (!TextUtils.isEmpty(this.E) && TextUtils.isEmpty(this.f3126h.getHint())) {
                    this.f3126h.setHint(this.E);
                }
                setHintInternal(null);
            }
            if (this.f3126h != null) {
                x();
            }
        }
    }

    public void setHintTextAppearance(int i3) {
        z1.c cVar = this.J0;
        d2.f fVar = new d2.f(cVar.f5324a.getContext(), i3);
        ColorStateList colorStateList = fVar.f3327a;
        if (colorStateList != null) {
            cVar.f5336m = colorStateList;
        }
        float f4 = fVar.f3337k;
        if (f4 != 0.0f) {
            cVar.f5334k = f4;
        }
        ColorStateList colorStateList2 = fVar.f3328b;
        if (colorStateList2 != null) {
            cVar.M = colorStateList2;
        }
        cVar.K = fVar.f3332f;
        cVar.L = fVar.f3333g;
        cVar.J = fVar.f3334h;
        cVar.N = fVar.f3336j;
        d2.a aVar = cVar.f5346w;
        if (aVar != null) {
            aVar.f3321c = true;
        }
        z1.b bVar = new z1.b(cVar);
        fVar.a();
        cVar.f5346w = new d2.a(bVar, fVar.f3340n);
        fVar.c(cVar.f5324a.getContext(), cVar.f5346w);
        cVar.k();
        this.f3161y0 = this.J0.f5336m;
        if (this.f3126h != null) {
            y(false, false);
            x();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f3161y0 != colorStateList) {
            if (this.f3159x0 == null) {
                z1.c cVar = this.J0;
                if (cVar.f5336m != colorStateList) {
                    cVar.f5336m = colorStateList;
                    cVar.k();
                }
            }
            this.f3161y0 = colorStateList;
            if (this.f3126h != null) {
                y(false, false);
            }
        }
    }

    public void setMaxWidth(int i3) {
        this.f3132k = i3;
        EditText editText = this.f3126h;
        if (editText == null || i3 == -1) {
            return;
        }
        editText.setMaxWidth(i3);
    }

    public void setMaxWidthResource(int i3) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i3));
    }

    public void setMinWidth(int i3) {
        this.f3130j = i3;
        EditText editText = this.f3126h;
        if (editText == null || i3 == -1) {
            return;
        }
        editText.setMinWidth(i3);
    }

    public void setMinWidthResource(int i3) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i3));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i3) {
        setPasswordVisibilityToggleContentDescription(i3 != 0 ? getResources().getText(i3) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i3) {
        setPasswordVisibilityToggleDrawable(i3 != 0 ? f.a.a(getContext(), i3) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z3) {
        if (z3 && this.f3129i0 != 1) {
            setEndIconMode(1);
        } else {
            if (z3) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f3137m0 = colorStateList;
        this.f3139n0 = true;
        d();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f3141o0 = mode;
        this.f3143p0 = true;
        d();
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f3150t && TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f3150t) {
                setPlaceholderTextEnabled(true);
            }
            this.f3148s = charSequence;
        }
        EditText editText = this.f3126h;
        z(editText != null ? editText.getText().length() : 0);
    }

    public void setPlaceholderTextAppearance(int i3) {
        this.f3156w = i3;
        TextView textView = this.f3152u;
        if (textView != null) {
            textView.setTextAppearance(i3);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f3154v != colorStateList) {
            this.f3154v = colorStateList;
            TextView textView = this.f3152u;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f3162z = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.A.setText(charSequence);
        B();
    }

    public void setPrefixTextAppearance(int i3) {
        this.A.setTextAppearance(i3);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.A.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z3) {
        this.W.setCheckable(z3);
    }

    public void setStartIconContentDescription(int i3) {
        setStartIconContentDescription(i3 != 0 ? getResources().getText(i3) : null);
    }

    public void setStartIconDrawable(int i3) {
        setStartIconDrawable(i3 != 0 ? f.a.a(getContext(), i3) : null);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.W;
        View.OnLongClickListener onLongClickListener = this.f3125g0;
        checkableImageButton.setOnClickListener(onClickListener);
        q(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f3125g0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.W;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        q(checkableImageButton, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.f3115a0 != colorStateList) {
            this.f3115a0 = colorStateList;
            this.f3116b0 = true;
            e(this.W, true, colorStateList, this.f3119d0, this.f3117c0);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.f3117c0 != mode) {
            this.f3117c0 = mode;
            this.f3119d0 = true;
            e(this.W, this.f3116b0, this.f3115a0, true, mode);
        }
    }

    public void setStartIconVisible(boolean z3) {
        if ((this.W.getVisibility() == 0) != z3) {
            this.W.setVisibility(z3 ? 0 : 8);
            A();
            v();
        }
    }

    public void setSuffixText(CharSequence charSequence) {
        this.B = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.C.setText(charSequence);
        E();
    }

    public void setSuffixTextAppearance(int i3) {
        this.C.setTextAppearance(i3);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.C.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.f3126h;
        if (editText != null) {
            o.p(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.V) {
            this.V = typeface;
            this.J0.q(typeface);
            l lVar = this.f3134l;
            if (typeface != lVar.f4279u) {
                lVar.f4279u = typeface;
                TextView textView = lVar.f4270l;
                if (textView != null) {
                    textView.setTypeface(typeface);
                }
                TextView textView2 = lVar.f4276r;
                if (textView2 != null) {
                    textView2.setTypeface(typeface);
                }
            }
            TextView textView3 = this.f3142p;
            if (textView3 != null) {
                textView3.setTypeface(typeface);
            }
        }
    }

    public void t(int i3) {
        boolean z3 = this.f3140o;
        int i4 = this.f3138n;
        if (i4 == -1) {
            this.f3142p.setText(String.valueOf(i3));
            this.f3142p.setContentDescription(null);
            this.f3140o = false;
        } else {
            this.f3140o = i3 > i4;
            Context context = getContext();
            this.f3142p.setContentDescription(context.getString(this.f3140o ? R.string.character_counter_overflowed_content_description : R.string.character_counter_content_description, Integer.valueOf(i3), Integer.valueOf(this.f3138n)));
            if (z3 != this.f3140o) {
                u();
            }
            g0.a aVarC = g0.a.c();
            TextView textView = this.f3142p;
            String string = getContext().getString(R.string.character_counter_pattern, Integer.valueOf(i3), Integer.valueOf(this.f3138n));
            textView.setText(string != null ? aVarC.d(string, aVarC.f3795c, true).toString() : null);
        }
        if (this.f3126h == null || z3 == this.f3140o) {
            return;
        }
        y(false, false);
        F();
        w();
    }

    public final void u() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f3142p;
        if (textView != null) {
            r(textView, this.f3140o ? this.f3144q : this.f3146r);
            if (!this.f3140o && (colorStateList2 = this.f3158x) != null) {
                this.f3142p.setTextColor(colorStateList2);
            }
            if (!this.f3140o || (colorStateList = this.f3160y) == null) {
                return;
            }
            this.f3142p.setTextColor(colorStateList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    public final boolean v() {
        boolean z3;
        if (this.f3126h == null) {
            return false;
        }
        boolean z4 = true;
        if (!(getStartIconDrawable() == null && this.f3162z == null) && this.f3120e.getMeasuredWidth() > 0) {
            int measuredWidth = this.f3120e.getMeasuredWidth() - this.f3126h.getPaddingLeft();
            if (this.f3121e0 == null || this.f3123f0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f3121e0 = colorDrawable;
                this.f3123f0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] compoundDrawablesRelative = this.f3126h.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative[0];
            Drawable drawable2 = this.f3121e0;
            if (drawable != drawable2) {
                this.f3126h.setCompoundDrawablesRelative(drawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                z3 = true;
            } else {
                z3 = false;
            }
        } else if (this.f3121e0 != null) {
            Drawable[] compoundDrawablesRelative2 = this.f3126h.getCompoundDrawablesRelative();
            this.f3126h.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
            this.f3121e0 = null;
            z3 = true;
        } else {
            z3 = false;
        }
        if ((this.f3155v0.getVisibility() == 0 || ((j() && k()) || this.B != null)) && this.f3122f.getMeasuredWidth() > 0) {
            int measuredWidth2 = this.C.getMeasuredWidth() - this.f3126h.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = ((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams()).getMarginStart() + endIconToUpdateDummyDrawable.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] compoundDrawablesRelative3 = this.f3126h.getCompoundDrawablesRelative();
            Drawable drawable3 = this.f3145q0;
            if (drawable3 == null || this.f3147r0 == measuredWidth2) {
                if (drawable3 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.f3145q0 = colorDrawable2;
                    this.f3147r0 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable4 = compoundDrawablesRelative3[2];
                Drawable drawable5 = this.f3145q0;
                if (drawable4 != drawable5) {
                    this.f3149s0 = compoundDrawablesRelative3[2];
                    this.f3126h.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], drawable5, compoundDrawablesRelative3[3]);
                } else {
                    z4 = z3;
                }
            } else {
                this.f3147r0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                this.f3126h.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], this.f3145q0, compoundDrawablesRelative3[3]);
            }
        } else {
            if (this.f3145q0 == null) {
                return z3;
            }
            Drawable[] compoundDrawablesRelative4 = this.f3126h.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative4[2] == this.f3145q0) {
                this.f3126h.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.f3149s0, compoundDrawablesRelative4[3]);
            } else {
                z4 = z3;
            }
            this.f3145q0 = null;
        }
        return z4;
    }

    public void w() {
        Drawable background;
        TextView textView;
        EditText editText = this.f3126h;
        if (editText == null || this.L != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (f0.a(background)) {
            background = background.mutate();
        }
        if (this.f3134l.e()) {
            background.setColorFilter(j.c(this.f3134l.g(), PorterDuff.Mode.SRC_IN));
        } else if (this.f3140o && (textView = this.f3142p) != null) {
            background.setColorFilter(j.c(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            background.clearColorFilter();
            this.f3126h.refreshDrawableState();
        }
    }

    public final void x() {
        if (this.L != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f3118d.getLayoutParams();
            int iF = f();
            if (iF != layoutParams.topMargin) {
                layoutParams.topMargin = iF;
                this.f3118d.requestLayout();
            }
        }
    }

    public final void y(boolean z3, boolean z4) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f3126h;
        boolean z5 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f3126h;
        boolean z6 = editText2 != null && editText2.hasFocus();
        boolean zE = this.f3134l.e();
        ColorStateList colorStateList2 = this.f3159x0;
        if (colorStateList2 != null) {
            z1.c cVar = this.J0;
            if (cVar.f5336m != colorStateList2) {
                cVar.f5336m = colorStateList2;
                cVar.k();
            }
            z1.c cVar2 = this.J0;
            ColorStateList colorStateList3 = this.f3159x0;
            if (cVar2.f5335l != colorStateList3) {
                cVar2.f5335l = colorStateList3;
                cVar2.k();
            }
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList4 = this.f3159x0;
            int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(new int[]{-16842910}, this.H0) : this.H0;
            this.J0.m(ColorStateList.valueOf(colorForState));
            z1.c cVar3 = this.J0;
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(colorForState);
            if (cVar3.f5335l != colorStateListValueOf) {
                cVar3.f5335l = colorStateListValueOf;
                cVar3.k();
            }
        } else if (zE) {
            z1.c cVar4 = this.J0;
            TextView textView2 = this.f3134l.f4270l;
            cVar4.m(textView2 != null ? textView2.getTextColors() : null);
        } else if (this.f3140o && (textView = this.f3142p) != null) {
            this.J0.m(textView.getTextColors());
        } else if (z6 && (colorStateList = this.f3161y0) != null) {
            z1.c cVar5 = this.J0;
            if (cVar5.f5336m != colorStateList) {
                cVar5.f5336m = colorStateList;
                cVar5.k();
            }
        }
        if (z5 || !this.K0 || (isEnabled() && z6)) {
            if (z4 || this.I0) {
                ValueAnimator valueAnimator = this.M0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.M0.cancel();
                }
                if (z3 && this.L0) {
                    b(1.0f);
                } else {
                    this.J0.o(1.0f);
                }
                this.I0 = false;
                if (g()) {
                    m();
                }
                EditText editText3 = this.f3126h;
                z(editText3 != null ? editText3.getText().length() : 0);
                B();
                E();
                return;
            }
            return;
        }
        if (z4 || !this.I0) {
            ValueAnimator valueAnimator2 = this.M0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.M0.cancel();
            }
            if (z3 && this.L0) {
                b(0.0f);
            } else {
                this.J0.o(0.0f);
            }
            if (g() && (!((k2.f) this.G).C.isEmpty()) && g()) {
                ((k2.f) this.G).x(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.I0 = true;
            TextView textView3 = this.f3152u;
            if (textView3 != null && this.f3150t) {
                textView3.setText((CharSequence) null);
                this.f3152u.setVisibility(4);
            }
            B();
            E();
        }
    }

    public final void z(int i3) {
        if (i3 != 0 || this.I0) {
            TextView textView = this.f3152u;
            if (textView == null || !this.f3150t) {
                return;
            }
            textView.setText((CharSequence) null);
            this.f3152u.setVisibility(4);
            return;
        }
        TextView textView2 = this.f3152u;
        if (textView2 == null || !this.f3150t) {
            return;
        }
        textView2.setText(this.f3148s);
        this.f3152u.setVisibility(0);
        this.f3152u.bringToFront();
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f3133k0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f3133k0.setImageDrawable(drawable);
        o();
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.W.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.W.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            p(this.W, this.f3115a0);
        } else {
            setStartIconVisible(false);
            setStartIconOnClickListener(null);
            setStartIconOnLongClickListener(null);
            setStartIconContentDescription((CharSequence) null);
        }
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f3155v0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.f3134l.f4269k);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f3133k0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f3133k0.setImageDrawable(drawable);
    }

    public void setHint(int i3) {
        setHint(i3 != 0 ? getResources().getText(i3) : null);
    }
}

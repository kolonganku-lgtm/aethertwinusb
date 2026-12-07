package com.google.android.material.textfield;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.internal.CheckableImageButton;
import i0.r;
import java.util.Objects;
import java.util.WeakHashMap;
import k2.g;
import k2.h;
import k2.i;
import k2.j;
import k2.k;
import xyz.aethersx2.custom.R;
import z1.o;

/* JADX INFO: loaded from: classes.dex */
public class b extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextWatcher f3187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View.OnFocusChangeListener f3188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextInputLayout.e f3189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextInputLayout.f f3190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SuppressLint({"ClickableViewAccessibility"})
    public final TextInputLayout.g f3191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3192i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3193j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f3194k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public StateListDrawable f3195l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g2.f f3196m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public AccessibilityManager f3197n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ValueAnimator f3198o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ValueAnimator f3199p;

    public class a extends o {

        /* JADX INFO: renamed from: com.google.android.material.textfield.b$a$a, reason: collision with other inner class name */
        public class RunnableC0042a implements Runnable {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ AutoCompleteTextView f3201d;

            public RunnableC0042a(AutoCompleteTextView autoCompleteTextView) {
                this.f3201d = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean zIsPopupShowing = this.f3201d.isPopupShowing();
                b.f(b.this, zIsPopupShowing);
                b.this.f3192i = zIsPopupShowing;
            }
        }

        public a() {
        }

        @Override // z1.o, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AutoCompleteTextView autoCompleteTextViewD = b.d(b.this.f4256a.getEditText());
            if (b.this.f3197n.isTouchExplorationEnabled() && b.e(autoCompleteTextViewD) && !b.this.f4258c.hasFocus()) {
                autoCompleteTextViewD.dismissDropDown();
            }
            autoCompleteTextViewD.post(new RunnableC0042a(autoCompleteTextViewD));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.b$b, reason: collision with other inner class name */
    public class ViewOnFocusChangeListenerC0043b implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC0043b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z3) {
            b.this.f4256a.setEndIconActivated(z3);
            if (z3) {
                return;
            }
            b.f(b.this, false);
            b.this.f3192i = false;
        }
    }

    public class c extends TextInputLayout.e {
        public c(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.e, i0.a
        public void d(View view, j0.b bVar) {
            super.d(view, bVar);
            if (!b.e(b.this.f4256a.getEditText())) {
                bVar.f4163a.setClassName(Spinner.class.getName());
            }
            if (bVar.f4163a.isShowingHintText()) {
                bVar.f4163a.setHintText(null);
            }
        }

        @Override // i0.a
        public void e(View view, AccessibilityEvent accessibilityEvent) {
            this.f4033a.onPopulateAccessibilityEvent(view, accessibilityEvent);
            AutoCompleteTextView autoCompleteTextViewD = b.d(b.this.f4256a.getEditText());
            if (accessibilityEvent.getEventType() == 1 && b.this.f3197n.isTouchExplorationEnabled() && !b.e(b.this.f4256a.getEditText())) {
                b.g(b.this, autoCompleteTextViewD);
            }
        }
    }

    public class d implements TextInputLayout.f {
        public d() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            AutoCompleteTextView autoCompleteTextViewD = b.d(textInputLayout.getEditText());
            b bVar = b.this;
            int boxBackgroundMode = bVar.f4256a.getBoxBackgroundMode();
            if (boxBackgroundMode == 2) {
                autoCompleteTextViewD.setDropDownBackgroundDrawable(bVar.f3196m);
            } else if (boxBackgroundMode == 1) {
                autoCompleteTextViewD.setDropDownBackgroundDrawable(bVar.f3195l);
            }
            b bVar2 = b.this;
            Objects.requireNonNull(bVar2);
            if (!(autoCompleteTextViewD.getKeyListener() != null)) {
                int boxBackgroundMode2 = bVar2.f4256a.getBoxBackgroundMode();
                g2.f boxBackground = bVar2.f4256a.getBoxBackground();
                int iD = u0.a.d(autoCompleteTextViewD, R.attr.colorControlHighlight);
                int[][] iArr = {new int[]{android.R.attr.state_pressed}, new int[0]};
                if (boxBackgroundMode2 == 2) {
                    int iD2 = u0.a.d(autoCompleteTextViewD, R.attr.colorSurface);
                    g2.f fVar = new g2.f(boxBackground.f3819d.f3842a);
                    int iE = u0.a.e(iD, iD2, 0.1f);
                    fVar.p(new ColorStateList(iArr, new int[]{iE, 0}));
                    fVar.setTint(iD2);
                    ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iE, iD2});
                    g2.f fVar2 = new g2.f(boxBackground.f3819d.f3842a);
                    fVar2.setTint(-1);
                    LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, fVar, fVar2), boxBackground});
                    WeakHashMap<View, r> weakHashMap = i0.o.f4062a;
                    autoCompleteTextViewD.setBackground(layerDrawable);
                } else if (boxBackgroundMode2 == 1) {
                    int boxBackgroundColor = bVar2.f4256a.getBoxBackgroundColor();
                    RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{u0.a.e(iD, boxBackgroundColor, 0.1f), boxBackgroundColor}), boxBackground, boxBackground);
                    WeakHashMap<View, r> weakHashMap2 = i0.o.f4062a;
                    autoCompleteTextViewD.setBackground(rippleDrawable);
                }
            }
            b bVar3 = b.this;
            Objects.requireNonNull(bVar3);
            autoCompleteTextViewD.setOnTouchListener(new h(bVar3, autoCompleteTextViewD));
            autoCompleteTextViewD.setOnFocusChangeListener(bVar3.f3188e);
            autoCompleteTextViewD.setOnDismissListener(new i(bVar3));
            autoCompleteTextViewD.setThreshold(0);
            autoCompleteTextViewD.removeTextChangedListener(b.this.f3187d);
            autoCompleteTextViewD.addTextChangedListener(b.this.f3187d);
            textInputLayout.setEndIconCheckable(true);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (!(autoCompleteTextViewD.getKeyListener() != null)) {
                CheckableImageButton checkableImageButton = b.this.f4258c;
                WeakHashMap<View, r> weakHashMap3 = i0.o.f4062a;
                checkableImageButton.setImportantForAccessibility(2);
            }
            textInputLayout.setTextInputAccessibilityDelegate(b.this.f3189f);
            textInputLayout.setEndIconVisible(true);
        }
    }

    public class e implements TextInputLayout.g {

        public class a implements Runnable {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ AutoCompleteTextView f3207d;

            public a(AutoCompleteTextView autoCompleteTextView) {
                this.f3207d = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f3207d.removeTextChangedListener(b.this.f3187d);
            }
        }

        public e() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout, int i3) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
            if (autoCompleteTextView == null || i3 != 3) {
                return;
            }
            autoCompleteTextView.post(new a(autoCompleteTextView));
            if (autoCompleteTextView.getOnFocusChangeListener() == b.this.f3188e) {
                autoCompleteTextView.setOnFocusChangeListener(null);
            }
            autoCompleteTextView.setOnTouchListener(null);
            autoCompleteTextView.setOnDismissListener(null);
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.g(b.this, (AutoCompleteTextView) b.this.f4256a.getEditText());
        }
    }

    public b(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f3187d = new a();
        this.f3188e = new ViewOnFocusChangeListenerC0043b();
        this.f3189f = new c(this.f4256a);
        this.f3190g = new d();
        this.f3191h = new e();
        this.f3192i = false;
        this.f3193j = false;
        this.f3194k = Long.MAX_VALUE;
    }

    public static AutoCompleteTextView d(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    public static boolean e(EditText editText) {
        return editText.getKeyListener() != null;
    }

    public static void f(b bVar, boolean z3) {
        if (bVar.f3193j != z3) {
            bVar.f3193j = z3;
            bVar.f3199p.cancel();
            bVar.f3198o.start();
        }
    }

    public static void g(b bVar, AutoCompleteTextView autoCompleteTextView) {
        Objects.requireNonNull(bVar);
        if (autoCompleteTextView == null) {
            return;
        }
        if (bVar.i()) {
            bVar.f3192i = false;
        }
        if (bVar.f3192i) {
            bVar.f3192i = false;
            return;
        }
        boolean z3 = bVar.f3193j;
        boolean z4 = !z3;
        if (z3 != z4) {
            bVar.f3193j = z4;
            bVar.f3199p.cancel();
            bVar.f3198o.start();
        }
        if (!bVar.f3193j) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            autoCompleteTextView.showDropDown();
        }
    }

    @Override // k2.k
    public void a() {
        float dimensionPixelOffset = this.f4257b.getResources().getDimensionPixelOffset(R.dimen.mtrl_shape_corner_size_small_component);
        float dimensionPixelOffset2 = this.f4257b.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        int dimensionPixelOffset3 = this.f4257b.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        g2.f fVarH = h(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        g2.f fVarH2 = h(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f3196m = fVarH;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f3195l = stateListDrawable;
        stateListDrawable.addState(new int[]{android.R.attr.state_above_anchor}, fVarH);
        this.f3195l.addState(new int[0], fVarH2);
        this.f4256a.setEndIconDrawable(f.a.a(this.f4257b, R.drawable.mtrl_dropdown_arrow));
        TextInputLayout textInputLayout = this.f4256a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.exposed_dropdown_menu_content_description));
        this.f4256a.setEndIconOnClickListener(new f());
        this.f4256a.a(this.f3190g);
        this.f4256a.f3135l0.add(this.f3191h);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = i1.a.f4108a;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(67);
        valueAnimatorOfFloat.addUpdateListener(new g(this));
        this.f3199p = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(50);
        valueAnimatorOfFloat2.addUpdateListener(new g(this));
        this.f3198o = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new j(this));
        this.f3197n = (AccessibilityManager) this.f4257b.getSystemService("accessibility");
    }

    @Override // k2.k
    public boolean b(int i3) {
        return i3 != 0;
    }

    public final g2.f h(float f4, float f5, float f6, int i3) {
        g2.i.b bVar = new g2.i.b();
        bVar.f3882e = new g2.a(f4);
        bVar.f3883f = new g2.a(f4);
        bVar.f3885h = new g2.a(f5);
        bVar.f3884g = new g2.a(f5);
        g2.i iVarA = bVar.a();
        Context context = this.f4257b;
        String str = g2.f.f3818z;
        int iC = d2.b.c(context, R.attr.colorSurface, g2.f.class.getSimpleName());
        g2.f fVar = new g2.f();
        fVar.f3819d.f3843b = new w1.a(context);
        fVar.w();
        fVar.p(ColorStateList.valueOf(iC));
        g2.f.b bVar2 = fVar.f3819d;
        if (bVar2.f3856o != f6) {
            bVar2.f3856o = f6;
            fVar.w();
        }
        fVar.f3819d.f3842a = iVarA;
        fVar.invalidateSelf();
        g2.f.b bVar3 = fVar.f3819d;
        if (bVar3.f3850i == null) {
            bVar3.f3850i = new Rect();
        }
        fVar.f3819d.f3850i.set(0, i3, 0, i3);
        fVar.invalidateSelf();
        return fVar;
    }

    public final boolean i() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f3194k;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }
}

package com.google.android.material.textfield;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import k2.k;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class a extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextWatcher f3174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View.OnFocusChangeListener f3175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextInputLayout.f f3176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextInputLayout.g f3177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AnimatorSet f3178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ValueAnimator f3179i;

    /* JADX INFO: renamed from: com.google.android.material.textfield.a$a, reason: collision with other inner class name */
    public class C0040a implements TextWatcher {
        public C0040a() {
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0023  */
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            boolean z3;
            if (a.this.f4256a.getSuffixText() != null) {
                return;
            }
            a aVar = a.this;
            if (aVar.f4256a.hasFocus()) {
                z3 = editable.length() > 0;
            }
            aVar.d(z3);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        }
    }

    public class b implements View.OnFocusChangeListener {
        public b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z3) {
            a.this.d((TextUtils.isEmpty(((EditText) view).getText()) ^ true) && z3);
        }
    }

    public class c implements TextInputLayout.f {
        public c() {
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001c  */
        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            boolean z3;
            EditText editText = textInputLayout.getEditText();
            if (editText.hasFocus()) {
                z3 = editText.getText().length() > 0;
            }
            textInputLayout.setEndIconVisible(z3);
            textInputLayout.setEndIconCheckable(false);
            editText.setOnFocusChangeListener(a.this.f3175e);
            editText.removeTextChangedListener(a.this.f3174d);
            editText.addTextChangedListener(a.this.f3174d);
        }
    }

    public class d implements TextInputLayout.g {

        /* JADX INFO: renamed from: com.google.android.material.textfield.a$d$a, reason: collision with other inner class name */
        public class RunnableC0041a implements Runnable {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ EditText f3184d;

            public RunnableC0041a(EditText editText) {
                this.f3184d = editText;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f3184d.removeTextChangedListener(a.this.f3174d);
            }
        }

        public d() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout, int i3) {
            EditText editText = textInputLayout.getEditText();
            if (editText == null || i3 != 2) {
                return;
            }
            editText.post(new RunnableC0041a(editText));
            if (editText.getOnFocusChangeListener() == a.this.f3175e) {
                editText.setOnFocusChangeListener(null);
            }
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Editable text = a.this.f4256a.getEditText().getText();
            if (text != null) {
                text.clear();
            }
            a.this.f4256a.o();
        }
    }

    public a(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f3174d = new C0040a();
        this.f3175e = new b();
        this.f3176f = new c();
        this.f3177g = new d();
    }

    @Override // k2.k
    public void a() {
        this.f4256a.setEndIconDrawable(f.a.a(this.f4257b, R.drawable.mtrl_ic_cancel));
        TextInputLayout textInputLayout = this.f4256a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.clear_text_end_icon_content_description));
        this.f4256a.setEndIconOnClickListener(new e());
        this.f4256a.a(this.f3176f);
        this.f4256a.f3135l0.add(this.f3177g);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(i1.a.f4111d);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new k2.d(this));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = i1.a.f4108a;
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(100L);
        valueAnimatorOfFloat2.addUpdateListener(new k2.c(this));
        AnimatorSet animatorSet = new AnimatorSet();
        this.f3178h = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.f3178h.addListener(new k2.a(this));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat3.setDuration(100L);
        valueAnimatorOfFloat3.addUpdateListener(new k2.c(this));
        this.f3179i = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new k2.b(this));
    }

    @Override // k2.k
    public void c(boolean z3) {
        if (this.f4256a.getSuffixText() == null) {
            return;
        }
        d(z3);
    }

    public final void d(boolean z3) {
        boolean z4 = this.f4256a.k() == z3;
        if (z3 && !this.f3178h.isRunning()) {
            this.f3179i.cancel();
            this.f3178h.start();
            if (z4) {
                this.f3178h.end();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.f3178h.cancel();
        this.f3179i.start();
        if (z4) {
            this.f3179i.end();
        }
    }
}

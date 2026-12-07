package com.google.android.material.textfield;

import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import k2.k;
import xyz.aethersx2.custom.R;
import z1.o;

/* JADX INFO: loaded from: classes.dex */
public class c extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextWatcher f3210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextInputLayout.f f3211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextInputLayout.g f3212f;

    public class a extends o {
        public a() {
        }

        @Override // z1.o, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
            c cVar = c.this;
            cVar.f4258c.setChecked(!c.d(cVar));
        }
    }

    public class b implements TextInputLayout.f {
        public b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(true);
            textInputLayout.setEndIconCheckable(true);
            c cVar = c.this;
            cVar.f4258c.setChecked(!c.d(cVar));
            editText.removeTextChangedListener(c.this.f3210d);
            editText.addTextChangedListener(c.this.f3210d);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.c$c, reason: collision with other inner class name */
    public class C0044c implements TextInputLayout.g {

        /* JADX INFO: renamed from: com.google.android.material.textfield.c$c$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ EditText f3216d;

            public a(EditText editText) {
                this.f3216d = editText;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f3216d.removeTextChangedListener(c.this.f3210d);
            }
        }

        public C0044c() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout, int i3) {
            EditText editText = textInputLayout.getEditText();
            if (editText == null || i3 != 1) {
                return;
            }
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            editText.post(new a(editText));
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EditText editText = c.this.f4256a.getEditText();
            if (editText == null) {
                return;
            }
            int selectionEnd = editText.getSelectionEnd();
            if (c.d(c.this)) {
                editText.setTransformationMethod(null);
            } else {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            if (selectionEnd >= 0) {
                editText.setSelection(selectionEnd);
            }
            c.this.f4256a.o();
        }
    }

    public c(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f3210d = new a();
        this.f3211e = new b();
        this.f3212f = new C0044c();
    }

    public static boolean d(c cVar) {
        EditText editText = cVar.f4256a.getEditText();
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    @Override // k2.k
    public void a() {
        this.f4256a.setEndIconDrawable(f.a.a(this.f4257b, R.drawable.design_password_eye));
        TextInputLayout textInputLayout = this.f4256a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.password_toggle_content_description));
        this.f4256a.setEndIconOnClickListener(new d());
        this.f4256a.a(this.f3211e);
        this.f4256a.f3135l0.add(this.f3212f);
        EditText editText = this.f4256a.getEditText();
        if (editText != null && (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224)) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}

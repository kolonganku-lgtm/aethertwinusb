package x0;

import android.R;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.preference.EditTextPreference;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class a extends androidx.preference.a {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public EditText f4929v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public CharSequence f4930w0;

    @Override // androidx.preference.a, androidx.fragment.app.l, androidx.fragment.app.n
    public void N(Bundle bundle) {
        super.N(bundle);
        if (bundle == null) {
            this.f4930w0 = z0().X;
        } else {
            this.f4930w0 = bundle.getCharSequence("EditTextPreferenceDialogFragment.text");
        }
    }

    @Override // androidx.preference.a, androidx.fragment.app.l, androidx.fragment.app.n
    public void U(Bundle bundle) {
        super.U(bundle);
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", this.f4930w0);
    }

    @Override // androidx.preference.a
    public void w0(View view) {
        super.w0(view);
        EditText editText = (EditText) view.findViewById(R.id.edit);
        this.f4929v0 = editText;
        if (editText == null) {
            throw new IllegalStateException("Dialog view must contain an EditText with id @android:id/edit");
        }
        editText.requestFocus();
        this.f4929v0.setText(this.f4930w0);
        EditText editText2 = this.f4929v0;
        editText2.setSelection(editText2.getText().length());
        Objects.requireNonNull(z0());
    }

    @Override // androidx.preference.a
    public void x0(boolean z3) {
        if (z3) {
            String string = this.f4929v0.getText().toString();
            EditTextPreference editTextPreferenceZ0 = z0();
            if (editTextPreferenceZ0.a(string)) {
                editTextPreferenceZ0.R(string);
            }
        }
    }

    public final EditTextPreference z0() {
        return (EditTextPreference) v0();
    }
}

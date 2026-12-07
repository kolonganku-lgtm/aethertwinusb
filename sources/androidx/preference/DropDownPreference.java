package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import x0.h;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class DropDownPreference extends ListPreference {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Context f1756c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ArrayAdapter f1757d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Spinner f1758e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final AdapterView.OnItemSelectedListener f1759f0;

    public class a implements AdapterView.OnItemSelectedListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i3, long j3) {
            if (i3 >= 0) {
                String string = DropDownPreference.this.Y[i3].toString();
                if (string.equals(DropDownPreference.this.Z) || !DropDownPreference.this.a(string)) {
                    return;
                }
                DropDownPreference.this.W(string);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.dropdownPreferenceStyle, 0);
        this.f1759f0 = new a();
        this.f1756c0 = context;
        this.f1757d0 = new ArrayAdapter(context, android.R.layout.simple_spinner_dropdown_item);
        X();
    }

    @Override // androidx.preference.ListPreference
    public void U(CharSequence[] charSequenceArr) {
        this.X = charSequenceArr;
        X();
    }

    public final void X() {
        this.f1757d0.clear();
        CharSequence[] charSequenceArr = this.X;
        if (charSequenceArr != null) {
            for (CharSequence charSequence : charSequenceArr) {
                this.f1757d0.add(charSequence.toString());
            }
        }
    }

    @Override // androidx.preference.Preference
    public void o() {
        super.o();
        ArrayAdapter arrayAdapter = this.f1757d0;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.preference.Preference
    public void t(h hVar) {
        Spinner spinner = (Spinner) hVar.f1937d.findViewById(R.id.spinner);
        this.f1758e0 = spinner;
        spinner.setAdapter((SpinnerAdapter) this.f1757d0);
        this.f1758e0.setOnItemSelectedListener(this.f1759f0);
        Spinner spinner2 = this.f1758e0;
        String str = this.Z;
        CharSequence[] charSequenceArr = this.Y;
        int i3 = -1;
        if (str != null && charSequenceArr != null) {
            for (int length = charSequenceArr.length - 1; length >= 0; length--) {
                if (charSequenceArr[length].equals(str)) {
                    i3 = length;
                    break;
                }
            }
        }
        spinner2.setSelection(i3);
        super.t(hVar);
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    public void u() {
        this.f1758e0.performClick();
    }
}

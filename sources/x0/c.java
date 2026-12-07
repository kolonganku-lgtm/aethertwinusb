package x0;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.preference.ListPreference;

/* JADX INFO: loaded from: classes.dex */
public class c extends androidx.preference.a {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f4931v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public CharSequence[] f4932w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public CharSequence[] f4933x0;

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i3) {
            c cVar = c.this;
            cVar.f4931v0 = i3;
            cVar.onClick(dialogInterface, -1);
            dialogInterface.dismiss();
        }
    }

    @Override // androidx.preference.a, androidx.fragment.app.l, androidx.fragment.app.n
    public void N(Bundle bundle) {
        super.N(bundle);
        if (bundle != null) {
            this.f4931v0 = bundle.getInt("ListPreferenceDialogFragment.index", 0);
            this.f4932w0 = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.f4933x0 = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            return;
        }
        ListPreference listPreference = (ListPreference) v0();
        if (listPreference.X == null || listPreference.Y == null) {
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        this.f4931v0 = listPreference.R(listPreference.Z);
        this.f4932w0 = listPreference.X;
        this.f4933x0 = listPreference.Y;
    }

    @Override // androidx.preference.a, androidx.fragment.app.l, androidx.fragment.app.n
    public void U(Bundle bundle) {
        super.U(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.f4931v0);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.f4932w0);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.f4933x0);
    }

    @Override // androidx.preference.a
    public void x0(boolean z3) {
        int i3;
        if (!z3 || (i3 = this.f4931v0) < 0) {
            return;
        }
        String string = this.f4933x0[i3].toString();
        ListPreference listPreference = (ListPreference) v0();
        if (listPreference.a(string)) {
            listPreference.W(string);
        }
    }

    @Override // androidx.preference.a
    public void y0(androidx.appcompat.app.d.a aVar) {
        aVar.g(this.f4932w0, this.f4931v0, new a());
        aVar.f(null, null);
    }
}

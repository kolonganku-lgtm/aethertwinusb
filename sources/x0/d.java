package x0;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertController;
import androidx.preference.MultiSelectListPreference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class d extends androidx.preference.a {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public Set<String> f4935v0 = new HashSet();

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f4936w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public CharSequence[] f4937x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public CharSequence[] f4938y0;

    public class a implements DialogInterface.OnMultiChoiceClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnMultiChoiceClickListener
        public void onClick(DialogInterface dialogInterface, int i3, boolean z3) {
            if (z3) {
                d dVar = d.this;
                dVar.f4936w0 = dVar.f4935v0.add(dVar.f4938y0[i3].toString()) | dVar.f4936w0;
            } else {
                d dVar2 = d.this;
                dVar2.f4936w0 = dVar2.f4935v0.remove(dVar2.f4938y0[i3].toString()) | dVar2.f4936w0;
            }
        }
    }

    @Override // androidx.preference.a, androidx.fragment.app.l, androidx.fragment.app.n
    public void N(Bundle bundle) {
        super.N(bundle);
        if (bundle != null) {
            this.f4935v0.clear();
            this.f4935v0.addAll(bundle.getStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values"));
            this.f4936w0 = bundle.getBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", false);
            this.f4937x0 = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries");
            this.f4938y0 = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues");
            return;
        }
        MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) v0();
        if (multiSelectListPreference.X == null || multiSelectListPreference.Y == null) {
            throw new IllegalStateException("MultiSelectListPreference requires an entries array and an entryValues array.");
        }
        this.f4935v0.clear();
        this.f4935v0.addAll(multiSelectListPreference.Z);
        this.f4936w0 = false;
        this.f4937x0 = multiSelectListPreference.X;
        this.f4938y0 = multiSelectListPreference.Y;
    }

    @Override // androidx.preference.a, androidx.fragment.app.l, androidx.fragment.app.n
    public void U(Bundle bundle) {
        super.U(bundle);
        bundle.putStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values", new ArrayList<>(this.f4935v0));
        bundle.putBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", this.f4936w0);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries", this.f4937x0);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues", this.f4938y0);
    }

    @Override // androidx.preference.a
    public void x0(boolean z3) {
        if (z3 && this.f4936w0) {
            MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) v0();
            if (multiSelectListPreference.a(this.f4935v0)) {
                multiSelectListPreference.R(this.f4935v0);
            }
        }
        this.f4936w0 = false;
    }

    @Override // androidx.preference.a
    public void y0(androidx.appcompat.app.d.a aVar) {
        int length = this.f4938y0.length;
        boolean[] zArr = new boolean[length];
        for (int i3 = 0; i3 < length; i3++) {
            zArr[i3] = this.f4935v0.contains(this.f4938y0[i3].toString());
        }
        CharSequence[] charSequenceArr = this.f4937x0;
        a aVar2 = new a();
        AlertController.b bVar = aVar.f196a;
        bVar.f178p = charSequenceArr;
        bVar.f186x = aVar2;
        bVar.f182t = zArr;
        bVar.f183u = true;
    }
}

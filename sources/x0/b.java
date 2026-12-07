package x0;

import android.content.Context;
import android.text.TextUtils;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import java.util.ArrayList;
import java.util.List;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Preference {
    public long R;

    public b(Context context, List<Preference> list, long j3) {
        super(context);
        this.I = R.layout.expand_button;
        H(R.drawable.ic_arrow_down_24dp);
        M(R.string.expand_button_title);
        if (999 != this.f1774j) {
            this.f1774j = 999;
            q();
        }
        ArrayList arrayList = new ArrayList();
        CharSequence string = null;
        for (Preference preference : list) {
            CharSequence charSequence = preference.f1775k;
            boolean z3 = preference instanceof PreferenceGroup;
            if (z3 && !TextUtils.isEmpty(charSequence)) {
                arrayList.add((PreferenceGroup) preference);
            }
            if (arrayList.contains(preference.M)) {
                if (z3) {
                    arrayList.add((PreferenceGroup) preference);
                }
            } else if (!TextUtils.isEmpty(charSequence)) {
                string = string == null ? charSequence : this.f1768d.getString(R.string.summary_collapsed_preference_list, string, charSequence);
            }
        }
        L(string);
        this.R = j3 + 1000000;
    }

    @Override // androidx.preference.Preference
    public long d() {
        return this.R;
    }

    @Override // androidx.preference.Preference
    public void t(h hVar) {
        super.t(hVar);
        hVar.f4951x = false;
    }
}

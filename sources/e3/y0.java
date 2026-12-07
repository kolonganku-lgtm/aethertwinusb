package e3;

import androidx.preference.Preference;
import xyz.aethersx2.android.GameListEntry;
import xyz.aethersx2.android.MainActivity;
import xyz.aethersx2.android.RadioButtonPreference;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y0 implements androidx.appcompat.widget.q0.a, Preference.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f3713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3714b;

    public /* synthetic */ y0(MainActivity mainActivity, GameListEntry gameListEntry) {
        this.f3713a = mainActivity;
        this.f3714b = gameListEntry;
    }

    public /* synthetic */ y0(xyz.aethersx2.android.i.b bVar, String str) {
        this.f3713a = bVar;
        this.f3714b = str;
    }

    @Override // androidx.preference.Preference.e
    public boolean b(Preference preference) {
        xyz.aethersx2.android.i.b bVar = (xyz.aethersx2.android.i.b) this.f3713a;
        String str = (String) this.f3714b;
        for (RadioButtonPreference radioButtonPreference : bVar.f5198g0) {
            if (radioButtonPreference != preference) {
                radioButtonPreference.R(false);
            }
        }
        ((RadioButtonPreference) preference).R(true);
        bVar.Y.getSharedPreferences().edit().putString("Filenames/BIOS", str).commit();
        return true;
    }
}

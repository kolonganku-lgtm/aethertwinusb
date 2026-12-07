package e3;

import androidx.preference.Preference;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Preference.d, Preference.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ xyz.aethersx2.android.b.a f3694a;

    public /* synthetic */ t(xyz.aethersx2.android.b.a aVar, int i3) {
        this.f3694a = aVar;
    }

    @Override // androidx.preference.Preference.d
    public boolean a(Preference preference, Object obj) {
        xyz.aethersx2.android.b.a aVar = this.f3694a;
        aVar.y0();
        aVar.x0(obj.toString());
        return true;
    }

    @Override // androidx.preference.Preference.e
    public boolean b(Preference preference) {
        xyz.aethersx2.android.b.a aVar = this.f3694a;
        androidx.appcompat.app.d.a aVar2 = new androidx.appcompat.app.d.a(aVar.m());
        aVar2.b(R.string.controller_settings_clear_controller_bindings_confirm);
        aVar2.e(R.string.main_activity_yes, new q(aVar));
        aVar2.c(R.string.main_activity_no, d.f3572j);
        aVar2.a().show();
        return true;
    }
}

package e3;

import androidx.preference.Preference;
import xyz.aethersx2.android.EmulationActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g0 implements xyz.aethersx2.android.b.c, Preference.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmulationActivity.a f3608a;

    public /* synthetic */ g0(EmulationActivity.a aVar, int i3) {
        this.f3608a = aVar;
    }

    @Override // androidx.preference.Preference.d
    public boolean a(Preference preference, Object obj) {
        this.f3608a.f4987n0.A = false;
        return true;
    }
}

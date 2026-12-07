package xyz.aethersx2.android;

import android.os.Bundle;
import e3.k;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class ControllerSettingsActivity extends k {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public b f4973t;

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, y.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(null);
        setContentView(R.layout.settings_activity);
        this.f4973t = new b();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(o());
        aVar.g(R.id.settings, this.f4973t);
        aVar.d();
        e.a aVarS = s();
        if (aVarS != null) {
            aVarS.m(true);
            aVarS.o(R.string.controller_mapping_activity_title);
        }
    }
}

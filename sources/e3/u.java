package e3;

import android.view.InputDevice;
import androidx.appcompat.app.AlertController;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import java.util.ArrayList;
import xyz.aethersx2.android.EmulationSurfaceView;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements Preference.e, xyz.aethersx2.android.a.InterfaceC0082a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ xyz.aethersx2.android.b.a f3696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ListPreference f3697b;

    public /* synthetic */ u(xyz.aethersx2.android.b.a aVar, ListPreference listPreference, int i3) {
        this.f3696a = aVar;
        this.f3697b = listPreference;
    }

    @Override // androidx.preference.Preference.e
    public boolean b(Preference preference) {
        xyz.aethersx2.android.b.a aVar = this.f3696a;
        xyz.aethersx2.android.a aVar2 = new xyz.aethersx2.android.a(aVar.m(), aVar.f5132g0, new u(aVar, this.f3697b, 1));
        ArrayList arrayList = new ArrayList();
        for (int i3 : InputDevice.getDeviceIds()) {
            InputDevice device = InputDevice.getDevice(i3);
            if (device != null && EmulationSurfaceView.c(device) && EmulationSurfaceView.e(device)) {
                arrayList.add(device);
            }
        }
        if (arrayList.isEmpty()) {
            androidx.appcompat.app.d.a aVar3 = new androidx.appcompat.app.d.a(aVar2.f5118a);
            aVar3.b(R.string.controller_auto_mapping_no_devices);
            aVar3.e(R.string.android_progress_callback_ok, d.f3569g);
            aVar3.a().show();
        } else {
            String[] strArr = new String[arrayList.size()];
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                strArr[i4] = ((InputDevice) arrayList.get(i4)).getName();
            }
            androidx.appcompat.app.d.a aVar4 = new androidx.appcompat.app.d.a(aVar2.f5118a);
            aVar4.h(R.string.controller_auto_mapping_select_device);
            l lVar = new l(aVar2, arrayList);
            AlertController.b bVar = aVar4.f196a;
            bVar.f178p = strArr;
            bVar.f180r = lVar;
            aVar4.a().show();
        }
        return true;
    }
}

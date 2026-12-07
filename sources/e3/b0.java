package e3;

import android.content.DialogInterface;
import xyz.aethersx2.android.EmulationActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EmulationActivity f3556e;

    public /* synthetic */ b0(EmulationActivity emulationActivity, int i3) {
        this.f3555d = i3;
        this.f3556e = emulationActivity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f3555d) {
            case 0:
                EmulationActivity emulationActivity = this.f3556e;
                int i3 = EmulationActivity.D;
                emulationActivity.y();
                break;
            default:
                EmulationActivity emulationActivity2 = this.f3556e;
                int i4 = EmulationActivity.D;
                emulationActivity2.y();
                break;
        }
    }
}

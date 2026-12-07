package e3;

import xyz.aethersx2.android.EmulationActivity;
import xyz.aethersx2.android.TouchscreenControllerButtonView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EmulationActivity f3591e;

    public /* synthetic */ d0(EmulationActivity emulationActivity, int i3) {
        this.f3590d = i3;
        this.f3591e = emulationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3590d) {
            case 0:
                EmulationActivity emulationActivity = this.f3591e;
                int i3 = EmulationActivity.D;
                emulationActivity.finish();
                break;
            default:
                EmulationActivity emulationActivity2 = this.f3591e;
                int i4 = TouchscreenControllerButtonView.f5086n;
                boolean z3 = emulationActivity2.A;
                boolean z4 = !z3;
                if (z3 != z4) {
                    emulationActivity2.A = z4;
                    emulationActivity2.B();
                    break;
                }
                break;
        }
    }
}

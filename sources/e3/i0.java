package e3;

import android.os.Process;
import android.util.Log;
import xyz.aethersx2.android.EmulationActivity;
import xyz.aethersx2.android.NativeLibrary;

/* JADX INFO: loaded from: classes.dex */
public class i0 extends Thread {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f3621i = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EmulationActivity f3622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3625g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f3626h;

    public i0(EmulationActivity emulationActivity, String str, boolean z3, String str2) {
        super(null, null, "EmulationThread", 3145728L);
        this.f3625g = true;
        this.f3622d = emulationActivity;
        this.f3623e = str;
        this.f3624f = z3;
        this.f3626h = str2;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            Process.setThreadPriority(-1);
        } catch (Exception e4) {
            StringBuilder sbA = android.support.v4.media.b.a("Failed to set priority for emulation thread: ");
            sbA.append(e4.getMessage());
            Log.i("EmulationThread", sbA.toString());
        }
        NativeLibrary.runVMThread(this.f3622d, this.f3623e, this.f3624f, this.f3626h);
        Log.i("EmulationThread", "Emulation thread exiting.");
        synchronized (this) {
            if (this.f3625g) {
                EmulationActivity emulationActivity = this.f3622d;
                emulationActivity.runOnUiThread(new d0(emulationActivity, 0));
            }
        }
    }
}

package e3;

import android.content.DialogInterface;
import xyz.aethersx2.android.AndroidProgressCallback;
import xyz.aethersx2.android.ControllerBindingPreference;
import xyz.aethersx2.android.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3599d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3600e;

    public /* synthetic */ f(AndroidProgressCallback.b bVar) {
        this.f3600e = bVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f3599d) {
            case 0:
                AndroidProgressCallback.b bVar = (AndroidProgressCallback.b) this.f3600e;
                synchronized (bVar) {
                    bVar.notify();
                    break;
                }
                return;
            case 1:
                ((ControllerBindingPreference) this.f3600e).T();
                return;
            default:
                MainActivity mainActivity = (MainActivity) this.f3600e;
                int i3 = MainActivity.E;
                mainActivity.finish();
                return;
        }
    }
}

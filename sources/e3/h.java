package e3;

import android.os.Vibrator;
import xyz.aethersx2.android.AndroidProgressCallback;
import xyz.aethersx2.android.NativeLibrary;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3613f;

    public /* synthetic */ h(Vibrator vibrator, Vibrator vibrator2) {
        this.f3611d = 2;
        this.f3612e = vibrator;
        this.f3613f = vibrator2;
    }

    public /* synthetic */ h(AndroidProgressCallback androidProgressCallback, String str, int i3) {
        this.f3611d = i3;
        this.f3612e = androidProgressCallback;
        this.f3613f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3611d) {
            case 0:
                AndroidProgressCallback androidProgressCallback = (AndroidProgressCallback) this.f3612e;
                androidProgressCallback.f4970b.setTitle((String) this.f3613f);
                androidProgressCallback.a();
                break;
            case 1:
                AndroidProgressCallback androidProgressCallback2 = (AndroidProgressCallback) this.f3612e;
                androidProgressCallback2.f4970b.setMessage((String) this.f3613f);
                androidProgressCallback2.a();
                break;
            default:
                NativeLibrary.lambda$setManagedVibratorIntensity$3((Vibrator) this.f3612e, (Vibrator) this.f3613f);
                break;
        }
    }
}

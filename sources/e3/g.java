package e3;

import android.os.Vibrator;
import xyz.aethersx2.android.AndroidProgressCallback;
import xyz.aethersx2.android.NativeLibrary;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3607f;

    public /* synthetic */ g(Vibrator vibrator, int i3) {
        this.f3605d = 2;
        this.f3606e = vibrator;
        this.f3607f = i3;
    }

    public /* synthetic */ g(AndroidProgressCallback androidProgressCallback, int i3, int i4) {
        this.f3605d = i4;
        this.f3606e = androidProgressCallback;
        this.f3607f = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3605d) {
            case 0:
                AndroidProgressCallback androidProgressCallback = (AndroidProgressCallback) this.f3606e;
                androidProgressCallback.f4970b.setMax(this.f3607f);
                androidProgressCallback.a();
                break;
            case 1:
                AndroidProgressCallback androidProgressCallback2 = (AndroidProgressCallback) this.f3606e;
                androidProgressCallback2.f4970b.setProgress(this.f3607f);
                androidProgressCallback2.a();
                break;
            default:
                NativeLibrary.lambda$setVibratorIntensity$2((Vibrator) this.f3606e, this.f3607f);
                break;
        }
    }
}

package e3;

import android.os.Vibrator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3638d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3639e;

    public /* synthetic */ k0(Vibrator vibrator) {
        this.f3639e = vibrator;
    }

    public /* synthetic */ k0(xyz.aethersx2.android.c cVar) {
        this.f3639e = cVar;
    }

    public /* synthetic */ k0(xyz.aethersx2.android.e eVar) {
        this.f3639e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3638d) {
            case 0:
                ((xyz.aethersx2.android.c) this.f3639e).Y.setRefreshing(false);
                break;
            case 1:
                ((xyz.aethersx2.android.e) this.f3639e).Y.setRefreshing(false);
                break;
            default:
                ((Vibrator) this.f3639e).cancel();
                break;
        }
    }
}

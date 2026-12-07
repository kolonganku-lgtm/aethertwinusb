package e3;

import android.content.DialogInterface;
import androidx.appcompat.app.AlertController;
import xyz.aethersx2.android.AndroidProgressCallback;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AndroidProgressCallback f3629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f3630f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3631g;

    public /* synthetic */ j(AndroidProgressCallback androidProgressCallback, String str, Object obj, int i3) {
        this.f3628d = i3;
        this.f3629e = androidProgressCallback;
        this.f3630f = str;
        this.f3631g = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3628d) {
            case 0:
                AndroidProgressCallback androidProgressCallback = this.f3629e;
                String str = this.f3630f;
                final Object obj = this.f3631g;
                androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(androidProgressCallback.f4969a);
                String string = androidProgressCallback.f4969a.getString(R.string.android_progress_callback_information);
                AlertController.b bVar = aVar.f196a;
                bVar.f166d = string;
                bVar.f168f = str;
                aVar.f(androidProgressCallback.f4969a.getString(R.string.android_progress_callback_ok), d.f3568f);
                final int i3 = 1;
                aVar.f196a.f176n = new DialogInterface.OnDismissListener() { // from class: e3.e
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        switch (i3) {
                            case 0:
                                Object obj2 = obj;
                                synchronized (obj2) {
                                    obj2.notify();
                                    break;
                                }
                                return;
                            default:
                                Object obj3 = obj;
                                synchronized (obj3) {
                                    obj3.notify();
                                    break;
                                }
                                return;
                        }
                    }
                };
                aVar.a().show();
                break;
            default:
                AndroidProgressCallback androidProgressCallback2 = this.f3629e;
                String str2 = this.f3630f;
                final Object obj2 = this.f3631g;
                androidx.appcompat.app.d.a aVar2 = new androidx.appcompat.app.d.a(androidProgressCallback2.f4969a);
                AlertController.b bVar2 = aVar2.f196a;
                bVar2.f166d = "Error";
                bVar2.f168f = str2;
                aVar2.f(androidProgressCallback2.f4969a.getString(R.string.android_progress_callback_ok), d.f3567e);
                final int i4 = 0;
                aVar2.f196a.f176n = new DialogInterface.OnDismissListener() { // from class: e3.e
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        switch (i4) {
                            case 0:
                                Object obj3 = obj2;
                                synchronized (obj3) {
                                    obj3.notify();
                                    break;
                                }
                                return;
                            default:
                                Object obj4 = obj2;
                                synchronized (obj4) {
                                    obj4.notify();
                                    break;
                                }
                                return;
                        }
                    }
                };
                aVar2.a().show();
                break;
        }
    }
}

package e3;

import android.content.DialogInterface;
import android.util.Log;
import androidx.appcompat.app.AlertController;
import java.util.Objects;
import xyz.aethersx2.android.AndroidProgressCallback;
import xyz.aethersx2.android.GameListEntry;
import xyz.aethersx2.android.NativeLibrary;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3617d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3620g;

    public /* synthetic */ i(String str, String str2, k kVar) {
        this.f3619f = str;
        this.f3618e = str2;
        this.f3620g = kVar;
    }

    public /* synthetic */ i(AndroidProgressCallback androidProgressCallback, String str, AndroidProgressCallback.b bVar) {
        this.f3618e = androidProgressCallback;
        this.f3619f = str;
        this.f3620g = bVar;
    }

    public /* synthetic */ i(xyz.aethersx2.android.d dVar, AndroidProgressCallback androidProgressCallback, GameListEntry[] gameListEntryArr) {
        this.f3619f = dVar;
        this.f3618e = androidProgressCallback;
        this.f3620g = gameListEntryArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3617d) {
            case 0:
                AndroidProgressCallback androidProgressCallback = (AndroidProgressCallback) this.f3618e;
                String str = (String) this.f3619f;
                final AndroidProgressCallback.b bVar = (AndroidProgressCallback.b) this.f3620g;
                androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(androidProgressCallback.f4969a);
                String string = androidProgressCallback.f4969a.getString(R.string.android_progress_callback_confirmation);
                AlertController.b bVar2 = aVar.f196a;
                bVar2.f166d = string;
                bVar2.f168f = str;
                final int i3 = 0;
                aVar.f(androidProgressCallback.f4969a.getString(R.string.android_progress_callback_yes), new DialogInterface.OnClickListener() { // from class: e3.c
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i4) {
                        switch (i3) {
                            case 0:
                                bVar.f4972a = true;
                                dialogInterface.dismiss();
                                break;
                            default:
                                bVar.f4972a = false;
                                dialogInterface.dismiss();
                                break;
                        }
                    }
                });
                String string2 = androidProgressCallback.f4969a.getString(R.string.android_progress_callback_no);
                final int i4 = 1;
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: e3.c
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i5) {
                        switch (i4) {
                            case 0:
                                bVar.f4972a = true;
                                dialogInterface.dismiss();
                                break;
                            default:
                                bVar.f4972a = false;
                                dialogInterface.dismiss();
                                break;
                        }
                    }
                };
                AlertController.b bVar3 = aVar.f196a;
                bVar3.f171i = string2;
                bVar3.f172j = onClickListener;
                bVar3.f176n = new f(bVar);
                aVar.a().show();
                break;
            case 1:
                xyz.aethersx2.android.d dVar = (xyz.aethersx2.android.d) this.f3619f;
                AndroidProgressCallback androidProgressCallback2 = (AndroidProgressCallback) this.f3618e;
                GameListEntry[] gameListEntryArr = (GameListEntry[]) this.f3620g;
                Objects.requireNonNull(dVar);
                try {
                    androidProgressCallback2.dismiss();
                } catch (Exception e4) {
                    Log.e("GameList", "Exception dismissing refresh progress");
                    e4.printStackTrace();
                }
                dVar.f5151b = gameListEntryArr;
                dVar.a();
                break;
            default:
                NativeLibrary.lambda$reportErrorAsync$0((String) this.f3619f, (String) this.f3618e, (k) this.f3620g);
                break;
        }
    }
}

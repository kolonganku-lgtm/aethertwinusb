package e3;

import android.content.DialogInterface;
import android.content.Intent;
import android.widget.Toast;
import java.io.File;
import java.util.Objects;
import xyz.aethersx2.android.ControllerSettingsActivity;
import xyz.aethersx2.android.MainActivity;
import xyz.aethersx2.android.MemoryCardInfo;
import xyz.aethersx2.android.NativeLibrary;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MainActivity f3699e;

    public /* synthetic */ u0(MainActivity mainActivity, int i3) {
        this.f3698d = i3;
        switch (i3) {
            case 1:
                this.f3699e = mainActivity;
                break;
            case 2:
                this.f3699e = mainActivity;
                break;
            case 3:
                this.f3699e = mainActivity;
                break;
            case 4:
                this.f3699e = mainActivity;
                break;
            case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                this.f3699e = mainActivity;
                break;
            case 6:
                this.f3699e = mainActivity;
                break;
            default:
                this.f3699e = mainActivity;
                break;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        switch (this.f3698d) {
            case 0:
                MainActivity mainActivity = this.f3699e;
                int i4 = MainActivity.E;
                Objects.requireNonNull(mainActivity);
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.setType("*/*");
                intent.addCategory("android.intent.category.OPENABLE");
                mainActivity.startActivityForResult(intent, 3);
                break;
            case 1:
                MainActivity mainActivity2 = this.f3699e;
                int i5 = MainActivity.E;
                Objects.requireNonNull(mainActivity2);
                Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
                intent2.setType("image/*");
                intent2.addCategory("android.intent.category.OPENABLE");
                mainActivity2.startActivityForResult(Intent.createChooser(intent2, "Choose Background Image"), 9);
                dialogInterface.dismiss();
                break;
            case 2:
                MainActivity mainActivity3 = this.f3699e;
                int i6 = MainActivity.E;
                Objects.requireNonNull(mainActivity3);
                File file = new File(mainActivity3.x());
                if (file.exists()) {
                    file.delete();
                }
                mainActivity3.F();
                dialogInterface.dismiss();
                break;
            case 3:
                MainActivity mainActivity4 = this.f3699e;
                int i7 = MainActivity.E;
                Objects.requireNonNull(mainActivity4);
                NativeLibrary.setDefaultSettings(false);
                Toast.makeText(mainActivity4, R.string.reset_settings_safe_loaded, 1).show();
                break;
            case 4:
                MainActivity mainActivity5 = this.f3699e;
                int i8 = MainActivity.E;
                Objects.requireNonNull(mainActivity5);
                NativeLibrary.setDefaultSettings(true);
                Toast.makeText(mainActivity5, R.string.reset_settings_unsafe_loaded, 1).show();
                break;
            case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                MainActivity mainActivity6 = this.f3699e;
                dialogInterface.dismiss();
                mainActivity6.D();
                break;
            default:
                MainActivity mainActivity7 = this.f3699e;
                dialogInterface.dismiss();
                mainActivity7.startActivity(new Intent(mainActivity7, (Class<?>) ControllerSettingsActivity.class));
                break;
        }
    }
}

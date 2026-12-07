package e3;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.widget.Toast;
import java.util.Objects;
import xyz.aethersx2.android.EmulationActivity;
import xyz.aethersx2.android.NativeLibrary;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EmulationActivity f3546e;

    public /* synthetic */ a0(EmulationActivity emulationActivity, int i3) {
        this.f3545d = i3;
        if (i3 == 1 || i3 != 2) {
        }
        this.f3546e = emulationActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        switch (this.f3545d) {
            case 0:
                EmulationActivity emulationActivity = this.f3546e;
                int i4 = EmulationActivity.D;
                emulationActivity.z();
                break;
            case 1:
                EmulationActivity emulationActivity2 = this.f3546e;
                int i5 = EmulationActivity.D;
                emulationActivity2.y();
                break;
            case 2:
                EmulationActivity emulationActivity3 = this.f3546e;
                SharedPreferences.Editor editorEdit = emulationActivity3.f4980t.edit();
                editorEdit.putBoolean("UI/DisplayPatchCodeWarning", false);
                editorEdit.apply();
                emulationActivity3.z();
                break;
            case 3:
                EmulationActivity emulationActivity4 = this.f3546e;
                int i6 = EmulationActivity.D;
                Objects.requireNonNull(emulationActivity4);
                if (NativeLibrary.deletePatches()) {
                    Toast.makeText(emulationActivity4, "Successfully deleted patches.", 1).show();
                    NativeLibrary.reloadPatches();
                } else {
                    Toast.makeText(emulationActivity4, "Failed to delete patches.", 1).show();
                }
                emulationActivity4.y();
                break;
            default:
                EmulationActivity emulationActivity5 = this.f3546e;
                int i7 = EmulationActivity.D;
                emulationActivity5.y();
                break;
        }
    }
}

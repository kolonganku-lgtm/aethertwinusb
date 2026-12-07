package e3;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.widget.Toast;
import java.nio.file.Path;
import java.util.Objects;
import xyz.aethersx2.android.EmulationActivity;
import xyz.aethersx2.android.FileEditorActivity;
import xyz.aethersx2.android.NativeLibrary;
import xyz.aethersx2.android.SettingsActivity;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3715d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f3717f;

    public /* synthetic */ z(EmulationActivity emulationActivity, boolean z3) {
        this.f3716e = emulationActivity;
        this.f3717f = z3;
    }

    public /* synthetic */ z(SettingsActivity settingsActivity, boolean z3) {
        this.f3716e = settingsActivity;
        this.f3717f = z3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        switch (this.f3715d) {
            case 0:
                EmulationActivity emulationActivity = (EmulationActivity) this.f3716e;
                boolean z3 = this.f3717f;
                int i4 = EmulationActivity.D;
                Objects.requireNonNull(emulationActivity);
                if (i3 == 0) {
                    b bVar = new b();
                    b0 b0Var = new b0(emulationActivity, 1);
                    bVar.f3553n0 = b0Var;
                    Dialog dialog = bVar.f1389i0;
                    if (dialog != null) {
                        dialog.setOnDismissListener(b0Var);
                    }
                    bVar.f3554o0 = new n(emulationActivity);
                    bVar.u0(emulationActivity.o(), "fragment_add_patch_code");
                    break;
                } else if (i3 == 1) {
                    l0 gameInfo = NativeLibrary.getGameInfo();
                    Path pathA = gameInfo != null ? gameInfo.a() : null;
                    if (pathA != null) {
                        emulationActivity.y();
                        Intent intent = new Intent(emulationActivity, (Class<?>) FileEditorActivity.class);
                        intent.setData(Uri.fromFile(pathA.toFile()));
                        emulationActivity.startActivityForResult(intent, 2);
                    } else {
                        Toast.makeText(emulationActivity, R.string.patches_menu_pnach_not_found, 1).show();
                    }
                    break;
                } else {
                    int i5 = 4;
                    int i6 = 3;
                    if (i3 == 2) {
                        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(emulationActivity);
                        aVar.h(R.string.confirm_clear);
                        aVar.b(R.string.patches_menu_confirm_clear_message);
                        aVar.e(R.string.dialog_yes, new a0(emulationActivity, i6));
                        aVar.c(R.string.dialog_no, new a0(emulationActivity, i5));
                        aVar.a().show();
                        break;
                    } else if (i3 == 3) {
                        SharedPreferences.Editor editorEdit = emulationActivity.f4980t.edit();
                        editorEdit.putBoolean("EmuCore/EnableCheats", !z3);
                        editorEdit.apply();
                        NativeLibrary.applySettings();
                        emulationActivity.y();
                        break;
                    } else if (i3 == 4) {
                        emulationActivity.y();
                        break;
                    }
                }
                break;
            default:
                SettingsActivity settingsActivity = (SettingsActivity) this.f3716e;
                boolean z4 = this.f3717f;
                int i7 = SettingsActivity.f5066t;
                Objects.requireNonNull(settingsActivity);
                NativeLibrary.setDefaultSettings(z4);
                Toast.makeText(settingsActivity, z4 ? R.string.reset_settings_unsafe_loaded : R.string.reset_settings_safe_loaded, 1).show();
                settingsActivity.recreate();
                break;
        }
    }
}

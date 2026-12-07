package e3;

import android.app.AlertDialog;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import java.util.Objects;
import xyz.aethersx2.android.CreateMemoryCardActivity;
import xyz.aethersx2.android.EmulationActivity;
import xyz.aethersx2.android.FloatSpinBoxPreference;
import xyz.aethersx2.android.IntSpinBoxPreference;
import xyz.aethersx2.android.MainActivity;
import xyz.aethersx2.android.MemoryCardInfo;
import xyz.aethersx2.android.NativeLibrary;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3653d = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3654e;

    public /* synthetic */ n(p pVar) {
        this.f3654e = pVar;
    }

    public /* synthetic */ n(EmulationActivity emulationActivity) {
        this.f3654e = emulationActivity;
    }

    public /* synthetic */ n(xyz.aethersx2.android.j jVar) {
        this.f3654e = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f3653d) {
            case 0:
                p pVar = (p) this.f3654e;
                Objects.requireNonNull(pVar);
                new AlertDialog.Builder(pVar.getContext()).setTitle(R.string.controller_binding_choose_sensor).setItems(R.array.controller_sensor_binding_entries, new m(pVar, 2)).setNegativeButton(R.string.dialog_cancel, d.f3570h).create().show();
                break;
            case 1:
                CreateMemoryCardActivity createMemoryCardActivity = (CreateMemoryCardActivity) this.f3654e;
                String string = ((EditText) createMemoryCardActivity.f4975q.f2874h).getText().toString();
                if (!TextUtils.isEmpty(string) && string.length() >= 5 && createMemoryCardActivity.f4977s >= 0 && createMemoryCardActivity.f4978t >= 0) {
                    if (NativeLibrary.getMemoryCardInfo(string) != null) {
                        Toast.makeText(createMemoryCardActivity, String.format("A memory card named '%s' already exists.", string), 1).show();
                        break;
                    } else if (NativeLibrary.createMemoryCard(string, createMemoryCardActivity.f4977s, createMemoryCardActivity.f4978t)) {
                        Toast.makeText(createMemoryCardActivity, String.format("Memory card '%s' created.", string), 1).show();
                        createMemoryCardActivity.setResult(-1);
                        createMemoryCardActivity.finish();
                        break;
                    }
                }
                break;
            case 2:
                MainActivity mainActivity = ((x) this.f3654e).X;
                Objects.requireNonNull(mainActivity);
                Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
                intent.putExtra("android.intent.extra.LOCAL_ONLY", true);
                intent.addFlags(1);
                intent.addFlags(64);
                try {
                    mainActivity.startActivityForResult(intent, 7);
                } catch (Exception unused) {
                    Toast.makeText(mainActivity, "Failed to start ACTION_OPEN_DOCUMENT_TREE intent.", 1).show();
                    return;
                }
                break;
            case 3:
                EmulationActivity emulationActivity = (EmulationActivity) this.f3654e;
                int i3 = EmulationActivity.D;
                emulationActivity.y();
                Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
                intent2.setType("*/*");
                intent2.addCategory("android.intent.category.OPENABLE");
                emulationActivity.startActivityForResult(Intent.createChooser(intent2, emulationActivity.getString(R.string.patches_menu_import_patch_file)), 3);
                break;
            case 4:
                FloatSpinBoxPreference floatSpinBoxPreference = (FloatSpinBoxPreference) this.f3654e;
                if (floatSpinBoxPreference.Z.isChecked()) {
                    Float fValueOf = Float.valueOf(floatSpinBoxPreference.U);
                    floatSpinBoxPreference.f5015c0 = fValueOf;
                    floatSpinBoxPreference.D(fValueOf.floatValue());
                } else {
                    floatSpinBoxPreference.f5015c0 = null;
                    floatSpinBoxPreference.F(null);
                }
                floatSpinBoxPreference.R();
                break;
            case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                n0 n0Var = (n0) this.f3654e;
                int i4 = n0.Z;
                Objects.requireNonNull(n0Var);
                Intent intent3 = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
                intent3.putExtra("android.intent.extra.LOCAL_ONLY", true);
                intent3.addFlags(1);
                intent3.addFlags(64);
                try {
                    n0Var.q0(intent3, 1);
                } catch (Exception unused2) {
                    Toast.makeText(n0Var.m(), "Failed to start ACTION_OPEN_DOCUMENT_TREE intent.", 1).show();
                    return;
                }
                break;
            case 6:
                IntSpinBoxPreference intSpinBoxPreference = (IntSpinBoxPreference) this.f3654e;
                if (intSpinBoxPreference.Y.isChecked()) {
                    Integer numValueOf = Integer.valueOf(intSpinBoxPreference.U);
                    intSpinBoxPreference.f5039b0 = numValueOf;
                    intSpinBoxPreference.E(numValueOf.intValue());
                } else {
                    intSpinBoxPreference.f5039b0 = null;
                    intSpinBoxPreference.F(null);
                }
                intSpinBoxPreference.R();
                break;
            default:
                xyz.aethersx2.android.j jVar = (xyz.aethersx2.android.j) this.f3654e;
                int i5 = xyz.aethersx2.android.j.f5201w;
                androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(jVar.getContext());
                q qVar = new q(jVar);
                AlertController.b bVar = aVar.f196a;
                bVar.f178p = bVar.f163a.getResources().getTextArray(R.array.touchscreen_layout_menu);
                aVar.f196a.f180r = qVar;
                aVar.a().show();
                break;
        }
    }
}

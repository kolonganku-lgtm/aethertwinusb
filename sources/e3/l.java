package e3;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.view.InputDevice;
import android.widget.Toast;
import androidx.preference.ListPreference;
import androidx.preference.PreferenceManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Objects;
import xyz.aethersx2.android.MainActivity;
import xyz.aethersx2.android.MemoryCardNamePreference;
import xyz.aethersx2.android.NativeLibrary;
import xyz.aethersx2.android.SaveStateManagerActivity;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3640d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3642f;

    public /* synthetic */ l(MainActivity mainActivity, StringBuilder sb) {
        this.f3641e = mainActivity;
        this.f3642f = sb;
    }

    public /* synthetic */ l(MemoryCardNamePreference memoryCardNamePreference, ArrayList arrayList) {
        this.f3641e = memoryCardNamePreference;
        this.f3642f = arrayList;
    }

    public /* synthetic */ l(SaveStateManagerActivity.a aVar, xyz.aethersx2.android.h hVar) {
        this.f3641e = aVar;
        this.f3642f = hVar;
    }

    public /* synthetic */ l(xyz.aethersx2.android.a aVar, ArrayList arrayList) {
        this.f3641e = aVar;
        this.f3642f = arrayList;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        boolean z3;
        Vibrator vibrator;
        VibratorManager vibratorManager;
        int[] vibratorIds;
        boolean z4 = false;
        switch (this.f3640d) {
            case 0:
                xyz.aethersx2.android.a aVar = (xyz.aethersx2.android.a) this.f3641e;
                ArrayList arrayList = (ArrayList) this.f3642f;
                Objects.requireNonNull(aVar);
                InputDevice inputDevice = (InputDevice) arrayList.get(i3);
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(aVar.f5118a);
                aVar.f5122e = defaultSharedPreferences;
                aVar.f5123f = defaultSharedPreferences.edit();
                aVar.f5121d = inputDevice;
                aVar.f5124g = String.format("Pad%d/", Integer.valueOf(aVar.f5119b));
                String strR0 = xyz.aethersx2.android.b.r0(aVar.f5122e, aVar.f5119b);
                aVar.f5125h = strR0;
                String[] padBindNames = NativeLibrary.getPadBindNames(strR0);
                if (padBindNames == null || padBindNames.length == 0) {
                    aVar.c("No bindings to bind.", new Object[0]);
                } else {
                    for (String str : padBindNames) {
                        Objects.requireNonNull(str);
                        switch (str) {
                            case "LRight":
                                aVar.a(str, new int[]{0}, 1);
                                break;
                            case "RRight":
                                aVar.a(str, new int[]{11, 12}, 1);
                                break;
                            case "Select":
                                aVar.b(str, new int[]{109}, null);
                                break;
                            case "Square":
                                aVar.b(str, new int[]{99}, null);
                                break;
                            case "L1":
                                aVar.b(str, new int[]{102}, null);
                                break;
                            case "L2":
                                aVar.b(str, new int[]{104}, new int[][]{new int[]{23, 1}, new int[]{17, 1}, new int[]{11, 1}});
                                break;
                            case "L3":
                                aVar.b(str, new int[]{106}, null);
                                break;
                            case "R1":
                                aVar.b(str, new int[]{103}, null);
                                break;
                            case "R2":
                                aVar.b(str, new int[]{105}, new int[][]{new int[]{22, 1}, new int[]{18, 1}, new int[]{14, 1}});
                                break;
                            case "R3":
                                aVar.b(str, new int[]{107}, null);
                                break;
                            case "Up":
                                aVar.b(str, new int[]{19}, new int[][]{new int[]{16, -1}});
                                break;
                            case "LUp":
                                aVar.a(str, new int[]{1}, -1);
                                break;
                            case "RUp":
                                aVar.a(str, new int[]{14, 13}, -1);
                                break;
                            case "Down":
                                aVar.b(str, new int[]{20}, new int[][]{new int[]{16, 1}});
                                break;
                            case "Left":
                                aVar.b(str, new int[]{21}, new int[][]{new int[]{15, -1}});
                                break;
                            case "Cross":
                                aVar.b(str, new int[]{96}, null);
                                break;
                            case "LDown":
                                aVar.a(str, new int[]{1}, 1);
                                break;
                            case "LLeft":
                                aVar.a(str, new int[]{0}, -1);
                                break;
                            case "RDown":
                                aVar.a(str, new int[]{14, 13}, 1);
                                break;
                            case "RLeft":
                                aVar.a(str, new int[]{11, 12}, -1);
                                break;
                            case "Right":
                                aVar.b(str, new int[]{22}, new int[][]{new int[]{15, 1}});
                                break;
                            case "Start":
                                aVar.b(str, new int[]{108}, null);
                                break;
                            case "Triangle":
                                aVar.b(str, new int[]{100}, null);
                                break;
                            case "Analog":
                                aVar.b(str, new int[]{110}, null);
                                break;
                            case "Circle":
                                aVar.b(str, new int[]{97}, null);
                                break;
                            default:
                                aVar.c("Binding '%s' not supported by auto mapping.", str);
                                break;
                        }
                    }
                }
                int padVibrationCapabilities = NativeLibrary.getPadVibrationCapabilities(aVar.f5125h);
                if (padVibrationCapabilities == 0) {
                    aVar.c("No vibration motors to bind.", new Object[0]);
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    if (Build.VERSION.SDK_INT < 31 || (vibratorManager = aVar.f5121d.getVibratorManager()) == null || (vibratorIds = vibratorManager.getVibratorIds()) == null) {
                        z3 = true;
                    } else {
                        z3 = true;
                        for (int i4 : vibratorIds) {
                            Vibrator vibrator2 = vibratorManager.getVibrator(i4);
                            if (vibrator2 != null && vibrator2.hasVibrator()) {
                                arrayList2.add(String.format("%s/Vibrator%d", aVar.f5121d.getDescriptor(), Integer.valueOf(arrayList2.size())));
                                z3 = false;
                            }
                        }
                    }
                    if (z3 && (vibrator = aVar.f5121d.getVibrator()) != null && vibrator.hasVibrator()) {
                        arrayList2.add(String.format("%s/Vibrator0", aVar.f5121d.getDescriptor()));
                    }
                    if (arrayList2.isEmpty()) {
                        aVar.c("No vibrators found.", new Object[0]);
                    } else {
                        aVar.c("Binding vibration to device '%s'.", aVar.f5121d.getDescriptor());
                        if (padVibrationCapabilities == 1) {
                            if (arrayList2.size() > 1) {
                                aVar.c("Binding large/small motors separately", new Object[0]);
                                aVar.f5123f.putString(String.format("%sLargeMotor", aVar.f5124g), (String) arrayList2.get(1));
                                aVar.f5123f.putString(String.format("%sSmallMotor", aVar.f5124g), (String) arrayList2.get(0));
                            } else {
                                aVar.c("Combining motors bindings", new Object[0]);
                                aVar.f5123f.putString(String.format("%sLargeMotor", aVar.f5124g), (String) arrayList2.get(0));
                                aVar.f5123f.putString(String.format("%sSmallMotor", aVar.f5124g), (String) arrayList2.get(0));
                            }
                        } else if (padVibrationCapabilities == 2) {
                            aVar.f5123f.putString(String.format("%sMotor", aVar.f5124g), (String) arrayList2.get(0));
                        }
                    }
                }
                aVar.f5123f.commit();
                aVar.f5123f = null;
                Toast.makeText(aVar.f5118a, R.string.controller_auto_mapping_complete, 1).show();
                xyz.aethersx2.android.a.InterfaceC0082a interfaceC0082a = aVar.f5120c;
                if (interfaceC0082a != null) {
                    u uVar = (u) interfaceC0082a;
                    xyz.aethersx2.android.b.a aVar2 = uVar.f3696a;
                    ListPreference listPreference = uVar.f3697b;
                    aVar2.y0();
                    aVar2.x0(listPreference.Z);
                }
                break;
            case 1:
                MainActivity mainActivity = (MainActivity) this.f3641e;
                StringBuilder sb = (StringBuilder) this.f3642f;
                int i5 = MainActivity.E;
                ClipboardManager clipboardManager = (ClipboardManager) mainActivity.getSystemService("clipboard");
                if (clipboardManager != null) {
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("App Version", sb));
                }
                break;
            case 2:
                MemoryCardNamePreference memoryCardNamePreference = (MemoryCardNamePreference) this.f3641e;
                ArrayList arrayList3 = (ArrayList) this.f3642f;
                Objects.requireNonNull(memoryCardNamePreference);
                String str2 = (String) arrayList3.get(i3);
                x0.e eVarJ = memoryCardNamePreference.j();
                if (eVarJ != null) {
                    eVarJ.d(memoryCardNamePreference.f1779o, str2);
                    memoryCardNamePreference.o();
                } else {
                    SharedPreferences sharedPreferencesK = memoryCardNamePreference.k();
                    if (sharedPreferencesK != null) {
                        sharedPreferencesK.edit().putString(memoryCardNamePreference.f1779o, str2).commit();
                        memoryCardNamePreference.o();
                    }
                }
                dialogInterface.dismiss();
                break;
            default:
                SaveStateManagerActivity.a aVar3 = (SaveStateManagerActivity.a) this.f3641e;
                xyz.aethersx2.android.h hVar = (xyz.aethersx2.android.h) this.f3642f;
                int iIndexOf = aVar3.f5061e.indexOf(hVar);
                if (hVar != null && iIndexOf >= 0) {
                    File file = new File(hVar.f5187d);
                    if (file.exists() && file.delete()) {
                        z4 = true;
                    }
                    if (z4) {
                        aVar3.f5061e.remove(iIndexOf);
                        aVar3.f1956a.d(iIndexOf, 1);
                    } else {
                        Toast.makeText(aVar3.f5059c, R.string.save_state_manager_failed_to_delete, 1).show();
                    }
                    break;
                }
                break;
        }
    }
}

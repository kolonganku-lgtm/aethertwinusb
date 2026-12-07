package xyz.aethersx2.android;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.CombinedVibration;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.InputDevice;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import androidx.preference.Preference;
import androidx.preference.PreferenceManager;
import e3.p;
import e3.q;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Set;
import xyz.aethersx2.android.ControllerBindingPreference;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class ControllerBindingPreference extends Preference {
    public String R;
    public String S;
    public String T;
    public TextView U;
    public int V;
    public int W;

    public ControllerBindingPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.V = 1;
        this.W = 1;
        this.J = R.layout.layout_controller_binding_preference;
        I(false);
        this.J = R.layout.layout_controller_binding_preference;
        I(false);
    }

    public void R(int i3, String str, String str2) {
        this.R = str;
        this.S = str2;
        this.V = 2;
        this.W = 2;
        J(String.format("Pad%d/%s", Integer.valueOf(i3), str));
        T();
    }

    public final String S(String str) {
        String strTrim;
        String strTrim2;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] strArrSplit = str.split("&");
        String[] strArr = new String[strArrSplit.length];
        for (int i3 = 0; i3 < strArrSplit.length; i3++) {
            String str2 = strArrSplit[i3];
            int iIndexOf = str2.indexOf(47);
            if (iIndexOf >= 0) {
                strTrim = str2.substring(0, iIndexOf).trim();
                strTrim2 = str2.substring(iIndexOf).trim();
            } else {
                strTrim = str2.trim();
                strTrim2 = "";
            }
            int id = -1;
            for (int i4 : InputDevice.getDeviceIds()) {
                InputDevice device = InputDevice.getDevice(i4);
                if (device != null && device.getDescriptor().equals(strTrim)) {
                    strTrim = device.getName();
                    id = device.getId();
                    break;
                }
            }
            if (strTrim.length() > 40) {
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) strTrim, 0, 20);
                sb.append("...");
                sb.append((CharSequence) strTrim, strTrim.length() - 20, strTrim.length());
                strTrim = sb.toString();
            }
            strArr[i3] = id < 0 ? String.format("%s[??]%s", strTrim, strTrim2) : String.format("%s[%d]%s", strTrim, Integer.valueOf(id), strTrim2);
        }
        return String.join(" & ", strArr);
    }

    public void T() {
        Set<String> stringSet = PreferenceHelpers.getStringSet(PreferenceManager.getDefaultSharedPreferences(this.f1768d), this.f1779o);
        if (stringSet == null) {
            U(null);
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : stringSet) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(S(str));
        }
        U(sb.toString());
    }

    public final void U(String str) {
        this.T = str;
        TextView textView = this.U;
        if (textView != null) {
            if (str != null) {
                textView.setText(str);
            } else {
                textView.setText(this.f1768d.getString(R.string.controller_binding_dialog_no_binding));
            }
        }
    }

    @Override // androidx.preference.Preference
    public void t(x0.h hVar) {
        int i3;
        super.t(hVar);
        ImageView imageView = (ImageView) hVar.w(R.id.controller_binding_icon);
        TextView textView = (TextView) hVar.w(R.id.controller_binding_name);
        this.U = (TextView) hVar.w(R.id.controller_binding_value);
        int iA = p.g.a(this.W);
        if (iA != 0) {
            if (iA == 1) {
                i3 = R.drawable.ic_baseline_vibration_24;
            } else if (iA == 2) {
                String str = this.R;
                Objects.requireNonNull(str);
                switch (str) {
                    case "ToggleSlowMotion":
                        i3 = R.drawable.ic_controller_toggle_slowmo;
                        break;
                    case "QuickLoad":
                        i3 = R.drawable.ic_controller_quick_load_button;
                        break;
                    case "QuickSave":
                        i3 = R.drawable.ic_controller_quick_save_button;
                        break;
                    case "ToggleFrameLimit":
                        i3 = R.drawable.ic_controller_toggle_speed_limit;
                        break;
                    case "TogglePause":
                        i3 = R.drawable.ic_controller_pause_button;
                        break;
                    case "ToggleTurbo":
                        i3 = R.drawable.ic_controller_toggle_turbo;
                        break;
                    default:
                        i3 = R.drawable.ic_baseline_app_shortcut_24;
                        break;
                }
            } else {
                i3 = R.drawable.ic_baseline_radio_button_checked_24;
            }
        } else {
            String str2 = this.R;
            if (str2.equals("Up")) {
                i3 = R.drawable.ic_controller_up_button;
            } else if (str2.equals("Right")) {
                i3 = R.drawable.ic_controller_right_button;
            } else if (str2.equals("Down")) {
                i3 = R.drawable.ic_controller_down_button;
            } else if (str2.equals("Left")) {
                i3 = R.drawable.ic_controller_left_button;
            } else if (str2.equals("Triangle")) {
                i3 = R.drawable.ic_controller_triangle_button;
            } else if (str2.equals("Circle")) {
                i3 = R.drawable.ic_controller_circle_button;
            } else if (str2.equals("Cross")) {
                i3 = R.drawable.ic_controller_cross_button;
            } else if (str2.equals("Square")) {
                i3 = R.drawable.ic_controller_square_button;
            } else if (str2.equals("Start")) {
                i3 = R.drawable.ic_controller_start_button;
            } else if (str2.equals("Select")) {
                i3 = R.drawable.ic_controller_select_button;
            } else if (str2.equals("L1")) {
                i3 = R.drawable.ic_controller_l1_button;
            } else if (str2.equals("L2")) {
                i3 = R.drawable.ic_controller_l2_button;
            } else if (str2.equals("R1")) {
                i3 = R.drawable.ic_controller_r1_button;
            } else if (str2.equals("R2")) {
                i3 = R.drawable.ic_controller_r2_button;
            } else if (str2.equals("L3")) {
                i3 = R.drawable.ic_controller_l3_button;
            } else if (str2.equals("R3")) {
                i3 = R.drawable.ic_controller_r3_button;
            } else if (str2.equals("LLeft") || str2.equals("RLeft")) {
                i3 = R.drawable.ic_baseline_keyboard_arrow_left_24;
            } else if (str2.equals("LRight") || str2.equals("RRight")) {
                i3 = R.drawable.ic_baseline_keyboard_arrow_right_24;
            } else if (str2.equals("LUp") || str2.equals("RUp")) {
                i3 = R.drawable.ic_baseline_arrow_upward_24;
            } else {
                i3 = (str2.equals("LDown") || str2.equals("RDown")) ? R.drawable.ic_baseline_arrow_downward_24 : R.drawable.ic_baseline_radio_button_unchecked_24;
            }
        }
        Context context = this.f1768d;
        Object obj = z.a.f5284a;
        imageView.setImageDrawable(context.getDrawable(i3));
        textView.setText(this.S);
        T();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00e9  */
    @Override // androidx.preference.Preference
    public void u() {
        int[] iArr;
        int i3;
        boolean z3;
        Vibrator vibrator;
        VibratorManager vibratorManager;
        int[] vibratorIds;
        int i4 = 2;
        if (this.V != 2) {
            p pVar = new p(this.f1768d, this.R, this.f1779o, this.T, this.V);
            pVar.setOnDismissListener(new e3.f(this));
            pVar.show();
            return;
        }
        final ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        final ArrayList arrayList3 = new ArrayList();
        int[] deviceIds = InputDevice.getDeviceIds();
        int length = deviceIds.length;
        int size = -1;
        int i5 = 0;
        int i6 = 0;
        while (i6 < length) {
            InputDevice device = InputDevice.getDevice(deviceIds[i6]);
            if (device != null && EmulationSurfaceView.c(device) && EmulationSurfaceView.e(device)) {
                if (Build.VERSION.SDK_INT < 31 || (vibratorManager = device.getVibratorManager()) == null || (vibratorIds = vibratorManager.getVibratorIds()) == null) {
                    iArr = deviceIds;
                } else {
                    int length2 = vibratorIds.length;
                    int i7 = i5;
                    int i8 = i7;
                    while (i7 < length2) {
                        Vibrator vibrator2 = vibratorManager.getVibrator(vibratorIds[i7]);
                        if (vibrator2 != null && vibrator2.hasVibrator()) {
                            Object[] objArr = new Object[i4];
                            objArr[i5] = device.getDescriptor();
                            objArr[1] = Integer.valueOf(i8);
                            String str = String.format("%s/Vibrator%d", objArr);
                            String strS = S(str);
                            if (TextUtils.equals(this.T, strS)) {
                                size = arrayList.size();
                            }
                            arrayList.add(str);
                            arrayList2.add(strS);
                            arrayList3.add(new Pair(vibratorManager, vibrator2));
                            i8++;
                        }
                        i7++;
                        deviceIds = deviceIds;
                        i4 = 2;
                        i5 = 0;
                    }
                    iArr = deviceIds;
                    z3 = i8 <= 0;
                    if (z3 || (vibrator = device.getVibrator()) == null || !vibrator.hasVibrator()) {
                        i3 = 0;
                    } else {
                        i3 = 0;
                        String str2 = String.format("%s/Vibrator0", device.getDescriptor());
                        if (TextUtils.equals(this.T, S(str2))) {
                            size = arrayList.size();
                        }
                        arrayList.add(str2);
                        arrayList2.add(device.getName());
                        arrayList3.add(new Pair(null, vibrator));
                    }
                }
                if (z3) {
                    i3 = 0;
                } else {
                    i3 = 0;
                }
            } else {
                iArr = deviceIds;
                i3 = i5;
            }
            i6++;
            i5 = i3;
            deviceIds = iArr;
            i4 = 2;
        }
        if (arrayList.isEmpty()) {
            Toast.makeText(this.f1768d, R.string.binding_no_vibrators_found, 1).show();
            return;
        }
        String[] strArr = new String[arrayList2.size()];
        arrayList2.toArray(strArr);
        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(this.f1768d);
        aVar.h(R.string.select_vibrator_binding);
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: e3.r
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i9) {
                Object obj;
                ControllerBindingPreference controllerBindingPreference = this.f3683d;
                ArrayList arrayList4 = arrayList;
                ArrayList arrayList5 = arrayList3;
                controllerBindingPreference.k().edit().putString(controllerBindingPreference.f1779o, (String) arrayList4.get(i9)).commit();
                controllerBindingPreference.T();
                dialogInterface.dismiss();
                Pair pair = (Pair) arrayList5.get(i9);
                VibrationEffect vibrationEffectCreateOneShot = VibrationEffect.createOneShot(500L, 255);
                if (Build.VERSION.SDK_INT < 31 || (obj = pair.first) == null) {
                    ((Vibrator) pair.second).vibrate(vibrationEffectCreateOneShot);
                } else {
                    ((VibratorManager) obj).vibrate(CombinedVibration.startParallel().addVibrator(((Vibrator) pair.second).getId(), vibrationEffectCreateOneShot).combine());
                }
            }
        };
        AlertController.b bVar = aVar.f196a;
        bVar.f178p = strArr;
        bVar.f180r = onClickListener;
        bVar.f185w = size;
        bVar.f184v = true;
        aVar.c(R.string.dialog_cancel, e3.d.f3571i);
        aVar.d(R.string.controller_binding_dialog_clear, new q(this));
        aVar.a().show();
    }
}

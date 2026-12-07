package e3;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.util.ArraySet;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.Toast;
import androidx.preference.PreferenceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import xyz.aethersx2.android.EmulationSurfaceView;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class p extends AlertDialog {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f3666k = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f3669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f3670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<String> f3672i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap<Integer, float[]> f3673j;

    public p(Context context, String str, String str2, String str3, int i3) {
        super(context);
        this.f3671h = -1;
        this.f3672i = new ArrayList<>();
        this.f3673j = new HashMap<>();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        this.f3667d = i3;
        this.f3668e = str2;
        this.f3669f = null;
        this.f3670g = str3;
        if (str3 == null) {
            this.f3670g = getContext().getString(R.string.controller_binding_dialog_no_binding);
        }
        setTitle(str);
        d();
        setButton(-1, context.getString(R.string.dialog_cancel), new m(this, 0));
        setButton(-2, context.getString(R.string.controller_binding_dialog_clear), new m(this, 1));
        setOnKeyListener(new o(this));
        if (defaultSharedPreferences.getBoolean("AndroidInputSource/EnableAccelerometer", false)) {
            setButton(-3, context.getString(R.string.controller_binding_set_sensor), (DialogInterface.OnClickListener) null);
        }
    }

    public final boolean a(String str) {
        Iterator<String> it = this.f3672i.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public final void b(InputDevice inputDevice, int i3, boolean z3) {
        if (this.f3671h >= 0) {
            return;
        }
        this.f3671h = i3;
        Object[] objArr = new Object[3];
        objArr[0] = inputDevice.getDescriptor();
        objArr[1] = Character.valueOf(z3 ? '+' : '-');
        objArr[2] = Integer.valueOf(i3);
        String str = String.format("%s/%cAxis%d", objArr);
        if (this.f3672i.isEmpty()) {
            this.f3669f = str;
        } else {
            this.f3669f += " & " + str;
        }
        c();
        dismiss();
    }

    public final void c() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(getContext()).edit();
        if (this.f3669f != null) {
            ArraySet arraySet = new ArraySet();
            arraySet.add(this.f3669f);
            editorEdit.putStringSet(this.f3668e, arraySet);
        } else {
            try {
                editorEdit.remove(this.f3668e);
            } catch (Exception unused) {
            }
        }
        editorEdit.commit();
    }

    public final void d() {
        setMessage(String.format(getContext().getString(R.string.controller_binding_dialog_message), this.f3670g));
    }

    @Override // android.app.Dialog
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        boolean z3 = false;
        if (EmulationSurfaceView.c(motionEvent.getDevice())) {
            if ((motionEvent.getSource() & 16) == 16) {
                if (motionEvent.getDevice().isVirtual()) {
                    int[] iArr = EmulationSurfaceView.f4994h;
                    int deviceId = motionEvent.getDeviceId();
                    if (!this.f3673j.containsKey(Integer.valueOf(deviceId))) {
                        float[] fArr = new float[iArr.length];
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            int i4 = iArr[i3];
                            if (motionEvent.getHistorySize() > 0) {
                                fArr[i3] = motionEvent.getHistoricalAxisValue(i4, 0);
                            } else if (i4 == 15 || i4 == 16) {
                                fArr[i3] = 0.0f;
                            } else {
                                fArr[i3] = motionEvent.getAxisValue(i4);
                            }
                        }
                        this.f3673j.put(Integer.valueOf(deviceId), fArr);
                    }
                    float[] fArr2 = this.f3673j.get(Integer.valueOf(deviceId));
                    for (int i5 = 0; i5 < iArr.length; i5++) {
                        int i6 = iArr[i5];
                        float axisValue = motionEvent.getAxisValue(i6) - fArr2[i5];
                        if (Math.abs(axisValue) >= 0.25f) {
                            b(motionEvent.getDevice(), i6, axisValue >= 0.0f);
                            break;
                        }
                    }
                } else {
                    List<InputDevice.MotionRange> motionRanges = motionEvent.getDevice().getMotionRanges();
                    if (motionRanges != null && !motionRanges.isEmpty()) {
                        int deviceId2 = motionEvent.getDeviceId();
                        if (!this.f3673j.containsKey(Integer.valueOf(deviceId2))) {
                            float[] fArr3 = new float[motionRanges.size()];
                            for (int i7 = 0; i7 < motionRanges.size(); i7++) {
                                int axis = motionRanges.get(i7).getAxis();
                                if (motionEvent.getHistorySize() > 0) {
                                    fArr3[i7] = motionEvent.getHistoricalAxisValue(axis, 0);
                                } else if (axis == 15 || axis == 16) {
                                    fArr3[i7] = 0.0f;
                                } else {
                                    fArr3[i7] = motionEvent.getAxisValue(axis);
                                }
                            }
                            this.f3673j.put(Integer.valueOf(deviceId2), fArr3);
                        }
                        float[] fArr4 = this.f3673j.get(Integer.valueOf(deviceId2));
                        for (int i8 = 0; i8 < motionRanges.size(); i8++) {
                            int axis2 = motionRanges.get(i8).getAxis();
                            float axisValue2 = motionEvent.getAxisValue(axis2) - fArr4[i8];
                            if (Math.abs(axisValue2) >= 0.25f) {
                                b(motionEvent.getDevice(), axis2, axisValue2 >= 0.0f);
                                break;
                            }
                        }
                    }
                }
                z3 = true;
            }
        }
        if (z3) {
            return true;
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.app.AlertDialog, android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i3, KeyEvent keyEvent) {
        InputDevice device = keyEvent.getDevice();
        if (!EmulationSurfaceView.c(device) || !EmulationSurfaceView.d(keyEvent)) {
            return super.onKeyDown(i3, keyEvent);
        }
        int i4 = this.f3667d;
        if (i4 != 1) {
            if (i4 != 2) {
                return super.onKeyDown(i3, keyEvent);
            }
            if (device.getVibrator() == null || !device.getVibrator().hasVibrator()) {
                Toast.makeText(getContext(), getContext().getString(R.string.controller_settings_vibration_unsupported), 1).show();
                dismiss();
                return true;
            }
            this.f3669f = device.getDescriptor();
            c();
            dismiss();
            return true;
        }
        String str = String.format("%s/Button%d", device.getDescriptor(), Integer.valueOf(keyEvent.getKeyCode()));
        String str2 = String.format("%s[%d]/Button%d", device.getName(), Integer.valueOf(device.getId()), Integer.valueOf(keyEvent.getKeyCode()));
        if (a(str)) {
            return true;
        }
        if (this.f3672i.isEmpty()) {
            this.f3669f = str;
            this.f3670g = str2;
        } else {
            this.f3669f += " & " + str;
            this.f3670g += " & " + str2;
        }
        this.f3672i.add(str);
        d();
        return true;
    }

    @Override // android.app.AlertDialog, android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i3, KeyEvent keyEvent) {
        InputDevice device = keyEvent.getDevice();
        if (!EmulationSurfaceView.c(device) || !EmulationSurfaceView.d(keyEvent)) {
            return super.onKeyDown(i3, keyEvent);
        }
        if (this.f3667d != 1) {
            return super.onKeyDown(i3, keyEvent);
        }
        if (a(String.format("%s/Button%d", device.getDescriptor(), Integer.valueOf(keyEvent.getKeyCode())))) {
            c();
            dismiss();
        }
        return true;
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        Button button = getButton(-3);
        if (button != null) {
            button.setOnClickListener(new n(this));
        }
    }
}

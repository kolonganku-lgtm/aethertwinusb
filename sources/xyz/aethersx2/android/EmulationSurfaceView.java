package xyz.aethersx2.android;

import android.content.Context;
import android.os.Build;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.util.AttributeSet;
import android.util.Log;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EmulationSurfaceView extends SurfaceView {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f4994h = {0, 1, 11, 14, 23, 22, 15, 16};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a[] f4995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f4997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4998g;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f5000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f5001c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f5002d;

        public a(EmulationSurfaceView emulationSurfaceView, InputDevice inputDevice, int i3) {
            this.f4999a = inputDevice.getId();
            inputDevice.getDescriptor();
            this.f5002d = i3;
            List<InputDevice.MotionRange> motionRanges = inputDevice.getMotionRanges();
            if (motionRanges != null && !motionRanges.isEmpty()) {
                this.f5000b = new int[motionRanges.size()];
                this.f5001c = new float[motionRanges.size()];
                for (int i4 = 0; i4 < motionRanges.size(); i4++) {
                    this.f5000b[i4] = motionRanges.get(i4).getAxis();
                }
                return;
            }
            if (!inputDevice.isVirtual()) {
                this.f5000b = null;
                this.f5001c = null;
            } else {
                int[] iArr = EmulationSurfaceView.f4994h;
                this.f5000b = iArr;
                this.f5001c = new float[iArr.length];
            }
        }
    }

    public EmulationSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4995d = null;
        this.f4996e = -1;
        this.f4997f = new float[]{0.0f, 0.0f, 0.0f};
        this.f4998g = false;
    }

    public static boolean c(InputDevice inputDevice) {
        if (inputDevice == null) {
            return false;
        }
        int sources = inputDevice.getSources();
        return (sources & 16) == 16 || (sources & 1) == 1;
    }

    public static boolean d(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 3 || keyCode == 4 || keyCode == 26) {
            return e(keyEvent.getDevice());
        }
        return true;
    }

    public static boolean e(InputDevice inputDevice) {
        if (inputDevice.getName().equals("uinput-fpc")) {
            return false;
        }
        int sources = inputDevice.getSources();
        if ((sources & 16) == 16) {
            return (sources & 1025) == 1025 || inputDevice.getKeyboardType() != 2;
        }
        return false;
    }

    public a a(int i3) {
        a[] aVarArr = this.f4995d;
        if (aVarArr == null) {
            return null;
        }
        for (a aVar : aVarArr) {
            if (aVar.f4999a == i3) {
                return aVar;
            }
        }
        return null;
    }

    public final boolean b(int i3, int i4, boolean z3) {
        boolean z4;
        a aVarA = a(i3);
        int i5 = aVarA != null ? aVarA.f5002d : -1;
        NativeLibrary.handleControllerButtonEvent(i5, i4, z3);
        if (i4 != 2 && i4 != 3 && i4 != 4 && i4 != 5 && i4 != 6 && i4 != 79 && i4 != 80 && i4 != 82 && i4 != 130 && i4 != 164 && i4 != 126 && i4 != 127) {
            switch (i4) {
                case 24:
                case 25:
                case 26:
                case 27:
                    z4 = true;
                    break;
                default:
                    switch (i4) {
                        case 84:
                        case 85:
                        case 86:
                        case 87:
                        case 88:
                        case 89:
                        case 90:
                        case 91:
                            z4 = true;
                            break;
                        default:
                            switch (i4) {
                                case 220:
                                case 221:
                                case 222:
                                    z4 = true;
                                    break;
                                default:
                                    switch (i4) {
                                        case 280:
                                        case 281:
                                        case 282:
                                        case 283:
                                            z4 = true;
                                            break;
                                        default:
                                            z4 = false;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            z4 = true;
        }
        if (z4) {
            return i5 >= 0 && NativeLibrary.hasAnyBindingsForControllerButton(i5, i4);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b2  */
    public synchronized void f(boolean z3) {
        boolean z4;
        Vibrator vibrator;
        int[] vibratorIds;
        Vibrator[] vibratorArr = null;
        this.f4995d = null;
        int i3 = 0;
        this.f4998g = false;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int[] deviceIds = InputDevice.getDeviceIds();
        int length = deviceIds.length;
        int i4 = 0;
        while (i4 < length) {
            InputDevice device = InputDevice.getDevice(deviceIds[i4]);
            if (device == null || !c(device)) {
                Object[] objArr = new Object[2];
                objArr[0] = device != null ? device.toString() : "";
                objArr[1] = Integer.valueOf(device != null ? device.getSources() : 0);
                Log.d("EmulationSurfaceView", String.format("Skipping device %s sources %d", objArr));
            } else {
                if (e(device)) {
                    this.f4998g = true;
                }
                String descriptor = device.getDescriptor();
                int size = arrayList2.size();
                for (int i5 = i3; i5 < arrayList2.size(); i5++) {
                    if (((NativeLibrary.InputDeviceInfo) arrayList2.get(i5)).descriptor.equals(descriptor)) {
                        size = i5;
                        break;
                    }
                }
                if (size == arrayList2.size()) {
                    NativeLibrary.InputDeviceInfo inputDeviceInfo = new NativeLibrary.InputDeviceInfo();
                    inputDeviceInfo.descriptor = device.getDescriptor();
                    inputDeviceInfo.vibratorManager = vibratorArr;
                    inputDeviceInfo.vibrators = vibratorArr;
                    arrayList2.add(inputDeviceInfo);
                    if (Build.VERSION.SDK_INT >= 31) {
                        VibratorManager vibratorManager = device.getVibratorManager();
                        inputDeviceInfo.vibratorManager = vibratorManager;
                        if (vibratorManager == null || (vibratorIds = vibratorManager.getVibratorIds()) == null) {
                            z4 = true;
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            int length2 = vibratorIds.length;
                            while (i3 < length2) {
                                Vibrator vibrator2 = vibratorManager.getVibrator(vibratorIds[i3]);
                                if (vibrator2 != null && vibrator2.hasVibrator()) {
                                    arrayList3.add(vibrator2);
                                }
                                i3++;
                            }
                            if (arrayList3.isEmpty()) {
                                z4 = true;
                            } else {
                                Vibrator[] vibratorArr2 = new Vibrator[arrayList3.size()];
                                inputDeviceInfo.vibrators = vibratorArr2;
                                arrayList3.toArray(vibratorArr2);
                                z4 = false;
                            }
                        }
                    } else {
                        z4 = true;
                    }
                    if (z4 && (vibrator = device.getVibrator()) != null && vibrator.hasVibrator()) {
                        inputDeviceInfo.vibrators = new Vibrator[]{vibrator};
                    }
                    Vibrator[] vibratorArr3 = inputDeviceInfo.vibrators;
                    if (vibratorArr3 != null && vibratorArr3.length > 1) {
                        Log.d("EmulationSurfaceView", String.format("Found %d vibrators for %s", Integer.valueOf(vibratorArr3.length), device.getDescriptor()));
                    }
                }
                Log.d("EmulationSurfaceView", String.format("Tracking device %d/%s (%s, sources %d, controller %d)", Integer.valueOf(size), descriptor, device.getName(), Integer.valueOf(device.getSources()), Integer.valueOf(size)));
                arrayList.add(new a(this, device, size));
            }
            i4++;
            vibratorArr = null;
            i3 = 0;
        }
        Vibrator vibrator3 = (Vibrator) getContext().getSystemService("vibrator");
        if (vibrator3 != null && vibrator3.hasVibrator()) {
            NativeLibrary.InputDeviceInfo inputDeviceInfo2 = new NativeLibrary.InputDeviceInfo();
            inputDeviceInfo2.descriptor = "__DEVICE_VIBRATOR__";
            inputDeviceInfo2.vibratorManager = null;
            inputDeviceInfo2.vibrators = new Vibrator[]{vibrator3};
            arrayList2.add(inputDeviceInfo2);
        }
        if (z3) {
            NativeLibrary.InputDeviceInfo inputDeviceInfo3 = new NativeLibrary.InputDeviceInfo();
            inputDeviceInfo3.descriptor = "__DEVICE_ACCELEROMETER__";
            inputDeviceInfo3.vibratorManager = null;
            inputDeviceInfo3.vibrators = null;
            this.f4996e = arrayList2.size();
            arrayList2.add(inputDeviceInfo3);
        }
        if (arrayList.isEmpty()) {
            this.f4995d = null;
        } else {
            a[] aVarArr = new a[arrayList.size()];
            this.f4995d = aVarArr;
            arrayList.toArray(aVarArr);
        }
        if (arrayList2.isEmpty()) {
            NativeLibrary.setInputDevices(null);
        } else {
            NativeLibrary.InputDeviceInfo[] inputDeviceInfoArr = new NativeLibrary.InputDeviceInfo[arrayList2.size()];
            arrayList2.toArray(inputDeviceInfoArr);
            NativeLibrary.setInputDevices(inputDeviceInfoArr);
        }
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        a aVarA;
        int i3 = 0;
        if (!((motionEvent.getSource() & 16) == 16) || (aVarA = a(motionEvent.getDeviceId())) == null || aVarA.f5000b == null) {
            return false;
        }
        while (true) {
            int[] iArr = aVarA.f5000b;
            if (i3 >= iArr.length) {
                return true;
            }
            int i4 = iArr[i3];
            float axisValue = motionEvent.getAxisValue(i4);
            float[] fArr = aVarA.f5001c;
            if (fArr[i3] != axisValue) {
                fArr[i3] = axisValue;
                NativeLibrary.handleControllerAxisEvent(aVarA.f5002d, i4, axisValue);
            }
            i3++;
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i3, KeyEvent keyEvent) {
        int deviceId = keyEvent.getDeviceId();
        keyEvent.getRepeatCount();
        return b(deviceId, i3, true);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i3, KeyEvent keyEvent) {
        return b(keyEvent.getDeviceId(), i3, false);
    }
}

package e3;

import android.hardware.input.InputManager;
import android.util.Log;
import xyz.aethersx2.android.EmulationActivity;

/* JADX INFO: loaded from: classes.dex */
public class e0 implements InputManager.InputDeviceListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmulationActivity f3597a;

    public e0(EmulationActivity emulationActivity) {
        this.f3597a = emulationActivity;
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public void onInputDeviceAdded(int i3) {
        Log.i("EmulationActivity", String.format("InputDeviceAdded %d", Integer.valueOf(i3)));
        EmulationActivity emulationActivity = this.f3597a;
        emulationActivity.f4983w.f(emulationActivity.x());
        this.f3597a.B();
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public void onInputDeviceChanged(int i3) {
        Log.i("EmulationActivity", String.format("InputDeviceChanged %d", Integer.valueOf(i3)));
        EmulationActivity emulationActivity = this.f3597a;
        emulationActivity.f4983w.f(emulationActivity.x());
        this.f3597a.B();
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public void onInputDeviceRemoved(int i3) {
        Log.i("EmulationActivity", String.format("InputDeviceRemoved %d", Integer.valueOf(i3)));
        EmulationActivity emulationActivity = this.f3597a;
        emulationActivity.f4983w.f(emulationActivity.x());
        this.f3597a.B();
    }
}

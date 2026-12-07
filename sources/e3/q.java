package e3;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.widget.SeekBar;
import android.widget.Toast;
import androidx.preference.ListPreference;
import androidx.preference.PreferenceManager;
import java.util.Objects;
import xyz.aethersx2.android.ControllerBindingPreference;
import xyz.aethersx2.android.TouchscreenControllerAxisView;
import xyz.aethersx2.android.TouchscreenControllerButtonView;
import xyz.aethersx2.android.TouchscreenControllerDPadView;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3676d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3677e;

    public /* synthetic */ q(ListPreference listPreference) {
        this.f3677e = listPreference;
    }

    public /* synthetic */ q(ControllerBindingPreference controllerBindingPreference) {
        this.f3677e = controllerBindingPreference;
    }

    public /* synthetic */ q(xyz.aethersx2.android.b.a aVar) {
        this.f3677e = aVar;
    }

    public /* synthetic */ q(xyz.aethersx2.android.j jVar) {
        this.f3677e = jVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        switch (this.f3676d) {
            case 0:
                ControllerBindingPreference controllerBindingPreference = (ControllerBindingPreference) this.f3677e;
                controllerBindingPreference.k().edit().remove(controllerBindingPreference.f1779o).commit();
                controllerBindingPreference.T();
                dialogInterface.dismiss();
                break;
            case 1:
                xyz.aethersx2.android.b.a aVar = (xyz.aethersx2.android.b.a) this.f3677e;
                int i4 = xyz.aethersx2.android.b.a.f5130k0;
                Objects.requireNonNull(aVar);
                dialogInterface.dismiss();
                SharedPreferences.Editor editorEdit = aVar.Y.getSharedPreferences().edit();
                xyz.aethersx2.android.b.a.v0(editorEdit, aVar.f5133h0);
                xyz.aethersx2.android.b.a.v0(editorEdit, aVar.f5135j0);
                xyz.aethersx2.android.b.a.v0(editorEdit, aVar.f5134i0);
                editorEdit.commit();
                Toast.makeText(aVar.f5131f0.m(), aVar.f5131f0.E(R.string.controller_settings_clear_controller_bindings_done, Integer.valueOf(aVar.f5132g0)), 1).show();
                break;
            case 2:
                ListPreference listPreference = (ListPreference) this.f3677e;
                int i5 = xyz.aethersx2.android.f.a.f5169g0;
                if (i3 == 0) {
                    listPreference.W(null);
                } else {
                    listPreference.W(String.valueOf(listPreference.Y[i3 - 1]));
                }
                dialogInterface.dismiss();
                break;
            default:
                xyz.aethersx2.android.j jVar = (xyz.aethersx2.android.j) this.f3677e;
                int i6 = xyz.aethersx2.android.j.f5201w;
                Objects.requireNonNull(jVar);
                if (i3 == 0) {
                    Context context = jVar.getContext();
                    SeekBar seekBar = new SeekBar(context);
                    seekBar.setMax(100);
                    seekBar.setProgress(jVar.f5219u);
                    seekBar.setOnSeekBarChangeListener(new j1(jVar));
                    androidx.appcompat.app.d.a aVar2 = new androidx.appcompat.app.d.a(context);
                    aVar2.h(R.string.dialog_touchscreen_controller_opacity);
                    aVar2.f196a.f181s = seekBar;
                    aVar2.c(R.string.dialog_done, d.f3586x);
                    aVar2.a().show();
                    break;
                } else if (i3 == 1) {
                    jVar.b(jVar.getContext()).a().show();
                    break;
                } else if (i3 == 2) {
                    jVar.f5212n = 2;
                    break;
                } else if (i3 == 3) {
                    jVar.f5212n = 3;
                    break;
                } else if (i3 == 4) {
                    SharedPreferences.Editor editorEdit2 = PreferenceManager.getDefaultSharedPreferences(jVar.getContext()).edit();
                    for (TouchscreenControllerButtonView touchscreenControllerButtonView : jVar.f5207i) {
                        editorEdit2.remove(jVar.f(touchscreenControllerButtonView.getConfigName()));
                        editorEdit2.remove(jVar.g(touchscreenControllerButtonView.getConfigName()));
                        editorEdit2.remove(jVar.d(touchscreenControllerButtonView.getConfigName()));
                        touchscreenControllerButtonView.setTranslationX(0.0f);
                        touchscreenControllerButtonView.setTranslationY(0.0f);
                        touchscreenControllerButtonView.setScaleX(1.0f);
                        touchscreenControllerButtonView.setScaleY(1.0f);
                    }
                    for (TouchscreenControllerAxisView touchscreenControllerAxisView : jVar.f5208j) {
                        editorEdit2.remove(jVar.f(touchscreenControllerAxisView.getConfigName()));
                        editorEdit2.remove(jVar.g(touchscreenControllerAxisView.getConfigName()));
                        editorEdit2.remove(jVar.d(touchscreenControllerAxisView.getConfigName()));
                        touchscreenControllerAxisView.setTranslationX(0.0f);
                        touchscreenControllerAxisView.setTranslationY(0.0f);
                        touchscreenControllerAxisView.setScaleX(1.0f);
                        touchscreenControllerAxisView.setScaleY(1.0f);
                    }
                    TouchscreenControllerDPadView touchscreenControllerDPadView = jVar.f5209k;
                    if (touchscreenControllerDPadView != null) {
                        editorEdit2.remove(jVar.f(touchscreenControllerDPadView.getConfigName()));
                        editorEdit2.remove(jVar.g(jVar.f5209k.getConfigName()));
                        editorEdit2.remove(jVar.d(jVar.f5209k.getConfigName()));
                        jVar.f5209k.setTranslationX(0.0f);
                        jVar.f5209k.setTranslationY(0.0f);
                        jVar.f5209k.setScaleX(1.0f);
                        jVar.f5209k.setScaleY(1.0f);
                    }
                    editorEdit2.commit();
                    jVar.requestLayout();
                    break;
                } else if (i3 == 5) {
                    jVar.c();
                    break;
                }
                break;
        }
    }
}

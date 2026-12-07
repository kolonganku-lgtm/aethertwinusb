package xyz.aethersx2.android;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.n;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceScreen;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import e3.s;
import e3.t;
import e3.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import xyz.aethersx2.android.EmulationActivity;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class b extends n {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final /* synthetic */ int f5126d0 = 0;
    public d X;
    public ViewPager2 Y;
    public c Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public j f5127a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Preference.d f5128b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final ArrayList<ControllerBindingPreference> f5129c0 = new ArrayList<>();

    public static class a extends androidx.preference.b {

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public static final /* synthetic */ int f5130k0 = 0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public final b f5131f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public final int f5132g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public PreferenceCategory f5133h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public PreferenceCategory f5134i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public PreferenceCategory f5135j0;

        public a(b bVar, int i3) {
            this.f5131f0 = bVar;
            this.f5132g0 = i3;
        }

        public static void v0(SharedPreferences.Editor editor, PreferenceCategory preferenceCategory) {
            for (int i3 = 0; i3 < preferenceCategory.U(); i3++) {
                Preference preferenceT = preferenceCategory.T(i3);
                if (preferenceT instanceof ControllerBindingPreference) {
                    ControllerBindingPreference controllerBindingPreference = (ControllerBindingPreference) preferenceT;
                    Objects.requireNonNull(controllerBindingPreference);
                    try {
                        editor.remove(controllerBindingPreference.f1779o);
                    } catch (Exception unused) {
                    }
                    controllerBindingPreference.U(null);
                }
            }
        }

        @Override // androidx.preference.b
        public void s0(Bundle bundle, String str) {
            t0(this.Y.createPreferenceScreen(m()));
            PreferenceScreen preferenceScreenR0 = r0();
            String strR0 = b.r0(this.Y.getSharedPreferences(), this.f5132g0);
            ListPreference listPreference = new ListPreference(m(), null);
            listPreference.T(R.array.settings_controller_type_entries);
            listPreference.V(R.array.settings_controller_type_values);
            listPreference.J(b.s0(this.f5132g0));
            listPreference.W(strR0);
            listPreference.M(R.string.settings_controller_type);
            listPreference.P = ListPreference.b.b();
            listPreference.o();
            int i3 = 0;
            listPreference.I(false);
            listPreference.f1772h = new t(this, i3);
            preferenceScreenR0.R(listPreference);
            Preference preference = new Preference(m());
            preference.M(R.string.controller_settings_automatic_mapping);
            preference.K(R.string.controller_settings_summary_automatic_mapping);
            preference.I(false);
            preference.f1773i = new u(this, listPreference, i3);
            preferenceScreenR0.R(preference);
            Preference preference2 = new Preference(m());
            preference2.M(R.string.controller_settings_clear_controller_bindings);
            preference2.K(R.string.controller_settings_summary_clear_controller_bindings);
            preference2.I(false);
            preference2.f1773i = new t(this, 1);
            preferenceScreenR0.R(preference2);
            PreferenceCategory preferenceCategory = new PreferenceCategory(m(), null);
            this.f5133h0 = preferenceCategory;
            preferenceCategory.M(R.string.controller_settings_category_bindings);
            this.f5133h0.I(false);
            preferenceScreenR0.R(this.f5133h0);
            PreferenceCategory preferenceCategory2 = new PreferenceCategory(m(), null);
            this.f5135j0 = preferenceCategory2;
            preferenceCategory2.M(R.string.controller_settings_category_vibration);
            this.f5135j0.I(false);
            preferenceScreenR0.R(this.f5135j0);
            PreferenceCategory preferenceCategory3 = new PreferenceCategory(m(), null);
            this.f5134i0 = preferenceCategory3;
            preferenceCategory3.M(R.string.controller_settings_category_settings);
            this.f5134i0.I(false);
            preferenceScreenR0.R(this.f5134i0);
            x0(strR0);
        }

        public final FloatSeekBarPreference w0(String str, int i3, float f4, float f5, float f6, float f7, String str2) {
            String string = z().getString(i3);
            FloatSeekBarPreference floatSeekBarPreference = new FloatSeekBarPreference(m(), null);
            floatSeekBarPreference.J(str);
            floatSeekBarPreference.N(string);
            floatSeekBarPreference.I(false);
            floatSeekBarPreference.R = f4;
            floatSeekBarPreference.S = f5;
            floatSeekBarPreference.T = f6;
            floatSeekBarPreference.f1788x = Float.valueOf(f7);
            floatSeekBarPreference.V = str2;
            return floatSeekBarPreference;
        }

        @SuppressLint({"DefaultLocale"})
        public final void x0(String str) {
            r0();
            this.Y.getSharedPreferences();
            String[] padBindNames = NativeLibrary.getPadBindNames(str);
            int padVibrationCapabilities = NativeLibrary.getPadVibrationCapabilities(str);
            if (padBindNames != null) {
                for (String str2 : padBindNames) {
                    ControllerBindingPreference controllerBindingPreference = new ControllerBindingPreference(m(), null);
                    int i3 = this.f5132g0;
                    controllerBindingPreference.R = str2;
                    controllerBindingPreference.S = str2;
                    controllerBindingPreference.V = 1;
                    controllerBindingPreference.W = 1;
                    controllerBindingPreference.J(String.format("Pad%d/%s", Integer.valueOf(i3), str2));
                    controllerBindingPreference.T();
                    this.f5133h0.R(controllerBindingPreference);
                    this.f5131f0.f5129c0.add(controllerBindingPreference);
                }
            }
            if (padVibrationCapabilities == 1) {
                ControllerBindingPreference controllerBindingPreference2 = new ControllerBindingPreference(m(), null);
                controllerBindingPreference2.R(this.f5132g0, "LargeMotor", D(R.string.binding_large_motor));
                this.f5135j0.R(controllerBindingPreference2);
                this.f5131f0.f5129c0.add(controllerBindingPreference2);
                this.f5135j0.R(w0(String.format("Pad%d/LargeMotorScale", Integer.valueOf(this.f5132g0)), R.string.settings_large_motor_vibration_scale, 0.25f, 4.0f, 0.1f, 1.0f, "%.2fx"));
                ControllerBindingPreference controllerBindingPreference3 = new ControllerBindingPreference(m(), null);
                controllerBindingPreference3.R(this.f5132g0, "SmallMotor", D(R.string.binding_small_motor));
                this.f5135j0.R(controllerBindingPreference3);
                this.f5131f0.f5129c0.add(controllerBindingPreference3);
                this.f5135j0.R(w0(String.format("Pad%d/SmallMotorScale", Integer.valueOf(this.f5132g0)), R.string.settings_small_motor_vibration_scale, 0.25f, 4.0f, 0.1f, 1.0f, "%.2fx"));
            } else if (padVibrationCapabilities == 2) {
                ControllerBindingPreference controllerBindingPreference4 = new ControllerBindingPreference(m(), null);
                controllerBindingPreference4.R(this.f5132g0, "Motor", "Vibration Motor");
                this.f5134i0.R(controllerBindingPreference4);
                this.f5131f0.f5129c0.add(controllerBindingPreference4);
            }
            if (str.equals("DualShock2")) {
                this.f5133h0.R(w0(String.format("Pad%d/AxisScale", Integer.valueOf(this.f5132g0)), R.string.settings_axis_scale, 0.25f, 2.0f, 0.01f, 1.0f, "%.2fx"));
            }
        }

        public final void y0() {
            for (int i3 = 0; i3 < this.f5133h0.U(); i3++) {
                this.f5131f0.f5129c0.remove(this.f5133h0.T(i3));
            }
            this.f5133h0.V();
            for (int i4 = 0; i4 < this.f5135j0.U(); i4++) {
                this.f5131f0.f5129c0.remove(this.f5135j0.T(i4));
            }
            this.f5135j0.V();
            for (int i5 = 0; i5 < this.f5134i0.U(); i5++) {
                this.f5131f0.f5129c0.remove(this.f5134i0.T(i5));
            }
            this.f5134i0.V();
        }
    }

    /* JADX INFO: renamed from: xyz.aethersx2.android.b$b, reason: collision with other inner class name */
    public static class C0083b extends androidx.preference.b {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public final b f5136f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public final HotkeyInfo[] f5137g0 = NativeLibrary.getHotkeyInfoList();

        public C0083b(b bVar) {
            this.f5136f0 = bVar;
        }

        @Override // androidx.preference.b
        public void s0(Bundle bundle, String str) {
            PreferenceScreen preferenceScreenCreatePreferenceScreen = this.Y.createPreferenceScreen(m());
            if (this.f5137g0 != null) {
                HashMap map = new HashMap();
                for (HotkeyInfo hotkeyInfo : this.f5137g0) {
                    PreferenceCategory preferenceCategory = map.containsKey(hotkeyInfo.getCategory()) ? (PreferenceCategory) map.get(hotkeyInfo.getCategory()) : null;
                    if (preferenceCategory == null) {
                        preferenceCategory = new PreferenceCategory(m(), null);
                        preferenceCategory.N(hotkeyInfo.getCategory());
                        preferenceCategory.I(false);
                        map.put(hotkeyInfo.getCategory(), preferenceCategory);
                        preferenceScreenCreatePreferenceScreen.R(preferenceCategory);
                    }
                    ControllerBindingPreference controllerBindingPreference = new ControllerBindingPreference(m(), null);
                    controllerBindingPreference.R = hotkeyInfo.getName();
                    controllerBindingPreference.S = hotkeyInfo.getDisplayName();
                    controllerBindingPreference.V = 1;
                    controllerBindingPreference.W = 3;
                    controllerBindingPreference.J(hotkeyInfo.getBindingConfigKey());
                    controllerBindingPreference.T();
                    preferenceCategory.R(controllerBindingPreference);
                    this.f5136f0.f5129c0.add(controllerBindingPreference);
                }
            }
            t0(preferenceScreenCreatePreferenceScreen);
        }
    }

    public interface c {
    }

    public static class d extends FragmentStateAdapter {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final b f5138k;

        public d(b bVar, int i3) {
            super(bVar);
            this.f5138k = bVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public int c() {
            return 4;
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        public n p(int i3) {
            if (i3 == 0) {
                return new e(this.f5138k);
            }
            return i3 <= 2 ? new a(this.f5138k, i3) : new C0083b(this.f5138k);
        }
    }

    public static class e extends androidx.preference.b {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public final b f5139f0;

        public e(b bVar) {
            this.f5139f0 = bVar;
        }

        @Override // androidx.preference.b
        public void s0(Bundle bundle, String str) {
            Preference.d dVar;
            u0(R.xml.touchscreen_controller_preferences, str);
            final int i3 = 1;
            final int i4 = 0;
            boolean z3 = this.f5139f0.f5127a0 != null;
            v0("TouchscreenController/AddRemoveButtons", z3);
            v0("TouchscreenController/EditPositions", z3);
            v0("TouchscreenController/EditScale", z3);
            Preference.e eVar = new Preference.e(this) { // from class: e3.v

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ xyz.aethersx2.android.b.e f3701b;

                {
                    this.f3701b = this;
                }

                @Override // androidx.preference.Preference.e
                public final boolean b(Preference preference) {
                    switch (i4) {
                        case 0:
                            xyz.aethersx2.android.b.e eVar2 = this.f3701b;
                            eVar2.f5139f0.f5127a0.b(eVar2.m()).a().show();
                            break;
                        case 1:
                            xyz.aethersx2.android.b.e eVar3 = this.f3701b;
                            xyz.aethersx2.android.b.c cVar = eVar3.f5139f0.Z;
                            if (cVar != null) {
                                EmulationActivity.a aVar = ((g0) cVar).f3608a;
                                aVar.r0(false, false);
                                aVar.w0(false);
                            }
                            eVar3.f5139f0.f5127a0.q(2);
                            break;
                        default:
                            xyz.aethersx2.android.b.e eVar4 = this.f3701b;
                            xyz.aethersx2.android.b.c cVar2 = eVar4.f5139f0.Z;
                            if (cVar2 != null) {
                                EmulationActivity.a aVar2 = ((g0) cVar2).f3608a;
                                aVar2.r0(false, false);
                                aVar2.w0(false);
                            }
                            eVar4.f5139f0.f5127a0.q(3);
                            break;
                    }
                    return true;
                }
            };
            Preference preferenceS = r0().S("TouchscreenController/AddRemoveButtons");
            if (preferenceS != null) {
                preferenceS.f1773i = eVar;
            }
            Preference.e eVar2 = new Preference.e(this) { // from class: e3.v

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ xyz.aethersx2.android.b.e f3701b;

                {
                    this.f3701b = this;
                }

                @Override // androidx.preference.Preference.e
                public final boolean b(Preference preference) {
                    switch (i3) {
                        case 0:
                            xyz.aethersx2.android.b.e eVar3 = this.f3701b;
                            eVar3.f5139f0.f5127a0.b(eVar3.m()).a().show();
                            break;
                        case 1:
                            xyz.aethersx2.android.b.e eVar4 = this.f3701b;
                            xyz.aethersx2.android.b.c cVar = eVar4.f5139f0.Z;
                            if (cVar != null) {
                                EmulationActivity.a aVar = ((g0) cVar).f3608a;
                                aVar.r0(false, false);
                                aVar.w0(false);
                            }
                            eVar4.f5139f0.f5127a0.q(2);
                            break;
                        default:
                            xyz.aethersx2.android.b.e eVar5 = this.f3701b;
                            xyz.aethersx2.android.b.c cVar2 = eVar5.f5139f0.Z;
                            if (cVar2 != null) {
                                EmulationActivity.a aVar2 = ((g0) cVar2).f3608a;
                                aVar2.r0(false, false);
                                aVar2.w0(false);
                            }
                            eVar5.f5139f0.f5127a0.q(3);
                            break;
                    }
                    return true;
                }
            };
            Preference preferenceS2 = r0().S("TouchscreenController/EditPositions");
            if (preferenceS2 != null) {
                preferenceS2.f1773i = eVar2;
            }
            final int i5 = 2;
            Preference.e eVar3 = new Preference.e(this) { // from class: e3.v

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ xyz.aethersx2.android.b.e f3701b;

                {
                    this.f3701b = this;
                }

                @Override // androidx.preference.Preference.e
                public final boolean b(Preference preference) {
                    switch (i5) {
                        case 0:
                            xyz.aethersx2.android.b.e eVar4 = this.f3701b;
                            eVar4.f5139f0.f5127a0.b(eVar4.m()).a().show();
                            break;
                        case 1:
                            xyz.aethersx2.android.b.e eVar5 = this.f3701b;
                            xyz.aethersx2.android.b.c cVar = eVar5.f5139f0.Z;
                            if (cVar != null) {
                                EmulationActivity.a aVar = ((g0) cVar).f3608a;
                                aVar.r0(false, false);
                                aVar.w0(false);
                            }
                            eVar5.f5139f0.f5127a0.q(2);
                            break;
                        default:
                            xyz.aethersx2.android.b.e eVar6 = this.f3701b;
                            xyz.aethersx2.android.b.c cVar2 = eVar6.f5139f0.Z;
                            if (cVar2 != null) {
                                EmulationActivity.a aVar2 = ((g0) cVar2).f3608a;
                                aVar2.r0(false, false);
                                aVar2.w0(false);
                            }
                            eVar6.f5139f0.f5127a0.q(3);
                            break;
                    }
                    return true;
                }
            };
            Preference preferenceS3 = r0().S("TouchscreenController/EditScale");
            if (preferenceS3 != null) {
                preferenceS3.f1773i = eVar3;
            }
            Preference preferenceS4 = r0().S("TouchscreenController/View");
            if (preferenceS4 == null || (dVar = this.f5139f0.f5128b0) == null) {
                return;
            }
            preferenceS4.f1772h = dVar;
        }

        public final void v0(String str, boolean z3) {
            Preference preferenceS = r0().S(str);
            if (preferenceS == null || preferenceS.f1783s == z3) {
                return;
            }
            preferenceS.f1783s = z3;
            preferenceS.p(preferenceS.O());
            preferenceS.o();
        }
    }

    public static String r0(SharedPreferences sharedPreferences, int i3) {
        return sharedPreferences.getString(s0(i3), i3 == 1 ? "DualShock2" : "None");
    }

    public static String s0(int i3) {
        return String.format("Pad%d/Type", Integer.valueOf(i3));
    }

    @Override // androidx.fragment.app.n
    public View O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_controller_settings, viewGroup, false);
    }

    @Override // androidx.fragment.app.n
    public void X(View view, Bundle bundle) {
        this.X = new d(this, 0);
        ViewPager2 viewPager2 = (ViewPager2) view.findViewById(R.id.view_pager);
        this.Y = viewPager2;
        viewPager2.setAdapter(this.X);
        new com.google.android.material.tabs.c((TabLayout) view.findViewById(R.id.tab_layout), this.Y, new s(this)).a();
    }
}

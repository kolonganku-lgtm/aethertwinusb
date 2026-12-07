package xyz.aethersx2.android;

import android.content.SharedPreferences;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import androidx.fragment.app.n;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceManager;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import e3.q;
import e3.s0;
import java.io.File;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Set;
import xyz.aethersx2.android.HotkeyInfo;
import xyz.aethersx2.android.NativeLibrary;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class f extends n {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ int f5166c0 = 0;
    public final GameListEntry X;
    public d Y;
    public ViewPager2 Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final s0 f5167a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ArrayList<a> f5168b0 = new ArrayList<>();

    public static abstract class a extends androidx.preference.b {

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public static final /* synthetic */ int f5169g0 = 0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public final f f5170f0;

        public a(f fVar) {
            this.f5170f0 = fVar;
        }

        @Override // androidx.preference.b, androidx.fragment.app.n
        public void P() {
            super.P();
            this.f5170f0.f5168b0.remove(this);
        }

        @Override // androidx.preference.b, androidx.preference.PreferenceManager.a
        public void b(Preference preference) {
            if (!(preference instanceof ListPreference)) {
                super.b(preference);
                return;
            }
            ListPreference listPreference = (ListPreference) preference;
            androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(m());
            aVar.f196a.f166d = listPreference.f1775k;
            CharSequence[] charSequenceArr = listPreference.X;
            CharSequence[] charSequenceArr2 = new CharSequence[charSequenceArr.length + 1];
            charSequenceArr2[0] = D(R.string.game_properties_use_global_setting);
            System.arraycopy(charSequenceArr, 0, charSequenceArr2, 1, charSequenceArr.length);
            int iR = listPreference.R(listPreference.Z) + 1;
            q qVar = new q(listPreference);
            AlertController.b bVar = aVar.f196a;
            bVar.f178p = charSequenceArr2;
            bVar.f180r = qVar;
            bVar.f185w = iR;
            bVar.f184v = true;
            aVar.c(R.string.dialog_cancel, e3.d.f3574l);
            aVar.a().show();
        }

        @Override // androidx.preference.b
        public void s0(Bundle bundle, String str) {
            this.Y.setPreferenceDataStore(this.f5170f0.f5167a0);
            this.Y.setOnDisplayPreferenceDialogListener(this);
            v0();
            this.f5170f0.f5168b0.add(this);
        }

        public abstract void v0();
    }

    public static class b extends a {

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public final int f5171h0;

        public b(f fVar, int i3) {
            super(fVar);
            this.f5171h0 = i3;
        }

        @Override // xyz.aethersx2.android.f.a
        public void v0() {
            u0(this.f5171h0, null);
        }
    }

    public static class c extends a {
        public c(f fVar) {
            super(fVar);
        }

        @Override // xyz.aethersx2.android.f.a
        public void v0() {
            t0(this.Y.createPreferenceScreen(m()));
            for (int i3 = 1; i3 <= 2; i3++) {
                PreferenceCategory preferenceCategory = new PreferenceCategory(m(), null);
                preferenceCategory.N(m().getString(R.string.memory_card_category_title, Integer.valueOf(i3)));
                preferenceCategory.I(false);
                r0().R(preferenceCategory);
                ListPreference listPreference = new ListPreference(m(), null);
                listPreference.J(String.format("MemoryCards/Slot%d_Enable", Integer.valueOf(i3)));
                listPreference.M(R.string.memory_card_enabled);
                listPreference.T(R.array.settings_boolean_entries);
                listPreference.V(R.array.settings_boolean_values);
                listPreference.I(false);
                listPreference.P = ListPreference.b.b();
                listPreference.o();
                preferenceCategory.R(listPreference);
                MemoryCardNamePreference memoryCardNamePreference = new MemoryCardNamePreference(m());
                memoryCardNamePreference.M(R.string.memory_card_name);
                memoryCardNamePreference.T(i3);
                memoryCardNamePreference.S = true;
                preferenceCategory.R(memoryCardNamePreference);
            }
        }
    }

    public static class d extends FragmentStateAdapter {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final f f5172k;

        public d(f fVar) {
            super(fVar);
            this.f5172k = fVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public int c() {
            return 6;
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        public n p(int i3) {
            if (i3 == 0) {
                return new e(this.f5172k);
            }
            if (i3 == 1) {
                return new b(this.f5172k, R.xml.system_game_settings_preferences);
            }
            if (i3 == 2) {
                return new b(this.f5172k, R.xml.graphics_game_settings_preferences);
            }
            if (i3 == 3) {
                return new c(this.f5172k);
            }
            if (i3 == 4) {
                return new b(this.f5172k, R.xml.game_fix_preferences);
            }
            if (i3 != 5) {
                return null;
            }
            return new b(this.f5172k, R.xml.advanced_game_settings_preferences);
        }
    }

    public static class e extends androidx.preference.b {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public final f f5173f0;

        public e(f fVar) {
            this.f5173f0 = fVar;
        }

        @Override // androidx.preference.b
        public void s0(Bundle bundle, String str) {
            u0(R.xml.game_summary_preferences, null);
            final int i3 = 0;
            Preference.e eVar = new Preference.e(this, i3) { // from class: e3.p0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f3674a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ xyz.aethersx2.android.f.e f3675b;

                {
                    this.f3674a = i3;
                    if (i3 == 1 || i3 == 2 || i3 != 3) {
                    }
                    this.f3675b = this;
                }

                @Override // androidx.preference.Preference.e
                public final boolean b(Preference preference) {
                    switch (this.f3674a) {
                        case 0:
                            xyz.aethersx2.android.f.r0(this.f3675b.f5173f0, false);
                            break;
                        case 1:
                            xyz.aethersx2.android.f.r0(this.f3675b.f5173f0, true);
                            break;
                        case 2:
                            xyz.aethersx2.android.f fVar = this.f3675b.f5173f0;
                            Objects.requireNonNull(fVar);
                            try {
                                File file = new File(fVar.f5167a0.f3691a);
                                if (file.exists()) {
                                    file.delete();
                                }
                                fVar.f5167a0.g();
                                fVar.u0();
                                Toast.makeText(fVar.m(), R.string.game_properties_settings_cleared, 1).show();
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                            break;
                        case 3:
                            xyz.aethersx2.android.f fVar2 = this.f3675b.f5173f0;
                            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(fVar2.m());
                            fVar2.t0(defaultSharedPreferences, R.xml.system_game_settings_preferences);
                            fVar2.t0(defaultSharedPreferences, R.xml.graphics_game_settings_preferences);
                            fVar2.t0(defaultSharedPreferences, R.xml.advanced_game_settings_preferences);
                            fVar2.u0();
                            Toast.makeText(fVar2.m(), R.string.game_properties_settings_copied, 1).show();
                            break;
                        case 4:
                            xyz.aethersx2.android.f fVar3 = this.f3675b.f5173f0;
                            SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(fVar3.m());
                            for (int i4 = 1; i4 <= 2; i4++) {
                                String strS0 = xyz.aethersx2.android.b.s0(i4);
                                String strR0 = xyz.aethersx2.android.b.r0(defaultSharedPreferences2, i4);
                                fVar3.f5167a0.d(strS0, strR0);
                                if (!strR0.equals("None")) {
                                    String str2 = String.format("Pad%d/", Integer.valueOf(i4));
                                    String[] padBindNames = NativeLibrary.getPadBindNames(strR0);
                                    if (padBindNames != null) {
                                        for (String str3 : padBindNames) {
                                            fVar3.s0(defaultSharedPreferences2, str2 + str3);
                                        }
                                    }
                                    if (strR0.equals("DualShock2")) {
                                        fVar3.s0(defaultSharedPreferences2, str2 + "AxisScale");
                                    }
                                }
                            }
                            fVar3.u0();
                            Toast.makeText(fVar3.m(), R.string.game_properties_controller_bindings_copied, 1).show();
                            break;
                        default:
                            xyz.aethersx2.android.f fVar4 = this.f3675b.f5173f0;
                            SharedPreferences defaultSharedPreferences3 = PreferenceManager.getDefaultSharedPreferences(fVar4.m());
                            HotkeyInfo[] hotkeyInfoList = NativeLibrary.getHotkeyInfoList();
                            if (hotkeyInfoList != null) {
                                for (HotkeyInfo hotkeyInfo : hotkeyInfoList) {
                                    fVar4.s0(defaultSharedPreferences3, hotkeyInfo.getBindingConfigKey());
                                }
                                fVar4.u0();
                                Toast.makeText(fVar4.m(), R.string.game_properties_hotkey_bindings_copied, 1).show();
                            }
                            break;
                    }
                    return true;
                    return true;
                }
            };
            Preference preferenceS = r0().S("__RESET_PRESET_SAFE__");
            if (preferenceS != null) {
                preferenceS.f1773i = eVar;
            }
            final int i4 = 1;
            Preference.e eVar2 = new Preference.e(this, i4) { // from class: e3.p0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f3674a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ xyz.aethersx2.android.f.e f3675b;

                {
                    this.f3674a = i4;
                    if (i4 == 1 || i4 == 2 || i4 != 3) {
                    }
                    this.f3675b = this;
                }

                @Override // androidx.preference.Preference.e
                public final boolean b(Preference preference) {
                    switch (this.f3674a) {
                        case 0:
                            xyz.aethersx2.android.f.r0(this.f3675b.f5173f0, false);
                            break;
                        case 1:
                            xyz.aethersx2.android.f.r0(this.f3675b.f5173f0, true);
                            break;
                        case 2:
                            xyz.aethersx2.android.f fVar = this.f3675b.f5173f0;
                            Objects.requireNonNull(fVar);
                            try {
                                File file = new File(fVar.f5167a0.f3691a);
                                if (file.exists()) {
                                    file.delete();
                                }
                                fVar.f5167a0.g();
                                fVar.u0();
                                Toast.makeText(fVar.m(), R.string.game_properties_settings_cleared, 1).show();
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                            break;
                        case 3:
                            xyz.aethersx2.android.f fVar2 = this.f3675b.f5173f0;
                            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(fVar2.m());
                            fVar2.t0(defaultSharedPreferences, R.xml.system_game_settings_preferences);
                            fVar2.t0(defaultSharedPreferences, R.xml.graphics_game_settings_preferences);
                            fVar2.t0(defaultSharedPreferences, R.xml.advanced_game_settings_preferences);
                            fVar2.u0();
                            Toast.makeText(fVar2.m(), R.string.game_properties_settings_copied, 1).show();
                            break;
                        case 4:
                            xyz.aethersx2.android.f fVar3 = this.f3675b.f5173f0;
                            SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(fVar3.m());
                            for (int i5 = 1; i5 <= 2; i5++) {
                                String strS0 = xyz.aethersx2.android.b.s0(i5);
                                String strR0 = xyz.aethersx2.android.b.r0(defaultSharedPreferences2, i5);
                                fVar3.f5167a0.d(strS0, strR0);
                                if (!strR0.equals("None")) {
                                    String str2 = String.format("Pad%d/", Integer.valueOf(i5));
                                    String[] padBindNames = NativeLibrary.getPadBindNames(strR0);
                                    if (padBindNames != null) {
                                        for (String str3 : padBindNames) {
                                            fVar3.s0(defaultSharedPreferences2, str2 + str3);
                                        }
                                    }
                                    if (strR0.equals("DualShock2")) {
                                        fVar3.s0(defaultSharedPreferences2, str2 + "AxisScale");
                                    }
                                }
                            }
                            fVar3.u0();
                            Toast.makeText(fVar3.m(), R.string.game_properties_controller_bindings_copied, 1).show();
                            break;
                        default:
                            xyz.aethersx2.android.f fVar4 = this.f3675b.f5173f0;
                            SharedPreferences defaultSharedPreferences3 = PreferenceManager.getDefaultSharedPreferences(fVar4.m());
                            HotkeyInfo[] hotkeyInfoList = NativeLibrary.getHotkeyInfoList();
                            if (hotkeyInfoList != null) {
                                for (HotkeyInfo hotkeyInfo : hotkeyInfoList) {
                                    fVar4.s0(defaultSharedPreferences3, hotkeyInfo.getBindingConfigKey());
                                }
                                fVar4.u0();
                                Toast.makeText(fVar4.m(), R.string.game_properties_hotkey_bindings_copied, 1).show();
                            }
                            break;
                    }
                    return true;
                    return true;
                }
            };
            Preference preferenceS2 = r0().S("__RESET_PRESET_UNSAFE__");
            if (preferenceS2 != null) {
                preferenceS2.f1773i = eVar2;
            }
            final int i5 = 2;
            Preference.e eVar3 = new Preference.e(this, i5) { // from class: e3.p0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f3674a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ xyz.aethersx2.android.f.e f3675b;

                {
                    this.f3674a = i5;
                    if (i5 == 1 || i5 == 2 || i5 != 3) {
                    }
                    this.f3675b = this;
                }

                @Override // androidx.preference.Preference.e
                public final boolean b(Preference preference) {
                    switch (this.f3674a) {
                        case 0:
                            xyz.aethersx2.android.f.r0(this.f3675b.f5173f0, false);
                            break;
                        case 1:
                            xyz.aethersx2.android.f.r0(this.f3675b.f5173f0, true);
                            break;
                        case 2:
                            xyz.aethersx2.android.f fVar = this.f3675b.f5173f0;
                            Objects.requireNonNull(fVar);
                            try {
                                File file = new File(fVar.f5167a0.f3691a);
                                if (file.exists()) {
                                    file.delete();
                                }
                                fVar.f5167a0.g();
                                fVar.u0();
                                Toast.makeText(fVar.m(), R.string.game_properties_settings_cleared, 1).show();
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                            break;
                        case 3:
                            xyz.aethersx2.android.f fVar2 = this.f3675b.f5173f0;
                            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(fVar2.m());
                            fVar2.t0(defaultSharedPreferences, R.xml.system_game_settings_preferences);
                            fVar2.t0(defaultSharedPreferences, R.xml.graphics_game_settings_preferences);
                            fVar2.t0(defaultSharedPreferences, R.xml.advanced_game_settings_preferences);
                            fVar2.u0();
                            Toast.makeText(fVar2.m(), R.string.game_properties_settings_copied, 1).show();
                            break;
                        case 4:
                            xyz.aethersx2.android.f fVar3 = this.f3675b.f5173f0;
                            SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(fVar3.m());
                            for (int i6 = 1; i6 <= 2; i6++) {
                                String strS0 = xyz.aethersx2.android.b.s0(i6);
                                String strR0 = xyz.aethersx2.android.b.r0(defaultSharedPreferences2, i6);
                                fVar3.f5167a0.d(strS0, strR0);
                                if (!strR0.equals("None")) {
                                    String str2 = String.format("Pad%d/", Integer.valueOf(i6));
                                    String[] padBindNames = NativeLibrary.getPadBindNames(strR0);
                                    if (padBindNames != null) {
                                        for (String str3 : padBindNames) {
                                            fVar3.s0(defaultSharedPreferences2, str2 + str3);
                                        }
                                    }
                                    if (strR0.equals("DualShock2")) {
                                        fVar3.s0(defaultSharedPreferences2, str2 + "AxisScale");
                                    }
                                }
                            }
                            fVar3.u0();
                            Toast.makeText(fVar3.m(), R.string.game_properties_controller_bindings_copied, 1).show();
                            break;
                        default:
                            xyz.aethersx2.android.f fVar4 = this.f3675b.f5173f0;
                            SharedPreferences defaultSharedPreferences3 = PreferenceManager.getDefaultSharedPreferences(fVar4.m());
                            HotkeyInfo[] hotkeyInfoList = NativeLibrary.getHotkeyInfoList();
                            if (hotkeyInfoList != null) {
                                for (HotkeyInfo hotkeyInfo : hotkeyInfoList) {
                                    fVar4.s0(defaultSharedPreferences3, hotkeyInfo.getBindingConfigKey());
                                }
                                fVar4.u0();
                                Toast.makeText(fVar4.m(), R.string.game_properties_hotkey_bindings_copied, 1).show();
                            }
                            break;
                    }
                    return true;
                    return true;
                }
            };
            Preference preferenceS3 = r0().S("__CLEAR_GAME_SETTINGS__");
            if (preferenceS3 != null) {
                preferenceS3.f1773i = eVar3;
            }
            final int i6 = 3;
            Preference.e eVar4 = new Preference.e(this, i6) { // from class: e3.p0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f3674a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ xyz.aethersx2.android.f.e f3675b;

                {
                    this.f3674a = i6;
                    if (i6 == 1 || i6 == 2 || i6 != 3) {
                    }
                    this.f3675b = this;
                }

                @Override // androidx.preference.Preference.e
                public final boolean b(Preference preference) {
                    switch (this.f3674a) {
                        case 0:
                            xyz.aethersx2.android.f.r0(this.f3675b.f5173f0, false);
                            break;
                        case 1:
                            xyz.aethersx2.android.f.r0(this.f3675b.f5173f0, true);
                            break;
                        case 2:
                            xyz.aethersx2.android.f fVar = this.f3675b.f5173f0;
                            Objects.requireNonNull(fVar);
                            try {
                                File file = new File(fVar.f5167a0.f3691a);
                                if (file.exists()) {
                                    file.delete();
                                }
                                fVar.f5167a0.g();
                                fVar.u0();
                                Toast.makeText(fVar.m(), R.string.game_properties_settings_cleared, 1).show();
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                            break;
                        case 3:
                            xyz.aethersx2.android.f fVar2 = this.f3675b.f5173f0;
                            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(fVar2.m());
                            fVar2.t0(defaultSharedPreferences, R.xml.system_game_settings_preferences);
                            fVar2.t0(defaultSharedPreferences, R.xml.graphics_game_settings_preferences);
                            fVar2.t0(defaultSharedPreferences, R.xml.advanced_game_settings_preferences);
                            fVar2.u0();
                            Toast.makeText(fVar2.m(), R.string.game_properties_settings_copied, 1).show();
                            break;
                        case 4:
                            xyz.aethersx2.android.f fVar3 = this.f3675b.f5173f0;
                            SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(fVar3.m());
                            for (int i7 = 1; i7 <= 2; i7++) {
                                String strS0 = xyz.aethersx2.android.b.s0(i7);
                                String strR0 = xyz.aethersx2.android.b.r0(defaultSharedPreferences2, i7);
                                fVar3.f5167a0.d(strS0, strR0);
                                if (!strR0.equals("None")) {
                                    String str2 = String.format("Pad%d/", Integer.valueOf(i7));
                                    String[] padBindNames = NativeLibrary.getPadBindNames(strR0);
                                    if (padBindNames != null) {
                                        for (String str3 : padBindNames) {
                                            fVar3.s0(defaultSharedPreferences2, str2 + str3);
                                        }
                                    }
                                    if (strR0.equals("DualShock2")) {
                                        fVar3.s0(defaultSharedPreferences2, str2 + "AxisScale");
                                    }
                                }
                            }
                            fVar3.u0();
                            Toast.makeText(fVar3.m(), R.string.game_properties_controller_bindings_copied, 1).show();
                            break;
                        default:
                            xyz.aethersx2.android.f fVar4 = this.f3675b.f5173f0;
                            SharedPreferences defaultSharedPreferences3 = PreferenceManager.getDefaultSharedPreferences(fVar4.m());
                            HotkeyInfo[] hotkeyInfoList = NativeLibrary.getHotkeyInfoList();
                            if (hotkeyInfoList != null) {
                                for (HotkeyInfo hotkeyInfo : hotkeyInfoList) {
                                    fVar4.s0(defaultSharedPreferences3, hotkeyInfo.getBindingConfigKey());
                                }
                                fVar4.u0();
                                Toast.makeText(fVar4.m(), R.string.game_properties_hotkey_bindings_copied, 1).show();
                            }
                            break;
                    }
                    return true;
                    return true;
                }
            };
            Preference preferenceS4 = r0().S("__COPY_GAME_SETTINGS__");
            if (preferenceS4 != null) {
                preferenceS4.f1773i = eVar4;
            }
            final int i7 = 4;
            Preference.e eVar5 = new Preference.e(this, i7) { // from class: e3.p0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f3674a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ xyz.aethersx2.android.f.e f3675b;

                {
                    this.f3674a = i7;
                    if (i7 == 1 || i7 == 2 || i7 != 3) {
                    }
                    this.f3675b = this;
                }

                @Override // androidx.preference.Preference.e
                public final boolean b(Preference preference) {
                    switch (this.f3674a) {
                        case 0:
                            xyz.aethersx2.android.f.r0(this.f3675b.f5173f0, false);
                            break;
                        case 1:
                            xyz.aethersx2.android.f.r0(this.f3675b.f5173f0, true);
                            break;
                        case 2:
                            xyz.aethersx2.android.f fVar = this.f3675b.f5173f0;
                            Objects.requireNonNull(fVar);
                            try {
                                File file = new File(fVar.f5167a0.f3691a);
                                if (file.exists()) {
                                    file.delete();
                                }
                                fVar.f5167a0.g();
                                fVar.u0();
                                Toast.makeText(fVar.m(), R.string.game_properties_settings_cleared, 1).show();
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                            break;
                        case 3:
                            xyz.aethersx2.android.f fVar2 = this.f3675b.f5173f0;
                            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(fVar2.m());
                            fVar2.t0(defaultSharedPreferences, R.xml.system_game_settings_preferences);
                            fVar2.t0(defaultSharedPreferences, R.xml.graphics_game_settings_preferences);
                            fVar2.t0(defaultSharedPreferences, R.xml.advanced_game_settings_preferences);
                            fVar2.u0();
                            Toast.makeText(fVar2.m(), R.string.game_properties_settings_copied, 1).show();
                            break;
                        case 4:
                            xyz.aethersx2.android.f fVar3 = this.f3675b.f5173f0;
                            SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(fVar3.m());
                            for (int i8 = 1; i8 <= 2; i8++) {
                                String strS0 = xyz.aethersx2.android.b.s0(i8);
                                String strR0 = xyz.aethersx2.android.b.r0(defaultSharedPreferences2, i8);
                                fVar3.f5167a0.d(strS0, strR0);
                                if (!strR0.equals("None")) {
                                    String str2 = String.format("Pad%d/", Integer.valueOf(i8));
                                    String[] padBindNames = NativeLibrary.getPadBindNames(strR0);
                                    if (padBindNames != null) {
                                        for (String str3 : padBindNames) {
                                            fVar3.s0(defaultSharedPreferences2, str2 + str3);
                                        }
                                    }
                                    if (strR0.equals("DualShock2")) {
                                        fVar3.s0(defaultSharedPreferences2, str2 + "AxisScale");
                                    }
                                }
                            }
                            fVar3.u0();
                            Toast.makeText(fVar3.m(), R.string.game_properties_controller_bindings_copied, 1).show();
                            break;
                        default:
                            xyz.aethersx2.android.f fVar4 = this.f3675b.f5173f0;
                            SharedPreferences defaultSharedPreferences3 = PreferenceManager.getDefaultSharedPreferences(fVar4.m());
                            HotkeyInfo[] hotkeyInfoList = NativeLibrary.getHotkeyInfoList();
                            if (hotkeyInfoList != null) {
                                for (HotkeyInfo hotkeyInfo : hotkeyInfoList) {
                                    fVar4.s0(defaultSharedPreferences3, hotkeyInfo.getBindingConfigKey());
                                }
                                fVar4.u0();
                                Toast.makeText(fVar4.m(), R.string.game_properties_hotkey_bindings_copied, 1).show();
                            }
                            break;
                    }
                    return true;
                    return true;
                }
            };
            Preference preferenceS5 = r0().S("__COPY_CONTROLLER_BINDINGS__");
            if (preferenceS5 != null) {
                preferenceS5.f1773i = eVar5;
            }
            final int i8 = 5;
            Preference.e eVar6 = new Preference.e(this, i8) { // from class: e3.p0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f3674a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ xyz.aethersx2.android.f.e f3675b;

                {
                    this.f3674a = i8;
                    if (i8 == 1 || i8 == 2 || i8 != 3) {
                    }
                    this.f3675b = this;
                }

                @Override // androidx.preference.Preference.e
                public final boolean b(Preference preference) {
                    switch (this.f3674a) {
                        case 0:
                            xyz.aethersx2.android.f.r0(this.f3675b.f5173f0, false);
                            break;
                        case 1:
                            xyz.aethersx2.android.f.r0(this.f3675b.f5173f0, true);
                            break;
                        case 2:
                            xyz.aethersx2.android.f fVar = this.f3675b.f5173f0;
                            Objects.requireNonNull(fVar);
                            try {
                                File file = new File(fVar.f5167a0.f3691a);
                                if (file.exists()) {
                                    file.delete();
                                }
                                fVar.f5167a0.g();
                                fVar.u0();
                                Toast.makeText(fVar.m(), R.string.game_properties_settings_cleared, 1).show();
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                            break;
                        case 3:
                            xyz.aethersx2.android.f fVar2 = this.f3675b.f5173f0;
                            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(fVar2.m());
                            fVar2.t0(defaultSharedPreferences, R.xml.system_game_settings_preferences);
                            fVar2.t0(defaultSharedPreferences, R.xml.graphics_game_settings_preferences);
                            fVar2.t0(defaultSharedPreferences, R.xml.advanced_game_settings_preferences);
                            fVar2.u0();
                            Toast.makeText(fVar2.m(), R.string.game_properties_settings_copied, 1).show();
                            break;
                        case 4:
                            xyz.aethersx2.android.f fVar3 = this.f3675b.f5173f0;
                            SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(fVar3.m());
                            for (int i9 = 1; i9 <= 2; i9++) {
                                String strS0 = xyz.aethersx2.android.b.s0(i9);
                                String strR0 = xyz.aethersx2.android.b.r0(defaultSharedPreferences2, i9);
                                fVar3.f5167a0.d(strS0, strR0);
                                if (!strR0.equals("None")) {
                                    String str2 = String.format("Pad%d/", Integer.valueOf(i9));
                                    String[] padBindNames = NativeLibrary.getPadBindNames(strR0);
                                    if (padBindNames != null) {
                                        for (String str3 : padBindNames) {
                                            fVar3.s0(defaultSharedPreferences2, str2 + str3);
                                        }
                                    }
                                    if (strR0.equals("DualShock2")) {
                                        fVar3.s0(defaultSharedPreferences2, str2 + "AxisScale");
                                    }
                                }
                            }
                            fVar3.u0();
                            Toast.makeText(fVar3.m(), R.string.game_properties_controller_bindings_copied, 1).show();
                            break;
                        default:
                            xyz.aethersx2.android.f fVar4 = this.f3675b.f5173f0;
                            SharedPreferences defaultSharedPreferences3 = PreferenceManager.getDefaultSharedPreferences(fVar4.m());
                            HotkeyInfo[] hotkeyInfoList = NativeLibrary.getHotkeyInfoList();
                            if (hotkeyInfoList != null) {
                                for (HotkeyInfo hotkeyInfo : hotkeyInfoList) {
                                    fVar4.s0(defaultSharedPreferences3, hotkeyInfo.getBindingConfigKey());
                                }
                                fVar4.u0();
                                Toast.makeText(fVar4.m(), R.string.game_properties_hotkey_bindings_copied, 1).show();
                            }
                            break;
                    }
                    return true;
                    return true;
                }
            };
            Preference preferenceS6 = r0().S("__COPY_HOTKEY_BINDINGS__");
            if (preferenceS6 != null) {
                preferenceS6.f1773i = eVar6;
            }
            GameListEntry gameListEntry = this.f5173f0.X;
            if (gameListEntry == null) {
                return;
            }
            String title = gameListEntry.getTitle();
            Preference preferenceS7 = r0().S("__GAME_PROPERTIES_TITLE__");
            if (preferenceS7 != null) {
                PreferenceHelpers.fillInformationPreferenceAndMakeCopyable(preferenceS7, title);
            }
            String serial = gameListEntry.getSerial();
            Preference preferenceS8 = r0().S("__GAME_PROPERTIES_SERIAL__");
            if (preferenceS8 != null) {
                PreferenceHelpers.fillInformationPreferenceAndMakeCopyable(preferenceS8, serial);
            }
            String str2 = String.format("%08X", Integer.valueOf(gameListEntry.getCRC()));
            Preference preferenceS9 = r0().S("__GAME_PROPERTIES_CRC__");
            if (preferenceS9 != null) {
                PreferenceHelpers.fillInformationPreferenceAndMakeCopyable(preferenceS9, str2);
            }
            String string = gameListEntry.getType().toString();
            Preference preferenceS10 = r0().S("__GAME_PROPERTIES_TYPE__");
            if (preferenceS10 != null) {
                PreferenceHelpers.fillInformationPreferenceAndMakeCopyable(preferenceS10, string);
            }
            String string2 = gameListEntry.getRegion().toString();
            Preference preferenceS11 = r0().S("__GAME_PROPERTIES_REGION__");
            if (preferenceS11 != null) {
                PreferenceHelpers.fillInformationPreferenceAndMakeCopyable(preferenceS11, string2);
            }
            String string3 = gameListEntry.getCompatibilityRating().toString();
            Preference preferenceS12 = r0().S("__GAME_PROPERTIES_COMPATIBILITY_RATING__");
            if (preferenceS12 != null) {
                PreferenceHelpers.fillInformationPreferenceAndMakeCopyable(preferenceS12, string3);
            }
            String path = gameListEntry.getPath();
            Preference preferenceS13 = r0().S("__GAME_PROPERTIES_PATH__");
            if (preferenceS13 != null) {
                PreferenceHelpers.fillInformationPreferenceAndMakeCopyable(preferenceS13, path);
            }
        }
    }

    public f(GameListEntry gameListEntry) {
        this.X = gameListEntry;
        s0 s0Var = new s0(NativeLibrary.getGameSettingsPath(gameListEntry.getCRC()));
        this.f5167a0 = s0Var;
        if (s0Var.f3693c) {
            Toast.makeText(m(), R.string.game_properties_failed_to_parse_ini, 1).show();
        }
    }

    public static void r0(f fVar, boolean z3) {
        NativeLibrary.setDefaultSettingsToIni(fVar.f5167a0.f3691a, z3);
        fVar.f5167a0.g();
        fVar.u0();
        Toast.makeText(fVar.m(), R.string.game_properties_preset_applied, 1).show();
    }

    @Override // androidx.fragment.app.n
    public View O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_controller_settings, viewGroup, false);
    }

    @Override // androidx.fragment.app.n
    public void X(View view, Bundle bundle) {
        this.Y = new d(this);
        ViewPager2 viewPager2 = (ViewPager2) view.findViewById(R.id.view_pager);
        this.Z = viewPager2;
        viewPager2.setAdapter(this.Y);
        new com.google.android.material.tabs.c((TabLayout) view.findViewById(R.id.tab_layout), this.Z, new com.google.android.material.tabs.c.b() { // from class: e3.o0
            @Override // com.google.android.material.tabs.c.b
            public final void a(TabLayout.f fVar, int i3) {
                int i4 = xyz.aethersx2.android.f.f5166c0;
                if (i3 == 0) {
                    fVar.a(R.string.game_properties_tab_summary);
                    return;
                }
                if (i3 == 1) {
                    fVar.a(R.string.game_properties_tab_system_settings);
                    return;
                }
                if (i3 == 2) {
                    fVar.a(R.string.game_properties_tab_graphics_settings);
                    return;
                }
                if (i3 == 3) {
                    fVar.a(R.string.game_properties_tab_memory_card_settings);
                } else if (i3 == 4) {
                    fVar.a(R.string.game_properties_tab_game_fixes);
                } else {
                    if (i3 != 5) {
                        return;
                    }
                    fVar.a(R.string.game_properties_tab_advanced_settings);
                }
            }
        }).a();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    public final boolean s0(SharedPreferences sharedPreferences, String str) {
        String next;
        if (sharedPreferences.contains(str)) {
            String strValueOf = null;
            try {
                try {
                    strValueOf = sharedPreferences.getString(str, null);
                } catch (ClassCastException unused) {
                    try {
                        try {
                            try {
                                strValueOf = String.valueOf(sharedPreferences.getFloat(str, 0.0f));
                            } catch (ClassCastException unused2) {
                                Set<String> stringSet = sharedPreferences.getStringSet(str, null);
                                if (stringSet != null) {
                                    if (stringSet.size() == 1) {
                                        next = stringSet.iterator().next();
                                        strValueOf = next;
                                    } else {
                                        Log.e("GameProperties", String.format("%s has %d values, cannot copy", str, Integer.valueOf(stringSet.size())));
                                    }
                                }
                            }
                        } catch (ClassCastException unused3) {
                        }
                    } catch (ClassCastException unused4) {
                        next = sharedPreferences.getBoolean(str, false) ? "true" : "false";
                        strValueOf = next;
                        if (strValueOf != null) {
                            this.f5167a0.d(str, strValueOf);
                            return true;
                        }
                        return false;
                    }
                }
            } catch (ClassCastException unused5) {
                strValueOf = String.valueOf(sharedPreferences.getInt(str, 0));
            }
            if (strValueOf != null) {
                this.f5167a0.d(str, strValueOf);
                return true;
            }
        }
        return false;
    }

    public final void t0(SharedPreferences sharedPreferences, int i3) {
        int next;
        XmlResourceParser xml = m().getResources().getXml(i3);
        do {
            try {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } catch (Exception e4) {
                e4.printStackTrace();
                return;
            }
        } while (next != 1);
        if (next != 2) {
            return;
        }
        int depth = xml.getDepth();
        while (true) {
            int next2 = xml.next();
            if ((next2 == 3 && xml.getDepth() <= depth) || next2 == 1) {
                return;
            }
            if (next2 == 2) {
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                for (int i4 = 0; i4 < attributeSetAsAttributeSet.getAttributeCount(); i4++) {
                    if (attributeSetAsAttributeSet.getAttributeName(i4).equals("key")) {
                        if (!attributeSetAsAttributeSet.getAttributeValue(i4).startsWith("__")) {
                            s0(sharedPreferences, attributeSetAsAttributeSet.getAttributeValue(i4));
                            break;
                        }
                        break;
                    }
                }
            }
        }
    }

    public void u0() {
        for (a aVar : this.f5168b0) {
            aVar.r0().V();
            aVar.Y.setPreferenceDataStore(aVar.f5170f0.f5167a0);
            aVar.Y.setOnDisplayPreferenceDialogListener(aVar);
            aVar.v0();
        }
    }
}

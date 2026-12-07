package xyz.aethersx2.android;

import android.os.Bundle;
import android.text.Html;
import android.text.method.ScrollingMovementMethod;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.fragment.app.n;
import androidx.fragment.app.q;
import androidx.preference.CheckBoxPreference;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import e3.k;
import e3.n0;
import java.util.ArrayList;
import xyz.aethersx2.android.NativeLibrary;
import xyz.aethersx2.android.RadioButtonPreference;
import xyz.aethersx2.android.SetupWizardActivity;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class SetupWizardActivity extends k {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ViewPager2 f5067t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public FragmentStateAdapter f5068u;

    public static class a extends f {
        public a() {
            super(R.layout.fragment_setup_wizard_faq);
        }

        @Override // xyz.aethersx2.android.SetupWizardActivity.f, androidx.fragment.app.n
        public View O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            View viewInflate = layoutInflater.inflate(this.X, viewGroup);
            String packageFileToString = NativeLibrary.readPackageFileToString(m(), "faq.html");
            if (packageFileToString == null) {
                return viewInflate;
            }
            TypedValue.applyDimension(1, 10.0f, z().getDisplayMetrics());
            TextView textView = (TextView) viewInflate.findViewById(R.id.text);
            textView.setText(Html.fromHtml(packageFileToString, 0));
            textView.setMovementMethod(new ScrollingMovementMethod());
            textView.setVerticalScrollBarEnabled(true);
            textView.setScroller(new Scroller(m()));
            return viewInflate;
        }
    }

    public static class b extends f {
        public b() {
            super(R.layout.fragment_setup_wizard_game_directories);
        }

        @Override // xyz.aethersx2.android.SetupWizardActivity.f, androidx.fragment.app.n
        public View O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            View viewInflate = layoutInflater.inflate(this.X, viewGroup);
            n0 n0Var = new n0();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(l());
            aVar.g(R.id.fragment_view, n0Var);
            aVar.d();
            return viewInflate;
        }
    }

    public static class c extends f {
        public c() {
            super(R.layout.fragment_setup_wizard_bios);
        }

        @Override // xyz.aethersx2.android.SetupWizardActivity.f, androidx.fragment.app.n
        public View O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            View viewInflate = layoutInflater.inflate(this.X, viewGroup);
            i.b bVar = new i.b();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(l());
            aVar.g(R.id.fragment_view, bVar);
            aVar.d();
            return viewInflate;
        }
    }

    public class d extends FragmentStateAdapter {
        public d(SetupWizardActivity setupWizardActivity, q qVar) {
            super(qVar.o(), qVar.f80f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public int c() {
            return 6;
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        public n p(int i3) {
            if (i3 == 0) {
                return new f(R.layout.fragment_setup_wizard_welcome);
            }
            if (i3 == 1) {
                return new a();
            }
            if (i3 == 2) {
                return new e();
            }
            if (i3 == 3) {
                return new c();
            }
            if (i3 != 4) {
                return i3 != 5 ? new n() : new f(R.layout.fragment_setup_wizard_done);
            }
            return new b();
        }
    }

    public static class e extends f {

        public static class a extends androidx.preference.b {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            public ArrayList<RadioButtonPreference> f5069f0 = new ArrayList<>();

            @Override // androidx.preference.b
            public void s0(Bundle bundle, String str) {
                t0(this.Y.createPreferenceScreen(m()));
                String string = this.Y.getSharedPreferences().getString("UI/PerformancePreset", "safe");
                w0(D(R.string.setup_wizard_unsafe_defaults), D(R.string.setup_wizard_unsafe_defaults_summary), false, string.equals("safe"));
                w0(D(R.string.setup_wizard_safe_defaults), D(R.string.setup_wizard_safe_defaults_summary), true, string.equals("unsafe"));
                CheckBoxPreference checkBoxPreference = new CheckBoxPreference(m(), null);
                checkBoxPreference.N(checkBoxPreference.f1768d.getString(R.string.settings_expand_to_cutout_area));
                checkBoxPreference.J("UI/ExpandToCutout");
                checkBoxPreference.L(checkBoxPreference.f1768d.getString(R.string.settings_summary_expand_to_cutout_area));
                checkBoxPreference.f1788x = Boolean.FALSE;
                checkBoxPreference.I(false);
                r0().R(checkBoxPreference);
                v0(R.string.settings_emulation_screen_orientation, "UI/EmulationActivityOrientation", "unspecified", R.array.emulation_activity_orientation_entries, R.array.emulation_activity_orientation_values);
                v0(R.string.settings_aspect_ratio, "EmuCore/GS/AspectRatio", "4:3", R.array.gs_aspect_ratio_entries, R.array.gs_aspect_ratio_values);
                v0(R.string.settings_ui_language, "UI/Language", "none", R.array.settings_language_entries, R.array.settings_language_values);
                v0(R.string.settings_theme, "UI/Theme", "follow_system", R.array.theme_entries, R.array.theme_values);
            }

            public final void v0(int i3, String str, String str2, int i4, int i5) {
                ListPreference listPreference = new ListPreference(m(), null);
                listPreference.N(listPreference.f1768d.getString(i3));
                listPreference.J(str);
                listPreference.X = listPreference.f1768d.getResources().getTextArray(i4);
                listPreference.Y = listPreference.f1768d.getResources().getTextArray(i5);
                listPreference.f1788x = str2;
                listPreference.P = ListPreference.b.b();
                listPreference.o();
                listPreference.I(false);
                r0().R(listPreference);
            }

            public final void w0(String str, String str2, final boolean z3, boolean z4) {
                RadioButtonPreference radioButtonPreference = new RadioButtonPreference(m(), null);
                radioButtonPreference.N(str);
                radioButtonPreference.L(str2);
                radioButtonPreference.I(false);
                radioButtonPreference.R(z4);
                radioButtonPreference.f1773i = new Preference.e() { // from class: e3.g1
                    @Override // androidx.preference.Preference.e
                    public final boolean b(Preference preference) {
                        SetupWizardActivity.e.a aVar = this.f3609a;
                        boolean z5 = z3;
                        for (RadioButtonPreference radioButtonPreference2 : aVar.f5069f0) {
                            if (radioButtonPreference2 != preference) {
                                radioButtonPreference2.R(false);
                            }
                        }
                        NativeLibrary.setDefaultSettings(z5);
                        return true;
                    }
                };
                r0().R(radioButtonPreference);
                this.f5069f0.add(radioButtonPreference);
            }
        }

        public e() {
            super(R.layout.fragment_setup_wizard_settings);
        }

        @Override // xyz.aethersx2.android.SetupWizardActivity.f, androidx.fragment.app.n
        public View O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            View viewInflate = layoutInflater.inflate(this.X, viewGroup);
            a aVar = new a();
            androidx.fragment.app.a aVar2 = new androidx.fragment.app.a(l());
            aVar2.g(R.id.fragment_view, aVar);
            aVar2.d();
            return viewInflate;
        }
    }

    public static class f extends n {
        public int X;

        public f(int i3) {
            this.X = i3;
        }

        @Override // androidx.fragment.app.n
        public View O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            return layoutInflater.inflate(this.X, viewGroup);
        }
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, y.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(null);
        setContentView(R.layout.activity_setup_wizard);
        this.f5067t = (ViewPager2) findViewById(R.id.view_pager);
        this.f5068u = new d(this, this);
        final int i3 = 0;
        this.f5067t.setUserInputEnabled(false);
        this.f5067t.setAdapter(this.f5068u);
        findViewById(R.id.back).setOnClickListener(new View.OnClickListener(this) { // from class: e3.f1

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ SetupWizardActivity f3604e;

            {
                this.f3604e = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        SetupWizardActivity setupWizardActivity = this.f3604e;
                        ViewPager2 viewPager2 = setupWizardActivity.f5067t;
                        viewPager2.setCurrentItem(viewPager2.getCurrentItem() - 1);
                        setupWizardActivity.u();
                        break;
                    default:
                        SetupWizardActivity setupWizardActivity2 = this.f3604e;
                        if (setupWizardActivity2.f5067t.getCurrentItem() != 5) {
                            ViewPager2 viewPager3 = setupWizardActivity2.f5067t;
                            viewPager3.setCurrentItem(viewPager3.getCurrentItem() + 1);
                            setupWizardActivity2.u();
                        } else {
                            setupWizardActivity2.finish();
                        }
                        break;
                }
            }
        });
        final int i4 = 1;
        findViewById(R.id.next).setOnClickListener(new View.OnClickListener(this) { // from class: e3.f1

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ SetupWizardActivity f3604e;

            {
                this.f3604e = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i4) {
                    case 0:
                        SetupWizardActivity setupWizardActivity = this.f3604e;
                        ViewPager2 viewPager2 = setupWizardActivity.f5067t;
                        viewPager2.setCurrentItem(viewPager2.getCurrentItem() - 1);
                        setupWizardActivity.u();
                        break;
                    default:
                        SetupWizardActivity setupWizardActivity2 = this.f3604e;
                        if (setupWizardActivity2.f5067t.getCurrentItem() != 5) {
                            ViewPager2 viewPager3 = setupWizardActivity2.f5067t;
                            viewPager3.setCurrentItem(viewPager3.getCurrentItem() + 1);
                            setupWizardActivity2.u();
                        } else {
                            setupWizardActivity2.finish();
                        }
                        break;
                }
            }
        });
        u();
    }

    public final void u() {
        int currentItem = this.f5067t.getCurrentItem();
        ((ProgressBar) findViewById(R.id.progress)).setProgress(currentItem);
        findViewById(R.id.back).setEnabled(currentItem > 0);
        ((Button) findViewById(R.id.next)).setText(currentItem == 5 ? R.string.setup_wizard_finish : R.string.setup_wizard_next);
    }
}

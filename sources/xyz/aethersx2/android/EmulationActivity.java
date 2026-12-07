package xyz.aethersx2.android;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.hardware.input.InputManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import androidx.fragment.app.b0;
import androidx.fragment.app.i0;
import androidx.fragment.app.l;
import androidx.fragment.app.n;
import androidx.preference.Preference;
import androidx.preference.PreferenceManager;
import e3.e0;
import e3.g0;
import e3.k;
import e3.l0;
import e3.r0;
import e3.z;
import java.util.List;
import java.util.Objects;
import xyz.aethersx2.android.EmulationActivity;
import xyz.aethersx2.android.MemoryCardInfo;
import xyz.aethersx2.android.NativeLibrary;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class EmulationActivity extends k implements SurfaceHolder.Callback, SensorEventListener {
    public static final /* synthetic */ int D = 0;
    public j B;
    public InputManager.InputDeviceListener C;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public SharedPreferences f4980t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public i0 f4982v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public EmulationSurfaceView f4983w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public SensorManager f4984x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Display f4985y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public a f4986z;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4981u = false;
    public boolean A = false;

    public static class a extends l {

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public EmulationActivity f4987n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public f3.a f4988o0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public boolean f4989p0 = false;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public boolean f4990q0 = false;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        public l0 f4991r0 = null;

        public a(EmulationActivity emulationActivity) {
            this.f4987n0 = emulationActivity;
        }

        @Override // androidx.fragment.app.l, androidx.fragment.app.n
        public void N(Bundle bundle) {
            super.N(bundle);
            if (b0.N(2)) {
                Log.d("FragmentManager", "Setting style and theme for DialogFragment " + this + " to 2, " + R.style.EmulationActivityOverlay);
            }
            this.f1382b0 = 2;
            this.f1383c0 = android.R.style.Theme.Panel;
            this.f1383c0 = R.style.EmulationActivityOverlay;
        }

        @Override // androidx.fragment.app.n
        public View O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            View viewInflate = layoutInflater.inflate(R.layout.fragment_emulation_activity_overlay, (ViewGroup) null, false);
            int i3 = R.id.button_container;
            LinearLayout linearLayout = (LinearLayout) u0.a.b(viewInflate, R.id.button_container);
            if (linearLayout != null) {
                i3 = R.id.close;
                ImageButton imageButton = (ImageButton) u0.a.b(viewInflate, R.id.close);
                if (imageButton != null) {
                    i3 = R.id.content;
                    FrameLayout frameLayout = (FrameLayout) u0.a.b(viewInflate, R.id.content);
                    if (frameLayout != null) {
                        i3 = R.id.controller_settings;
                        ImageButton imageButton2 = (ImageButton) u0.a.b(viewInflate, R.id.controller_settings);
                        if (imageButton2 != null) {
                            i3 = R.id.cover_image;
                            ImageView imageView = (ImageView) u0.a.b(viewInflate, R.id.cover_image);
                            if (imageView != null) {
                                i3 = R.id.game_properties;
                                ImageButton imageButton3 = (ImageButton) u0.a.b(viewInflate, R.id.game_properties);
                                if (imageButton3 != null) {
                                    i3 = R.id.menu;
                                    ImageButton imageButton4 = (ImageButton) u0.a.b(viewInflate, R.id.menu);
                                    if (imageButton4 != null) {
                                        i3 = R.id.settings;
                                        ImageButton imageButton5 = (ImageButton) u0.a.b(viewInflate, R.id.settings);
                                        if (imageButton5 != null) {
                                            i3 = R.id.subtitle;
                                            TextView textView = (TextView) u0.a.b(viewInflate, R.id.subtitle);
                                            if (textView != null) {
                                                i3 = R.id.title;
                                                TextView textView2 = (TextView) u0.a.b(viewInflate, R.id.title);
                                                if (textView2 != null) {
                                                    LinearLayout linearLayout2 = (LinearLayout) viewInflate;
                                                    this.f4988o0 = new f3.a(linearLayout2, linearLayout, imageButton, frameLayout, imageButton2, imageView, imageButton3, imageButton4, imageButton5, textView, textView2);
                                                    return linearLayout2;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
        }

        @Override // androidx.fragment.app.n
        public void X(View view, Bundle bundle) throws Throwable {
            final int i3 = 1;
            final int i4 = 0;
            x0(1, false);
            this.f4988o0.f3781d.setOnClickListener(new View.OnClickListener(this, i4) { // from class: e3.f0

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f3601d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ EmulationActivity.a f3602e;

                {
                    this.f3601d = i4;
                    if (i4 == 1 || i4 == 2 || i4 != 3) {
                    }
                    this.f3602e = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    switch (this.f3601d) {
                        case 0:
                            this.f3602e.v0(true);
                            break;
                        case 1:
                            this.f3602e.x0(1, true);
                            break;
                        case 2:
                            this.f3602e.x0(4, true);
                            break;
                        case 3:
                            this.f3602e.x0(3, true);
                            break;
                        case 4:
                            this.f3602e.x0(2, true);
                            break;
                        default:
                            this.f3602e.v0(true);
                            break;
                    }
                }
            });
            this.f4988o0.f3783f.setOnClickListener(new View.OnClickListener(this, i3) { // from class: e3.f0

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f3601d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ EmulationActivity.a f3602e;

                {
                    this.f3601d = i3;
                    if (i3 == 1 || i3 == 2 || i3 != 3) {
                    }
                    this.f3602e = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    switch (this.f3601d) {
                        case 0:
                            this.f3602e.v0(true);
                            break;
                        case 1:
                            this.f3602e.x0(1, true);
                            break;
                        case 2:
                            this.f3602e.x0(4, true);
                            break;
                        case 3:
                            this.f3602e.x0(3, true);
                            break;
                        case 4:
                            this.f3602e.x0(2, true);
                            break;
                        default:
                            this.f3602e.v0(true);
                            break;
                    }
                }
            });
            final int i5 = 2;
            this.f4988o0.f3780c.setOnClickListener(new View.OnClickListener(this, i5) { // from class: e3.f0

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f3601d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ EmulationActivity.a f3602e;

                {
                    this.f3601d = i5;
                    if (i5 == 1 || i5 == 2 || i5 != 3) {
                    }
                    this.f3602e = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    switch (this.f3601d) {
                        case 0:
                            this.f3602e.v0(true);
                            break;
                        case 1:
                            this.f3602e.x0(1, true);
                            break;
                        case 2:
                            this.f3602e.x0(4, true);
                            break;
                        case 3:
                            this.f3602e.x0(3, true);
                            break;
                        case 4:
                            this.f3602e.x0(2, true);
                            break;
                        default:
                            this.f3602e.v0(true);
                            break;
                    }
                }
            });
            final int i6 = 3;
            this.f4988o0.f3784g.setOnClickListener(new View.OnClickListener(this, i6) { // from class: e3.f0

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f3601d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ EmulationActivity.a f3602e;

                {
                    this.f3601d = i6;
                    if (i6 == 1 || i6 == 2 || i6 != 3) {
                    }
                    this.f3602e = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    switch (this.f3601d) {
                        case 0:
                            this.f3602e.v0(true);
                            break;
                        case 1:
                            this.f3602e.x0(1, true);
                            break;
                        case 2:
                            this.f3602e.x0(4, true);
                            break;
                        case 3:
                            this.f3602e.x0(3, true);
                            break;
                        case 4:
                            this.f3602e.x0(2, true);
                            break;
                        default:
                            this.f3602e.v0(true);
                            break;
                    }
                }
            });
            final int i7 = 4;
            this.f4988o0.f3782e.setOnClickListener(new View.OnClickListener(this, i7) { // from class: e3.f0

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f3601d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ EmulationActivity.a f3602e;

                {
                    this.f3601d = i7;
                    if (i7 == 1 || i7 == 2 || i7 != 3) {
                    }
                    this.f3602e = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    switch (this.f3601d) {
                        case 0:
                            this.f3602e.v0(true);
                            break;
                        case 1:
                            this.f3602e.x0(1, true);
                            break;
                        case 2:
                            this.f3602e.x0(4, true);
                            break;
                        case 3:
                            this.f3602e.x0(3, true);
                            break;
                        case 4:
                            this.f3602e.x0(2, true);
                            break;
                        default:
                            this.f3602e.v0(true);
                            break;
                    }
                }
            });
            final int i8 = 5;
            this.f4988o0.f3779b.setOnClickListener(new View.OnClickListener(this, i8) { // from class: e3.f0

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f3601d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ EmulationActivity.a f3602e;

                {
                    this.f3601d = i8;
                    if (i8 == 1 || i8 == 2 || i8 != 3) {
                    }
                    this.f3602e = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    switch (this.f3601d) {
                        case 0:
                            this.f3602e.v0(true);
                            break;
                        case 1:
                            this.f3602e.x0(1, true);
                            break;
                        case 2:
                            this.f3602e.x0(4, true);
                            break;
                        case 3:
                            this.f3602e.x0(3, true);
                            break;
                        case 4:
                            this.f3602e.x0(2, true);
                            break;
                        default:
                            this.f3602e.v0(true);
                            break;
                    }
                }
            });
            y0();
        }

        @Override // androidx.fragment.app.l, android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            w0(true);
        }

        public void v0(boolean z3) {
            r0(false, false);
            w0(z3);
        }

        public final void w0(boolean z3) {
            if (this.f4989p0) {
                EmulationActivity emulationActivity = this.f4987n0;
                int i3 = EmulationActivity.D;
                Objects.requireNonNull(emulationActivity);
                if (NativeLibrary.hasEmulationThread()) {
                    if (NativeLibrary.hasValidRenderSurface()) {
                        NativeLibrary.applySettings();
                        emulationActivity.E();
                        emulationActivity.D();
                        emulationActivity.C();
                        emulationActivity.B();
                    } else {
                        emulationActivity.f4981u = true;
                    }
                }
            }
            if (this.f4990q0) {
                EmulationActivity emulationActivity2 = this.f4987n0;
                int i4 = EmulationActivity.D;
                Objects.requireNonNull(emulationActivity2);
                if (NativeLibrary.hasEmulationThread()) {
                    NativeLibrary.reloadGameSettings();
                    if (!NativeLibrary.hasValidRenderSurface()) {
                        emulationActivity2.f4981u = true;
                    }
                }
            }
            if (z3) {
                EmulationActivity emulationActivity3 = this.f4987n0;
                int i5 = EmulationActivity.D;
                emulationActivity3.y();
            } else {
                EmulationActivity emulationActivity4 = this.f4987n0;
                int i6 = EmulationActivity.D;
                emulationActivity4.v();
            }
            this.f4987n0.f4986z = null;
        }

        public final void x0(int i3, boolean z3) {
            n nVar;
            int iA = p.g.a(i3);
            int i4 = 0;
            int i5 = 1;
            if (iA == 1) {
                l0 l0Var = this.f4991r0;
                GameListEntry gameListEntry = l0Var != null ? NativeLibrary.getGameListEntry(l0Var.f3643a) : null;
                if (gameListEntry != null) {
                    f fVar = new f(gameListEntry);
                    this.f4990q0 = true;
                    nVar = fVar;
                } else {
                    nVar = new n();
                }
            } else if (iA == 2) {
                i iVar = new i();
                this.f4989p0 = true;
                nVar = iVar;
            } else if (iA != 3) {
                nVar = new b(this, this.f4987n0);
            } else {
                xyz.aethersx2.android.b bVar = new xyz.aethersx2.android.b();
                j jVar = this.f4987n0.B;
                g0 g0Var = new g0(this, i4);
                g0 g0Var2 = new g0(this, i5);
                bVar.f5127a0 = jVar;
                bVar.Z = g0Var;
                bVar.f5128b0 = g0Var2;
                this.f4989p0 = true;
                nVar = bVar;
            }
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(l());
            if (z3) {
                aVar.f1354b = android.R.anim.fade_in;
                aVar.f1355c = android.R.anim.fade_out;
                aVar.f1356d = 0;
                aVar.f1357e = 0;
            }
            aVar.g(R.id.content, nVar);
            aVar.d();
        }

        public void y0() throws Throwable {
            f3.a aVar;
            Uri uri;
            String str;
            l0 gameInfo = NativeLibrary.getGameInfo();
            l0 l0Var = this.f4991r0;
            if ((l0Var == null || l0Var != gameInfo) && (aVar = this.f4988o0) != null) {
                this.f4991r0 = gameInfo;
                aVar.f3781d.setImageDrawable(m().getDrawable(R.drawable.ic_media_cdrom_case));
                String str2 = null;
                if (gameInfo == null) {
                    this.f4988o0.f3786i.setText((CharSequence) null);
                    this.f4988o0.f3785h.setText((CharSequence) null);
                    return;
                }
                String str3 = gameInfo.f3646d;
                if (str3 != null) {
                    new r0(this.f4988o0.f3781d).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, str3);
                }
                String str4 = gameInfo.f3643a;
                if (str4 != null) {
                    try {
                        uri = Uri.parse(str4);
                    } catch (Exception unused) {
                        str4 = null;
                    }
                } else {
                    uri = null;
                }
                if (uri != null) {
                    String documentNameFromUri = FileHelper.getDocumentNameFromUri(this.f4987n0, uri);
                    if (documentNameFromUri != null) {
                        str4 = documentNameFromUri;
                    } else {
                        String lastPathSegment = uri.getLastPathSegment();
                        if (lastPathSegment != null) {
                            str4 = lastPathSegment;
                        }
                    }
                }
                this.f4988o0.f3786i.setText(gameInfo.f3645c);
                TextView textView = this.f4988o0.f3785h;
                if (gameInfo.f3645c != null && (str = gameInfo.f3644b) != null) {
                    str2 = String.format("%s (%s / %08X)", str4, str, Integer.valueOf(gameInfo.f3647e));
                }
                textView.setText(str2);
            }
        }
    }

    public static class b extends androidx.preference.b {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public a f4992f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public EmulationActivity f4993g0;

        public b(a aVar, EmulationActivity emulationActivity) {
            this.f4992f0 = aVar;
            this.f4993g0 = emulationActivity;
        }

        @Override // androidx.preference.b
        public void s0(Bundle bundle, String str) {
            t0(this.Y.createPreferenceScreen(m()));
            l0 gameInfo = NativeLibrary.getGameInfo();
            final int i3 = 0;
            boolean zB = gameInfo != null ? gameInfo.b() : false;
            v0(R.string.emulation_menu_load_state, R.drawable.ic_baseline_open_in_browser_24, zB, new Preference.e(this, i3) { // from class: e3.h0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f3614a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ EmulationActivity.b f3615b;

                /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
                {
                    this.f3614a = i3;
                    switch (i3) {
                    }
                    this.f3615b = this;
                }

                @Override // androidx.preference.Preference.e
                public final boolean b(Preference preference) {
                    int i4 = 0;
                    int i5 = 1;
                    switch (this.f3614a) {
                        case 0:
                            EmulationActivity.b bVar = this.f3615b;
                            EmulationActivity.u(bVar.f4993g0, false);
                            bVar.f4992f0.v0(false);
                            break;
                        case 1:
                            EmulationActivity.b bVar2 = this.f3615b;
                            EmulationActivity.u(bVar2.f4993g0, true);
                            bVar2.f4992f0.v0(false);
                            break;
                        case 2:
                            EmulationActivity.b bVar3 = this.f3615b;
                            Objects.requireNonNull(bVar3);
                            NativeLibrary.toggleLimiterMode(3);
                            bVar3.f4992f0.v0(true);
                            break;
                        case 3:
                            EmulationActivity.b bVar4 = this.f3615b;
                            Objects.requireNonNull(bVar4);
                            NativeLibrary.toggleSoftwareRenderer();
                            bVar4.f4992f0.v0(true);
                            break;
                        case 4:
                            EmulationActivity.b bVar5 = this.f3615b;
                            bVar5.f4992f0.v0(false);
                            NativeLibrary.stopEmulationThread();
                            bVar5.f4993g0.finish();
                            break;
                        case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                            EmulationActivity.b bVar6 = this.f3615b;
                            bVar6.f4992f0.v0(false);
                            EmulationActivity emulationActivity = bVar6.f4993g0;
                            if (!emulationActivity.f4980t.getBoolean("UI/DisplayPatchCodeWarning", true)) {
                                emulationActivity.z();
                            } else {
                                androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(emulationActivity);
                                aVar.b(R.string.emulation_activity_patch_code_warning);
                                aVar.e(R.string.main_activity_yes, new a0(emulationActivity, i4));
                                aVar.c(R.string.main_activity_no, new a0(emulationActivity, i5));
                                aVar.d(R.string.emulation_activity_patch_code_warning_dont_ask_again, new a0(emulationActivity, 2));
                                aVar.a().show();
                            }
                            break;
                        case 6:
                            EmulationActivity.b bVar7 = this.f3615b;
                            bVar7.f4992f0.v0(true);
                            EmulationActivity emulationActivity2 = bVar7.f4993g0;
                            Objects.requireNonNull(emulationActivity2);
                            Intent intent = new Intent("android.intent.action.GET_CONTENT");
                            intent.setType("*/*");
                            intent.addCategory("android.intent.category.OPENABLE");
                            emulationActivity2.startActivityForResult(Intent.createChooser(intent, "Choose Disc Image"), 1);
                            break;
                        default:
                            EmulationActivity.b bVar8 = this.f3615b;
                            Objects.requireNonNull(bVar8);
                            NativeLibrary.resetVM();
                            bVar8.f4992f0.v0(true);
                            break;
                    }
                    return true;
                }
            });
            final int i4 = 1;
            v0(R.string.emulation_menu_save_state, R.drawable.ic_baseline_save_24, zB, new Preference.e(this, i4) { // from class: e3.h0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f3614a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ EmulationActivity.b f3615b;

                /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
                {
                    this.f3614a = i4;
                    switch (i4) {
                    }
                    this.f3615b = this;
                }

                @Override // androidx.preference.Preference.e
                public final boolean b(Preference preference) {
                    int i5 = 0;
                    int i6 = 1;
                    switch (this.f3614a) {
                        case 0:
                            EmulationActivity.b bVar = this.f3615b;
                            EmulationActivity.u(bVar.f4993g0, false);
                            bVar.f4992f0.v0(false);
                            break;
                        case 1:
                            EmulationActivity.b bVar2 = this.f3615b;
                            EmulationActivity.u(bVar2.f4993g0, true);
                            bVar2.f4992f0.v0(false);
                            break;
                        case 2:
                            EmulationActivity.b bVar3 = this.f3615b;
                            Objects.requireNonNull(bVar3);
                            NativeLibrary.toggleLimiterMode(3);
                            bVar3.f4992f0.v0(true);
                            break;
                        case 3:
                            EmulationActivity.b bVar4 = this.f3615b;
                            Objects.requireNonNull(bVar4);
                            NativeLibrary.toggleSoftwareRenderer();
                            bVar4.f4992f0.v0(true);
                            break;
                        case 4:
                            EmulationActivity.b bVar5 = this.f3615b;
                            bVar5.f4992f0.v0(false);
                            NativeLibrary.stopEmulationThread();
                            bVar5.f4993g0.finish();
                            break;
                        case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                            EmulationActivity.b bVar6 = this.f3615b;
                            bVar6.f4992f0.v0(false);
                            EmulationActivity emulationActivity = bVar6.f4993g0;
                            if (!emulationActivity.f4980t.getBoolean("UI/DisplayPatchCodeWarning", true)) {
                                emulationActivity.z();
                            } else {
                                androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(emulationActivity);
                                aVar.b(R.string.emulation_activity_patch_code_warning);
                                aVar.e(R.string.main_activity_yes, new a0(emulationActivity, i5));
                                aVar.c(R.string.main_activity_no, new a0(emulationActivity, i6));
                                aVar.d(R.string.emulation_activity_patch_code_warning_dont_ask_again, new a0(emulationActivity, 2));
                                aVar.a().show();
                            }
                            break;
                        case 6:
                            EmulationActivity.b bVar7 = this.f3615b;
                            bVar7.f4992f0.v0(true);
                            EmulationActivity emulationActivity2 = bVar7.f4993g0;
                            Objects.requireNonNull(emulationActivity2);
                            Intent intent = new Intent("android.intent.action.GET_CONTENT");
                            intent.setType("*/*");
                            intent.addCategory("android.intent.category.OPENABLE");
                            emulationActivity2.startActivityForResult(Intent.createChooser(intent, "Choose Disc Image"), 1);
                            break;
                        default:
                            EmulationActivity.b bVar8 = this.f3615b;
                            Objects.requireNonNull(bVar8);
                            NativeLibrary.resetVM();
                            bVar8.f4992f0.v0(true);
                            break;
                    }
                    return true;
                }
            });
            final int i5 = 2;
            v0(R.string.emulation_menu_toggle_frame_limiter, R.drawable.ic_baseline_speed_24, true, new Preference.e(this, i5) { // from class: e3.h0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f3614a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ EmulationActivity.b f3615b;

                /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
                {
                    this.f3614a = i5;
                    switch (i5) {
                    }
                    this.f3615b = this;
                }

                @Override // androidx.preference.Preference.e
                public final boolean b(Preference preference) {
                    int i6 = 0;
                    int i7 = 1;
                    switch (this.f3614a) {
                        case 0:
                            EmulationActivity.b bVar = this.f3615b;
                            EmulationActivity.u(bVar.f4993g0, false);
                            bVar.f4992f0.v0(false);
                            break;
                        case 1:
                            EmulationActivity.b bVar2 = this.f3615b;
                            EmulationActivity.u(bVar2.f4993g0, true);
                            bVar2.f4992f0.v0(false);
                            break;
                        case 2:
                            EmulationActivity.b bVar3 = this.f3615b;
                            Objects.requireNonNull(bVar3);
                            NativeLibrary.toggleLimiterMode(3);
                            bVar3.f4992f0.v0(true);
                            break;
                        case 3:
                            EmulationActivity.b bVar4 = this.f3615b;
                            Objects.requireNonNull(bVar4);
                            NativeLibrary.toggleSoftwareRenderer();
                            bVar4.f4992f0.v0(true);
                            break;
                        case 4:
                            EmulationActivity.b bVar5 = this.f3615b;
                            bVar5.f4992f0.v0(false);
                            NativeLibrary.stopEmulationThread();
                            bVar5.f4993g0.finish();
                            break;
                        case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                            EmulationActivity.b bVar6 = this.f3615b;
                            bVar6.f4992f0.v0(false);
                            EmulationActivity emulationActivity = bVar6.f4993g0;
                            if (!emulationActivity.f4980t.getBoolean("UI/DisplayPatchCodeWarning", true)) {
                                emulationActivity.z();
                            } else {
                                androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(emulationActivity);
                                aVar.b(R.string.emulation_activity_patch_code_warning);
                                aVar.e(R.string.main_activity_yes, new a0(emulationActivity, i6));
                                aVar.c(R.string.main_activity_no, new a0(emulationActivity, i7));
                                aVar.d(R.string.emulation_activity_patch_code_warning_dont_ask_again, new a0(emulationActivity, 2));
                                aVar.a().show();
                            }
                            break;
                        case 6:
                            EmulationActivity.b bVar7 = this.f3615b;
                            bVar7.f4992f0.v0(true);
                            EmulationActivity emulationActivity2 = bVar7.f4993g0;
                            Objects.requireNonNull(emulationActivity2);
                            Intent intent = new Intent("android.intent.action.GET_CONTENT");
                            intent.setType("*/*");
                            intent.addCategory("android.intent.category.OPENABLE");
                            emulationActivity2.startActivityForResult(Intent.createChooser(intent, "Choose Disc Image"), 1);
                            break;
                        default:
                            EmulationActivity.b bVar8 = this.f3615b;
                            Objects.requireNonNull(bVar8);
                            NativeLibrary.resetVM();
                            bVar8.f4992f0.v0(true);
                            break;
                    }
                    return true;
                }
            });
            final int i6 = 3;
            v0(R.string.emulation_menu_toggle_software_renderer, R.drawable.ic_baseline_format_paint_24, true, new Preference.e(this, i6) { // from class: e3.h0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f3614a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ EmulationActivity.b f3615b;

                /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
                {
                    this.f3614a = i6;
                    switch (i6) {
                    }
                    this.f3615b = this;
                }

                @Override // androidx.preference.Preference.e
                public final boolean b(Preference preference) {
                    int i7 = 0;
                    int i8 = 1;
                    switch (this.f3614a) {
                        case 0:
                            EmulationActivity.b bVar = this.f3615b;
                            EmulationActivity.u(bVar.f4993g0, false);
                            bVar.f4992f0.v0(false);
                            break;
                        case 1:
                            EmulationActivity.b bVar2 = this.f3615b;
                            EmulationActivity.u(bVar2.f4993g0, true);
                            bVar2.f4992f0.v0(false);
                            break;
                        case 2:
                            EmulationActivity.b bVar3 = this.f3615b;
                            Objects.requireNonNull(bVar3);
                            NativeLibrary.toggleLimiterMode(3);
                            bVar3.f4992f0.v0(true);
                            break;
                        case 3:
                            EmulationActivity.b bVar4 = this.f3615b;
                            Objects.requireNonNull(bVar4);
                            NativeLibrary.toggleSoftwareRenderer();
                            bVar4.f4992f0.v0(true);
                            break;
                        case 4:
                            EmulationActivity.b bVar5 = this.f3615b;
                            bVar5.f4992f0.v0(false);
                            NativeLibrary.stopEmulationThread();
                            bVar5.f4993g0.finish();
                            break;
                        case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                            EmulationActivity.b bVar6 = this.f3615b;
                            bVar6.f4992f0.v0(false);
                            EmulationActivity emulationActivity = bVar6.f4993g0;
                            if (!emulationActivity.f4980t.getBoolean("UI/DisplayPatchCodeWarning", true)) {
                                emulationActivity.z();
                            } else {
                                androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(emulationActivity);
                                aVar.b(R.string.emulation_activity_patch_code_warning);
                                aVar.e(R.string.main_activity_yes, new a0(emulationActivity, i7));
                                aVar.c(R.string.main_activity_no, new a0(emulationActivity, i8));
                                aVar.d(R.string.emulation_activity_patch_code_warning_dont_ask_again, new a0(emulationActivity, 2));
                                aVar.a().show();
                            }
                            break;
                        case 6:
                            EmulationActivity.b bVar7 = this.f3615b;
                            bVar7.f4992f0.v0(true);
                            EmulationActivity emulationActivity2 = bVar7.f4993g0;
                            Objects.requireNonNull(emulationActivity2);
                            Intent intent = new Intent("android.intent.action.GET_CONTENT");
                            intent.setType("*/*");
                            intent.addCategory("android.intent.category.OPENABLE");
                            emulationActivity2.startActivityForResult(Intent.createChooser(intent, "Choose Disc Image"), 1);
                            break;
                        default:
                            EmulationActivity.b bVar8 = this.f3615b;
                            Objects.requireNonNull(bVar8);
                            NativeLibrary.resetVM();
                            bVar8.f4992f0.v0(true);
                            break;
                    }
                    return true;
                }
            });
            final int i7 = 4;
            v0(R.string.emulation_menu_exit_game, R.drawable.ic_baseline_exit_to_app_24, true, new Preference.e(this, i7) { // from class: e3.h0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f3614a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ EmulationActivity.b f3615b;

                /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
                {
                    this.f3614a = i7;
                    switch (i7) {
                    }
                    this.f3615b = this;
                }

                @Override // androidx.preference.Preference.e
                public final boolean b(Preference preference) {
                    int i8 = 0;
                    int i9 = 1;
                    switch (this.f3614a) {
                        case 0:
                            EmulationActivity.b bVar = this.f3615b;
                            EmulationActivity.u(bVar.f4993g0, false);
                            bVar.f4992f0.v0(false);
                            break;
                        case 1:
                            EmulationActivity.b bVar2 = this.f3615b;
                            EmulationActivity.u(bVar2.f4993g0, true);
                            bVar2.f4992f0.v0(false);
                            break;
                        case 2:
                            EmulationActivity.b bVar3 = this.f3615b;
                            Objects.requireNonNull(bVar3);
                            NativeLibrary.toggleLimiterMode(3);
                            bVar3.f4992f0.v0(true);
                            break;
                        case 3:
                            EmulationActivity.b bVar4 = this.f3615b;
                            Objects.requireNonNull(bVar4);
                            NativeLibrary.toggleSoftwareRenderer();
                            bVar4.f4992f0.v0(true);
                            break;
                        case 4:
                            EmulationActivity.b bVar5 = this.f3615b;
                            bVar5.f4992f0.v0(false);
                            NativeLibrary.stopEmulationThread();
                            bVar5.f4993g0.finish();
                            break;
                        case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                            EmulationActivity.b bVar6 = this.f3615b;
                            bVar6.f4992f0.v0(false);
                            EmulationActivity emulationActivity = bVar6.f4993g0;
                            if (!emulationActivity.f4980t.getBoolean("UI/DisplayPatchCodeWarning", true)) {
                                emulationActivity.z();
                            } else {
                                androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(emulationActivity);
                                aVar.b(R.string.emulation_activity_patch_code_warning);
                                aVar.e(R.string.main_activity_yes, new a0(emulationActivity, i8));
                                aVar.c(R.string.main_activity_no, new a0(emulationActivity, i9));
                                aVar.d(R.string.emulation_activity_patch_code_warning_dont_ask_again, new a0(emulationActivity, 2));
                                aVar.a().show();
                            }
                            break;
                        case 6:
                            EmulationActivity.b bVar7 = this.f3615b;
                            bVar7.f4992f0.v0(true);
                            EmulationActivity emulationActivity2 = bVar7.f4993g0;
                            Objects.requireNonNull(emulationActivity2);
                            Intent intent = new Intent("android.intent.action.GET_CONTENT");
                            intent.setType("*/*");
                            intent.addCategory("android.intent.category.OPENABLE");
                            emulationActivity2.startActivityForResult(Intent.createChooser(intent, "Choose Disc Image"), 1);
                            break;
                        default:
                            EmulationActivity.b bVar8 = this.f3615b;
                            Objects.requireNonNull(bVar8);
                            NativeLibrary.resetVM();
                            bVar8.f4992f0.v0(true);
                            break;
                    }
                    return true;
                }
            });
            final int i8 = 5;
            v0(R.string.emulation_menu_patch_codes, R.drawable.ic_baseline_edit_24, true, new Preference.e(this, i8) { // from class: e3.h0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f3614a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ EmulationActivity.b f3615b;

                /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
                {
                    this.f3614a = i8;
                    switch (i8) {
                    }
                    this.f3615b = this;
                }

                @Override // androidx.preference.Preference.e
                public final boolean b(Preference preference) {
                    int i9 = 0;
                    int i10 = 1;
                    switch (this.f3614a) {
                        case 0:
                            EmulationActivity.b bVar = this.f3615b;
                            EmulationActivity.u(bVar.f4993g0, false);
                            bVar.f4992f0.v0(false);
                            break;
                        case 1:
                            EmulationActivity.b bVar2 = this.f3615b;
                            EmulationActivity.u(bVar2.f4993g0, true);
                            bVar2.f4992f0.v0(false);
                            break;
                        case 2:
                            EmulationActivity.b bVar3 = this.f3615b;
                            Objects.requireNonNull(bVar3);
                            NativeLibrary.toggleLimiterMode(3);
                            bVar3.f4992f0.v0(true);
                            break;
                        case 3:
                            EmulationActivity.b bVar4 = this.f3615b;
                            Objects.requireNonNull(bVar4);
                            NativeLibrary.toggleSoftwareRenderer();
                            bVar4.f4992f0.v0(true);
                            break;
                        case 4:
                            EmulationActivity.b bVar5 = this.f3615b;
                            bVar5.f4992f0.v0(false);
                            NativeLibrary.stopEmulationThread();
                            bVar5.f4993g0.finish();
                            break;
                        case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                            EmulationActivity.b bVar6 = this.f3615b;
                            bVar6.f4992f0.v0(false);
                            EmulationActivity emulationActivity = bVar6.f4993g0;
                            if (!emulationActivity.f4980t.getBoolean("UI/DisplayPatchCodeWarning", true)) {
                                emulationActivity.z();
                            } else {
                                androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(emulationActivity);
                                aVar.b(R.string.emulation_activity_patch_code_warning);
                                aVar.e(R.string.main_activity_yes, new a0(emulationActivity, i9));
                                aVar.c(R.string.main_activity_no, new a0(emulationActivity, i10));
                                aVar.d(R.string.emulation_activity_patch_code_warning_dont_ask_again, new a0(emulationActivity, 2));
                                aVar.a().show();
                            }
                            break;
                        case 6:
                            EmulationActivity.b bVar7 = this.f3615b;
                            bVar7.f4992f0.v0(true);
                            EmulationActivity emulationActivity2 = bVar7.f4993g0;
                            Objects.requireNonNull(emulationActivity2);
                            Intent intent = new Intent("android.intent.action.GET_CONTENT");
                            intent.setType("*/*");
                            intent.addCategory("android.intent.category.OPENABLE");
                            emulationActivity2.startActivityForResult(Intent.createChooser(intent, "Choose Disc Image"), 1);
                            break;
                        default:
                            EmulationActivity.b bVar8 = this.f3615b;
                            Objects.requireNonNull(bVar8);
                            NativeLibrary.resetVM();
                            bVar8.f4992f0.v0(true);
                            break;
                    }
                    return true;
                }
            });
            final int i9 = 6;
            v0(R.string.emulation_menu_change_disc, R.drawable.ic_baseline_album_24, true, new Preference.e(this, i9) { // from class: e3.h0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f3614a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ EmulationActivity.b f3615b;

                /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
                {
                    this.f3614a = i9;
                    switch (i9) {
                    }
                    this.f3615b = this;
                }

                @Override // androidx.preference.Preference.e
                public final boolean b(Preference preference) {
                    int i10 = 0;
                    int i11 = 1;
                    switch (this.f3614a) {
                        case 0:
                            EmulationActivity.b bVar = this.f3615b;
                            EmulationActivity.u(bVar.f4993g0, false);
                            bVar.f4992f0.v0(false);
                            break;
                        case 1:
                            EmulationActivity.b bVar2 = this.f3615b;
                            EmulationActivity.u(bVar2.f4993g0, true);
                            bVar2.f4992f0.v0(false);
                            break;
                        case 2:
                            EmulationActivity.b bVar3 = this.f3615b;
                            Objects.requireNonNull(bVar3);
                            NativeLibrary.toggleLimiterMode(3);
                            bVar3.f4992f0.v0(true);
                            break;
                        case 3:
                            EmulationActivity.b bVar4 = this.f3615b;
                            Objects.requireNonNull(bVar4);
                            NativeLibrary.toggleSoftwareRenderer();
                            bVar4.f4992f0.v0(true);
                            break;
                        case 4:
                            EmulationActivity.b bVar5 = this.f3615b;
                            bVar5.f4992f0.v0(false);
                            NativeLibrary.stopEmulationThread();
                            bVar5.f4993g0.finish();
                            break;
                        case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                            EmulationActivity.b bVar6 = this.f3615b;
                            bVar6.f4992f0.v0(false);
                            EmulationActivity emulationActivity = bVar6.f4993g0;
                            if (!emulationActivity.f4980t.getBoolean("UI/DisplayPatchCodeWarning", true)) {
                                emulationActivity.z();
                            } else {
                                androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(emulationActivity);
                                aVar.b(R.string.emulation_activity_patch_code_warning);
                                aVar.e(R.string.main_activity_yes, new a0(emulationActivity, i10));
                                aVar.c(R.string.main_activity_no, new a0(emulationActivity, i11));
                                aVar.d(R.string.emulation_activity_patch_code_warning_dont_ask_again, new a0(emulationActivity, 2));
                                aVar.a().show();
                            }
                            break;
                        case 6:
                            EmulationActivity.b bVar7 = this.f3615b;
                            bVar7.f4992f0.v0(true);
                            EmulationActivity emulationActivity2 = bVar7.f4993g0;
                            Objects.requireNonNull(emulationActivity2);
                            Intent intent = new Intent("android.intent.action.GET_CONTENT");
                            intent.setType("*/*");
                            intent.addCategory("android.intent.category.OPENABLE");
                            emulationActivity2.startActivityForResult(Intent.createChooser(intent, "Choose Disc Image"), 1);
                            break;
                        default:
                            EmulationActivity.b bVar8 = this.f3615b;
                            Objects.requireNonNull(bVar8);
                            NativeLibrary.resetVM();
                            bVar8.f4992f0.v0(true);
                            break;
                    }
                    return true;
                }
            });
            final int i10 = 7;
            v0(R.string.emulation_menu_reset_console, R.drawable.ic_baseline_restart_alt_24, true, new Preference.e(this, i10) { // from class: e3.h0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f3614a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ EmulationActivity.b f3615b;

                /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
                {
                    this.f3614a = i10;
                    switch (i10) {
                    }
                    this.f3615b = this;
                }

                @Override // androidx.preference.Preference.e
                public final boolean b(Preference preference) {
                    int i11 = 0;
                    int i12 = 1;
                    switch (this.f3614a) {
                        case 0:
                            EmulationActivity.b bVar = this.f3615b;
                            EmulationActivity.u(bVar.f4993g0, false);
                            bVar.f4992f0.v0(false);
                            break;
                        case 1:
                            EmulationActivity.b bVar2 = this.f3615b;
                            EmulationActivity.u(bVar2.f4993g0, true);
                            bVar2.f4992f0.v0(false);
                            break;
                        case 2:
                            EmulationActivity.b bVar3 = this.f3615b;
                            Objects.requireNonNull(bVar3);
                            NativeLibrary.toggleLimiterMode(3);
                            bVar3.f4992f0.v0(true);
                            break;
                        case 3:
                            EmulationActivity.b bVar4 = this.f3615b;
                            Objects.requireNonNull(bVar4);
                            NativeLibrary.toggleSoftwareRenderer();
                            bVar4.f4992f0.v0(true);
                            break;
                        case 4:
                            EmulationActivity.b bVar5 = this.f3615b;
                            bVar5.f4992f0.v0(false);
                            NativeLibrary.stopEmulationThread();
                            bVar5.f4993g0.finish();
                            break;
                        case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                            EmulationActivity.b bVar6 = this.f3615b;
                            bVar6.f4992f0.v0(false);
                            EmulationActivity emulationActivity = bVar6.f4993g0;
                            if (!emulationActivity.f4980t.getBoolean("UI/DisplayPatchCodeWarning", true)) {
                                emulationActivity.z();
                            } else {
                                androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(emulationActivity);
                                aVar.b(R.string.emulation_activity_patch_code_warning);
                                aVar.e(R.string.main_activity_yes, new a0(emulationActivity, i11));
                                aVar.c(R.string.main_activity_no, new a0(emulationActivity, i12));
                                aVar.d(R.string.emulation_activity_patch_code_warning_dont_ask_again, new a0(emulationActivity, 2));
                                aVar.a().show();
                            }
                            break;
                        case 6:
                            EmulationActivity.b bVar7 = this.f3615b;
                            bVar7.f4992f0.v0(true);
                            EmulationActivity emulationActivity2 = bVar7.f4993g0;
                            Objects.requireNonNull(emulationActivity2);
                            Intent intent = new Intent("android.intent.action.GET_CONTENT");
                            intent.setType("*/*");
                            intent.addCategory("android.intent.category.OPENABLE");
                            emulationActivity2.startActivityForResult(Intent.createChooser(intent, "Choose Disc Image"), 1);
                            break;
                        default:
                            EmulationActivity.b bVar8 = this.f3615b;
                            Objects.requireNonNull(bVar8);
                            NativeLibrary.resetVM();
                            bVar8.f4992f0.v0(true);
                            break;
                    }
                    return true;
                }
            });
        }

        public final void v0(int i3, int i4, boolean z3, Preference.e eVar) {
            Preference preference = new Preference(m());
            preference.N(preference.f1768d.getString(i3));
            preference.H(i4);
            preference.f1773i = eVar;
            if (preference.f1783s != z3) {
                preference.f1783s = z3;
                preference.p(preference.O());
                preference.o();
            }
            r0().R(preference);
        }
    }

    public static void u(EmulationActivity emulationActivity, final boolean z3) {
        Objects.requireNonNull(emulationActivity);
        l0 gameInfo = NativeLibrary.getGameInfo();
        if (gameInfo == null || !gameInfo.b()) {
            return;
        }
        final List<h> listA = !gameInfo.b() ? null : h.a(emulationActivity, gameInfo.f3644b, gameInfo.f3647e, z3);
        if (listA == null || listA.isEmpty()) {
            Toast.makeText(emulationActivity, R.string.save_state_menu_no_states_found, 1).show();
            emulationActivity.y();
            return;
        }
        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(emulationActivity);
        ListView listView = new ListView(emulationActivity);
        listView.setAdapter((ListAdapter) new h.a(emulationActivity, listA));
        AlertController.b bVar = aVar.f196a;
        bVar.f181s = listView;
        bVar.f176n = new e3.b0(emulationActivity, 0);
        final androidx.appcompat.app.d dVarA = aVar.a();
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: e3.c0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i3, long j3) {
                List list = listA;
                boolean z4 = z3;
                androidx.appcompat.app.d dVar = dVarA;
                int i4 = EmulationActivity.D;
                xyz.aethersx2.android.h hVar = (xyz.aethersx2.android.h) list.get(i3);
                if (z4) {
                    NativeLibrary.saveStateSlot(hVar.f5184a);
                } else {
                    NativeLibrary.loadStateSlot(hVar.f5184a);
                }
                dVar.dismiss();
            }
        });
        dVarA.show();
    }

    public void A() {
        if (!NativeLibrary.isVMPaused()) {
            NativeLibrary.pauseVM(true);
        }
        a aVar = this.f4986z;
        if (aVar != null) {
            aVar.v0(false);
        }
        a aVar2 = new a(this);
        this.f4986z = aVar2;
        aVar2.u0(o(), "MenuDialogFragment");
        this.f4986z.y0();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0088  */
    public void B() {
        int i3;
        int i4;
        try {
            try {
                i4 = this.f4980t.getInt("TouchscreenController/PortIndex", 0);
            } catch (Exception unused) {
                i3 = 0;
            }
        } catch (ClassCastException unused2) {
            i4 = Integer.parseInt(this.f4980t.getString("TouchscreenController/PortIndex", Integer.toString(0)));
        }
        i3 = i4;
        String str = "analog_stick";
        String string = this.f4980t.getString("TouchscreenController/View", "analog_stick");
        boolean z3 = this.f4980t.getBoolean("TouchscreenController/AutoHide", false);
        boolean z4 = this.f4980t.getBoolean("TouchscreenController/TouchGliding", false);
        boolean z5 = this.f4980t.getBoolean("TouchscreenController/HapticFeedback", false);
        String strW = w(xyz.aethersx2.android.b.s0(i3 + 1), "DualShock2");
        Log.i("EmulationActivity", "Controller type: " + strW);
        Log.i("EmulationActivity", "View type: " + string);
        if (!this.A) {
            str = string;
        } else if (string.equals("analog_stick")) {
            str = "digital";
        } else if (!string.equals("digital")) {
            str = string;
        }
        String str2 = (z3 && this.f4983w.f4998g) ? "none" : str;
        if (strW.equals("None") || str2.equals("none")) {
            j jVar = this.B;
            if (jVar != null) {
                ((FrameLayout) this.f4982v.f1350c).removeView(jVar);
                this.B = null;
                return;
            }
            return;
        }
        if (this.B == null) {
            j jVar2 = new j(this);
            this.B = jVar2;
            ((FrameLayout) this.f4982v.f1350c).addView(jVar2);
        }
        this.B.i(i3, strW, str2, z5, z4);
    }

    public final void C() {
        if (Build.VERSION.SDK_INT < 28) {
            return;
        }
        boolean z3 = this.f4980t.getBoolean("UI/ExpandToCutout", false);
        if (z3 == (getWindow().getAttributes().layoutInDisplayCutoutMode == 1)) {
            return;
        }
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.layoutInDisplayCutoutMode = z3 ? 1 : 0;
        getWindow().setAttributes(attributes);
    }

    public final void D() {
        if (getResources().getConfiguration().orientation == 1) {
            NativeLibrary.setDisplayAlignment(0);
        } else {
            NativeLibrary.setDisplayAlignment(1);
        }
        j jVar = this.B;
        if (jVar != null) {
            jVar.s();
        }
    }

    public final void E() {
        String string = this.f4980t.getString("UI/EmulationActivityOrientation", "unspecified");
        if (string.equals("portrait")) {
            setRequestedOrientation(12);
            return;
        }
        if (string.equals("landscape")) {
            setRequestedOrientation(11);
        } else if (string.equals("sensor")) {
            setRequestedOrientation(4);
        } else {
            setRequestedOrientation(-1);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i3) {
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i3, int i4, Intent intent) {
        if (NativeLibrary.hasEmulationThread()) {
            if (i3 == 1) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                NativeLibrary.changeDisc(intent.getDataString());
                return;
            }
            if (i3 == 2) {
                if (i4 == -1) {
                    NativeLibrary.reloadPatches();
                    return;
                }
                return;
            } else if (i3 == 3) {
                if (intent == null || intent.getData() == null || !NativeLibrary.importPatches(intent.getData())) {
                    return;
                }
                NativeLibrary.reloadPatches();
                return;
            }
        }
        super.onActivityResult(i3, i4, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        A();
    }

    @Override // e.e, androidx.fragment.app.q, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (configuration.orientation == 1) {
            NativeLibrary.setDisplayAlignment(0);
        } else {
            NativeLibrary.setDisplayAlignment(1);
        }
        j jVar = this.B;
        if (jVar != null) {
            jVar.s();
        }
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, y.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        SensorManager sensorManager;
        SensorManager sensorManager2;
        SensorManager sensorManager3;
        Sensor defaultSensor;
        super.onCreate(null);
        NativeLibrary.initializeOnce(getApplicationContext());
        this.f4980t = PreferenceManager.getDefaultSharedPreferences(this);
        this.f4985y = getWindowManager().getDefaultDisplay();
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_emulation, (ViewGroup) null, false);
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        EmulationSurfaceView emulationSurfaceView = (EmulationSurfaceView) u0.a.b(viewInflate, R.id.fullscreen_content);
        if (emulationSurfaceView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.fullscreen_content)));
        }
        this.f4982v = new i0(frameLayout, frameLayout, emulationSurfaceView);
        setContentView(frameLayout);
        EmulationSurfaceView emulationSurfaceView2 = (EmulationSurfaceView) this.f4982v.f1351d;
        this.f4983w = emulationSurfaceView2;
        emulationSurfaceView2.getHolder().addCallback(this);
        this.f4983w.setFocusableInTouchMode(true);
        this.f4983w.setFocusable(true);
        this.f4983w.setFocusedByDefault(true);
        this.f4983w.requestFocus();
        E();
        D();
        C();
        B();
        if (this.C == null) {
            this.C = new e0(this);
            InputManager inputManager = (InputManager) getSystemService("input");
            if (inputManager != null) {
                inputManager.registerInputDeviceListener(this.C, null);
            }
        }
        boolean z3 = this.f4980t.getBoolean("AndroidInputSource/EnableAccelerometer", false);
        if (z3 && (sensorManager2 = this.f4984x) == null) {
            if (sensorManager2 == null && (sensorManager3 = (SensorManager) getSystemService("sensor")) != null && this.f4985y != null && (defaultSensor = sensorManager3.getDefaultSensor(1)) != null) {
                sensorManager3.registerListener(this, defaultSensor, 1, (Handler) null);
                this.f4984x = sensorManager3;
            }
        } else if (!z3 && (sensorManager = this.f4984x) != null) {
            sensorManager.unregisterListener(this);
            this.f4984x = null;
        }
        this.f4983w.f(x());
    }

    @Override // e.e, androidx.fragment.app.q, android.app.Activity
    public void onDestroy() {
        NativeLibrary.stopEmulationThread();
        SensorManager sensorManager = this.f4984x;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
            this.f4984x = null;
        }
        if (this.C != null) {
            InputManager inputManager = (InputManager) getSystemService("input");
            if (inputManager != null) {
                inputManager.unregisterInputDeviceListener(this.C);
            }
            this.C = null;
        }
        super.onDestroy();
    }

    @Override // e.e, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        v();
    }

    @Override // e.e, androidx.fragment.app.q, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        v();
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float f4;
        float f5;
        float f6;
        if (sensorEvent.sensor.getType() != 1) {
            return;
        }
        int rotation = this.f4985y.getRotation();
        if (rotation != 1) {
            if (rotation == 2) {
                float[] fArr = sensorEvent.values;
                f4 = -fArr[0];
                f6 = fArr[1];
            } else if (rotation != 3) {
                float[] fArr2 = sensorEvent.values;
                f4 = fArr2[0];
                f5 = fArr2[1];
            } else {
                float[] fArr3 = sensorEvent.values;
                f4 = fArr3[1];
                f6 = fArr3[0];
            }
            f5 = -f6;
        } else {
            float[] fArr4 = sensorEvent.values;
            f4 = -fArr4[1];
            f5 = fArr4[0];
        }
        float f7 = (-f4) / 9.80665f;
        float f8 = f5 / 9.80665f;
        float f9 = sensorEvent.values[2] / 9.80665f;
        EmulationSurfaceView emulationSurfaceView = this.f4983w;
        int i3 = emulationSurfaceView.f4996e;
        if (i3 < 0) {
            return;
        }
        if (emulationSurfaceView.f4997f[0] != f7) {
            NativeLibrary.handleControllerAxisEvent(i3, 0, f7);
            emulationSurfaceView.f4997f[0] = f7;
        }
        if (emulationSurfaceView.f4997f[1] != f8) {
            NativeLibrary.handleControllerAxisEvent(emulationSurfaceView.f4996e, 1, f8);
            emulationSurfaceView.f4997f[1] = f7;
        }
        if (emulationSurfaceView.f4997f[2] != f9) {
            NativeLibrary.handleControllerAxisEvent(emulationSurfaceView.f4996e, 2, f9);
            emulationSurfaceView.f4997f[2] = f9;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i4, int i5) {
        NativeLibrary.changeSurface(surfaceHolder.getSurface(), i4, i5);
        if (!NativeLibrary.hasEmulationThread()) {
            NativeLibrary.startEmulationThread(this, getIntent().getStringExtra("bootPath"), false, getIntent().getStringExtra("saveStatePath"));
            return;
        }
        D();
        if (this.f4981u) {
            this.f4981u = false;
            NativeLibrary.applySettings();
            E();
            D();
            C();
            B();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        if (NativeLibrary.hasEmulationThread()) {
            NativeLibrary.changeSurface(null, 0, 0);
        }
    }

    public final void v() {
        getWindow().getDecorView().setSystemUiVisibility(5894);
    }

    public final String w(String str, String str2) {
        return this.f4980t.getString(str, str2);
    }

    public boolean x() {
        return this.f4984x != null;
    }

    public final void y() {
        v();
        if (NativeLibrary.isVMPaused()) {
            NativeLibrary.pauseVM(false);
        }
    }

    public final void z() {
        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(this);
        boolean z3 = this.f4980t.getBoolean("EmuCore/EnableCheats", false);
        String[] stringArray = getResources().getStringArray(R.array.emulation_patches_menu);
        stringArray[3] = getString(z3 ? R.string.patches_menu_disable_patches : R.string.patches_menu_enable_patches);
        z zVar = new z(this, z3);
        AlertController.b bVar = aVar.f196a;
        bVar.f178p = stringArray;
        bVar.f180r = zVar;
        bVar.f175m = new DialogInterface.OnCancelListener() { // from class: e3.y
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                EmulationActivity emulationActivity = this.f3712d;
                int i3 = EmulationActivity.D;
                emulationActivity.y();
            }
        };
        aVar.a().show();
    }
}

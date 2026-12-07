package e;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.view.menu.c.a;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.b1;
import androidx.appcompat.widget.c0;
import androidx.appcompat.widget.d0;
import androidx.appcompat.widget.e1;
import androidx.appcompat.widget.f1;
import androidx.appcompat.widget.r0;
import androidx.appcompat.widget.w;
import i0.t;
import i0.v;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import xyz.aethersx2.android.FileHelper;
import xyz.aethersx2.android.MemoryCardInfo;

/* JADX INFO: loaded from: classes.dex */
public class h extends e.g implements androidx.appcompat.view.menu.e.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final o.h<String, Integer> f3374c0 = new o.h<>();

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final int[] f3375d0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final boolean f3376e0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final boolean f3377f0 = true;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public i[] I;
    public i J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public boolean R;
    public boolean S;
    public f T;
    public f U;
    public boolean V;
    public int W;
    public boolean Y;
    public Rect Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Rect f3378a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public n f3379b0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f3380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f3381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Window f3382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f3383j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e.f f3384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e.a f3385l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public MenuInflater f3386m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CharSequence f3387n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d0 f3388o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public b f3389p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public j f3390q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public i.a f3391r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ActionBarContextView f3392s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PopupWindow f3393t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Runnable f3394u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3396w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ViewGroup f3397x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public TextView f3398y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public View f3399z;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public i0.r f3395v = null;
    public final Runnable X = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            if ((hVar.W & 1) != 0) {
                hVar.J(0);
            }
            h hVar2 = h.this;
            if ((hVar2.W & 4096) != 0) {
                hVar2.J(108);
            }
            h hVar3 = h.this;
            hVar3.V = false;
            hVar3.W = 0;
        }
    }

    public final class b implements androidx.appcompat.view.menu.i.a {
        public b() {
        }

        @Override // androidx.appcompat.view.menu.i.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z3) {
            h.this.F(eVar);
        }

        @Override // androidx.appcompat.view.menu.i.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackQ = h.this.Q();
            if (callbackQ == null) {
                return true;
            }
            callbackQ.onMenuOpened(108, eVar);
            return true;
        }
    }

    public class c implements i.a.InterfaceC0053a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public i.a.InterfaceC0053a f3402a;

        public class a extends t {
            public a() {
            }

            @Override // i0.s
            public void a(View view) {
                h.this.f3392s.setVisibility(8);
                h hVar = h.this;
                PopupWindow popupWindow = hVar.f3393t;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (hVar.f3392s.getParent() instanceof View) {
                    View view2 = (View) h.this.f3392s.getParent();
                    WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                    view2.requestApplyInsets();
                }
                h.this.f3392s.h();
                h.this.f3395v.d(null);
                h hVar2 = h.this;
                hVar2.f3395v = null;
                ViewGroup viewGroup = hVar2.f3397x;
                WeakHashMap<View, i0.r> weakHashMap2 = i0.o.f4062a;
                viewGroup.requestApplyInsets();
            }
        }

        public c(i.a.InterfaceC0053a interfaceC0053a) {
            this.f3402a = interfaceC0053a;
        }

        @Override // i.a.InterfaceC0053a
        public boolean a(i.a aVar, Menu menu) {
            ViewGroup viewGroup = h.this.f3397x;
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            viewGroup.requestApplyInsets();
            return this.f3402a.a(aVar, menu);
        }

        @Override // i.a.InterfaceC0053a
        public boolean b(i.a aVar, MenuItem menuItem) {
            return this.f3402a.b(aVar, menuItem);
        }

        @Override // i.a.InterfaceC0053a
        public void c(i.a aVar) {
            this.f3402a.c(aVar);
            h hVar = h.this;
            if (hVar.f3393t != null) {
                hVar.f3382i.getDecorView().removeCallbacks(h.this.f3394u);
            }
            h hVar2 = h.this;
            if (hVar2.f3392s != null) {
                hVar2.K();
                h hVar3 = h.this;
                i0.r rVarB = i0.o.b(hVar3.f3392s);
                rVarB.a(0.0f);
                hVar3.f3395v = rVarB;
                i0.r rVar = h.this.f3395v;
                a aVar2 = new a();
                View view = rVar.f4078a.get();
                if (view != null) {
                    rVar.e(view, aVar2);
                }
            }
            h hVar4 = h.this;
            e.f fVar = hVar4.f3384k;
            if (fVar != null) {
                fVar.g(hVar4.f3391r);
            }
            h hVar5 = h.this;
            hVar5.f3391r = null;
            ViewGroup viewGroup = hVar5.f3397x;
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            viewGroup.requestApplyInsets();
        }

        @Override // i.a.InterfaceC0053a
        public boolean d(i.a aVar, Menu menu) {
            return this.f3402a.d(aVar, menu);
        }
    }

    public class d extends i.i {
        public d(Window.Callback callback) {
            super(callback);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final ActionMode a(ActionMode.Callback callback) {
            i.a aVarJ;
            Context cVar;
            e.f fVar;
            e.f fVar2;
            i.e.a aVar = new i.e.a(h.this.f3381h, callback);
            h hVar = h.this;
            Objects.requireNonNull(hVar);
            i.a aVar2 = hVar.f3391r;
            if (aVar2 != null) {
                aVar2.c();
            }
            c cVar2 = hVar.new c(aVar);
            hVar.R();
            e.a aVar3 = hVar.f3385l;
            if (aVar3 != null) {
                i.a aVarQ = aVar3.q(cVar2);
                hVar.f3391r = aVarQ;
                if (aVarQ != null && (fVar2 = hVar.f3384k) != null) {
                    fVar2.c(aVarQ);
                }
            }
            if (hVar.f3391r == null) {
                hVar.K();
                i.a aVar4 = hVar.f3391r;
                if (aVar4 != null) {
                    aVar4.c();
                }
                e.f fVar3 = hVar.f3384k;
                if (fVar3 == null || hVar.O) {
                    aVarJ = null;
                } else {
                    try {
                        aVarJ = fVar3.j(cVar2);
                    } catch (AbstractMethodError unused) {
                        aVarJ = null;
                    }
                }
                if (aVarJ != null) {
                    hVar.f3391r = aVarJ;
                } else {
                    if (hVar.f3392s == null) {
                        if (hVar.F) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = hVar.f3381h.getTheme();
                            theme.resolveAttribute(xyz.aethersx2.custom.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                Resources.Theme themeNewTheme = hVar.f3381h.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                cVar = new i.c(hVar.f3381h, 0);
                                cVar.getTheme().setTo(themeNewTheme);
                            } else {
                                cVar = hVar.f3381h;
                            }
                            hVar.f3392s = new ActionBarContextView(cVar, null);
                            PopupWindow popupWindow = new PopupWindow(cVar, (AttributeSet) null, xyz.aethersx2.custom.R.attr.actionModePopupWindowStyle);
                            hVar.f3393t = popupWindow;
                            popupWindow.setWindowLayoutType(2);
                            hVar.f3393t.setContentView(hVar.f3392s);
                            hVar.f3393t.setWidth(-1);
                            cVar.getTheme().resolveAttribute(xyz.aethersx2.custom.R.attr.actionBarSize, typedValue, true);
                            hVar.f3392s.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, cVar.getResources().getDisplayMetrics()));
                            hVar.f3393t.setHeight(-2);
                            hVar.f3394u = new k(hVar);
                        } else {
                            ViewStubCompat viewStubCompat = (ViewStubCompat) hVar.f3397x.findViewById(xyz.aethersx2.custom.R.id.action_mode_bar_stub);
                            if (viewStubCompat != null) {
                                hVar.R();
                                e.a aVar5 = hVar.f3385l;
                                Context contextE = aVar5 != null ? aVar5.e() : null;
                                if (contextE == null) {
                                    contextE = hVar.f3381h;
                                }
                                viewStubCompat.setLayoutInflater(LayoutInflater.from(contextE));
                                hVar.f3392s = (ActionBarContextView) viewStubCompat.a();
                            }
                        }
                    }
                    if (hVar.f3392s != null) {
                        hVar.K();
                        hVar.f3392s.h();
                        i.d dVar = new i.d(hVar.f3392s.getContext(), hVar.f3392s, cVar2, hVar.f3393t == null);
                        if (cVar2.d(dVar, dVar.f3980k)) {
                            dVar.i();
                            hVar.f3392s.f(dVar);
                            hVar.f3391r = dVar;
                            if (hVar.X()) {
                                hVar.f3392s.setAlpha(0.0f);
                                i0.r rVarB = i0.o.b(hVar.f3392s);
                                rVarB.a(1.0f);
                                hVar.f3395v = rVarB;
                                l lVar = new l(hVar);
                                View view = rVarB.f4078a.get();
                                if (view != null) {
                                    rVarB.e(view, lVar);
                                }
                            } else {
                                hVar.f3392s.setAlpha(1.0f);
                                hVar.f3392s.setVisibility(0);
                                hVar.f3392s.sendAccessibilityEvent(32);
                                if (hVar.f3392s.getParent() instanceof View) {
                                    View view2 = (View) hVar.f3392s.getParent();
                                    WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                                    view2.requestApplyInsets();
                                }
                            }
                            if (hVar.f3393t != null) {
                                hVar.f3382i.getDecorView().post(hVar.f3394u);
                            }
                        } else {
                            hVar.f3391r = null;
                        }
                    }
                }
                i.a aVar6 = hVar.f3391r;
                if (aVar6 != null && (fVar = hVar.f3384k) != null) {
                    fVar.c(aVar6);
                }
                hVar.f3391r = hVar.f3391r;
            }
            i.a aVar7 = hVar.f3391r;
            if (aVar7 != null) {
                return aVar.e(aVar7);
            }
            return null;
        }

        @Override // i.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return h.this.I(keyEvent) || this.f4031d.dispatchKeyEvent(keyEvent);
        }

        @Override // i.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            boolean z3;
            if (!this.f4031d.dispatchKeyShortcutEvent(keyEvent)) {
                h hVar = h.this;
                int keyCode = keyEvent.getKeyCode();
                hVar.R();
                e.a aVar = hVar.f3385l;
                if (aVar == null || !aVar.i(keyCode, keyEvent)) {
                    i iVar = hVar.J;
                    if (iVar == null || !hVar.V(iVar, keyEvent.getKeyCode(), keyEvent, 1)) {
                        if (hVar.J == null) {
                            i iVarP = hVar.P(0);
                            hVar.W(iVarP, keyEvent);
                            boolean zV = hVar.V(iVarP, keyEvent.getKeyCode(), keyEvent, 1);
                            iVarP.f3424k = false;
                            if (zV) {
                            }
                        }
                        z3 = false;
                    } else {
                        i iVar2 = hVar.J;
                        if (iVar2 != null) {
                            iVar2.f3425l = true;
                        }
                    }
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (!z3) {
                    return false;
                }
            }
            return true;
        }

        @Override // i.i, android.view.Window.Callback
        public void onContentChanged() {
        }

        @Override // i.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i3, Menu menu) {
            if (i3 != 0 || (menu instanceof androidx.appcompat.view.menu.e)) {
                return this.f4031d.onCreatePanelMenu(i3, menu);
            }
            return false;
        }

        @Override // i.i, android.view.Window.Callback
        public boolean onMenuOpened(int i3, Menu menu) {
            this.f4031d.onMenuOpened(i3, menu);
            h hVar = h.this;
            Objects.requireNonNull(hVar);
            if (i3 == 108) {
                hVar.R();
                e.a aVar = hVar.f3385l;
                if (aVar != null) {
                    aVar.c(true);
                }
            }
            return true;
        }

        @Override // i.i, android.view.Window.Callback
        public void onPanelClosed(int i3, Menu menu) {
            this.f4031d.onPanelClosed(i3, menu);
            h hVar = h.this;
            Objects.requireNonNull(hVar);
            if (i3 == 108) {
                hVar.R();
                e.a aVar = hVar.f3385l;
                if (aVar != null) {
                    aVar.c(false);
                    return;
                }
                return;
            }
            if (i3 == 0) {
                i iVarP = hVar.P(i3);
                if (iVarP.f3426m) {
                    hVar.G(iVarP, false);
                }
            }
        }

        @Override // android.view.Window.Callback
        public boolean onPreparePanel(int i3, View view, Menu menu) {
            androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
            if (i3 == 0 && eVar == null) {
                return false;
            }
            if (eVar != null) {
                eVar.f308x = true;
            }
            boolean zOnPreparePanel = this.f4031d.onPreparePanel(i3, view, menu);
            if (eVar != null) {
                eVar.f308x = false;
            }
            return zOnPreparePanel;
        }

        @Override // i.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i3) {
            androidx.appcompat.view.menu.e eVar = h.this.P(0).f3421h;
            if (eVar != null) {
                this.f4031d.onProvideKeyboardShortcuts(list, eVar, i3);
            } else {
                this.f4031d.onProvideKeyboardShortcuts(list, menu, i3);
            }
        }

        @Override // i.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // i.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i3) {
            Objects.requireNonNull(h.this);
            return i3 != 0 ? this.f4031d.onWindowStartingActionMode(callback, i3) : a(callback);
        }
    }

    public class e extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final PowerManager f3406c;

        public e(Context context) {
            super();
            this.f3406c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // e.h.f
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // e.h.f
        public int c() {
            return this.f3406c.isPowerSaveMode() ? 2 : 1;
        }

        @Override // e.h.f
        public void d() {
            h.this.d();
        }
    }

    public abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public BroadcastReceiver f3408a;

        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                f.this.d();
            }
        }

        public f() {
        }

        public void a() {
            BroadcastReceiver broadcastReceiver = this.f3408a;
            if (broadcastReceiver != null) {
                try {
                    h.this.f3381h.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f3408a = null;
            }
        }

        public abstract IntentFilter b();

        public abstract int c();

        public abstract void d();

        public void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f3408a == null) {
                this.f3408a = new a();
            }
            h.this.f3381h.registerReceiver(this.f3408a, intentFilterB);
        }
    }

    public class g extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final r f3411c;

        public g(r rVar) {
            super();
            this.f3411c = rVar;
        }

        @Override // e.h.f
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // e.h.f
        public int c() {
            boolean z3;
            long j3;
            long j4;
            r rVar = this.f3411c;
            r.a aVar = rVar.f3470c;
            if (aVar.f3472b > System.currentTimeMillis()) {
                z3 = aVar.f3471a;
            } else {
                Location locationA = d.a.d(rVar.f3468a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? rVar.a("network") : null;
                Location locationA2 = d.a.d(rVar.f3468a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? rVar.a("gps") : null;
                if (locationA2 == null || locationA == null ? locationA2 != null : locationA2.getTime() > locationA.getTime()) {
                    locationA = locationA2;
                }
                if (locationA != null) {
                    r.a aVar2 = rVar.f3470c;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (q.f3463d == null) {
                        q.f3463d = new q();
                    }
                    q qVar = q.f3463d;
                    qVar.a(jCurrentTimeMillis - 86400000, locationA.getLatitude(), locationA.getLongitude());
                    qVar.a(jCurrentTimeMillis, locationA.getLatitude(), locationA.getLongitude());
                    boolean z4 = qVar.f3466c == 1;
                    long j5 = qVar.f3465b;
                    long j6 = qVar.f3464a;
                    qVar.a(jCurrentTimeMillis + 86400000, locationA.getLatitude(), locationA.getLongitude());
                    long j7 = qVar.f3465b;
                    if (j5 == -1 || j6 == -1) {
                        j3 = jCurrentTimeMillis + 43200000;
                    } else {
                        if (jCurrentTimeMillis > j6) {
                            j4 = j7 + 0;
                        } else {
                            j4 = jCurrentTimeMillis > j5 ? j6 + 0 : j5 + 0;
                        }
                        j3 = j4 + 60000;
                    }
                    aVar2.f3471a = z4;
                    aVar2.f3472b = j3;
                    z3 = aVar.f3471a;
                } else {
                    Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                    int i3 = Calendar.getInstance().get(11);
                    z3 = i3 < 6 || i3 >= 22;
                }
            }
            return z3 ? 2 : 1;
        }

        @Override // e.h.f
        public void d() {
            h.this.d();
        }
    }

    /* JADX INFO: renamed from: e.h$h, reason: collision with other inner class name */
    public class C0047h extends ContentFrameLayout {
        public C0047h(Context context) {
            super(context, null);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return h.this.I(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                int x3 = (int) motionEvent.getX();
                int y3 = (int) motionEvent.getY();
                if (x3 < -5 || y3 < -5 || x3 > getWidth() + 5 || y3 > getHeight() + 5) {
                    h hVar = h.this;
                    hVar.G(hVar.P(0), true);
                    return true;
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public void setBackgroundResource(int i3) {
            setBackgroundDrawable(f.a.a(getContext(), i3));
        }
    }

    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3415b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3416c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3417d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ViewGroup f3418e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public View f3419f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public View f3420g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public androidx.appcompat.view.menu.e f3421h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public androidx.appcompat.view.menu.c f3422i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Context f3423j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f3424k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f3425l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f3426m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f3427n = false;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f3428o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Bundle f3429p;

        public i(int i3) {
            this.f3414a = i3;
        }

        public void a(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.c cVar;
            androidx.appcompat.view.menu.e eVar2 = this.f3421h;
            if (eVar == eVar2) {
                return;
            }
            if (eVar2 != null) {
                eVar2.t(this.f3422i);
            }
            this.f3421h = eVar;
            if (eVar == null || (cVar = this.f3422i) == null) {
                return;
            }
            eVar.b(cVar, eVar.f285a);
        }
    }

    public final class j implements androidx.appcompat.view.menu.i.a {
        public j() {
        }

        @Override // androidx.appcompat.view.menu.i.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z3) {
            androidx.appcompat.view.menu.e eVarK = eVar.k();
            boolean z4 = eVarK != eVar;
            h hVar = h.this;
            if (z4) {
                eVar = eVarK;
            }
            i iVarN = hVar.N(eVar);
            if (iVarN != null) {
                if (!z4) {
                    h.this.G(iVarN, z3);
                } else {
                    h.this.E(iVarN.f3414a, iVarN, eVarK);
                    h.this.G(iVarN, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.i.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackQ;
            if (eVar != eVar.k()) {
                return true;
            }
            h hVar = h.this;
            if (!hVar.C || (callbackQ = hVar.Q()) == null || h.this.O) {
                return true;
            }
            callbackQ.onMenuOpened(108, eVar);
            return true;
        }
    }

    public h(Context context, Window window, e.f fVar, Object obj) {
        o.h<String, Integer> hVar;
        Integer orDefault;
        e.e eVar;
        this.P = -100;
        this.f3381h = context;
        this.f3384k = fVar;
        this.f3380g = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (context instanceof e.e) {
                        eVar = (e.e) context;
                        break;
                    } else if (context instanceof ContextWrapper) {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                eVar = null;
                break;
            }
            if (eVar != null) {
                this.P = eVar.r().g();
            }
        }
        if (this.P == -100 && (orDefault = (hVar = f3374c0).getOrDefault(this.f3380g.getClass().getName(), null)) != null) {
            this.P = orDefault.intValue();
            hVar.remove(this.f3380g.getClass().getName());
        }
        if (window != null) {
            D(window);
        }
        androidx.appcompat.widget.j.e();
    }

    @Override // e.g
    public void A(int i3) {
        this.Q = i3;
    }

    @Override // e.g
    public final void B(CharSequence charSequence) {
        this.f3387n = charSequence;
        d0 d0Var = this.f3388o;
        if (d0Var != null) {
            d0Var.setWindowTitle(charSequence);
            return;
        }
        e.a aVar = this.f3385l;
        if (aVar != null) {
            aVar.p(charSequence);
            return;
        }
        TextView textView = this.f3398y;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00b6  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean C(boolean z3) {
        boolean z4;
        boolean z5;
        if (this.O) {
            return false;
        }
        int i3 = this.P;
        if (i3 == -100) {
            i3 = e.g.f3371d;
        }
        Configuration configurationH = H(this.f3381h, T(this.f3381h, i3), null);
        boolean z6 = true;
        if (this.S || !(this.f3380g instanceof Activity)) {
            this.S = true;
            z4 = this.R;
        } else {
            PackageManager packageManager = this.f3381h.getPackageManager();
            if (packageManager == null) {
                z4 = false;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.f3381h, this.f3380g.getClass()), Build.VERSION.SDK_INT >= 29 ? 269221888 : 786432);
                    this.R = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
                } catch (PackageManager.NameNotFoundException e4) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e4);
                    this.R = false;
                }
                this.S = true;
                z4 = this.R;
            }
        }
        int i4 = this.f3381h.getResources().getConfiguration().uiMode & 48;
        int i5 = configurationH.uiMode & 48;
        if (i4 != i5 && z3 && !z4 && this.L && (f3376e0 || this.M)) {
            Object obj = this.f3380g;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z5 = false;
            } else {
                Activity activity = (Activity) this.f3380g;
                int i6 = y.a.f5221b;
                if (Build.VERSION.SDK_INT >= 28 || !y.b.b(activity)) {
                    activity.recreate();
                }
                z5 = true;
            }
        } else {
            z5 = false;
        }
        if (z5 || i4 == i5) {
            z6 = z5;
        } else {
            Resources resources = this.f3381h.getResources();
            Configuration configuration = new Configuration(resources.getConfiguration());
            configuration.uiMode = i5 | (resources.getConfiguration().uiMode & (-49));
            resources.updateConfiguration(configuration, null);
            int i7 = this.Q;
            if (i7 != 0) {
                this.f3381h.setTheme(i7);
                this.f3381h.getTheme().applyStyle(this.Q, true);
            }
            if (z4) {
                Object obj2 = this.f3380g;
                if (obj2 instanceof Activity) {
                    Activity activity2 = (Activity) obj2;
                    if (activity2 instanceof androidx.lifecycle.g) {
                        if (((androidx.lifecycle.h) ((androidx.lifecycle.g) activity2).a()).f1612b.compareTo(androidx.lifecycle.d.c.STARTED) >= 0) {
                            activity2.onConfigurationChanged(configuration);
                        }
                    } else if (this.N) {
                        activity2.onConfigurationChanged(configuration);
                    }
                }
            }
        }
        if (z6) {
            Object obj3 = this.f3380g;
            if (obj3 instanceof e.e) {
                Objects.requireNonNull((e.e) obj3);
            }
        }
        if (i3 == 0) {
            O(this.f3381h).e();
        } else {
            f fVar = this.T;
            if (fVar != null) {
                fVar.a();
            }
        }
        if (i3 == 3) {
            Context context = this.f3381h;
            if (this.U == null) {
                this.U = new e(context);
            }
            this.U.e();
        } else {
            f fVar2 = this.U;
            if (fVar2 != null) {
                fVar2.a();
            }
        }
        return z6;
    }

    public final void D(Window window) {
        if (this.f3382i != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof d) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        d dVar = new d(callback);
        this.f3383j = dVar;
        window.setCallback(dVar);
        b1 b1VarP = b1.p(this.f3381h, null, f3375d0);
        Drawable drawableH = b1VarP.h(0);
        if (drawableH != null) {
            window.setBackgroundDrawable(drawableH);
        }
        b1VarP.f594b.recycle();
        this.f3382i = window;
    }

    public void E(int i3, i iVar, Menu menu) {
        if (menu == null) {
            menu = iVar.f3421h;
        }
        if (iVar.f3426m && !this.O) {
            this.f3383j.f4031d.onPanelClosed(i3, menu);
        }
    }

    public void F(androidx.appcompat.view.menu.e eVar) {
        if (this.H) {
            return;
        }
        this.H = true;
        this.f3388o.j();
        Window.Callback callbackQ = Q();
        if (callbackQ != null && !this.O) {
            callbackQ.onPanelClosed(108, eVar);
        }
        this.H = false;
    }

    public void G(i iVar, boolean z3) {
        ViewGroup viewGroup;
        d0 d0Var;
        if (z3 && iVar.f3414a == 0 && (d0Var = this.f3388o) != null && d0Var.e()) {
            F(iVar.f3421h);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f3381h.getSystemService("window");
        if (windowManager != null && iVar.f3426m && (viewGroup = iVar.f3418e) != null) {
            windowManager.removeView(viewGroup);
            if (z3) {
                E(iVar.f3414a, iVar, null);
            }
        }
        iVar.f3424k = false;
        iVar.f3425l = false;
        iVar.f3426m = false;
        iVar.f3419f = null;
        iVar.f3427n = true;
        if (this.J == iVar) {
            this.J = null;
        }
    }

    public final Configuration H(Context context, int i3, Configuration configuration) {
        int i4;
        if (i3 != 1) {
            i4 = i3 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32;
        } else {
            i4 = 16;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i4 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    public boolean I(KeyEvent keyEvent) {
        View decorView;
        boolean z3;
        boolean zH;
        boolean zW;
        Object obj = this.f3380g;
        if (((obj instanceof i0.e.a) || (obj instanceof m)) && (decorView = this.f3382i.getDecorView()) != null && i0.e.a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f3383j.f4031d.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                this.K = (keyEvent.getFlags() & 128) != 0;
            } else if (keyCode == 82) {
                if (keyEvent.getRepeatCount() != 0) {
                    return true;
                }
                i iVarP = P(0);
                if (iVarP.f3426m) {
                    return true;
                }
                W(iVarP, keyEvent);
                return true;
            }
        } else if (keyCode == 4) {
            boolean z4 = this.K;
            this.K = false;
            i iVarP2 = P(0);
            if (iVarP2.f3426m) {
                if (z4) {
                    return true;
                }
                G(iVarP2, true);
                return true;
            }
            i.a aVar = this.f3391r;
            if (aVar != null) {
                aVar.c();
            } else {
                R();
                e.a aVar2 = this.f3385l;
                if (aVar2 == null || !aVar2.b()) {
                    z3 = false;
                }
                if (z3) {
                    return true;
                }
            }
            z3 = true;
            if (z3) {
                return true;
            }
        } else if (keyCode == 82) {
            if (this.f3391r != null) {
                return true;
            }
            i iVarP3 = P(0);
            d0 d0Var = this.f3388o;
            if (d0Var == null || !d0Var.f() || ViewConfiguration.get(this.f3381h).hasPermanentMenuKey()) {
                boolean z5 = iVarP3.f3426m;
                if (z5 || iVarP3.f3425l) {
                    G(iVarP3, true);
                    zH = z5;
                } else if (iVarP3.f3424k) {
                    if (iVarP3.f3428o) {
                        iVarP3.f3424k = false;
                        zW = W(iVarP3, keyEvent);
                    } else {
                        zW = true;
                    }
                    if (zW) {
                        U(iVarP3, keyEvent);
                        zH = true;
                    } else {
                        zH = false;
                    }
                } else {
                    zH = false;
                }
            } else if (this.f3388o.e()) {
                zH = this.f3388o.h();
            } else if (this.O || !W(iVarP3, keyEvent)) {
                zH = false;
            } else {
                zH = this.f3388o.a();
            }
            if (!zH) {
                return true;
            }
            AudioManager audioManager = (AudioManager) this.f3381h.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return true;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
            return true;
        }
        return false;
    }

    public void J(int i3) {
        i iVarP = P(i3);
        if (iVarP.f3421h != null) {
            Bundle bundle = new Bundle();
            iVarP.f3421h.v(bundle);
            if (bundle.size() > 0) {
                iVarP.f3429p = bundle;
            }
            iVarP.f3421h.y();
            iVarP.f3421h.clear();
        }
        iVarP.f3428o = true;
        iVarP.f3427n = true;
        if ((i3 == 108 || i3 == 0) && this.f3388o != null) {
            i iVarP2 = P(0);
            iVarP2.f3424k = false;
            W(iVarP2, null);
        }
    }

    public void K() {
        i0.r rVar = this.f3395v;
        if (rVar != null) {
            rVar.b();
        }
    }

    public final void L() {
        ViewGroup viewGroup;
        if (this.f3396w) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = this.f3381h.obtainStyledAttributes(d.b.f3291j);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            u(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            u(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            u(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            u(10);
        }
        this.F = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        M();
        this.f3382i.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f3381h);
        if (this.G) {
            viewGroup = this.E ? (ViewGroup) layoutInflaterFrom.inflate(xyz.aethersx2.custom.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(xyz.aethersx2.custom.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.F) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(xyz.aethersx2.custom.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.D = false;
            this.C = false;
        } else if (this.C) {
            TypedValue typedValue = new TypedValue();
            this.f3381h.getTheme().resolveAttribute(xyz.aethersx2.custom.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new i.c(this.f3381h, typedValue.resourceId) : this.f3381h).inflate(xyz.aethersx2.custom.R.layout.abc_screen_toolbar, (ViewGroup) null);
            d0 d0Var = (d0) viewGroup.findViewById(xyz.aethersx2.custom.R.id.decor_content_parent);
            this.f3388o = d0Var;
            d0Var.setWindowCallback(Q());
            if (this.D) {
                this.f3388o.i(109);
            }
            if (this.A) {
                this.f3388o.i(2);
            }
            if (this.B) {
                this.f3388o.i(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sbA = android.support.v4.media.b.a("AppCompat does not support the current theme features: { windowActionBar: ");
            sbA.append(this.C);
            sbA.append(", windowActionBarOverlay: ");
            sbA.append(this.D);
            sbA.append(", android:windowIsFloating: ");
            sbA.append(this.F);
            sbA.append(", windowActionModeOverlay: ");
            sbA.append(this.E);
            sbA.append(", windowNoTitle: ");
            sbA.append(this.G);
            sbA.append(" }");
            throw new IllegalArgumentException(sbA.toString());
        }
        e.i iVar = new e.i(this);
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        i0.o.c.c(viewGroup, iVar);
        if (this.f3388o == null) {
            this.f3398y = (TextView) viewGroup.findViewById(xyz.aethersx2.custom.R.id.title);
        }
        Method method = f1.f658a;
        try {
            Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
            if (!method2.isAccessible()) {
                method2.setAccessible(true);
            }
            method2.invoke(viewGroup, new Object[0]);
        } catch (IllegalAccessException e4) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e4);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e5) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e5);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(xyz.aethersx2.custom.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f3382i.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f3382i.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new e.j(this));
        this.f3397x = viewGroup;
        Object obj = this.f3380g;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f3387n;
        if (!TextUtils.isEmpty(title)) {
            d0 d0Var2 = this.f3388o;
            if (d0Var2 != null) {
                d0Var2.setWindowTitle(title);
            } else {
                e.a aVar = this.f3385l;
                if (aVar != null) {
                    aVar.p(title);
                } else {
                    TextView textView = this.f3398y;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f3397x.findViewById(R.id.content);
        View decorView = this.f3382i.getDecorView();
        contentFrameLayout2.f449j.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        WeakHashMap<View, i0.r> weakHashMap2 = i0.o.f4062a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = this.f3381h.obtainStyledAttributes(d.b.f3291j);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f3396w = true;
        i iVarP = P(0);
        if (this.O || iVarP.f3421h != null) {
            return;
        }
        S(108);
    }

    public final void M() {
        if (this.f3382i == null) {
            Object obj = this.f3380g;
            if (obj instanceof Activity) {
                D(((Activity) obj).getWindow());
            }
        }
        if (this.f3382i == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public i N(Menu menu) {
        i[] iVarArr = this.I;
        int length = iVarArr != null ? iVarArr.length : 0;
        for (int i3 = 0; i3 < length; i3++) {
            i iVar = iVarArr[i3];
            if (iVar != null && iVar.f3421h == menu) {
                return iVar;
            }
        }
        return null;
    }

    public final f O(Context context) {
        if (this.T == null) {
            if (r.f3467d == null) {
                Context applicationContext = context.getApplicationContext();
                r.f3467d = new r(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.T = new g(r.f3467d);
        }
        return this.T;
    }

    public i P(int i3) {
        i[] iVarArr = this.I;
        if (iVarArr == null || iVarArr.length <= i3) {
            i[] iVarArr2 = new i[i3 + 1];
            if (iVarArr != null) {
                System.arraycopy(iVarArr, 0, iVarArr2, 0, iVarArr.length);
            }
            this.I = iVarArr2;
            iVarArr = iVarArr2;
        }
        i iVar = iVarArr[i3];
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(i3);
        iVarArr[i3] = iVar2;
        return iVar2;
    }

    public final Window.Callback Q() {
        return this.f3382i.getCallback();
    }

    public final void R() {
        L();
        if (this.C && this.f3385l == null) {
            Object obj = this.f3380g;
            if (obj instanceof Activity) {
                this.f3385l = new s((Activity) this.f3380g, this.D);
            } else if (obj instanceof Dialog) {
                this.f3385l = new s((Dialog) this.f3380g);
            }
            e.a aVar = this.f3385l;
            if (aVar != null) {
                aVar.l(this.Y);
            }
        }
    }

    public final void S(int i3) {
        this.W = (1 << i3) | this.W;
        if (this.V) {
            return;
        }
        View decorView = this.f3382i.getDecorView();
        Runnable runnable = this.X;
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        decorView.postOnAnimation(runnable);
        this.V = true;
    }

    public int T(Context context, int i3) {
        if (i3 == -100) {
            return -1;
        }
        if (i3 != -1) {
            if (i3 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return O(context).c();
            }
            if (i3 != 1 && i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
                if (this.U == null) {
                    this.U = new e(context);
                }
                return this.U.c();
            }
        }
        return i3;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:82:0x015e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0163  */
    /* JADX WARN: Code duplicated, block: B:91:0x0178  */
    /* JADX WARN: Code duplicated, block: B:94:0x017c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0184  */
    /* JADX WARN: Code duplicated, block: B:99:0x019a  */
    public final void U(i iVar, KeyEvent keyEvent) {
        boolean z3;
        boolean z4;
        ViewGroup.LayoutParams layoutParams;
        ViewParent parent;
        int i3;
        ViewGroup.LayoutParams layoutParams2;
        if (iVar.f3426m || this.O) {
            return;
        }
        if (iVar.f3414a == 0) {
            if ((this.f3381h.getResources().getConfiguration().screenLayout & 15) == 4) {
                return;
            }
        }
        Window.Callback callbackQ = Q();
        if (callbackQ != null && !callbackQ.onMenuOpened(iVar.f3414a, iVar.f3421h)) {
            G(iVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f3381h.getSystemService("window");
        if (windowManager != null && W(iVar, keyEvent)) {
            ViewGroup viewGroup = iVar.f3418e;
            if (viewGroup != null && !iVar.f3427n) {
                View view = iVar.f3420g;
                if (view != null && (layoutParams2 = view.getLayoutParams()) != null && layoutParams2.width == -1) {
                    i3 = -1;
                }
                iVar.f3425l = false;
                WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i3, -2, 0, 0, 1002, 8519680, -3);
                layoutParams3.gravity = iVar.f3416c;
                layoutParams3.windowAnimations = iVar.f3417d;
                windowManager.addView(iVar.f3418e, layoutParams3);
                iVar.f3426m = true;
            }
            if (viewGroup == null) {
                R();
                e.a aVar = this.f3385l;
                Context contextE = aVar != null ? aVar.e() : null;
                if (contextE == null) {
                    contextE = this.f3381h;
                }
                TypedValue typedValue = new TypedValue();
                Resources.Theme themeNewTheme = contextE.getResources().newTheme();
                themeNewTheme.setTo(contextE.getTheme());
                themeNewTheme.resolveAttribute(xyz.aethersx2.custom.R.attr.actionBarPopupTheme, typedValue, true);
                int i4 = typedValue.resourceId;
                if (i4 != 0) {
                    themeNewTheme.applyStyle(i4, true);
                }
                themeNewTheme.resolveAttribute(xyz.aethersx2.custom.R.attr.panelMenuListTheme, typedValue, true);
                int i5 = typedValue.resourceId;
                if (i5 != 0) {
                    themeNewTheme.applyStyle(i5, true);
                } else {
                    themeNewTheme.applyStyle(xyz.aethersx2.custom.R.style.Theme_AppCompat_CompactMenu, true);
                }
                i.c cVar = new i.c(contextE, 0);
                cVar.getTheme().setTo(themeNewTheme);
                iVar.f3423j = cVar;
                TypedArray typedArrayObtainStyledAttributes = cVar.obtainStyledAttributes(d.b.f3291j);
                iVar.f3415b = typedArrayObtainStyledAttributes.getResourceId(86, 0);
                iVar.f3417d = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                typedArrayObtainStyledAttributes.recycle();
                iVar.f3418e = new C0047h(iVar.f3423j);
                iVar.f3416c = 81;
            } else if (iVar.f3427n && viewGroup.getChildCount() > 0) {
                iVar.f3418e.removeAllViews();
            }
            View view2 = iVar.f3420g;
            if (view2 == null) {
                if (iVar.f3421h != null) {
                    if (this.f3390q == null) {
                        this.f3390q = new j();
                    }
                    j jVar = this.f3390q;
                    if (iVar.f3422i == null) {
                        androidx.appcompat.view.menu.c cVar2 = new androidx.appcompat.view.menu.c(iVar.f3423j, xyz.aethersx2.custom.R.layout.abc_list_menu_item_layout);
                        iVar.f3422i = cVar2;
                        cVar2.f274h = jVar;
                        androidx.appcompat.view.menu.e eVar = iVar.f3421h;
                        eVar.b(cVar2, eVar.f285a);
                    }
                    androidx.appcompat.view.menu.c cVar3 = iVar.f3422i;
                    ViewGroup viewGroup2 = iVar.f3418e;
                    if (cVar3.f273g == null) {
                        cVar3.f273g = (ExpandedMenuView) cVar3.f271e.inflate(xyz.aethersx2.custom.R.layout.abc_expanded_menu_layout, viewGroup2, false);
                        if (cVar3.f275i == null) {
                            cVar3.f275i = cVar3.new a();
                        }
                        cVar3.f273g.setAdapter((ListAdapter) cVar3.f275i);
                        cVar3.f273g.setOnItemClickListener(cVar3);
                    }
                    ExpandedMenuView expandedMenuView = cVar3.f273g;
                    iVar.f3419f = expandedMenuView;
                    if (expandedMenuView != null) {
                    }
                    if (z3) {
                        if (iVar.f3419f == null && (iVar.f3420g != null || ((androidx.appcompat.view.menu.c.a) iVar.f3422i.a()).getCount() > 0)) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            layoutParams = iVar.f3419f.getLayoutParams();
                            if (layoutParams == null) {
                                layoutParams = new ViewGroup.LayoutParams(-2, -2);
                            }
                            iVar.f3418e.setBackgroundResource(iVar.f3415b);
                            parent = iVar.f3419f.getParent();
                            if (parent instanceof ViewGroup) {
                                ((ViewGroup) parent).removeView(iVar.f3419f);
                            }
                            iVar.f3418e.addView(iVar.f3419f, layoutParams);
                            if (!iVar.f3419f.hasFocus()) {
                                iVar.f3419f.requestFocus();
                            }
                        }
                    }
                    iVar.f3427n = true;
                    return;
                }
                z3 = false;
                if (z3) {
                    if (iVar.f3419f == null) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    if (z4) {
                        layoutParams = iVar.f3419f.getLayoutParams();
                        if (layoutParams == null) {
                            layoutParams = new ViewGroup.LayoutParams(-2, -2);
                        }
                        iVar.f3418e.setBackgroundResource(iVar.f3415b);
                        parent = iVar.f3419f.getParent();
                        if (parent instanceof ViewGroup) {
                            ((ViewGroup) parent).removeView(iVar.f3419f);
                        }
                        iVar.f3418e.addView(iVar.f3419f, layoutParams);
                        if (!iVar.f3419f.hasFocus()) {
                            iVar.f3419f.requestFocus();
                        }
                    }
                }
                iVar.f3427n = true;
                return;
            }
            iVar.f3419f = view2;
            z3 = true;
            if (z3) {
                if (iVar.f3419f == null) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z4) {
                    layoutParams = iVar.f3419f.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(-2, -2);
                    }
                    iVar.f3418e.setBackgroundResource(iVar.f3415b);
                    parent = iVar.f3419f.getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(iVar.f3419f);
                    }
                    iVar.f3418e.addView(iVar.f3419f, layoutParams);
                    if (!iVar.f3419f.hasFocus()) {
                        iVar.f3419f.requestFocus();
                    }
                }
            }
            iVar.f3427n = true;
            return;
            i3 = -2;
            iVar.f3425l = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i3, -2, 0, 0, 1002, 8519680, -3);
            layoutParams4.gravity = iVar.f3416c;
            layoutParams4.windowAnimations = iVar.f3417d;
            windowManager.addView(iVar.f3418e, layoutParams4);
            iVar.f3426m = true;
        }
    }

    public final boolean V(i iVar, int i3, KeyEvent keyEvent, int i4) {
        androidx.appcompat.view.menu.e eVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((iVar.f3424k || W(iVar, keyEvent)) && (eVar = iVar.f3421h) != null) {
            zPerformShortcut = eVar.performShortcut(i3, keyEvent, i4);
        }
        if (zPerformShortcut && (i4 & 1) == 0 && this.f3388o == null) {
            G(iVar, true);
        }
        return zPerformShortcut;
    }

    public final boolean W(i iVar, KeyEvent keyEvent) {
        d0 d0Var;
        d0 d0Var2;
        Resources.Theme themeNewTheme;
        d0 d0Var3;
        d0 d0Var4;
        if (this.O) {
            return false;
        }
        if (iVar.f3424k) {
            return true;
        }
        i iVar2 = this.J;
        if (iVar2 != null && iVar2 != iVar) {
            G(iVar2, false);
        }
        Window.Callback callbackQ = Q();
        if (callbackQ != null) {
            iVar.f3420g = callbackQ.onCreatePanelView(iVar.f3414a);
        }
        int i3 = iVar.f3414a;
        boolean z3 = i3 == 0 || i3 == 108;
        if (z3 && (d0Var4 = this.f3388o) != null) {
            d0Var4.d();
        }
        if (iVar.f3420g == null && (!z3 || !(this.f3385l instanceof p))) {
            androidx.appcompat.view.menu.e eVar = iVar.f3421h;
            if (eVar == null || iVar.f3428o) {
                if (eVar == null) {
                    Context context = this.f3381h;
                    int i4 = iVar.f3414a;
                    if ((i4 == 0 || i4 == 108) && this.f3388o != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(xyz.aethersx2.custom.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            themeNewTheme.resolveAttribute(xyz.aethersx2.custom.R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme.resolveAttribute(xyz.aethersx2.custom.R.attr.actionBarWidgetTheme, typedValue, true);
                            themeNewTheme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (themeNewTheme == null) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                            }
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                        }
                        if (themeNewTheme != null) {
                            i.c cVar = new i.c(context, 0);
                            cVar.getTheme().setTo(themeNewTheme);
                            context = cVar;
                        }
                    }
                    androidx.appcompat.view.menu.e eVar2 = new androidx.appcompat.view.menu.e(context);
                    eVar2.f289e = this;
                    iVar.a(eVar2);
                    if (iVar.f3421h == null) {
                        return false;
                    }
                }
                if (z3 && (d0Var2 = this.f3388o) != null) {
                    if (this.f3389p == null) {
                        this.f3389p = new b();
                    }
                    d0Var2.b(iVar.f3421h, this.f3389p);
                }
                iVar.f3421h.y();
                if (!callbackQ.onCreatePanelMenu(iVar.f3414a, iVar.f3421h)) {
                    iVar.a(null);
                    if (z3 && (d0Var = this.f3388o) != null) {
                        d0Var.b(null, this.f3389p);
                    }
                    return false;
                }
                iVar.f3428o = false;
            }
            iVar.f3421h.y();
            Bundle bundle = iVar.f3429p;
            if (bundle != null) {
                iVar.f3421h.u(bundle);
                iVar.f3429p = null;
            }
            if (!callbackQ.onPreparePanel(0, iVar.f3420g, iVar.f3421h)) {
                if (z3 && (d0Var3 = this.f3388o) != null) {
                    d0Var3.b(null, this.f3389p);
                }
                iVar.f3421h.x();
                return false;
            }
            iVar.f3421h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            iVar.f3421h.x();
        }
        iVar.f3424k = true;
        iVar.f3425l = false;
        this.J = iVar;
        return true;
    }

    public final boolean X() {
        ViewGroup viewGroup;
        if (this.f3396w && (viewGroup = this.f3397x) != null) {
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            if (viewGroup.isLaidOut()) {
                return true;
            }
        }
        return false;
    }

    public final void Y() {
        if (this.f3396w) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final int Z(v vVar, Rect rect) {
        boolean z3;
        boolean z4;
        int color;
        int iE = vVar.e();
        ActionBarContextView actionBarContextView = this.f3392s;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z3 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f3392s.getLayoutParams();
            boolean z5 = true;
            if (this.f3392s.isShown()) {
                if (this.Z == null) {
                    this.Z = new Rect();
                    this.f3378a0 = new Rect();
                }
                Rect rect2 = this.Z;
                Rect rect3 = this.f3378a0;
                rect2.set(vVar.c(), vVar.e(), vVar.d(), vVar.b());
                f1.a(this.f3397x, rect2, rect3);
                int i3 = rect2.top;
                int i4 = rect2.left;
                int i5 = rect2.right;
                ViewGroup viewGroup = this.f3397x;
                WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                v vVarA = i0.o.d.a(viewGroup);
                int iC = vVarA == null ? 0 : vVarA.c();
                int iD = vVarA == null ? 0 : vVarA.d();
                if (marginLayoutParams.topMargin == i3 && marginLayoutParams.leftMargin == i4 && marginLayoutParams.rightMargin == i5) {
                    z4 = false;
                } else {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.leftMargin = i4;
                    marginLayoutParams.rightMargin = i5;
                    z4 = true;
                }
                if (i3 <= 0 || this.f3399z != null) {
                    View view = this.f3399z;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i6 = marginLayoutParams2.height;
                        int i7 = marginLayoutParams.topMargin;
                        if (i6 != i7 || marginLayoutParams2.leftMargin != iC || marginLayoutParams2.rightMargin != iD) {
                            marginLayoutParams2.height = i7;
                            marginLayoutParams2.leftMargin = iC;
                            marginLayoutParams2.rightMargin = iD;
                            this.f3399z.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f3381h);
                    this.f3399z = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iC;
                    layoutParams.rightMargin = iD;
                    this.f3397x.addView(this.f3399z, -1, layoutParams);
                }
                View view3 = this.f3399z;
                z3 = view3 != null;
                if (z3 && view3.getVisibility() != 0) {
                    View view4 = this.f3399z;
                    if ((view4.getWindowSystemUiVisibility() & 8192) != 0) {
                        Context context = this.f3381h;
                        Object obj = z.a.f5284a;
                        color = context.getColor(xyz.aethersx2.custom.R.color.abc_decor_view_status_guard_light);
                    } else {
                        Context context2 = this.f3381h;
                        Object obj2 = z.a.f5284a;
                        color = context2.getColor(xyz.aethersx2.custom.R.color.abc_decor_view_status_guard);
                    }
                    view4.setBackgroundColor(color);
                }
                if (!this.E && z3) {
                    iE = 0;
                }
                z5 = z4;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z3 = false;
            } else {
                z5 = false;
                z3 = false;
            }
            if (z5) {
                this.f3392s.setLayoutParams(marginLayoutParams);
            }
        }
        View view5 = this.f3399z;
        if (view5 != null) {
            view5.setVisibility(z3 ? 0 : 8);
        }
        return iE;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void a(androidx.appcompat.view.menu.e eVar) {
        d0 d0Var = this.f3388o;
        if (d0Var == null || !d0Var.f() || (ViewConfiguration.get(this.f3381h).hasPermanentMenuKey() && !this.f3388o.c())) {
            i iVarP = P(0);
            iVarP.f3427n = true;
            G(iVarP, false);
            U(iVarP, null);
            return;
        }
        Window.Callback callbackQ = Q();
        if (this.f3388o.e()) {
            this.f3388o.h();
            if (this.O) {
                return;
            }
            callbackQ.onPanelClosed(108, P(0).f3421h);
            return;
        }
        if (callbackQ == null || this.O) {
            return;
        }
        if (this.V && (1 & this.W) != 0) {
            this.f3382i.getDecorView().removeCallbacks(this.X);
            this.X.run();
        }
        i iVarP2 = P(0);
        androidx.appcompat.view.menu.e eVar2 = iVarP2.f3421h;
        if (eVar2 == null || iVarP2.f3428o || !callbackQ.onPreparePanel(0, iVarP2.f3420g, eVar2)) {
            return;
        }
        callbackQ.onMenuOpened(108, iVarP2.f3421h);
        this.f3388o.a();
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean b(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        i iVarN;
        Window.Callback callbackQ = Q();
        if (callbackQ == null || this.O || (iVarN = N(eVar.k())) == null) {
            return false;
        }
        return callbackQ.onMenuItemSelected(iVarN.f3414a, menuItem);
    }

    @Override // e.g
    public void c(View view, ViewGroup.LayoutParams layoutParams) {
        L();
        ((ViewGroup) this.f3397x.findViewById(R.id.content)).addView(view, layoutParams);
        this.f3383j.f4031d.onContentChanged();
    }

    @Override // e.g
    public boolean d() {
        return C(true);
    }

    @Override // e.g
    public Context e(Context context) {
        Configuration configuration;
        boolean z3;
        this.L = true;
        int i3 = this.P;
        if (i3 == -100) {
            i3 = e.g.f3371d;
        }
        int iT = T(context, i3);
        if (f3377f0 && (context instanceof ContextThemeWrapper)) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(H(context, iT, null));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof i.c) {
            try {
                ((i.c) context).a(H(context, iT, null));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f3376e0) {
            return context;
        }
        Configuration configuration2 = new Configuration();
        configuration2.uiMode = -1;
        configuration2.fontScale = 0.0f;
        Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
        Configuration configuration4 = context.getResources().getConfiguration();
        configuration3.uiMode = configuration4.uiMode;
        if (configuration3.equals(configuration4)) {
            configuration = null;
        } else {
            configuration = new Configuration();
            configuration.fontScale = 0.0f;
            if (configuration3.diff(configuration4) != 0) {
                float f4 = configuration3.fontScale;
                float f5 = configuration4.fontScale;
                if (f4 != f5) {
                    configuration.fontScale = f5;
                }
                int i4 = configuration3.mcc;
                int i5 = configuration4.mcc;
                if (i4 != i5) {
                    configuration.mcc = i5;
                }
                int i6 = configuration3.mnc;
                int i7 = configuration4.mnc;
                if (i6 != i7) {
                    configuration.mnc = i7;
                }
                LocaleList locales = configuration3.getLocales();
                LocaleList locales2 = configuration4.getLocales();
                if (!locales.equals(locales2)) {
                    configuration.setLocales(locales2);
                    configuration.locale = configuration4.locale;
                }
                int i8 = configuration3.touchscreen;
                int i9 = configuration4.touchscreen;
                if (i8 != i9) {
                    configuration.touchscreen = i9;
                }
                int i10 = configuration3.keyboard;
                int i11 = configuration4.keyboard;
                if (i10 != i11) {
                    configuration.keyboard = i11;
                }
                int i12 = configuration3.keyboardHidden;
                int i13 = configuration4.keyboardHidden;
                if (i12 != i13) {
                    configuration.keyboardHidden = i13;
                }
                int i14 = configuration3.navigation;
                int i15 = configuration4.navigation;
                if (i14 != i15) {
                    configuration.navigation = i15;
                }
                int i16 = configuration3.navigationHidden;
                int i17 = configuration4.navigationHidden;
                if (i16 != i17) {
                    configuration.navigationHidden = i17;
                }
                int i18 = configuration3.orientation;
                int i19 = configuration4.orientation;
                if (i18 != i19) {
                    configuration.orientation = i19;
                }
                int i20 = configuration3.screenLayout & 15;
                int i21 = configuration4.screenLayout & 15;
                if (i20 != i21) {
                    configuration.screenLayout |= i21;
                }
                int i22 = configuration3.screenLayout & 192;
                int i23 = configuration4.screenLayout & 192;
                if (i22 != i23) {
                    configuration.screenLayout |= i23;
                }
                int i24 = configuration3.screenLayout & 48;
                int i25 = configuration4.screenLayout & 48;
                if (i24 != i25) {
                    configuration.screenLayout |= i25;
                }
                int i26 = configuration3.screenLayout & 768;
                int i27 = configuration4.screenLayout & 768;
                if (i26 != i27) {
                    configuration.screenLayout |= i27;
                }
                int i28 = configuration3.colorMode & 3;
                int i29 = configuration4.colorMode & 3;
                if (i28 != i29) {
                    configuration.colorMode |= i29;
                }
                int i30 = configuration3.colorMode & 12;
                int i31 = configuration4.colorMode & 12;
                if (i30 != i31) {
                    configuration.colorMode |= i31;
                }
                int i32 = configuration3.uiMode & 15;
                int i33 = configuration4.uiMode & 15;
                if (i32 != i33) {
                    configuration.uiMode |= i33;
                }
                int i34 = configuration3.uiMode & 48;
                int i35 = configuration4.uiMode & 48;
                if (i34 != i35) {
                    configuration.uiMode |= i35;
                }
                int i36 = configuration3.screenWidthDp;
                int i37 = configuration4.screenWidthDp;
                if (i36 != i37) {
                    configuration.screenWidthDp = i37;
                }
                int i38 = configuration3.screenHeightDp;
                int i39 = configuration4.screenHeightDp;
                if (i38 != i39) {
                    configuration.screenHeightDp = i39;
                }
                int i40 = configuration3.smallestScreenWidthDp;
                int i41 = configuration4.smallestScreenWidthDp;
                if (i40 != i41) {
                    configuration.smallestScreenWidthDp = i41;
                }
                int i42 = configuration3.densityDpi;
                int i43 = configuration4.densityDpi;
                if (i42 != i43) {
                    configuration.densityDpi = i43;
                }
            }
        }
        Configuration configurationH = H(context, iT, configuration);
        i.c cVar = new i.c(context, xyz.aethersx2.custom.R.style.Theme_AppCompat_Empty);
        cVar.a(configurationH);
        try {
            z3 = context.getTheme() != null;
        } catch (NullPointerException unused3) {
        }
        if (z3) {
            Resources.Theme theme = cVar.getTheme();
            if (Build.VERSION.SDK_INT >= 29) {
                theme.rebase();
            } else {
                synchronized (a0.c.f19a) {
                    if (!a0.c.f21c) {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                            a0.c.f20b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e4) {
                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e4);
                        }
                        a0.c.f21c = true;
                    }
                    Method method = a0.c.f20b;
                    if (method != null) {
                        try {
                            method.invoke(theme, new Object[0]);
                        } catch (IllegalAccessException | InvocationTargetException e5) {
                            Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e5);
                            a0.c.f20b = null;
                        }
                    }
                }
            }
        }
        return cVar;
    }

    @Override // e.g
    public <T extends View> T f(int i3) {
        L();
        return (T) this.f3382i.findViewById(i3);
    }

    @Override // e.g
    public int g() {
        return this.P;
    }

    @Override // e.g
    public MenuInflater h() {
        if (this.f3386m == null) {
            R();
            e.a aVar = this.f3385l;
            this.f3386m = new i.g(aVar != null ? aVar.e() : this.f3381h);
        }
        return this.f3386m;
    }

    @Override // e.g
    public e.a i() {
        R();
        return this.f3385l;
    }

    @Override // e.g
    public void j() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f3381h);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof h) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // e.g
    public void k() {
        R();
        e.a aVar = this.f3385l;
        if (aVar == null || !aVar.f()) {
            S(0);
        }
    }

    @Override // e.g
    public void l(Configuration configuration) {
        if (this.C && this.f3396w) {
            R();
            e.a aVar = this.f3385l;
            if (aVar != null) {
                aVar.g(configuration);
            }
        }
        androidx.appcompat.widget.j jVarA = androidx.appcompat.widget.j.a();
        Context context = this.f3381h;
        synchronized (jVarA) {
            r0 r0Var = jVarA.f698a;
            synchronized (r0Var) {
                o.e<WeakReference<Drawable.ConstantState>> eVar = r0Var.f784d.get(context);
                if (eVar != null) {
                    eVar.a();
                }
            }
        }
        C(false);
    }

    @Override // e.g
    public void m(Bundle bundle) {
        this.L = true;
        C(false);
        M();
        Object obj = this.f3380g;
        if (obj instanceof Activity) {
            String strC = null;
            try {
                Activity activity = (Activity) obj;
                try {
                    strC = y.e.c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e4) {
                    throw new IllegalArgumentException(e4);
                }
            } catch (IllegalArgumentException unused) {
            }
            if (strC != null) {
                e.a aVar = this.f3385l;
                if (aVar == null) {
                    this.Y = true;
                } else {
                    aVar.l(true);
                }
            }
            synchronized (e.g.f3373f) {
                e.g.t(this);
                e.g.f3372e.add(new WeakReference<>(this));
            }
        }
        this.M = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    @Override // e.g
    public void n() {
        if (this.f3380g instanceof Activity) {
            synchronized (e.g.f3373f) {
                e.g.t(this);
            }
        }
        if (this.V) {
            this.f3382i.getDecorView().removeCallbacks(this.X);
        }
        this.N = false;
        this.O = true;
        if (this.P != -100) {
            Object obj = this.f3380g;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f3374c0.put(this.f3380g.getClass().getName(), Integer.valueOf(this.P));
            } else {
                f3374c0.remove(this.f3380g.getClass().getName());
            }
        } else {
            f3374c0.remove(this.f3380g.getClass().getName());
        }
        e.a aVar = this.f3385l;
        if (aVar != null) {
            aVar.h();
        }
        f fVar = this.T;
        if (fVar != null) {
            fVar.a();
        }
        f fVar2 = this.U;
        if (fVar2 != null) {
            fVar2.a();
        }
    }

    @Override // e.g
    public void o(Bundle bundle) {
        L();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View sVar;
        if (this.f3379b0 == null) {
            String string = this.f3381h.obtainStyledAttributes(d.b.f3291j).getString(116);
            if (string == null) {
                this.f3379b0 = new n();
            } else {
                try {
                    this.f3379b0 = (n) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f3379b0 = new n();
                }
            }
        }
        n nVar = this.f3379b0;
        int i3 = e1.f651a;
        Objects.requireNonNull(nVar);
        byte b4 = 4;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.b.f3306y, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        Context cVar = (resourceId == 0 || ((context instanceof i.c) && ((i.c) context).f3970a == resourceId)) ? context : new i.c(context, resourceId);
        Objects.requireNonNull(str);
        switch (str.hashCode()) {
            case -1946472170:
                b4 = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b4 = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b4 = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b4 = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b4 = -1;
                }
                break;
            case -658531749:
                b4 = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b4 = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b4 = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b4 = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b4 = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b4 = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b4 = !str.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b4 = !str.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b4 = !str.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b4 = -1;
                break;
        }
        View view2 = null;
        switch (b4) {
            case 0:
                sVar = new androidx.appcompat.widget.s(cVar, attributeSet);
                break;
            case 1:
                sVar = new androidx.appcompat.widget.h(cVar, attributeSet);
                break;
            case 2:
                sVar = new androidx.appcompat.widget.o(cVar, attributeSet);
                break;
            case 3:
                sVar = nVar.e(cVar, attributeSet);
                nVar.g(sVar, str);
                break;
            case 4:
                sVar = new androidx.appcompat.widget.l(cVar, attributeSet);
                break;
            case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                sVar = new AppCompatSeekBar(cVar, attributeSet);
                break;
            case 6:
                sVar = new w(cVar, attributeSet, xyz.aethersx2.custom.R.attr.spinnerStyle);
                break;
            case 7:
                sVar = nVar.d(cVar, attributeSet);
                nVar.g(sVar, str);
                break;
            case FileHelper.FILESYSTEM_FIND_FOLDERS /* 8 */:
                sVar = new c0(cVar, attributeSet);
                break;
            case 9:
                sVar = new androidx.appcompat.widget.n(cVar, attributeSet, 0);
                break;
            case 10:
                sVar = nVar.a(cVar, attributeSet);
                nVar.g(sVar, str);
                break;
            case 11:
                sVar = nVar.c(cVar, attributeSet);
                nVar.g(sVar, str);
                break;
            case 12:
                sVar = new androidx.appcompat.widget.k(cVar, attributeSet);
                break;
            case 13:
                sVar = nVar.b(cVar, attributeSet);
                nVar.g(sVar, str);
                break;
            default:
                sVar = null;
                break;
        }
        if (sVar == null && context != cVar) {
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                Object[] objArr = nVar.f3443a;
                objArr[0] = cVar;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i4 = 0;
                    while (true) {
                        String[] strArr = n.f3441d;
                        if (i4 >= strArr.length) {
                            Object[] objArr2 = nVar.f3443a;
                            objArr2[0] = null;
                            objArr2[1] = null;
                            break;
                        }
                        View viewF = nVar.f(cVar, str, strArr[i4]);
                        if (viewF != null) {
                            Object[] objArr3 = nVar.f3443a;
                            objArr3[0] = null;
                            objArr3[1] = null;
                            view2 = viewF;
                            break;
                        }
                        i4++;
                    }
                } else {
                    View viewF2 = nVar.f(cVar, str, null);
                    Object[] objArr4 = nVar.f3443a;
                    objArr4[0] = null;
                    objArr4[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused) {
                Object[] objArr5 = nVar.f3443a;
                objArr5[0] = null;
                objArr5[1] = null;
            } catch (Throwable th2) {
                Object[] objArr6 = nVar.f3443a;
                objArr6[0] = null;
                objArr6[1] = null;
                throw th2;
            }
            sVar = view2;
        }
        if (sVar != null) {
            Context context2 = sVar.getContext();
            if (context2 instanceof ContextWrapper) {
                WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                if (sVar.hasOnClickListeners()) {
                    TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, n.f3440c);
                    String string2 = typedArrayObtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        sVar.setOnClickListener(new n.a(sVar, string2));
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                }
            }
        }
        return sVar;
    }

    @Override // e.g
    public void p() {
        R();
        e.a aVar = this.f3385l;
        if (aVar != null) {
            aVar.n(true);
        }
    }

    @Override // e.g
    public void q(Bundle bundle) {
    }

    @Override // e.g
    public void r() {
        this.N = true;
        d();
    }

    @Override // e.g
    public void s() {
        this.N = false;
        R();
        e.a aVar = this.f3385l;
        if (aVar != null) {
            aVar.n(false);
        }
    }

    @Override // e.g
    public boolean u(int i3) {
        if (i3 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i3 = 108;
        } else if (i3 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i3 = 109;
        }
        if (this.G && i3 == 108) {
            return false;
        }
        if (this.C && i3 == 1) {
            this.C = false;
        }
        if (i3 == 1) {
            Y();
            this.G = true;
            return true;
        }
        if (i3 == 2) {
            Y();
            this.A = true;
            return true;
        }
        if (i3 == 5) {
            Y();
            this.B = true;
            return true;
        }
        if (i3 == 10) {
            Y();
            this.E = true;
            return true;
        }
        if (i3 == 108) {
            Y();
            this.C = true;
            return true;
        }
        if (i3 != 109) {
            return this.f3382i.requestFeature(i3);
        }
        Y();
        this.D = true;
        return true;
    }

    @Override // e.g
    public void v(int i3) {
        L();
        ViewGroup viewGroup = (ViewGroup) this.f3397x.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f3381h).inflate(i3, viewGroup);
        this.f3383j.f4031d.onContentChanged();
    }

    @Override // e.g
    public void w(View view) {
        L();
        ViewGroup viewGroup = (ViewGroup) this.f3397x.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f3383j.f4031d.onContentChanged();
    }

    @Override // e.g
    public void x(View view, ViewGroup.LayoutParams layoutParams) {
        L();
        ViewGroup viewGroup = (ViewGroup) this.f3397x.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f3383j.f4031d.onContentChanged();
    }

    @Override // e.g
    public void z(Toolbar toolbar) {
        if (this.f3380g instanceof Activity) {
            R();
            e.a aVar = this.f3385l;
            if (aVar instanceof s) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f3386m = null;
            if (aVar != null) {
                aVar.h();
            }
            if (toolbar != null) {
                Object obj = this.f3380g;
                p pVar = new p(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : this.f3387n, this.f3383j);
                this.f3385l = pVar;
                this.f3382i.setCallback(pVar.f3452c);
            } else {
                this.f3385l = null;
                this.f3382i.setCallback(this.f3383j);
            }
            k();
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}

package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class q extends ComponentActivity implements y.a.InterfaceC0084a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final w f1475k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.lifecycle.h f1476l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1477m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1478n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1479o;

    public class a extends y<q> implements androidx.lifecycle.t, androidx.activity.f, androidx.activity.result.f, f0 {
        public a() {
            super(q.this);
        }

        @Override // androidx.lifecycle.g
        public androidx.lifecycle.d a() {
            return q.this.f1476l;
        }

        @Override // androidx.fragment.app.f0
        public void b(b0 b0Var, n nVar) {
            Objects.requireNonNull(q.this);
        }

        @Override // androidx.fragment.app.v
        public View c(int i3) {
            return q.this.findViewById(i3);
        }

        @Override // androidx.activity.f
        public OnBackPressedDispatcher d() {
            return q.this.f83i;
        }

        @Override // androidx.lifecycle.t
        public androidx.lifecycle.s f() {
            return q.this.f();
        }

        @Override // androidx.fragment.app.v
        public boolean g() {
            Window window = q.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.activity.result.f
        public androidx.activity.result.e h() {
            return q.this.f84j;
        }

        @Override // androidx.fragment.app.y
        public void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            q.this.dump(str, null, printWriter, strArr);
        }

        @Override // androidx.fragment.app.y
        public q j() {
            return q.this;
        }

        @Override // androidx.fragment.app.y
        public LayoutInflater k() {
            return q.this.getLayoutInflater().cloneInContext(q.this);
        }

        @Override // androidx.fragment.app.y
        public boolean l(n nVar) {
            return !q.this.isFinishing();
        }

        @Override // androidx.fragment.app.y
        public void m() {
            q.this.q();
        }
    }

    public q() {
        a aVar = new a();
        d.a.c(aVar, "callbacks == null");
        this.f1475k = new w(aVar);
        this.f1476l = new androidx.lifecycle.h(this);
        this.f1479o = true;
        this.f81g.f2252b.b("android:support:fragments", new o(this));
        l(new p(this));
    }

    public static boolean p(b0 b0Var, androidx.lifecycle.d.c cVar) {
        androidx.lifecycle.d.c cVar2 = androidx.lifecycle.d.c.STARTED;
        boolean zP = false;
        for (n nVar : b0Var.f1242c.i()) {
            if (nVar != null) {
                y<?> yVar = nVar.f1422v;
                if ((yVar == null ? null : yVar.j()) != null) {
                    zP |= p(nVar.l(), cVar);
                }
                v0 v0Var = nVar.R;
                if (v0Var != null) {
                    v0Var.c();
                    if (v0Var.f1530e.f1612b.compareTo(cVar2) >= 0) {
                        androidx.lifecycle.h hVar = nVar.R.f1530e;
                        hVar.d("setCurrentState");
                        hVar.g(cVar);
                        zP = true;
                    }
                }
                if (nVar.Q.f1612b.compareTo(cVar2) >= 0) {
                    androidx.lifecycle.h hVar2 = nVar.Q;
                    hVar2.d("setCurrentState");
                    hVar2.g(cVar);
                    zP = true;
                }
            }
        }
        return zP;
    }

    @Override // y.a.InterfaceC0084a
    @Deprecated
    public final void b(int i3) {
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.f1477m);
        printWriter.print(" mResumed=");
        printWriter.print(this.f1478n);
        printWriter.print(" mStopped=");
        printWriter.print(this.f1479o);
        if (getApplication() != null) {
            v0.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
        }
        this.f1475k.f1532a.f1566g.y(str, fileDescriptor, printWriter, strArr);
    }

    public b0 o() {
        return this.f1475k.f1532a.f1566g;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i3, int i4, Intent intent) {
        this.f1475k.a();
        super.onActivityResult(i3, i4, intent);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f1475k.a();
        super.onConfigurationChanged(configuration);
        this.f1475k.f1532a.f1566g.k(configuration);
    }

    @Override // androidx.activity.ComponentActivity, y.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1476l.e(androidx.lifecycle.d.b.ON_CREATE);
        this.f1475k.f1532a.f1566g.m();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i3, Menu menu) {
        if (i3 != 0) {
            return super.onCreatePanelMenu(i3, menu);
        }
        boolean zOnCreatePanelMenu = super.onCreatePanelMenu(i3, menu);
        w wVar = this.f1475k;
        return zOnCreatePanelMenu | wVar.f1532a.f1566g.n(menu, getMenuInflater());
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = this.f1475k.f1532a.f1566g.f1245f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f1475k.f1532a.f1566g.o();
        this.f1476l.e(androidx.lifecycle.d.b.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.f1475k.f1532a.f1566g.p();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i3, MenuItem menuItem) {
        if (super.onMenuItemSelected(i3, menuItem)) {
            return true;
        }
        if (i3 == 0) {
            return this.f1475k.f1532a.f1566g.r(menuItem);
        }
        if (i3 != 6) {
            return false;
        }
        return this.f1475k.f1532a.f1566g.l(menuItem);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z3) {
        this.f1475k.f1532a.f1566g.q(z3);
    }

    @Override // android.app.Activity
    public void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        this.f1475k.a();
        super.onNewIntent(intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i3, Menu menu) {
        if (i3 == 0) {
            this.f1475k.f1532a.f1566g.s(menu);
        }
        super.onPanelClosed(i3, menu);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f1478n = false;
        this.f1475k.f1532a.f1566g.w(5);
        this.f1476l.e(androidx.lifecycle.d.b.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z3) {
        this.f1475k.f1532a.f1566g.u(z3);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.f1476l.e(androidx.lifecycle.d.b.ON_RESUME);
        b0 b0Var = this.f1475k.f1532a.f1566g;
        b0Var.B = false;
        b0Var.C = false;
        b0Var.J.f1314g = false;
        b0Var.w(7);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i3, View view, Menu menu) {
        return i3 == 0 ? super.onPreparePanel(0, view, menu) | this.f1475k.f1532a.f1566g.v(menu) : super.onPreparePanel(i3, view, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i3, String[] strArr, int[] iArr) {
        this.f1475k.a();
        super.onRequestPermissionsResult(i3, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.f1475k.a();
        super.onResume();
        this.f1478n = true;
        this.f1475k.f1532a.f1566g.C(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.f1475k.a();
        super.onStart();
        this.f1479o = false;
        if (!this.f1477m) {
            this.f1477m = true;
            b0 b0Var = this.f1475k.f1532a.f1566g;
            b0Var.B = false;
            b0Var.C = false;
            b0Var.J.f1314g = false;
            b0Var.w(4);
        }
        this.f1475k.f1532a.f1566g.C(true);
        this.f1476l.e(androidx.lifecycle.d.b.ON_START);
        b0 b0Var2 = this.f1475k.f1532a.f1566g;
        b0Var2.B = false;
        b0Var2.C = false;
        b0Var2.J.f1314g = false;
        b0Var2.w(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f1475k.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.f1479o = true;
        while (p(o(), androidx.lifecycle.d.c.CREATED)) {
        }
        b0 b0Var = this.f1475k.f1532a.f1566g;
        b0Var.C = true;
        b0Var.J.f1314g = true;
        b0Var.w(4);
        this.f1476l.e(androidx.lifecycle.d.b.ON_STOP);
    }

    @Deprecated
    public void q() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = this.f1475k.f1532a.f1566g.f1245f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }
}

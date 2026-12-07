package e;

import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.e0;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class p extends e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e0 f3450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Window.Callback f3452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList<e.a.b> f3455f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Runnable f3456g = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p pVar = p.this;
            Menu menuR = pVar.r();
            androidx.appcompat.view.menu.e eVar = menuR instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menuR : null;
            if (eVar != null) {
                eVar.y();
            }
            try {
                menuR.clear();
                if (!pVar.f3452c.onCreatePanelMenu(0, menuR) || !pVar.f3452c.onPreparePanel(0, null, menuR)) {
                    menuR.clear();
                }
            } finally {
                if (eVar != null) {
                    eVar.x();
                }
            }
        }
    }

    public class b implements Toolbar.f {
        public b() {
        }
    }

    public final class c implements androidx.appcompat.view.menu.i.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f3459d;

        public c() {
        }

        @Override // androidx.appcompat.view.menu.i.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z3) {
            if (this.f3459d) {
                return;
            }
            this.f3459d = true;
            p.this.f3450a.i();
            Window.Callback callback = p.this.f3452c;
            if (callback != null) {
                callback.onPanelClosed(108, eVar);
            }
            this.f3459d = false;
        }

        @Override // androidx.appcompat.view.menu.i.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callback = p.this.f3452c;
            if (callback == null) {
                return false;
            }
            callback.onMenuOpened(108, eVar);
            return true;
        }
    }

    public final class d implements androidx.appcompat.view.menu.e.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void a(androidx.appcompat.view.menu.e eVar) {
            p pVar = p.this;
            if (pVar.f3452c != null) {
                if (pVar.f3450a.e()) {
                    p.this.f3452c.onPanelClosed(108, eVar);
                } else if (p.this.f3452c.onPreparePanel(0, null, eVar)) {
                    p.this.f3452c.onMenuOpened(108, eVar);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean b(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            return false;
        }
    }

    public class e extends i.i {
        public e(Window.Callback callback) {
            super(callback);
        }

        @Override // i.i, android.view.Window.Callback
        public View onCreatePanelView(int i3) {
            return i3 == 0 ? new View(p.this.f3450a.g()) : this.f4031d.onCreatePanelView(i3);
        }

        @Override // android.view.Window.Callback
        public boolean onPreparePanel(int i3, View view, Menu menu) {
            boolean zOnPreparePanel = this.f4031d.onPreparePanel(i3, view, menu);
            if (zOnPreparePanel) {
                p pVar = p.this;
                if (!pVar.f3451b) {
                    pVar.f3450a.d();
                    p.this.f3451b = true;
                }
            }
            return zOnPreparePanel;
        }
    }

    public p(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.f3450a = new d1(toolbar, false);
        e eVar = new e(callback);
        this.f3452c = eVar;
        this.f3450a.setWindowCallback(eVar);
        toolbar.setOnMenuItemClickListener(bVar);
        this.f3450a.setWindowTitle(charSequence);
    }

    @Override // e.a
    public boolean a() {
        return this.f3450a.h();
    }

    @Override // e.a
    public boolean b() {
        if (!this.f3450a.p()) {
            return false;
        }
        this.f3450a.collapseActionView();
        return true;
    }

    @Override // e.a
    public void c(boolean z3) {
        if (z3 == this.f3454e) {
            return;
        }
        this.f3454e = z3;
        int size = this.f3455f.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f3455f.get(i3).a(z3);
        }
    }

    @Override // e.a
    public int d() {
        return this.f3450a.l();
    }

    @Override // e.a
    public Context e() {
        return this.f3450a.g();
    }

    @Override // e.a
    public boolean f() {
        this.f3450a.s().removeCallbacks(this.f3456g);
        ViewGroup viewGroupS = this.f3450a.s();
        Runnable runnable = this.f3456g;
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        viewGroupS.postOnAnimation(runnable);
        return true;
    }

    @Override // e.a
    public void g(Configuration configuration) {
    }

    @Override // e.a
    public void h() {
        this.f3450a.s().removeCallbacks(this.f3456g);
    }

    @Override // e.a
    public boolean i(int i3, KeyEvent keyEvent) {
        Menu menuR = r();
        if (menuR == null) {
            return false;
        }
        menuR.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuR.performShortcut(i3, keyEvent, 0);
    }

    @Override // e.a
    public boolean j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            this.f3450a.a();
        }
        return true;
    }

    @Override // e.a
    public boolean k() {
        return this.f3450a.a();
    }

    @Override // e.a
    public void l(boolean z3) {
    }

    @Override // e.a
    public void m(boolean z3) {
        this.f3450a.w(((z3 ? 4 : 0) & 4) | ((-5) & this.f3450a.l()));
    }

    @Override // e.a
    public void n(boolean z3) {
    }

    @Override // e.a
    public void o(int i3) {
        e0 e0Var = this.f3450a;
        e0Var.setTitle(i3 != 0 ? e0Var.g().getText(i3) : null);
    }

    @Override // e.a
    public void p(CharSequence charSequence) {
        this.f3450a.setWindowTitle(charSequence);
    }

    public final Menu r() {
        if (!this.f3453d) {
            this.f3450a.j(new c(), new d());
            this.f3453d = true;
        }
        return this.f3450a.o();
    }
}

package i;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class d extends a implements androidx.appcompat.view.menu.e.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f3975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ActionBarContextView f3976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a.InterfaceC0053a f3977h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WeakReference<View> f3978i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3979j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.appcompat.view.menu.e f3980k;

    public d(Context context, ActionBarContextView actionBarContextView, a.InterfaceC0053a interfaceC0053a, boolean z3) {
        this.f3975f = context;
        this.f3976g = actionBarContextView;
        this.f3977h = interfaceC0053a;
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(actionBarContextView.getContext());
        eVar.f296l = 1;
        this.f3980k = eVar;
        eVar.f289e = this;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void a(androidx.appcompat.view.menu.e eVar) {
        i();
        androidx.appcompat.widget.c cVar = this.f3976g.f565g;
        if (cVar != null) {
            cVar.q();
        }
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean b(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        return this.f3977h.b(this, menuItem);
    }

    @Override // i.a
    public void c() {
        if (this.f3979j) {
            return;
        }
        this.f3979j = true;
        this.f3976g.sendAccessibilityEvent(32);
        this.f3977h.c(this);
    }

    @Override // i.a
    public View d() {
        WeakReference<View> weakReference = this.f3978i;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // i.a
    public Menu e() {
        return this.f3980k;
    }

    @Override // i.a
    public MenuInflater f() {
        return new g(this.f3976g.getContext());
    }

    @Override // i.a
    public CharSequence g() {
        return this.f3976g.getSubtitle();
    }

    @Override // i.a
    public CharSequence h() {
        return this.f3976g.getTitle();
    }

    @Override // i.a
    public void i() {
        this.f3977h.a(this, this.f3980k);
    }

    @Override // i.a
    public boolean j() {
        return this.f3976g.f395v;
    }

    @Override // i.a
    public void k(View view) {
        this.f3976g.setCustomView(view);
        this.f3978i = view != null ? new WeakReference<>(view) : null;
    }

    @Override // i.a
    public void l(int i3) {
        this.f3976g.setSubtitle(this.f3975f.getString(i3));
    }

    @Override // i.a
    public void m(CharSequence charSequence) {
        this.f3976g.setSubtitle(charSequence);
    }

    @Override // i.a
    public void n(int i3) {
        this.f3976g.setTitle(this.f3975f.getString(i3));
    }

    @Override // i.a
    public void o(CharSequence charSequence) {
        this.f3976g.setTitle(charSequence);
    }

    @Override // i.a
    public void p(boolean z3) {
        this.f3969e = z3;
        this.f3976g.setTitleOptional(z3);
    }
}

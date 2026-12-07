package i;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class e extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i.a f3982b;

    public static class a implements i.a.InterfaceC0053a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ActionMode.Callback f3983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f3984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList<e> f3985c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final o.h<Menu, Menu> f3986d = new o.h<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f3984b = context;
            this.f3983a = callback;
        }

        @Override // i.a.InterfaceC0053a
        public boolean a(i.a aVar, Menu menu) {
            return this.f3983a.onPrepareActionMode(e(aVar), f(menu));
        }

        @Override // i.a.InterfaceC0053a
        public boolean b(i.a aVar, MenuItem menuItem) {
            return this.f3983a.onActionItemClicked(e(aVar), new j.c(this.f3984b, (d0.b) menuItem));
        }

        @Override // i.a.InterfaceC0053a
        public void c(i.a aVar) {
            this.f3983a.onDestroyActionMode(e(aVar));
        }

        @Override // i.a.InterfaceC0053a
        public boolean d(i.a aVar, Menu menu) {
            return this.f3983a.onCreateActionMode(e(aVar), f(menu));
        }

        public ActionMode e(i.a aVar) {
            int size = this.f3985c.size();
            for (int i3 = 0; i3 < size; i3++) {
                e eVar = this.f3985c.get(i3);
                if (eVar != null && eVar.f3982b == aVar) {
                    return eVar;
                }
            }
            e eVar2 = new e(this.f3984b, aVar);
            this.f3985c.add(eVar2);
            return eVar2;
        }

        public final Menu f(Menu menu) {
            Menu orDefault = this.f3986d.getOrDefault(menu, null);
            if (orDefault != null) {
                return orDefault;
            }
            j.e eVar = new j.e(this.f3984b, (d0.a) menu);
            this.f3986d.put(menu, eVar);
            return eVar;
        }
    }

    public e(Context context, i.a aVar) {
        this.f3981a = context;
        this.f3982b = aVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f3982b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f3982b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new j.e(this.f3981a, (d0.a) this.f3982b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f3982b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f3982b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f3982b.f3968d;
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f3982b.h();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f3982b.f3969e;
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f3982b.i();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f3982b.j();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f3982b.k(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f3982b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f3982b.f3968d = obj;
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f3982b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z3) {
        this.f3982b.p(z3);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i3) {
        this.f3982b.l(i3);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i3) {
        this.f3982b.n(i3);
    }
}

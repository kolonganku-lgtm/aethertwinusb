package i;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3969e;

    /* JADX INFO: renamed from: i.a$a, reason: collision with other inner class name */
    public interface InterfaceC0053a {
        boolean a(a aVar, Menu menu);

        boolean b(a aVar, MenuItem menuItem);

        void c(a aVar);

        boolean d(a aVar, Menu menu);
    }

    public abstract void c();

    public abstract View d();

    public abstract Menu e();

    public abstract MenuInflater f();

    public abstract CharSequence g();

    public abstract CharSequence h();

    public abstract void i();

    public abstract boolean j();

    public abstract void k(View view);

    public abstract void l(int i3);

    public abstract void m(CharSequence charSequence);

    public abstract void n(int i3);

    public abstract void o(CharSequence charSequence);

    public abstract void p(boolean z3);
}

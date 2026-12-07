package e;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.e1;
import java.util.ArrayList;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class e extends androidx.fragment.app.q implements f {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public g f3370p;

    public e() {
        this.f81g.f2252b.b("androidx:appcompat", new c(this));
        l(new d(this));
    }

    private void n() {
        getWindow().getDecorView().setTag(R.id.view_tree_lifecycle_owner, this);
        getWindow().getDecorView().setTag(R.id.view_tree_view_model_store_owner, this);
        getWindow().getDecorView().setTag(R.id.view_tree_saved_state_registry_owner, this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        n();
        r().c(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(r().e(context));
    }

    @Override // e.f
    public void c(i.a aVar) {
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        a aVarS = s();
        if (getWindow().hasFeature(0)) {
            if (aVarS == null || !aVarS.a()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // y.d, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        a aVarS = s();
        if (keyCode == 82 && aVarS != null && aVarS.j(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i3) {
        return (T) r().f(i3);
    }

    @Override // e.f
    public void g(i.a aVar) {
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return r().h();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        int i3 = e1.f651a;
        return super.getResources();
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        r().k();
    }

    @Override // e.f
    public i.a j(i.a.InterfaceC0053a interfaceC0053a) {
        return null;
    }

    @Override // androidx.fragment.app.q, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        r().l(configuration);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
    }

    @Override // androidx.fragment.app.q, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        r().n();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i3, KeyEvent keyEvent) {
        return super.onKeyDown(i3, keyEvent);
    }

    @Override // androidx.fragment.app.q, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i3, MenuItem menuItem) {
        Intent intentA;
        if (super.onMenuItemSelected(i3, menuItem)) {
            return true;
        }
        a aVarS = s();
        if (menuItem.getItemId() == 16908332 && aVarS != null && (aVarS.d() & 4) != 0 && (intentA = y.e.a(this)) != null) {
            if (!shouldUpRecreateTask(intentA)) {
                navigateUpTo(intentA);
                return true;
            }
            ArrayList arrayList = new ArrayList();
            Intent intentT = t();
            if (intentT == null) {
                intentT = y.e.a(this);
            }
            if (intentT != null) {
                ComponentName component = intentT.getComponent();
                if (component == null) {
                    component = intentT.resolveActivity(getPackageManager());
                }
                int size = arrayList.size();
                try {
                    Intent intentB = y.e.b(this, component);
                    while (intentB != null) {
                        arrayList.add(size, intentB);
                        intentB = y.e.b(this, intentB.getComponent());
                    }
                    arrayList.add(intentT);
                } catch (PackageManager.NameNotFoundException e4) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e4);
                }
            }
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            Object obj = z.a.f5284a;
            startActivities(intentArr, null);
            try {
                int i4 = y.a.f5221b;
                finishAffinity();
                return true;
            } catch (IllegalStateException unused) {
                finish();
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i3, Menu menu) {
        return super.onMenuOpened(i3, menu);
    }

    @Override // androidx.fragment.app.q, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i3, Menu menu) {
        super.onPanelClosed(i3, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        r().o(bundle);
    }

    @Override // androidx.fragment.app.q, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        r().p();
    }

    @Override // androidx.fragment.app.q, android.app.Activity
    public void onStart() {
        super.onStart();
        r().r();
    }

    @Override // androidx.fragment.app.q, android.app.Activity
    public void onStop() {
        super.onStop();
        r().s();
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i3) {
        super.onTitleChanged(charSequence, i3);
        r().B(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        a aVarS = s();
        if (getWindow().hasFeature(0)) {
            if (aVarS == null || !aVarS.k()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.fragment.app.q
    public void q() {
        r().k();
    }

    public g r() {
        if (this.f3370p == null) {
            int i3 = g.f3371d;
            this.f3370p = new h(this, null, this, this);
        }
        return this.f3370p;
    }

    public a s() {
        return r().i();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i3) {
        n();
        r().v(i3);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i3) {
        super.setTheme(i3);
        r().A(i3);
    }

    public Intent t() {
        return y.e.a(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        n();
        r().w(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        n();
        r().x(view, layoutParams);
    }
}

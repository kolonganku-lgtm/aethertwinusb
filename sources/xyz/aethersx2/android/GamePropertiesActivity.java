package xyz.aethersx2.android;

import android.os.Bundle;
import android.view.MenuItem;
import e3.k;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class GamePropertiesActivity extends k {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public GameListEntry f5034t;

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, y.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(null);
        String stringExtra = getIntent().getStringExtra("path");
        if (stringExtra == null || stringExtra.isEmpty()) {
            finish();
            return;
        }
        GameListEntry gameListEntry = NativeLibrary.getGameListEntry(stringExtra);
        this.f5034t = gameListEntry;
        if (gameListEntry == null) {
            finish();
            return;
        }
        setContentView(R.layout.settings_activity);
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(o());
        aVar.g(R.id.settings, new f(this.f5034t));
        aVar.d();
        e.a aVarS = s();
        if (aVarS != null) {
            aVarS.m(true);
        }
        setTitle(this.f5034t.getTitle());
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }
}

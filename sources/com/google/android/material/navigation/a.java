package com.google.android.material.navigation;

import android.view.MenuItem;
import androidx.appcompat.view.menu.e;
import e3.s;
import xyz.aethersx2.android.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class a implements e.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NavigationView f3035d;

    public a(NavigationView navigationView) {
        this.f3035d = navigationView;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void a(e eVar) {
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean b(e eVar, MenuItem menuItem) {
        NavigationView.a aVar = this.f3035d.f3029k;
        return aVar != null && MainActivity.u((MainActivity) ((s) aVar).f3690b, menuItem);
    }
}

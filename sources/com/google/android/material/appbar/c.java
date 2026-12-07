package com.google.android.material.appbar;

import android.view.View;
import j0.d;

/* JADX INFO: loaded from: classes.dex */
public class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f2677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2678b;

    public c(AppBarLayout.BaseBehavior baseBehavior, AppBarLayout appBarLayout, boolean z3) {
        this.f2677a = appBarLayout;
        this.f2678b = z3;
    }

    @Override // j0.d
    public boolean a(View view, d.a aVar) {
        this.f2677a.setExpanded(this.f2678b);
        return true;
    }
}

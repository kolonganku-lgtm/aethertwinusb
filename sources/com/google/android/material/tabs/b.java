package com.google.android.material.tabs;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class b implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f3100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TabLayout.h f3101b;

    public b(TabLayout.h hVar, View view) {
        this.f3101b = hVar;
        this.f3100a = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        if (this.f3100a.getVisibility() == 0) {
            this.f3101b.e(this.f3100a);
        }
    }
}

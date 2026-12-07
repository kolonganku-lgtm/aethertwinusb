package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public interface d<S> extends Parcelable {
    S a();

    boolean b();

    void c(long j3);

    String d(Context context);

    View e(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, a aVar, w<S> wVar);

    int f(Context context);

    Collection<h0.b<Long, Long>> g();

    Collection<Long> h();
}

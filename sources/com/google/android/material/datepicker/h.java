package com.google.android.material.datepicker;

import android.graphics.Canvas;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class h extends RecyclerView.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f2893a;

    public h(g gVar) {
        this.f2893a = gVar;
        a0.e();
        a0.e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void e(Canvas canvas, RecyclerView recyclerView, RecyclerView.y yVar) {
        if ((recyclerView.getAdapter() instanceof c0) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            Iterator<h0.b<Long, Long>> it = this.f2893a.Z.g().iterator();
            while (it.hasNext()) {
                Objects.requireNonNull(it.next());
            }
        }
    }
}

package com.google.android.material.datepicker;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: loaded from: classes.dex */
public class j extends RecyclerView.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f2895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f2896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f2897c;

    public j(g gVar, v vVar, MaterialButton materialButton) {
        this.f2897c = gVar;
        this.f2895a = vVar;
        this.f2896b = materialButton;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public void a(RecyclerView recyclerView, int i3) {
        if (i3 == 0) {
            recyclerView.announceForAccessibility(this.f2896b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public void b(RecyclerView recyclerView, int i3, int i4) {
        int iV0 = i3 < 0 ? this.f2897c.s0().V0() : this.f2897c.s0().X0();
        this.f2897c.f2883b0 = this.f2895a.n(iV0);
        MaterialButton materialButton = this.f2896b;
        v vVar = this.f2895a;
        materialButton.setText(vVar.f2938d.f2846d.o(iV0).n(vVar.f2937c));
    }
}

package androidx.appcompat.app;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public class c implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlertController.RecycleListView f192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AlertController f193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AlertController.b f194f;

    public c(AlertController.b bVar, AlertController.RecycleListView recycleListView, AlertController alertController) {
        this.f194f = bVar;
        this.f192d = recycleListView;
        this.f193e = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j3) {
        boolean[] zArr = this.f194f.f182t;
        if (zArr != null) {
            zArr[i3] = this.f192d.isItemChecked(i3);
        }
        this.f194f.f186x.onClick(this.f193e.f135b, i3, this.f192d.isItemChecked(i3));
    }
}

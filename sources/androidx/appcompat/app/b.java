package androidx.appcompat.app;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public class b implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlertController f190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AlertController.b f191e;

    public b(AlertController.b bVar, AlertController alertController) {
        this.f191e = bVar;
        this.f190d = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j3) {
        this.f191e.f180r.onClick(this.f190d.f135b, i3);
        if (this.f191e.f184v) {
            return;
        }
        this.f190d.f135b.dismiss();
    }
}

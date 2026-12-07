package androidx.appcompat.app;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* JADX INFO: loaded from: classes.dex */
public class a extends ArrayAdapter<CharSequence> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlertController.RecycleListView f188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AlertController.b f189e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AlertController.b bVar, Context context, int i3, int i4, CharSequence[] charSequenceArr, AlertController.RecycleListView recycleListView) {
        super(context, i3, i4, charSequenceArr);
        this.f189e = bVar;
        this.f188d = recycleListView;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i3, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i3, view, viewGroup);
        boolean[] zArr = this.f189e.f182t;
        if (zArr != null && zArr[i3]) {
            this.f188d.setItemChecked(i3, true);
        }
        return view2;
    }
}

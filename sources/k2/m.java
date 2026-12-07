package k2;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.l0;

/* JADX INFO: loaded from: classes.dex */
public class m implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f4285d;

    public m(n nVar) {
        this.f4285d = nVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j3) {
        Object item;
        if (i3 < 0) {
            l0 l0Var = this.f4285d.f4286g;
            item = !l0Var.a() ? null : l0Var.f729f.getSelectedItem();
        } else {
            item = this.f4285d.getAdapter().getItem(i3);
        }
        n.a(this.f4285d, item);
        AdapterView.OnItemClickListener onItemClickListener = this.f4285d.getOnItemClickListener();
        if (onItemClickListener != null) {
            if (view == null || i3 < 0) {
                l0 l0Var2 = this.f4285d.f4286g;
                view = l0Var2.a() ? l0Var2.f729f.getSelectedView() : null;
                l0 l0Var3 = this.f4285d.f4286g;
                i3 = !l0Var3.a() ? -1 : l0Var3.f729f.getSelectedItemPosition();
                l0 l0Var4 = this.f4285d.f4286g;
                j3 = !l0Var4.a() ? Long.MIN_VALUE : l0Var4.f729f.getSelectedItemId();
            }
            onItemClickListener.onItemClick(this.f4285d.f4286g.f729f, view, i3, j3);
        }
        this.f4285d.f4286g.dismiss();
    }
}

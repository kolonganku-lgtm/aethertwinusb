package androidx.appcompat.widget;

import android.R;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public class c1 implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j.a f621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f622e;

    public c1(d1 d1Var) {
        this.f622e = d1Var;
        this.f621d = new j.a(d1Var.f626a.getContext(), 0, R.id.home, 0, d1Var.f634i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        d1 d1Var = this.f622e;
        Window.Callback callback = d1Var.f637l;
        if (callback == null || !d1Var.f638m) {
            return;
        }
        callback.onMenuItemSelected(0, this.f621d);
    }
}

package androidx.appcompat.widget;

import android.widget.PopupWindow;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class p0 implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f767d;

    public p0(q0 q0Var) {
        this.f767d = q0Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        Objects.requireNonNull(this.f767d);
    }
}

package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class v extends i0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ w.d f808m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ w f809n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, View view, w.d dVar) {
        super(view);
        this.f809n = wVar;
        this.f808m = dVar;
    }

    @Override // androidx.appcompat.widget.i0
    public j.f b() {
        return this.f808m;
    }

    @Override // androidx.appcompat.widget.i0
    @SuppressLint({"SyntheticAccessor"})
    public boolean c() {
        if (this.f809n.getInternalPopup().a()) {
            return true;
        }
        this.f809n.b();
        return true;
    }
}

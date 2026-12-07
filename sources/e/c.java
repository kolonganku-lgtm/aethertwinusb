package e;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class c implements androidx.savedstate.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f3368a;

    public c(e eVar) {
        this.f3368a = eVar;
    }

    @Override // androidx.savedstate.a.b
    public Bundle a() {
        Bundle bundle = new Bundle();
        this.f3368a.r().q(bundle);
        return bundle;
    }
}

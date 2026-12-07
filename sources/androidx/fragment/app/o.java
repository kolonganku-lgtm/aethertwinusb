package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class o implements androidx.savedstate.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f1454a;

    public o(q qVar) {
        this.f1454a = qVar;
    }

    @Override // androidx.savedstate.a.b
    public Bundle a() {
        Bundle bundle = new Bundle();
        while (q.p(this.f1454a.o(), androidx.lifecycle.d.c.CREATED)) {
        }
        this.f1454a.f1476l.e(androidx.lifecycle.d.b.ON_STOP);
        Parcelable parcelableA0 = this.f1454a.f1475k.f1532a.f1566g.a0();
        if (parcelableA0 != null) {
            bundle.putParcelable("android:support:fragments", parcelableA0);
        }
        return bundle;
    }
}

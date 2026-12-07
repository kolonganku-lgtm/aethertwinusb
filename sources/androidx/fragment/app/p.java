package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class p implements b.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f1462a;

    public p(q qVar) {
        this.f1462a = qVar;
    }

    @Override // b.b
    public void a(Context context) {
        y<?> yVar = this.f1462a.f1475k.f1532a;
        yVar.f1566g.b(yVar, yVar, null);
        Bundle bundleA = this.f1462a.f81g.f2252b.a("android:support:fragments");
        if (bundleA != null) {
            Parcelable parcelable = bundleA.getParcelable("android:support:fragments");
            y<?> yVar2 = this.f1462a.f1475k.f1532a;
            if (!(yVar2 instanceof androidx.lifecycle.t)) {
                throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
            }
            yVar2.f1566g.Z(parcelable);
        }
    }
}

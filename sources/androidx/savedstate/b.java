package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.d;
import androidx.lifecycle.e;
import androidx.lifecycle.g;
import androidx.lifecycle.h;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f2251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f2252b = new a();

    public b(c cVar) {
        this.f2251a = cVar;
    }

    public void a(Bundle bundle) {
        d dVarA = this.f2251a.a();
        if (((h) dVarA).f1612b != d.c.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        dVarA.a(new Recreator(this.f2251a));
        final a aVar = this.f2252b;
        if (aVar.f2248c) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        if (bundle != null) {
            aVar.f2247b = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
        }
        dVarA.a(new e() { // from class: androidx.savedstate.SavedStateRegistry$1
            @Override // androidx.lifecycle.e
            public void g(g gVar, d.b bVar) {
                if (bVar == d.b.ON_START) {
                    aVar.f2250e = true;
                } else if (bVar == d.b.ON_STOP) {
                    aVar.f2250e = false;
                }
            }
        });
        aVar.f2248c = true;
    }

    public void b(Bundle bundle) {
        a aVar = this.f2252b;
        Objects.requireNonNull(aVar);
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = aVar.f2247b;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        l.b<String, a.b>.d dVarB = aVar.f2246a.b();
        while (dVarB.hasNext()) {
            Map.Entry entry = (Map.Entry) dVarB.next();
            bundle2.putBundle((String) entry.getKey(), ((a.b) entry.getValue()).a());
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}

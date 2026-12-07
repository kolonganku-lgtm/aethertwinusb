package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f2247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Recreator.a f2249d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l.b<String, b> f2246a = new l.b<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2250e = true;

    /* JADX INFO: renamed from: androidx.savedstate.a$a, reason: collision with other inner class name */
    public interface InterfaceC0025a {
        void a(c cVar);
    }

    public interface b {
        Bundle a();
    }

    public Bundle a(String str) {
        if (!this.f2248c) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f2247b;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        this.f2247b.remove(str);
        if (this.f2247b.isEmpty()) {
            this.f2247b = null;
        }
        return bundle2;
    }

    public void b(String str, b bVar) {
        if (this.f2246a.d(str, bVar) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public void c(Class<? extends InterfaceC0025a> cls) {
        if (!this.f2250e) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f2249d == null) {
            this.f2249d = new Recreator.a(this);
        }
        try {
            cls.getDeclaredConstructor(new Class[0]);
            Recreator.a aVar = this.f2249d;
            aVar.f2244a.add(cls.getName());
        } catch (NoSuchMethodException e4) {
            StringBuilder sbA = android.support.v4.media.b.a("Class");
            sbA.append(cls.getSimpleName());
            sbA.append(" must have default constructor in order to be automatically recreated");
            throw new IllegalArgumentException(sbA.toString(), e4);
        }
    }
}

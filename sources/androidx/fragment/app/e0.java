package androidx.fragment.app;

import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends androidx.lifecycle.o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.lifecycle.p f1308h = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1312e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, n> f1309b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, e0> f1310c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap<String, androidx.lifecycle.s> f1311d = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1313f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1314g = false;

    public class a implements androidx.lifecycle.p {
        @Override // androidx.lifecycle.p
        public <T extends androidx.lifecycle.o> T a(Class<T> cls) {
            return new e0(true);
        }
    }

    public e0(boolean z3) {
        this.f1312e = z3;
    }

    @Override // androidx.lifecycle.o
    public void a() {
        if (b0.N(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f1313f = true;
    }

    public void b(n nVar) {
        if (this.f1314g) {
            if (b0.N(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        if ((this.f1309b.remove(nVar.f1408h) != null) && b0.N(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + nVar);
        }
    }

    public boolean c(n nVar) {
        if (this.f1309b.containsKey(nVar.f1408h) && this.f1312e) {
            return this.f1313f;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e0.class != obj.getClass()) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f1309b.equals(e0Var.f1309b) && this.f1310c.equals(e0Var.f1310c) && this.f1311d.equals(e0Var.f1311d);
    }

    public int hashCode() {
        return this.f1311d.hashCode() + ((this.f1310c.hashCode() + (this.f1309b.hashCode() * 31)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<n> it = this.f1309b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f1310c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f1311d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}

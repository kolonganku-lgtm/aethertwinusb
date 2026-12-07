package androidx.navigation;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class g extends androidx.lifecycle.o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.lifecycle.p f1688c = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<UUID, androidx.lifecycle.s> f1689b = new HashMap<>();

    public class a implements androidx.lifecycle.p {
        @Override // androidx.lifecycle.p
        public <T extends androidx.lifecycle.o> T a(Class<T> cls) {
            return new g();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static g b(androidx.lifecycle.s sVar) {
        androidx.lifecycle.p pVar = f1688c;
        String canonicalName = g.class.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        String strA = i.f.a("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
        androidx.lifecycle.o oVarB = sVar.f1624a.get(strA);
        if (!g.class.isInstance(oVarB)) {
            oVarB = pVar instanceof androidx.lifecycle.q ? ((androidx.lifecycle.q) pVar).b(strA, g.class) : pVar.a(g.class);
            androidx.lifecycle.o oVarPut = sVar.f1624a.put(strA, oVarB);
            if (oVarPut != null) {
                oVarPut.a();
            }
        } else if (pVar instanceof androidx.lifecycle.r) {
            Objects.requireNonNull((androidx.lifecycle.r) pVar);
        }
        return (g) oVarB;
    }

    @Override // androidx.lifecycle.o
    public void a() {
        Iterator<androidx.lifecycle.s> it = this.f1689b.values().iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f1689b.clear();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NavControllerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} ViewModelStores (");
        Iterator<UUID> it = this.f1689b.keySet().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}

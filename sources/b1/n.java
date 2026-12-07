package b1;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f2460b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, Object> f2459a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<g> f2461c = new ArrayList<>();

    @Deprecated
    public n() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f2460b == nVar.f2460b && this.f2459a.equals(nVar.f2459a);
    }

    public int hashCode() {
        return this.f2459a.hashCode() + (this.f2460b.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sbA = android.support.v4.media.b.a("TransitionValues@");
        sbA.append(Integer.toHexString(hashCode()));
        sbA.append(":\n");
        String strA = i.f.a(sbA.toString() + "    view = " + this.f2460b + "\n", "    values:");
        for (String str : this.f2459a.keySet()) {
            strA = strA + "    " + str + ": " + this.f2459a.get(str) + "\n";
        }
        return strA;
    }

    public n(View view) {
        this.f2460b = view;
    }
}

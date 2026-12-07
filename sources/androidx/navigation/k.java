package androidx.navigation;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
@q.b("navigation")
public class k extends q<j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f1722a;

    public k(r rVar) {
        this.f1722a = rVar;
    }

    @Override // androidx.navigation.q
    public i a() {
        return new j(this);
    }

    @Override // androidx.navigation.q
    public i b(i iVar, Bundle bundle, n nVar, q.a aVar) {
        String str;
        j jVar = (j) iVar;
        int i3 = jVar.f1717m;
        if (i3 != 0) {
            i iVarG = jVar.g(i3, false);
            if (iVarG != null) {
                return this.f1722a.c(iVarG.f1703d).b(iVarG, iVarG.a(bundle), nVar, aVar);
            }
            if (jVar.f1718n == null) {
                jVar.f1718n = Integer.toString(jVar.f1717m);
            }
            throw new IllegalArgumentException(b0.c.a("navigation destination ", jVar.f1718n, " is not a direct child of this NavGraph"));
        }
        StringBuilder sbA = android.support.v4.media.b.a("no start destination defined via app:startDestination for ");
        int i4 = jVar.f1705f;
        if (i4 != 0) {
            if (jVar.f1706g == null) {
                jVar.f1706g = Integer.toString(i4);
            }
            str = jVar.f1706g;
        } else {
            str = "the root navigation";
        }
        sbA.append(str);
        throw new IllegalStateException(sbA.toString());
    }

    @Override // androidx.navigation.q
    public boolean e() {
        return true;
    }
}

package e;

import android.os.Build;
import android.view.View;
import i0.v;

/* JADX INFO: loaded from: classes.dex */
public class i implements i0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f3431a;

    public i(h hVar) {
        this.f3431a = hVar;
    }

    @Override // i0.k
    public v a(View view, v vVar) {
        v.d bVar;
        int iE = vVar.e();
        int iZ = this.f3431a.Z(vVar, null);
        if (iE != iZ) {
            int iC = vVar.c();
            int iD = vVar.d();
            int iB = vVar.b();
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                bVar = new v.c(vVar);
            } else {
                bVar = i3 >= 29 ? new v.b(vVar) : new v.a(vVar);
            }
            bVar.d(b0.b.a(iC, iZ, iD, iB));
            vVar = bVar.b();
        }
        return i0.o.j(view, vVar);
    }
}

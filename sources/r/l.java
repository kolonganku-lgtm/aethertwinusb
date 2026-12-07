package r;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class l extends e {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public ArrayList<e> f4702q0 = new ArrayList<>();

    @Override // r.e
    public void C() {
        this.f4702q0.clear();
        super.C();
    }

    @Override // r.e
    public void E(p.c cVar) {
        super.E(cVar);
        int size = this.f4702q0.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f4702q0.get(i3).E(cVar);
        }
    }

    public void Q() {
        ArrayList<e> arrayList = this.f4702q0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            e eVar = this.f4702q0.get(i3);
            if (eVar instanceof l) {
                ((l) eVar).Q();
            }
        }
    }
}

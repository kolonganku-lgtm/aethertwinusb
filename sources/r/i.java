package r;

import java.util.ArrayList;
import s.p;

/* JADX INFO: loaded from: classes.dex */
public class i extends e implements h {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public e[] f4699q0 = new e[4];

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f4700r0 = 0;

    public void Q(ArrayList<p> arrayList, int i3, p pVar) {
        for (int i4 = 0; i4 < this.f4700r0; i4++) {
            pVar.a(this.f4699q0[i4]);
        }
        for (int i5 = 0; i5 < this.f4700r0; i5++) {
            s.j.a(this.f4699q0[i5], i3, arrayList, pVar);
        }
    }

    @Override // r.h
    public void a(f fVar) {
    }
}

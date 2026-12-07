package s;

/* JADX INFO: loaded from: classes.dex */
public class h extends g {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4791m;

    public h(q qVar) {
        super(qVar);
        if (qVar instanceof m) {
            this.f4774e = g.a.HORIZONTAL_DIMENSION;
        } else {
            this.f4774e = g.a.VERTICAL_DIMENSION;
        }
    }

    @Override // s.g
    public void c(int i3) {
        if (this.f4779j) {
            return;
        }
        this.f4779j = true;
        this.f4776g = i3;
        for (d dVar : this.f4780k) {
            dVar.a(dVar);
        }
    }
}

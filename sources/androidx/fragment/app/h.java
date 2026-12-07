package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public class h implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0.d f1335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x0.d f1336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f1337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o.a f1338g;

    public h(c cVar, x0.d dVar, x0.d dVar2, boolean z3, o.a aVar) {
        this.f1335d = dVar;
        this.f1336e = dVar2;
        this.f1337f = z3;
        this.f1338g = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        q0.c(this.f1335d.f1548c, this.f1336e.f1548c, this.f1337f, this.f1338g, false);
    }
}

package f0;

/* JADX INFO: loaded from: classes.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f3724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3725e;

    public b(c cVar, m mVar, int i3) {
        this.f3724d = mVar;
        this.f3725e = i3;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f3724d;
        int i3 = this.f3725e;
        a0.b.a aVar = ((b0.d.a) mVar).f2378a;
        if (aVar != null) {
            aVar.d(i3);
        }
    }
}

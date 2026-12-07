package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public class k0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0.a f1378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f1379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0.a f1380f;

    public k0(q0.a aVar, n nVar, e0.a aVar2) {
        this.f1378d = aVar;
        this.f1379e = nVar;
        this.f1380f = aVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((b0.d) this.f1378d).a(this.f1379e, this.f1380f);
    }
}

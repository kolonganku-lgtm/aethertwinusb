package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public class m0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0.a f1401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f1402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0.a f1403f;

    public m0(q0.a aVar, n nVar, e0.a aVar2) {
        this.f1401d = aVar;
        this.f1402e = nVar;
        this.f1403f = aVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((b0.d) this.f1401d).a(this.f1402e, this.f1403f);
    }
}

package androidx.activity;

/* JADX INFO: loaded from: classes.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c.a.C0031a f107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity.b f108f;

    public c(ComponentActivity.b bVar, int i3, c.a.C0031a c0031a) {
        this.f108f = bVar;
        this.f106d = i3;
        this.f107e = c0031a;
    }

    @Override // java.lang.Runnable
    public void run() {
        androidx.activity.result.b<?> bVar;
        ComponentActivity.b bVar2 = this.f108f;
        int i3 = this.f106d;
        Object obj = this.f107e.f2607a;
        String str = bVar2.f117b.get(Integer.valueOf(i3));
        if (str == null) {
            return;
        }
        bVar2.f120e.remove(str);
        androidx.activity.result.e.b<?> bVar3 = bVar2.f121f.get(str);
        if (bVar3 != null && (bVar = bVar3.f128a) != null) {
            bVar.a(obj);
        } else {
            bVar2.f123h.remove(str);
            bVar2.f122g.put(str, obj);
        }
    }
}

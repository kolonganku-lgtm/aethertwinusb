package f0;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f3726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f3727b;

    public c(m mVar, Handler handler) {
        this.f3726a = mVar;
        this.f3727b = handler;
    }

    public void a(j.a aVar) {
        int i3 = aVar.f3749b;
        if (!(i3 == 0)) {
            this.f3727b.post(new b(this, this.f3726a, i3));
        } else {
            this.f3727b.post(new a(this, this.f3726a, aVar.f3748a));
        }
    }
}

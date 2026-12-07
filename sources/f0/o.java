package f0;

import android.os.Handler;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public class o<T> implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Callable<T> f3760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h0.a<T> f3761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Handler f3762f;

    public class a implements Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ h0.a f3763d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Object f3764e;

        public a(o oVar, h0.a aVar, Object obj) {
            this.f3763d = aVar;
            this.f3764e = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            this.f3763d.a(this.f3764e);
        }
    }

    public o(Handler handler, Callable<T> callable, h0.a<T> aVar) {
        this.f3760d = callable;
        this.f3761e = aVar;
        this.f3762f = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        T tCall;
        try {
            tCall = this.f3760d.call();
        } catch (Exception unused) {
            tCall = null;
        }
        this.f3762f.post(new a(this, this.f3761e, tCall));
    }
}

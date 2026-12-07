package r0;

import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
import o.h;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ThreadLocal<a> f4703g = new ThreadLocal<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f4707d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h<b, Long> f4704a = new h<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f4705b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0074a f4706c = new C0074a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f4708e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4709f = false;

    /* JADX INFO: renamed from: r0.a$a, reason: collision with other inner class name */
    public class C0074a {
        public C0074a() {
        }

        public void a() {
            boolean z3;
            a.this.f4708e = SystemClock.uptimeMillis();
            a aVar = a.this;
            long j3 = aVar.f4708e;
            long jUptimeMillis = SystemClock.uptimeMillis();
            for (int i3 = 0; i3 < aVar.f4705b.size(); i3++) {
                b bVar = aVar.f4705b.get(i3);
                if (bVar != null) {
                    Long orDefault = aVar.f4704a.getOrDefault(bVar, null);
                    if (orDefault == null) {
                        z3 = true;
                    } else if (orDefault.longValue() < jUptimeMillis) {
                        aVar.f4704a.remove(bVar);
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        bVar.a(j3);
                    }
                }
            }
            if (aVar.f4709f) {
                int size = aVar.f4705b.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    } else if (aVar.f4705b.get(size) == null) {
                        aVar.f4705b.remove(size);
                    }
                }
                aVar.f4709f = false;
            }
            if (a.this.f4705b.size() > 0) {
                a aVar2 = a.this;
                if (aVar2.f4707d == null) {
                    aVar2.f4707d = new d(aVar2.f4706c);
                }
                d dVar = (d) aVar2.f4707d;
                dVar.f4712b.postFrameCallback(dVar.f4713c);
            }
        }
    }

    public interface b {
        boolean a(long j3);
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0074a f4711a;

        public c(C0074a c0074a) {
            this.f4711a = c0074a;
        }
    }

    public static class d extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Choreographer f4712b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Choreographer.FrameCallback f4713c;

        /* JADX INFO: renamed from: r0.a$d$a, reason: collision with other inner class name */
        public class ChoreographerFrameCallbackC0075a implements Choreographer.FrameCallback {
            public ChoreographerFrameCallbackC0075a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j3) {
                d.this.f4711a.a();
            }
        }

        public d(C0074a c0074a) {
            super(c0074a);
            this.f4712b = Choreographer.getInstance();
            this.f4713c = new ChoreographerFrameCallbackC0075a();
        }
    }

    public static a a() {
        ThreadLocal<a> threadLocal = f4703g;
        if (threadLocal.get() == null) {
            threadLocal.set(new a());
        }
        return threadLocal.get();
    }
}

package h2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static e f3964c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3965a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f3966b = new Handler(Looper.getMainLooper(), new a());

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            e eVar = e.this;
            b bVar = (b) message.obj;
            synchronized (eVar.f3965a) {
                try {
                    if (bVar == null) {
                        Objects.requireNonNull(bVar);
                        throw null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
    }

    public static class b {
    }
}

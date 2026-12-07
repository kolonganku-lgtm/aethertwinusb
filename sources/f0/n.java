package f0;

import android.os.Process;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public class n implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3758b;

    public static class a extends Thread {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3759d;

        public a(Runnable runnable, String str, int i3) {
            super(runnable, str);
            this.f3759d = i3;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(this.f3759d);
            super.run();
        }
    }

    public n(String str, int i3) {
        this.f3757a = str;
        this.f3758b = i3;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new a(runnable, this.f3757a, this.f3758b);
    }
}

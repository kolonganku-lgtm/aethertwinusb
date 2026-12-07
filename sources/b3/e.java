package b3;

import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import y2.o;

/* JADX INFO: loaded from: classes.dex */
public final class e extends o implements i, Executor {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f2586j = AtomicIntegerFieldUpdater.newUpdater(e.class, "inFlightTasks");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f2588f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2589g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2590h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2591i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentLinkedQueue<Runnable> f2587e = new ConcurrentLinkedQueue<>();
    public volatile int inFlightTasks = 0;

    public e(c cVar, int i3, String str, int i4) {
        this.f2588f = cVar;
        this.f2589g = i3;
        this.f2590h = str;
        this.f2591i = i4;
    }

    @Override // b3.i
    public int a() {
        return this.f2591i;
    }

    @Override // b3.i
    public void b() {
        Runnable runnablePoll = this.f2587e.poll();
        if (runnablePoll != null) {
            c cVar = this.f2588f;
            Objects.requireNonNull(cVar);
            try {
                cVar.f2581e.d(runnablePoll, this, true);
                return;
            } catch (RejectedExecutionException unused) {
                y2.g.f5269k.f(cVar.f2581e.b(runnablePoll, this));
                return;
            }
        }
        f2586j.decrementAndGet(this);
        Runnable runnablePoll2 = this.f2587e.poll();
        if (runnablePoll2 != null) {
            c(runnablePoll2, true);
        }
    }

    public final void c(Runnable runnable, boolean z3) {
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f2586j;
            if (atomicIntegerFieldUpdater.incrementAndGet(this) <= this.f2589g) {
                c cVar = this.f2588f;
                Objects.requireNonNull(cVar);
                try {
                    cVar.f2581e.d(runnable, this, z3);
                    return;
                } catch (RejectedExecutionException unused) {
                    y2.g.f5269k.f(cVar.f2581e.b(runnable, this));
                    return;
                }
            }
            this.f2587e.add(runnable);
            if (atomicIntegerFieldUpdater.decrementAndGet(this) >= this.f2589g) {
                return;
            } else {
                runnable = this.f2587e.poll();
            }
        } while (runnable != null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Close cannot be invoked on LimitingBlockingDispatcher".toString());
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        c(runnable, false);
    }

    @Override // y2.d
    public String toString() {
        String str = this.f2590h;
        if (str != null) {
            return str;
        }
        return super.toString() + "[dispatcher = " + this.f2588f + ']';
    }
}

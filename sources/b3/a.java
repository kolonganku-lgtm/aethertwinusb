package b3;

import e.o;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
import z1.q;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Executor, Closeable {
    public volatile int _isTerminated;
    public volatile long controlState;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f2564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f2565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReferenceArray<C0030a> f2566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f2569i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f2570j;
    public volatile long parkedWorkersStack;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final o f2563n = new o("NOT_IN_STACK");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f2560k = AtomicLongFieldUpdater.newUpdater(a.class, "parkedWorkersStack");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f2561l = AtomicLongFieldUpdater.newUpdater(a.class, "controlState");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f2562m = AtomicIntegerFieldUpdater.newUpdater(a.class, "_isTerminated");

    /* JADX INFO: renamed from: b3.a$a, reason: collision with other inner class name */
    public final class C0030a extends Thread {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final AtomicIntegerFieldUpdater f2571k = AtomicIntegerFieldUpdater.newUpdater(C0030a.class, "workerCtl");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final m f2572d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2573e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f2574f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f2575g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f2576h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f2577i;
        public volatile int indexInArray;
        public volatile Object nextParkedWorker;
        public volatile int workerCtl;

        public C0030a(int i3) {
            setDaemon(true);
            this.f2572d = new m();
            this.f2573e = 4;
            this.workerCtl = 0;
            this.nextParkedWorker = a.f2563n;
            this.f2576h = t2.c.f4856b.a();
            d(i3);
        }

        public final h a(boolean z3) {
            boolean z4;
            h hVarD;
            h hVarC;
            h hVarC2;
            boolean z5;
            if (this.f2573e == 1) {
                z4 = true;
            } else {
                a aVar = a.this;
                while (true) {
                    long j3 = aVar.controlState;
                    if (((int) ((9223367638808264704L & j3) >> 42)) == 0) {
                        z5 = false;
                        break;
                    }
                    if (a.f2561l.compareAndSet(aVar, j3, j3 - 4398046511104L)) {
                        z5 = true;
                        break;
                    }
                }
                if (z5) {
                    this.f2573e = 1;
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
            if (!z4) {
                if (!z3 || (hVarD = this.f2572d.e()) == null) {
                    hVarD = a.this.f2565e.d();
                }
                return hVarD != null ? hVarD : f(true);
            }
            if (z3) {
                boolean z6 = b(a.this.f2567g * 2) == 0;
                if (z6 && (hVarC2 = c()) != null) {
                    return hVarC2;
                }
                h hVarE = this.f2572d.e();
                if (hVarE != null) {
                    return hVarE;
                }
                if (!z6 && (hVarC = c()) != null) {
                    return hVarC;
                }
            } else {
                h hVarC3 = c();
                if (hVarC3 != null) {
                    return hVarC3;
                }
            }
            return f(false);
        }

        public final int b(int i3) {
            int i4 = this.f2576h;
            int i5 = i4 ^ (i4 << 13);
            int i6 = i5 ^ (i5 >> 17);
            int i7 = i6 ^ (i6 << 5);
            this.f2576h = i7;
            int i8 = i3 - 1;
            return (i8 & i3) == 0 ? i7 & i8 : (i7 & Integer.MAX_VALUE) % i3;
        }

        public final h c() {
            if (b(2) == 0) {
                h hVarD = a.this.f2564d.d();
                return hVarD != null ? hVarD : a.this.f2565e.d();
            }
            h hVarD2 = a.this.f2565e.d();
            return hVarD2 != null ? hVarD2 : a.this.f2564d.d();
        }

        public final void d(int i3) {
            StringBuilder sb = new StringBuilder();
            sb.append(a.this.f2570j);
            sb.append("-worker-");
            sb.append(i3 == 0 ? "TERMINATED" : String.valueOf(i3));
            setName(sb.toString());
            this.indexInArray = i3;
        }

        public final boolean e(int i3) {
            int i4 = this.f2573e;
            boolean z3 = i4 == 1;
            if (z3) {
                a.f2561l.addAndGet(a.this, 4398046511104L);
            }
            if (i4 != i3) {
                this.f2573e = i3;
            }
            return z3;
        }

        public final h f(boolean z3) {
            long jG;
            int i3 = (int) (a.this.controlState & 2097151);
            if (i3 < 2) {
                return null;
            }
            int iB = b(i3);
            long jMin = Long.MAX_VALUE;
            for (int i4 = 0; i4 < i3; i4++) {
                iB++;
                if (iB > i3) {
                    iB = 1;
                }
                C0030a c0030a = a.this.f2566f.get(iB);
                if (c0030a != null && c0030a != this) {
                    if (z3) {
                        m mVar = this.f2572d;
                        m mVar2 = c0030a.f2572d;
                        Objects.requireNonNull(mVar);
                        int i5 = mVar2.consumerIndex;
                        int i6 = mVar2.producerIndex;
                        AtomicReferenceArray<h> atomicReferenceArray = mVar2.f2606a;
                        while (true) {
                            if (i5 != i6) {
                                int i7 = i5 & 127;
                                if (mVar2.blockingTasksInBuffer != 0) {
                                    h hVar = atomicReferenceArray.get(i7);
                                    if (hVar != null) {
                                        if ((hVar.f2595e.a() == 1) && atomicReferenceArray.compareAndSet(i7, hVar, null)) {
                                            m.f2605e.decrementAndGet(mVar2);
                                            mVar.a(hVar, false);
                                            jG = -1;
                                            break;
                                        }
                                    }
                                    i5++;
                                }
                            }
                            jG = mVar.g(mVar2, true);
                            break;
                        }
                    } else {
                        m mVar3 = this.f2572d;
                        m mVar4 = c0030a.f2572d;
                        Objects.requireNonNull(mVar3);
                        h hVarF = mVar4.f();
                        if (hVarF != null) {
                            mVar3.a(hVarF, false);
                            jG = -1;
                        } else {
                            jG = mVar3.g(mVar4, false);
                        }
                    }
                    if (jG == -1) {
                        return this.f2572d.e();
                    }
                    if (jG > 0) {
                        jMin = Math.min(jMin, jG);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.f2575g = jMin;
            return null;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            loop0: while (true) {
                boolean z3 = false;
                while (true) {
                    if (a.this._isTerminated != 0 || this.f2573e == 5) {
                        break loop0;
                    }
                    h hVarA = a(this.f2577i);
                    long j3 = -2097152;
                    if (hVarA != null) {
                        this.f2575g = 0L;
                        int iA = hVarA.f2595e.a();
                        this.f2574f = 0L;
                        if (this.f2573e == 3) {
                            this.f2573e = 2;
                        }
                        if (iA != 0 && e(2)) {
                            a.this.h();
                        }
                        a.this.g(hVarA);
                        if (iA != 0) {
                            a.f2561l.addAndGet(a.this, -2097152L);
                            if (this.f2573e == 5) {
                                break;
                            }
                            this.f2573e = 4;
                            break;
                        }
                        break;
                    }
                    this.f2577i = false;
                    if (this.f2575g == 0) {
                        Object obj = this.nextParkedWorker;
                        o oVar = a.f2563n;
                        if (obj != oVar) {
                            this.workerCtl = -1;
                            while (true) {
                                if (!(this.nextParkedWorker != a.f2563n) || a.this._isTerminated != 0 || this.f2573e == 5) {
                                    break;
                                }
                                e(3);
                                Thread.interrupted();
                                if (this.f2574f == 0) {
                                    this.f2574f = System.nanoTime() + a.this.f2569i;
                                }
                                LockSupport.parkNanos(a.this.f2569i);
                                if (System.nanoTime() - this.f2574f >= 0) {
                                    this.f2574f = 0L;
                                    synchronized (a.this.f2566f) {
                                        if (a.this._isTerminated == 0) {
                                            if (((int) (a.this.controlState & 2097151)) > a.this.f2567g) {
                                                if (f2571k.compareAndSet(this, -1, 1)) {
                                                    int i3 = this.indexInArray;
                                                    d(0);
                                                    a.this.f(this, i3, 0);
                                                    int andDecrement = (int) (a.f2561l.getAndDecrement(a.this) & 2097151);
                                                    if (andDecrement != i3) {
                                                        C0030a c0030a = a.this.f2566f.get(andDecrement);
                                                        g2.e.b(c0030a);
                                                        C0030a c0030a2 = c0030a;
                                                        a.this.f2566f.set(i3, c0030a2);
                                                        c0030a2.d(i3);
                                                        a.this.f(c0030a2, andDecrement, i3);
                                                    }
                                                    a.this.f2566f.set(andDecrement, null);
                                                    this.f2573e = 5;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            a aVar = a.this;
                            Objects.requireNonNull(aVar);
                            if (this.nextParkedWorker == oVar) {
                                while (true) {
                                    long j4 = aVar.parkedWorkersStack;
                                    int i4 = this.indexInArray;
                                    this.nextParkedWorker = aVar.f2566f.get((int) (j4 & 2097151));
                                    if (a.f2560k.compareAndSet(aVar, j4, ((2097152 + j4) & j3) | ((long) i4))) {
                                        break;
                                    } else {
                                        j3 = -2097152;
                                    }
                                }
                            }
                        }
                    } else {
                        if (z3) {
                            e(3);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f2575g);
                            this.f2575g = 0L;
                            break;
                        }
                        z3 = true;
                    }
                }
            }
            e(5);
        }
    }

    public a(int i3, int i4, long j3, String str) {
        this.f2567g = i3;
        this.f2568h = i4;
        this.f2569i = j3;
        this.f2570j = str;
        if (!(i3 >= 1)) {
            throw new IllegalArgumentException(("Core pool size " + i3 + " should be at least 1").toString());
        }
        if (!(i4 >= i3)) {
            throw new IllegalArgumentException(("Max pool size " + i4 + " should be greater than or equals to core pool size " + i3).toString());
        }
        if (!(i4 <= 2097150)) {
            throw new IllegalArgumentException(("Max pool size " + i4 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (!(j3 > 0)) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j3 + " must be positive").toString());
        }
        this.f2564d = new d();
        this.f2565e = new d();
        this.parkedWorkersStack = 0L;
        this.f2566f = new AtomicReferenceArray<>(i4 + 1);
        this.controlState = ((long) i3) << 42;
        this._isTerminated = 0;
    }

    public final int a() {
        synchronized (this.f2566f) {
            if (this._isTerminated != 0) {
                return -1;
            }
            long j3 = this.controlState;
            int i3 = (int) (j3 & 2097151);
            int i4 = i3 - ((int) ((j3 & 4398044413952L) >> 21));
            if (i4 < 0) {
                i4 = 0;
            }
            if (i4 >= this.f2567g) {
                return 0;
            }
            if (i3 >= this.f2568h) {
                return 0;
            }
            int i5 = ((int) (this.controlState & 2097151)) + 1;
            if (!(i5 > 0 && this.f2566f.get(i5) == null)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            C0030a c0030a = new C0030a(i5);
            this.f2566f.set(i5, c0030a);
            if (!(i5 == ((int) (2097151 & f2561l.incrementAndGet(this))))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            c0030a.start();
            return i4 + 1;
        }
    }

    public final h b(Runnable runnable, i iVar) {
        Objects.requireNonNull((f) k.f2601e);
        long jNanoTime = System.nanoTime();
        if (!(runnable instanceof h)) {
            return new j(runnable, jNanoTime, iVar);
        }
        h hVar = (h) runnable;
        hVar.f2594d = jNanoTime;
        hVar.f2595e = iVar;
        return hVar;
    }

    public final C0030a c() {
        Thread threadCurrentThread = Thread.currentThread();
        if (!(threadCurrentThread instanceof C0030a)) {
            threadCurrentThread = null;
        }
        C0030a c0030a = (C0030a) threadCurrentThread;
        if (c0030a == null || !g2.e.a(a.this, this)) {
            return null;
        }
        return c0030a;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0076  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        int i3;
        h hVarD;
        boolean z3;
        if (f2562m.compareAndSet(this, 0, 1)) {
            C0030a c0030aC = c();
            synchronized (this.f2566f) {
                i3 = (int) (this.controlState & 2097151);
            }
            if (1 <= i3) {
                int i4 = 1;
                while (true) {
                    C0030a c0030a = this.f2566f.get(i4);
                    g2.e.b(c0030a);
                    C0030a c0030a2 = c0030a;
                    if (c0030a2 != c0030aC) {
                        while (c0030a2.isAlive()) {
                            LockSupport.unpark(c0030a2);
                            c0030a2.join(10000L);
                        }
                        m mVar = c0030a2.f2572d;
                        d dVar = this.f2565e;
                        Objects.requireNonNull(mVar);
                        h hVar = (h) m.f2602b.getAndSet(mVar, null);
                        if (hVar != null) {
                            dVar.a(hVar);
                        }
                        do {
                            h hVarF = mVar.f();
                            if (hVarF != null) {
                                dVar.a(hVarF);
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        } while (z3);
                    }
                    if (i4 == i3) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
            this.f2565e.b();
            this.f2564d.b();
            while (true) {
                if (c0030aC == null) {
                    hVarD = this.f2564d.d();
                } else {
                    hVarD = c0030aC.a(true);
                    if (hVarD == null) {
                        hVarD = this.f2564d.d();
                    }
                }
                if (hVarD == null) {
                    hVarD = this.f2565e.d();
                }
                if (hVarD == null) {
                    break;
                } else {
                    g(hVarD);
                }
            }
            if (c0030aC != null) {
                c0030aC.e(5);
            }
            this.parkedWorkersStack = 0L;
            this.controlState = 0L;
        }
    }

    public final void d(Runnable runnable, i iVar, boolean z3) {
        h hVarA;
        h hVarB = b(runnable, iVar);
        C0030a c0030aC = c();
        if (c0030aC == null || c0030aC.f2573e == 5 || (hVarB.f2595e.a() == 0 && c0030aC.f2573e == 2)) {
            hVarA = hVarB;
        } else {
            c0030aC.f2577i = true;
            hVarA = c0030aC.f2572d.a(hVarB, z3);
        }
        if (hVarA != null) {
            if (!(hVarA.f2595e.a() == 1 ? this.f2565e.a(hVarA) : this.f2564d.a(hVarA))) {
                throw new RejectedExecutionException(androidx.activity.b.a(new StringBuilder(), this.f2570j, " was terminated"));
            }
        }
        boolean z4 = z3 && c0030aC != null;
        if (hVarB.f2595e.a() == 0) {
            if (z4) {
                return;
            }
            h();
        } else {
            long jAddAndGet = f2561l.addAndGet(this, 2097152L);
            if (z4 || j() || i(jAddAndGet)) {
                return;
            }
            j();
        }
    }

    public final int e(C0030a c0030a) {
        Object obj = c0030a.nextParkedWorker;
        while (obj != f2563n) {
            if (obj == null) {
                return 0;
            }
            C0030a c0030a2 = (C0030a) obj;
            int i3 = c0030a2.indexInArray;
            if (i3 != 0) {
                return i3;
            }
            obj = c0030a2.nextParkedWorker;
        }
        return -1;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        d(runnable, g.f2593d, false);
    }

    public final void f(C0030a c0030a, int i3, int i4) {
        while (true) {
            long j3 = this.parkedWorkersStack;
            int iE = (int) (2097151 & j3);
            long j4 = (2097152 + j3) & (-2097152);
            if (iE == i3) {
                iE = i4 == 0 ? e(c0030a) : i4;
            }
            if (iE >= 0 && f2560k.compareAndSet(this, j3, j4 | ((long) iE))) {
                return;
            }
        }
    }

    public final void g(h hVar) {
        try {
            hVar.run();
        } catch (Throwable th) {
            Thread threadCurrentThread = Thread.currentThread();
            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
        }
    }

    public final void h() {
        if (j() || i(this.controlState)) {
            return;
        }
        j();
    }

    public final boolean i(long j3) {
        int i3 = ((int) (2097151 & j3)) - ((int) ((j3 & 4398044413952L) >> 21));
        if (i3 < 0) {
            i3 = 0;
        }
        if (i3 < this.f2567g) {
            int iA = a();
            if (iA == 1 && this.f2567g > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean j() {
        while (true) {
            long j3 = this.parkedWorkersStack;
            C0030a c0030a = this.f2566f.get((int) (2097151 & j3));
            if (c0030a != null) {
                long j4 = (2097152 + j3) & (-2097152);
                int iE = e(c0030a);
                if (iE >= 0 && f2560k.compareAndSet(this, j3, ((long) iE) | j4)) {
                    c0030a.nextParkedWorker = f2563n;
                }
            } else {
                c0030a = null;
            }
            if (c0030a == null) {
                return false;
            }
            if (C0030a.f2571k.compareAndSet(c0030a, -1, 0)) {
                LockSupport.unpark(c0030a);
                return true;
            }
        }
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int length = this.f2566f.length();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 1; i8 < length; i8++) {
            C0030a c0030a = this.f2566f.get(i8);
            if (c0030a != null) {
                int iD = c0030a.f2572d.d();
                int iA = p.g.a(c0030a.f2573e);
                if (iA == 0) {
                    i3++;
                    arrayList.add(String.valueOf(iD) + "c");
                } else if (iA == 1) {
                    i4++;
                    arrayList.add(String.valueOf(iD) + "b");
                } else if (iA == 2) {
                    i5++;
                } else if (iA == 3) {
                    i6++;
                    if (iD > 0) {
                        arrayList.add(String.valueOf(iD) + "d");
                    }
                } else if (iA == 4) {
                    i7++;
                }
            }
        }
        long j3 = this.controlState;
        return this.f2570j + '@' + q.k(this) + "[Pool Size {core = " + this.f2567g + ", max = " + this.f2568h + "}, Worker States {CPU = " + i3 + ", blocking = " + i4 + ", parked = " + i5 + ", dormant = " + i6 + ", terminated = " + i7 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f2564d.c() + ", global blocking queue size = " + this.f2565e.c() + ", Control State {created workers= " + ((int) (2097151 & j3)) + ", blocking tasks = " + ((int) ((4398044413952L & j3) >> 21)) + ", CPUs acquired = " + (this.f2567g - ((int) ((j3 & 9223367638808264704L) >> 42))) + "}]";
    }
}

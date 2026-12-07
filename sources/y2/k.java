package y2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f5274h = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_queue");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f5275i = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_delayed");
    public volatile Object _queue = null;
    public volatile Object _delayed = null;
    public volatile int _isCompleted = 0;

    public static abstract class a implements Runnable, Comparable<a>, a3.h {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f5276d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f5277e;

        @Override // a3.h
        public void a(int i3) {
        }

        @Override // a3.h
        public void b(a3.g<?> gVar) {
            if (!(this.f5276d != m.f5278a)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this.f5276d = gVar;
        }

        @Override // java.lang.Comparable
        public int compareTo(a aVar) {
            long j3 = this.f5277e - aVar.f5277e;
            if (j3 > 0) {
                return 1;
            }
            return j3 < 0 ? -1 : 0;
        }

        public String toString() {
            StringBuilder sbA = android.support.v4.media.b.a("Delayed[nanos=");
            sbA.append(this.f5277e);
            sbA.append(']');
            return sbA.toString();
        }
    }

    public static final class b extends a3.g<a> {
    }

    public final void f(Runnable runnable) {
        if (!g(runnable)) {
            g.f5269k.f(runnable);
            return;
        }
        Thread threadE = e();
        if (Thread.currentThread() != threadE) {
            LockSupport.unpark(threadE);
        }
    }

    public final boolean g(Runnable runnable) {
        while (true) {
            Object obj = this._queue;
            if (this._isCompleted != 0) {
                return false;
            }
            if (obj == null) {
                if (f5274h.compareAndSet(this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof a3.d) {
                a3.d dVar = (a3.d) obj;
                int iA = dVar.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    f5274h.compareAndSet(this, obj, dVar.d());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == m.f5279b) {
                    return false;
                }
                a3.d dVar2 = new a3.d(8, true);
                dVar2.a((Runnable) obj);
                dVar2.a(runnable);
                if (f5274h.compareAndSet(this, obj, dVar2)) {
                    return true;
                }
            }
        }
    }

    public boolean h() {
        a3.a<h<?>> aVar = this.f5273g;
        if (!(aVar == null || aVar.f26b == aVar.f27c)) {
            return false;
        }
        b bVar = (b) this._delayed;
        if (bVar != null) {
            if (!(bVar._size == 0)) {
                return false;
            }
        }
        Object obj = this._queue;
        if (obj == null) {
            return true;
        }
        if (obj instanceof a3.d) {
            return ((a3.d) obj).c();
        }
        return obj == m.f5279b;
    }

    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x009d  */
    /* JADX WARN: Code duplicated, block: B:78:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:83:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:86:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:94:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public long i() {
        long j3;
        b bVar;
        a aVarA;
        long jNanoTime;
        a aVarB;
        if (d()) {
            return 0L;
        }
        b bVar2 = (b) this._delayed;
        Runnable runnable = null;
        if (bVar2 != null) {
            if (!(bVar2._size == 0)) {
                long jNanoTime2 = System.nanoTime();
                do {
                    synchronized (bVar2) {
                        a aVarA2 = bVar2.a();
                        if (aVarA2 != null) {
                            a aVar = aVarA2;
                            aVarB = ((jNanoTime2 - aVar.f5277e) > 0L ? 1 : ((jNanoTime2 - aVar.f5277e) == 0L ? 0 : -1)) >= 0 ? g(aVar) : false ? bVar2.b(0) : null;
                        } else {
                            aVarB = null;
                        }
                    }
                } while (aVarB != null);
            }
        }
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                break;
            }
            if (!(obj instanceof a3.d)) {
                if (obj == m.f5279b) {
                    break;
                }
                if (f5274h.compareAndSet(this, obj, null)) {
                    runnable = (Runnable) obj;
                    break;
                }
            } else {
                a3.d dVar = (a3.d) obj;
                Object objE = dVar.e();
                if (objE != a3.d.f31g) {
                    runnable = (Runnable) objE;
                    break;
                }
                f5274h.compareAndSet(this, obj, dVar.d());
            }
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        a3.a<h<?>> aVar2 = this.f5273g;
        if (aVar2 == null) {
            j3 = Long.MAX_VALUE;
        } else {
            if (aVar2.f26b == aVar2.f27c) {
                j3 = Long.MAX_VALUE;
            } else {
                j3 = 0;
            }
        }
        if (j3 == 0) {
            return 0L;
        }
        Object obj2 = this._queue;
        if (obj2 == null) {
            bVar = (b) this._delayed;
            if (bVar != null) {
                synchronized (bVar) {
                    aVarA = bVar.a();
                    if (aVarA != null) {
                        jNanoTime = aVarA.f5277e - System.nanoTime();
                        if (jNanoTime < 0) {
                            return 0L;
                        }
                        return jNanoTime;
                    }
                }
            }
        } else if (obj2 instanceof a3.d) {
            if (!((a3.d) obj2).c()) {
                return 0L;
            }
            bVar = (b) this._delayed;
            if (bVar != null) {
                synchronized (bVar) {
                }
                aVarA = bVar.a();
                if (aVarA != null) {
                    jNanoTime = aVarA.f5277e - System.nanoTime();
                    if (jNanoTime < 0) {
                        return 0L;
                    }
                    return jNanoTime;
                }
            }
        } else if (obj2 != m.f5279b) {
            return 0L;
        }
        return Long.MAX_VALUE;
    }
}

package a3;

import e.o;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class d<E> {
    public volatile Object _next = null;
    public volatile long _state = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AtomicReferenceArray f33b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final o f31g = new o("REMOVE_FROZEN");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f29e = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_next");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f30f = AtomicLongFieldUpdater.newUpdater(d.class, "_state");

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f36a;

        public a(int i3) {
            this.f36a = i3;
        }
    }

    public d(int i3, boolean z3) {
        this.f34c = i3;
        this.f35d = z3;
        int i4 = i3 - 1;
        this.f32a = i4;
        this.f33b = new AtomicReferenceArray(i3);
        if (!(i4 <= 1073741823)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!((i3 & i4) == 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final int a(E e4) {
        while (true) {
            long j3 = this._state;
            if ((3458764513820540928L & j3) != 0) {
                return (j3 & 2305843009213693952L) != 0 ? 2 : 1;
            }
            int i3 = (int) ((1073741823 & j3) >> 0);
            int i4 = (int) ((1152921503533105152L & j3) >> 30);
            int i5 = this.f32a;
            if (((i4 + 2) & i5) == (i3 & i5)) {
                return 1;
            }
            if (!this.f35d && this.f33b.get(i4 & i5) != null) {
                int i6 = this.f34c;
                if (i6 < 1024 || ((i4 - i3) & 1073741823) > (i6 >> 1)) {
                    return 1;
                }
            } else if (f30f.compareAndSet(this, j3, ((-1152921503533105153L) & j3) | (((long) ((i4 + 1) & 1073741823)) << 30))) {
                this.f33b.set(i4 & i5, e4);
                d<E> dVarD = this;
                while ((dVarD._state & 1152921504606846976L) != 0) {
                    dVarD = dVarD.d();
                    Object obj = dVarD.f33b.get(dVarD.f32a & i4);
                    if ((obj instanceof a) && ((a) obj).f36a == i4) {
                        dVarD.f33b.set(dVarD.f32a & i4, e4);
                    } else {
                        dVarD = null;
                    }
                    if (dVarD == null) {
                        break;
                    }
                }
                return 0;
            }
        }
    }

    public final boolean b() {
        long j3;
        do {
            j3 = this._state;
            if ((j3 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j3) != 0) {
                return false;
            }
        } while (!f30f.compareAndSet(this, j3, j3 | 2305843009213693952L));
        return true;
    }

    public final boolean c() {
        long j3 = this._state;
        return ((int) ((1073741823 & j3) >> 0)) == ((int) ((j3 & 1152921503533105152L) >> 30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final d<E> d() {
        long j3;
        while (true) {
            j3 = this._state;
            if ((j3 & 1152921504606846976L) != 0) {
                break;
            }
            long j4 = j3 | 1152921504606846976L;
            if (f30f.compareAndSet(this, j3, j4)) {
                j3 = j4;
                break;
            }
        }
        while (true) {
            d<E> dVar = (d) this._next;
            if (dVar != null) {
                return dVar;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f29e;
            d dVar2 = new d(this.f34c * 2, this.f35d);
            int i3 = (int) ((1073741823 & j3) >> 0);
            int i4 = (int) ((1152921503533105152L & j3) >> 30);
            while (true) {
                int i5 = this.f32a;
                int i6 = i3 & i5;
                if (i6 != (i5 & i4)) {
                    Object aVar = this.f33b.get(i6);
                    if (aVar == null) {
                        aVar = new a(i3);
                    }
                    dVar2.f33b.set(dVar2.f32a & i3, aVar);
                    i3++;
                }
            }
            dVar2._state = (-1152921504606846977L) & j3;
            atomicReferenceFieldUpdater.compareAndSet(this, null, dVar2);
        }
    }

    public final Object e() {
        while (true) {
            long j3 = this._state;
            if ((j3 & 1152921504606846976L) != 0) {
                return f31g;
            }
            int i3 = (int) ((j3 & 1073741823) >> 0);
            int i4 = this.f32a;
            int i5 = ((int) ((1152921503533105152L & j3) >> 30)) & i4;
            int i6 = i4 & i3;
            if (i5 == i6) {
                return null;
            }
            Object obj = this.f33b.get(i6);
            if (obj == null) {
                if (this.f35d) {
                    return null;
                }
            } else {
                if (obj instanceof a) {
                    return null;
                }
                long j4 = ((long) ((i3 + 1) & 1073741823)) << 0;
                if (f30f.compareAndSet(this, j3, (j3 & (-1073741824)) | j4)) {
                    this.f33b.set(this.f32a & i3, null);
                    return obj;
                }
                if (this.f35d) {
                    d<E> dVarD = this;
                    while (true) {
                        long j5 = dVarD._state;
                        int i7 = (int) ((j5 & 1073741823) >> 0);
                        if ((j5 & 1152921504606846976L) != 0) {
                            dVarD = dVarD.d();
                        } else {
                            if (f30f.compareAndSet(dVarD, j5, (j5 & (-1073741824)) | j4)) {
                                dVarD.f33b.set(dVarD.f32a & i7, null);
                                dVarD = null;
                            } else {
                                continue;
                            }
                        }
                        if (dVarD == null) {
                            return obj;
                        }
                    }
                }
            }
        }
    }
}

package b3;

import java.util.concurrent.TimeUnit;
import z1.q;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f2597a = q.u("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f2598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f2599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f2600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static l f2601e;

    static {
        int i3;
        q.t("kotlinx.coroutines.scheduler.blocking.parallelism", 16, 0, 0, 12, null);
        int i4 = a3.f.f38a;
        int iT = q.t("kotlinx.coroutines.scheduler.core.pool.size", i4 < 2 ? 2 : i4, 1, 0, 8, null);
        f2598b = iT;
        int i5 = i4 * 128;
        if (iT <= 2097150) {
            if (i5 < iT) {
                i3 = iT;
            } else {
                i3 = i5 > 2097150 ? 2097150 : i5;
            }
            f2599c = q.t("kotlinx.coroutines.scheduler.max.pool.size", i3, 0, 2097150, 4, null);
            f2600d = TimeUnit.SECONDS.toNanos(q.u("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, null));
            f2601e = f.f2592a;
            return;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum 2097150 is less than minimum " + iT + '.');
    }
}

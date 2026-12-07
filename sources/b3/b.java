package b3;

import z1.q;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final y2.d f2579j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f2580k;

    static {
        b bVar = new b();
        f2580k = bVar;
        int i3 = a3.f.f38a;
        f2579j = new e(bVar, q.t("kotlinx.coroutines.io.parallelism", 64 < i3 ? i3 : 64, 0, 0, 12, null), "Dispatchers.IO", 1);
    }

    public b() {
        super(0, 0, null, 7);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // y2.d
    public String toString() {
        return "Dispatchers.Default";
    }
}

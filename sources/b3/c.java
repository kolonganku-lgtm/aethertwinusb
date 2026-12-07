package b3;

import y2.o;

/* JADX INFO: loaded from: classes.dex */
public class c extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f2581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f2584h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2585i;

    public c(int i3, int i4, String str, int i5) {
        int i6 = (i5 & 1) != 0 ? k.f2598b : i3;
        int i7 = (i5 & 2) != 0 ? k.f2599c : i4;
        String str2 = (i5 & 4) != 0 ? "DefaultDispatcher" : null;
        long j3 = k.f2600d;
        this.f2582f = i6;
        this.f2583g = i7;
        this.f2584h = j3;
        this.f2585i = str2;
        this.f2581e = new a(i6, i7, j3, str2);
    }
}

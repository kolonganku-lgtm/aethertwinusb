package u2;

import java.util.NoSuchElementException;
import o2.d;

/* JADX INFO: loaded from: classes.dex */
public final class b extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4903f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4904g;

    public b(int i3, int i4, int i5) {
        this.f4904g = i5;
        this.f4901d = i4;
        boolean z3 = true;
        if (i5 <= 0 ? i3 < i4 : i3 > i4) {
            z3 = false;
        }
        this.f4902e = z3;
        this.f4903f = z3 ? i3 : i4;
    }

    @Override // o2.d
    public int a() {
        int i3 = this.f4903f;
        if (i3 != this.f4901d) {
            this.f4903f = this.f4904g + i3;
        } else {
            if (!this.f4902e) {
                throw new NoSuchElementException();
            }
            this.f4902e = false;
        }
        return i3;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4902e;
    }
}

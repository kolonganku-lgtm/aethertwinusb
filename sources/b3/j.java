package b3;

import z1.q;

/* JADX INFO: loaded from: classes.dex */
public final class j extends h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Runnable f2596f;

    public j(Runnable runnable, long j3, i iVar) {
        super(j3, iVar);
        this.f2596f = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f2596f.run();
        } finally {
            this.f2595e.b();
        }
    }

    public String toString() {
        StringBuilder sbA = android.support.v4.media.b.a("Task[");
        sbA.append(q.j(this.f2596f));
        sbA.append('@');
        sbA.append(q.k(this.f2596f));
        sbA.append(", ");
        sbA.append(this.f2594d);
        sbA.append(", ");
        sbA.append(this.f2595e);
        sbA.append(']');
        return sbA.toString();
    }
}

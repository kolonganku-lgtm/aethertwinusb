package e0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC0048a f3508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3509c;

    /* JADX INFO: renamed from: e0.a$a, reason: collision with other inner class name */
    public interface InterfaceC0048a {
        void a();
    }

    public void a() {
        synchronized (this) {
            if (this.f3507a) {
                return;
            }
            this.f3507a = true;
            this.f3509c = true;
            InterfaceC0048a interfaceC0048a = this.f3508b;
            if (interfaceC0048a != null) {
                try {
                    interfaceC0048a.a();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f3509c = false;
                        notifyAll();
                        throw th;
                    }
                }
            }
            synchronized (this) {
                this.f3509c = false;
                notifyAll();
            }
        }
    }

    public void b(InterfaceC0048a interfaceC0048a) {
        synchronized (this) {
            while (this.f3509c) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
            if (this.f3508b == interfaceC0048a) {
                return;
            }
            this.f3508b = interfaceC0048a;
            if (this.f3507a) {
                interfaceC0048a.a();
            }
        }
    }
}

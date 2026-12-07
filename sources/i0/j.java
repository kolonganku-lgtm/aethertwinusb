package i0;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4058b;

    public int a() {
        return this.f4057a | this.f4058b;
    }

    public void b(int i3) {
        if (i3 == 1) {
            this.f4058b = 0;
        } else {
            this.f4057a = 0;
        }
    }
}

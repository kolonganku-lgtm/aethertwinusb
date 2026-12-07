package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f790a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f791b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f792c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f793d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f794e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f795f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f796g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f797h = false;

    public void a(int i3, int i4) {
        this.f792c = i3;
        this.f793d = i4;
        this.f797h = true;
        if (this.f796g) {
            if (i4 != Integer.MIN_VALUE) {
                this.f790a = i4;
            }
            if (i3 != Integer.MIN_VALUE) {
                this.f791b = i3;
                return;
            }
            return;
        }
        if (i3 != Integer.MIN_VALUE) {
            this.f790a = i3;
        }
        if (i4 != Integer.MIN_VALUE) {
            this.f791b = i4;
        }
    }
}

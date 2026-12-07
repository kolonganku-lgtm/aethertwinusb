package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1358f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1359g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f1361i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1362j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f1363k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1364l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f1365m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList<String> f1366n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList<String> f1367o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<a> f1353a = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1360h = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1368p = false;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public n f1370b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1371c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1372d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1373e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1374f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public androidx.lifecycle.d.c f1375g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public androidx.lifecycle.d.c f1376h;

        public a() {
        }

        public a(int i3, n nVar) {
            this.f1369a = i3;
            this.f1370b = nVar;
            androidx.lifecycle.d.c cVar = androidx.lifecycle.d.c.RESUMED;
            this.f1375g = cVar;
            this.f1376h = cVar;
        }

        public a(int i3, n nVar, androidx.lifecycle.d.c cVar) {
            this.f1369a = i3;
            this.f1370b = nVar;
            this.f1375g = nVar.P;
            this.f1376h = cVar;
        }
    }

    public j0(x xVar, ClassLoader classLoader) {
    }

    public void b(a aVar) {
        this.f1353a.add(aVar);
        aVar.f1371c = this.f1354b;
        aVar.f1372d = this.f1355c;
        aVar.f1373e = this.f1356d;
        aVar.f1374f = this.f1357e;
    }

    public j0 c(String str) {
        if (!this.f1360h) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.f1359g = true;
        this.f1361i = str;
        return this;
    }

    public abstract int d();

    public abstract void e();

    public abstract void f(int i3, n nVar, String str, int i4);

    public j0 g(int i3, n nVar) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        f(i3, nVar, null, 2);
        return this;
    }
}

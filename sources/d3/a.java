package d3;

import c3.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f3341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3343c;

    @Override // d3.c
    public void a(String str) {
        if (this.f3343c != null && this.f3342b) {
            this.f3342b = false;
            d();
        }
        this.f3343c = str;
    }

    public void b() {
        if (this.f3343c == null || !this.f3342b) {
            return;
        }
        d();
    }

    public void c(String str, String str2) {
        this.f3342b = false;
        d dVar = (d) this;
        if (dVar.f3346d.f2641g.f2635r) {
            this.f3341a.h(str, str2);
        } else {
            this.f3341a.put(str, str2);
        }
        String str3 = this.f3343c;
        if (str3 != null) {
            l lVar = this.f3341a;
            if (dVar.f3346d.f2641g.f2621d) {
                lVar.a(str, str3);
            }
            this.f3343c = null;
        }
    }

    public final void d() {
        c3.h hVar = ((d) this).f3346d;
        if (hVar.f2641g.f2621d) {
            hVar.f2614f = this.f3343c;
        }
    }

    public void e() {
        if (((d) this).f3346d.f2641g.f2630m) {
            this.f3342b = true;
        }
    }

    public void f(String str) {
        d dVar = (d) this;
        c3.h hVar = dVar.f3346d;
        if (hVar.f2641g.f2636s) {
            this.f3341a = hVar.k(str);
        } else {
            l lVarK = hVar.get(str);
            if (lVarK == null) {
                lVarK = dVar.f3346d.k(str);
            }
            this.f3341a = lVarK;
        }
        String str2 = this.f3343c;
        if (str2 != null) {
            if (this.f3342b) {
                d();
            } else {
                c3.h hVar2 = dVar.f3346d;
                if (hVar2.f2641g.f2621d) {
                    hVar2.a(str, str2);
                }
            }
            this.f3343c = null;
        }
        this.f3342b = false;
    }
}

package d2;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class a extends k.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Typeface f3319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0045a f3320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3321c;

    /* JADX INFO: renamed from: d2.a$a, reason: collision with other inner class name */
    public interface InterfaceC0045a {
    }

    public a(InterfaceC0045a interfaceC0045a, Typeface typeface) {
        super(2);
        this.f3319a = typeface;
        this.f3320b = interfaceC0045a;
    }

    @Override // k.c
    public void c(int i3) {
        e(this.f3319a);
    }

    @Override // k.c
    public void d(Typeface typeface, boolean z3) {
        e(typeface);
    }

    public final void e(Typeface typeface) {
        if (this.f3321c) {
            return;
        }
        z1.c cVar = ((z1.b) this.f3320b).f5323a;
        a aVar = cVar.f5346w;
        boolean z3 = true;
        if (aVar != null) {
            aVar.f3321c = true;
        }
        if (cVar.f5343t != typeface) {
            cVar.f5343t = typeface;
        } else {
            z3 = false;
        }
        if (z3) {
            cVar.k();
        }
    }
}

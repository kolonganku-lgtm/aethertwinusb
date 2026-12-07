package e;

import android.view.View;
import i0.t;

/* JADX INFO: loaded from: classes.dex */
public class k implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f3433d;

    public class a extends t {
        public a() {
        }

        @Override // i0.s
        public void a(View view) {
            k.this.f3433d.f3392s.setAlpha(1.0f);
            k.this.f3433d.f3395v.d(null);
            k.this.f3433d.f3395v = null;
        }

        @Override // i0.t, i0.s
        public void b(View view) {
            k.this.f3433d.f3392s.setVisibility(0);
        }
    }

    public k(h hVar) {
        this.f3433d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f3433d;
        hVar.f3393t.showAtLocation(hVar.f3392s, 55, 0, 0);
        this.f3433d.K();
        if (!this.f3433d.X()) {
            this.f3433d.f3392s.setAlpha(1.0f);
            this.f3433d.f3392s.setVisibility(0);
            return;
        }
        this.f3433d.f3392s.setAlpha(0.0f);
        h hVar2 = this.f3433d;
        i0.r rVarB = i0.o.b(hVar2.f3392s);
        rVarB.a(1.0f);
        hVar2.f3395v = rVarB;
        i0.r rVar = this.f3433d.f3395v;
        a aVar = new a();
        View view = rVar.f4078a.get();
        if (view != null) {
            rVar.e(view, aVar);
        }
    }
}

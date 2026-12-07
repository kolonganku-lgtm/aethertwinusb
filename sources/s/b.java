package s;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<r.e> f4747a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f4748b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r.f f4749c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4752c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4753d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4754e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f4755f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f4756g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f4757h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f4758i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f4759j;
    }

    /* JADX INFO: renamed from: s.b$b, reason: collision with other inner class name */
    public interface InterfaceC0077b {
    }

    public b(r.f fVar) {
        this.f4749c = fVar;
    }

    public final boolean a(InterfaceC0077b interfaceC0077b, r.e eVar, int i3) {
        this.f4748b.f4750a = eVar.m();
        this.f4748b.f4751b = eVar.q();
        this.f4748b.f4752c = eVar.r();
        this.f4748b.f4753d = eVar.l();
        a aVar = this.f4748b;
        aVar.f4758i = false;
        aVar.f4759j = i3;
        boolean z3 = aVar.f4750a == 3;
        boolean z4 = aVar.f4751b == 3;
        boolean z5 = z3 && eVar.X > 0.0f;
        boolean z6 = z4 && eVar.X > 0.0f;
        if (z5 && eVar.f4676s[0] == 4) {
            aVar.f4750a = 1;
        }
        if (z6 && eVar.f4676s[1] == 4) {
            aVar.f4751b = 1;
        }
        ((ConstraintLayout.b) interfaceC0077b).b(eVar, aVar);
        eVar.N(this.f4748b.f4754e);
        eVar.I(this.f4748b.f4755f);
        a aVar2 = this.f4748b;
        eVar.D = aVar2.f4757h;
        eVar.F(aVar2.f4756g);
        a aVar3 = this.f4748b;
        aVar3.f4759j = 0;
        return aVar3.f4758i;
    }

    public final void b(r.f fVar, int i3, int i4, int i5) {
        int i6 = fVar.f4647c0;
        int i7 = fVar.f4649d0;
        fVar.L(0);
        fVar.K(0);
        fVar.V = i4;
        int i8 = fVar.f4647c0;
        if (i4 < i8) {
            fVar.V = i8;
        }
        fVar.W = i5;
        int i9 = fVar.f4649d0;
        if (i5 < i9) {
            fVar.W = i9;
        }
        fVar.L(i6);
        fVar.K(i7);
        r.f fVar2 = this.f4749c;
        fVar2.f4686t0 = i3;
        fVar2.Q();
    }

    public void c(r.f fVar) {
        this.f4747a.clear();
        int size = fVar.f4702q0.size();
        for (int i3 = 0; i3 < size; i3++) {
            r.e eVar = fVar.f4702q0.get(i3);
            if (eVar.m() == 3 || eVar.q() == 3) {
                this.f4747a.add(eVar);
            }
        }
        fVar.Y();
    }
}

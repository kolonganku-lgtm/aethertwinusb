package b1;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class l extends g {
    public int C;
    public ArrayList<g> A = new ArrayList<>();
    public boolean B = true;
    public boolean D = false;
    public int E = 0;

    public class a extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f2454a;

        public a(l lVar, g gVar) {
            this.f2454a = gVar;
        }

        @Override // b1.g.d
        public void d(g gVar) {
            this.f2454a.z();
            gVar.w(this);
        }
    }

    public static class b extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public l f2455a;

        public b(l lVar) {
            this.f2455a = lVar;
        }

        @Override // b1.j, b1.g.d
        public void b(g gVar) {
            l lVar = this.f2455a;
            if (lVar.D) {
                return;
            }
            lVar.G();
            this.f2455a.D = true;
        }

        @Override // b1.g.d
        public void d(g gVar) {
            l lVar = this.f2455a;
            int i3 = lVar.C - 1;
            lVar.C = i3;
            if (i3 == 0) {
                lVar.D = false;
                lVar.n();
            }
            gVar.w(this);
        }
    }

    @Override // b1.g
    public g A(long j3) {
        ArrayList<g> arrayList;
        this.f2421f = j3;
        if (j3 >= 0 && (arrayList = this.A) != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.A.get(i3).A(j3);
            }
        }
        return this;
    }

    @Override // b1.g
    public void B(g.c cVar) {
        this.f2437v = cVar;
        this.E |= 8;
        int size = this.A.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.A.get(i3).B(cVar);
        }
    }

    @Override // b1.g
    public g C(TimeInterpolator timeInterpolator) {
        this.E |= 1;
        ArrayList<g> arrayList = this.A;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.A.get(i3).C(timeInterpolator);
            }
        }
        this.f2422g = timeInterpolator;
        return this;
    }

    @Override // b1.g
    public void D(k.c cVar) {
        if (cVar == null) {
            this.f2438w = g.f2417y;
        } else {
            this.f2438w = cVar;
        }
        this.E |= 4;
        if (this.A != null) {
            for (int i3 = 0; i3 < this.A.size(); i3++) {
                this.A.get(i3).D(cVar);
            }
        }
    }

    @Override // b1.g
    public void E(android.support.v4.media.a aVar) {
        this.E |= 2;
        int size = this.A.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.A.get(i3).E(aVar);
        }
    }

    @Override // b1.g
    public g F(long j3) {
        this.f2420e = j3;
        return this;
    }

    @Override // b1.g
    public String H(String str) {
        String strH = super.H(str);
        for (int i3 = 0; i3 < this.A.size(); i3++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strH);
            sb.append("\n");
            sb.append(this.A.get(i3).H(str + "  "));
            strH = sb.toString();
        }
        return strH;
    }

    public l I(g gVar) {
        this.A.add(gVar);
        gVar.f2427l = this;
        long j3 = this.f2421f;
        if (j3 >= 0) {
            gVar.A(j3);
        }
        if ((this.E & 1) != 0) {
            gVar.C(this.f2422g);
        }
        if ((this.E & 2) != 0) {
            gVar.E(null);
        }
        if ((this.E & 4) != 0) {
            gVar.D(this.f2438w);
        }
        if ((this.E & 8) != 0) {
            gVar.B(this.f2437v);
        }
        return this;
    }

    public g J(int i3) {
        if (i3 < 0 || i3 >= this.A.size()) {
            return null;
        }
        return this.A.get(i3);
    }

    public l K(int i3) {
        if (i3 == 0) {
            this.B = true;
        } else {
            if (i3 != 1) {
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i3);
            }
            this.B = false;
        }
        return this;
    }

    @Override // b1.g
    public g a(g.d dVar) {
        super.a(dVar);
        return this;
    }

    @Override // b1.g
    public g b(View view) {
        for (int i3 = 0; i3 < this.A.size(); i3++) {
            this.A.get(i3).b(view);
        }
        this.f2424i.add(view);
        return this;
    }

    @Override // b1.g
    public void d() {
        super.d();
        int size = this.A.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.A.get(i3).d();
        }
    }

    @Override // b1.g
    public void e(n nVar) {
        if (t(nVar.f2460b)) {
            for (g gVar : this.A) {
                if (gVar.t(nVar.f2460b)) {
                    gVar.e(nVar);
                    nVar.f2461c.add(gVar);
                }
            }
        }
    }

    @Override // b1.g
    public void g(n nVar) {
        int size = this.A.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.A.get(i3).g(nVar);
        }
    }

    @Override // b1.g
    public void h(n nVar) {
        if (t(nVar.f2460b)) {
            for (g gVar : this.A) {
                if (gVar.t(nVar.f2460b)) {
                    gVar.h(nVar);
                    nVar.f2461c.add(gVar);
                }
            }
        }
    }

    @Override // b1.g
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public g clone() {
        l lVar = (l) super.clone();
        lVar.A = new ArrayList<>();
        int size = this.A.size();
        for (int i3 = 0; i3 < size; i3++) {
            g gVarClone = this.A.get(i3).clone();
            lVar.A.add(gVarClone);
            gVarClone.f2427l = lVar;
        }
        return lVar;
    }

    @Override // b1.g
    public void m(ViewGroup viewGroup, p.c cVar, p.c cVar2, ArrayList<n> arrayList, ArrayList<n> arrayList2) {
        long j3 = this.f2420e;
        int size = this.A.size();
        for (int i3 = 0; i3 < size; i3++) {
            g gVar = this.A.get(i3);
            if (j3 > 0 && (this.B || i3 == 0)) {
                long j4 = gVar.f2420e;
                if (j4 > 0) {
                    gVar.F(j4 + j3);
                } else {
                    gVar.F(j3);
                }
            }
            gVar.m(viewGroup, cVar, cVar2, arrayList, arrayList2);
        }
    }

    @Override // b1.g
    public void v(View view) {
        super.v(view);
        int size = this.A.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.A.get(i3).v(view);
        }
    }

    @Override // b1.g
    public g w(g.d dVar) {
        super.w(dVar);
        return this;
    }

    @Override // b1.g
    public g x(View view) {
        for (int i3 = 0; i3 < this.A.size(); i3++) {
            this.A.get(i3).x(view);
        }
        this.f2424i.remove(view);
        return this;
    }

    @Override // b1.g
    public void y(View view) {
        super.y(view);
        int size = this.A.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.A.get(i3).y(view);
        }
    }

    @Override // b1.g
    public void z() {
        if (this.A.isEmpty()) {
            G();
            n();
            return;
        }
        b bVar = new b(this);
        Iterator<g> it = this.A.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.C = this.A.size();
        if (this.B) {
            Iterator<g> it2 = this.A.iterator();
            while (it2.hasNext()) {
                it2.next().z();
            }
            return;
        }
        for (int i3 = 1; i3 < this.A.size(); i3++) {
            this.A.get(i3 - 1).a(new a(this, this.A.get(i3)));
        }
        g gVar = this.A.get(0);
        if (gVar != null) {
            gVar.z();
        }
    }
}

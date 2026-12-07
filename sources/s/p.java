package s;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f4801f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4804c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<r.e> f4802a = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<a> f4805d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4806e = -1;

    public class a {
        public a(p pVar, r.e eVar, p.d dVar, int i3) {
            new WeakReference(eVar);
            dVar.o(eVar.I);
            dVar.o(eVar.J);
            dVar.o(eVar.K);
            dVar.o(eVar.L);
            dVar.o(eVar.M);
        }
    }

    public p(int i3) {
        this.f4803b = -1;
        this.f4804c = 0;
        int i4 = f4801f;
        f4801f = i4 + 1;
        this.f4803b = i4;
        this.f4804c = i3;
    }

    public boolean a(r.e eVar) {
        if (this.f4802a.contains(eVar)) {
            return false;
        }
        this.f4802a.add(eVar);
        return true;
    }

    public void b(ArrayList<p> arrayList) {
        int size = this.f4802a.size();
        if (this.f4806e != -1 && size > 0) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                p pVar = arrayList.get(i3);
                if (this.f4806e == pVar.f4803b) {
                    d(this.f4804c, pVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c(p.d dVar, int i3) {
        int iO;
        int iO2;
        if (this.f4802a.size() == 0) {
            return 0;
        }
        ArrayList<r.e> arrayList = this.f4802a;
        r.f fVar = (r.f) arrayList.get(0).U;
        dVar.u();
        fVar.d(dVar, false);
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            arrayList.get(i4).d(dVar, false);
        }
        if (i3 == 0 && fVar.f4692z0 > 0) {
            r.b.a(fVar, dVar, arrayList, 0);
        }
        if (i3 == 1 && fVar.A0 > 0) {
            r.b.a(fVar, dVar, arrayList, 1);
        }
        try {
            dVar.q();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        this.f4805d = new ArrayList<>();
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            this.f4805d.add(new a(this, arrayList.get(i5), dVar, i3));
        }
        if (i3 == 0) {
            iO = dVar.o(fVar.I);
            iO2 = dVar.o(fVar.K);
            dVar.u();
        } else {
            iO = dVar.o(fVar.J);
            iO2 = dVar.o(fVar.L);
            dVar.u();
        }
        return iO2 - iO;
    }

    public void d(int i3, p pVar) {
        for (r.e eVar : this.f4802a) {
            pVar.a(eVar);
            if (i3 == 0) {
                eVar.f4671o0 = pVar.f4803b;
            } else {
                eVar.f4673p0 = pVar.f4803b;
            }
        }
        this.f4806e = pVar.f4803b;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i3 = this.f4804c;
        if (i3 == 0) {
            str = "Horizontal";
        } else if (i3 == 1) {
            str = "Vertical";
        } else {
            str = i3 == 2 ? "Both" : "Unknown";
        }
        sb.append(str);
        sb.append(" [");
        sb.append(this.f4803b);
        sb.append("] <");
        String string = sb.toString();
        Iterator<r.e> it = this.f4802a.iterator();
        while (it.hasNext()) {
            string = string + " " + it.next().f4659i0;
        }
        return i.f.a(string, " >");
    }
}

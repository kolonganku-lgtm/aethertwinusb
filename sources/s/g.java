package s;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q f4773d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4776g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f4770a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4771b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4772c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f4774e = a.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4777h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h f4778i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4779j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List<d> f4780k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List<g> f4781l = new ArrayList();

    public enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public g(q qVar) {
        this.f4773d = qVar;
    }

    @Override // s.d
    public void a(d dVar) {
        Iterator<g> it = this.f4781l.iterator();
        while (it.hasNext()) {
            if (!it.next().f4779j) {
                return;
            }
        }
        this.f4772c = true;
        d dVar2 = this.f4770a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f4771b) {
            this.f4773d.a(this);
            return;
        }
        g gVar = null;
        int i3 = 0;
        for (g gVar2 : this.f4781l) {
            if (!(gVar2 instanceof h)) {
                i3++;
                gVar = gVar2;
            }
        }
        if (gVar != null && i3 == 1 && gVar.f4779j) {
            h hVar = this.f4778i;
            if (hVar != null) {
                if (!hVar.f4779j) {
                    return;
                } else {
                    this.f4775f = this.f4777h * hVar.f4776g;
                }
            }
            c(gVar.f4776g + this.f4775f);
        }
        d dVar3 = this.f4770a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b() {
        this.f4781l.clear();
        this.f4780k.clear();
        this.f4779j = false;
        this.f4776g = 0;
        this.f4772c = false;
        this.f4771b = false;
    }

    public void c(int i3) {
        if (this.f4779j) {
            return;
        }
        this.f4779j = true;
        this.f4776g = i3;
        for (d dVar : this.f4780k) {
            dVar.a(dVar);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4773d.f4808b.f4659i0);
        sb.append(":");
        sb.append(this.f4774e);
        sb.append("(");
        sb.append(this.f4779j ? Integer.valueOf(this.f4776g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f4781l.size());
        sb.append(":d=");
        sb.append(this.f4780k.size());
        sb.append(">");
        return sb.toString();
    }
}

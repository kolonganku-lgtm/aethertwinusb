package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class l extends b0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f2140s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<RecyclerView.b0> f2141h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList<RecyclerView.b0> f2142i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<b> f2143j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<a> f2144k = new ArrayList<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList<ArrayList<RecyclerView.b0>> f2145l = new ArrayList<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList<ArrayList<b>> f2146m = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList<ArrayList<a>> f2147n = new ArrayList<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList<RecyclerView.b0> f2148o = new ArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList<RecyclerView.b0> f2149p = new ArrayList<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList<RecyclerView.b0> f2150q = new ArrayList<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList<RecyclerView.b0> f2151r = new ArrayList<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.b0 f2152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.b0 f2153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2154c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2155d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2156e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2157f;

        public a(RecyclerView.b0 b0Var, RecyclerView.b0 b0Var2, int i3, int i4, int i5, int i6) {
            this.f2152a = b0Var;
            this.f2153b = b0Var2;
            this.f2154c = i3;
            this.f2155d = i4;
            this.f2156e = i5;
            this.f2157f = i6;
        }

        public String toString() {
            StringBuilder sbA = android.support.v4.media.b.a("ChangeInfo{oldHolder=");
            sbA.append(this.f2152a);
            sbA.append(", newHolder=");
            sbA.append(this.f2153b);
            sbA.append(", fromX=");
            sbA.append(this.f2154c);
            sbA.append(", fromY=");
            sbA.append(this.f2155d);
            sbA.append(", toX=");
            sbA.append(this.f2156e);
            sbA.append(", toY=");
            sbA.append(this.f2157f);
            sbA.append('}');
            return sbA.toString();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.b0 f2158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2159b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2160c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2161d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2162e;

        public b(RecyclerView.b0 b0Var, int i3, int i4, int i5, int i6) {
            this.f2158a = b0Var;
            this.f2159b = i3;
            this.f2160c = i4;
            this.f2161d = i5;
            this.f2162e = i6;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.j
    public void e(RecyclerView.b0 b0Var) {
        View view = b0Var.f1937d;
        view.animate().cancel();
        int size = this.f2143j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.f2143j.get(size).f2158a == b0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(b0Var);
                this.f2143j.remove(size);
            }
        }
        l(this.f2144k, b0Var);
        if (this.f2141h.remove(b0Var)) {
            view.setAlpha(1.0f);
            c(b0Var);
        }
        if (this.f2142i.remove(b0Var)) {
            view.setAlpha(1.0f);
            c(b0Var);
        }
        int size2 = this.f2147n.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            ArrayList<a> arrayList = this.f2147n.get(size2);
            l(arrayList, b0Var);
            if (arrayList.isEmpty()) {
                this.f2147n.remove(size2);
            }
        }
        int size3 = this.f2146m.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            ArrayList<b> arrayList2 = this.f2146m.get(size3);
            int size4 = arrayList2.size();
            while (true) {
                size4--;
                if (size4 < 0) {
                    break;
                }
                if (arrayList2.get(size4).f2158a == b0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(b0Var);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.f2146m.remove(size3);
                    break;
                }
            }
        }
        int size5 = this.f2145l.size();
        while (true) {
            size5--;
            if (size5 < 0) {
                this.f2150q.remove(b0Var);
                this.f2148o.remove(b0Var);
                this.f2151r.remove(b0Var);
                this.f2149p.remove(b0Var);
                k();
                return;
            }
            ArrayList<RecyclerView.b0> arrayList3 = this.f2145l.get(size5);
            if (arrayList3.remove(b0Var)) {
                view.setAlpha(1.0f);
                c(b0Var);
                if (arrayList3.isEmpty()) {
                    this.f2145l.remove(size5);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.j
    public void f() {
        int size = this.f2143j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            b bVar = this.f2143j.get(size);
            View view = bVar.f2158a.f1937d;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(bVar.f2158a);
            this.f2143j.remove(size);
        }
        int size2 = this.f2141h.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            c(this.f2141h.get(size2));
            this.f2141h.remove(size2);
        }
        int size3 = this.f2142i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.b0 b0Var = this.f2142i.get(size3);
            b0Var.f1937d.setAlpha(1.0f);
            c(b0Var);
            this.f2142i.remove(size3);
        }
        int size4 = this.f2144k.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            a aVar = this.f2144k.get(size4);
            RecyclerView.b0 b0Var2 = aVar.f2152a;
            if (b0Var2 != null) {
                m(aVar, b0Var2);
            }
            RecyclerView.b0 b0Var3 = aVar.f2153b;
            if (b0Var3 != null) {
                m(aVar, b0Var3);
            }
        }
        this.f2144k.clear();
        if (!g()) {
            return;
        }
        int size5 = this.f2146m.size();
        while (true) {
            size5--;
            if (size5 < 0) {
                break;
            }
            ArrayList<b> arrayList = this.f2146m.get(size5);
            int size6 = arrayList.size();
            while (true) {
                size6--;
                if (size6 >= 0) {
                    b bVar2 = arrayList.get(size6);
                    View view2 = bVar2.f2158a.f1937d;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(bVar2.f2158a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f2146m.remove(arrayList);
                    }
                }
            }
        }
        int size7 = this.f2145l.size();
        while (true) {
            size7--;
            if (size7 < 0) {
                break;
            }
            ArrayList<RecyclerView.b0> arrayList2 = this.f2145l.get(size7);
            int size8 = arrayList2.size();
            while (true) {
                size8--;
                if (size8 >= 0) {
                    RecyclerView.b0 b0Var4 = arrayList2.get(size8);
                    b0Var4.f1937d.setAlpha(1.0f);
                    c(b0Var4);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f2145l.remove(arrayList2);
                    }
                }
            }
        }
        int size9 = this.f2147n.size();
        while (true) {
            size9--;
            if (size9 < 0) {
                j(this.f2150q);
                j(this.f2149p);
                j(this.f2148o);
                j(this.f2151r);
                d();
                return;
            }
            ArrayList<a> arrayList3 = this.f2147n.get(size9);
            int size10 = arrayList3.size();
            while (true) {
                size10--;
                if (size10 >= 0) {
                    a aVar2 = arrayList3.get(size10);
                    RecyclerView.b0 b0Var5 = aVar2.f2152a;
                    if (b0Var5 != null) {
                        m(aVar2, b0Var5);
                    }
                    RecyclerView.b0 b0Var6 = aVar2.f2153b;
                    if (b0Var6 != null) {
                        m(aVar2, b0Var6);
                    }
                    if (arrayList3.isEmpty()) {
                        this.f2147n.remove(arrayList3);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.j
    public boolean g() {
        return (this.f2142i.isEmpty() && this.f2144k.isEmpty() && this.f2143j.isEmpty() && this.f2141h.isEmpty() && this.f2149p.isEmpty() && this.f2150q.isEmpty() && this.f2148o.isEmpty() && this.f2151r.isEmpty() && this.f2146m.isEmpty() && this.f2145l.isEmpty() && this.f2147n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean i(RecyclerView.b0 b0Var, int i3, int i4, int i5, int i6) {
        View view = b0Var.f1937d;
        int translationX = i3 + ((int) view.getTranslationX());
        int translationY = i4 + ((int) b0Var.f1937d.getTranslationY());
        n(b0Var);
        int i7 = i5 - translationX;
        int i8 = i6 - translationY;
        if (i7 == 0 && i8 == 0) {
            c(b0Var);
            return false;
        }
        if (i7 != 0) {
            view.setTranslationX(-i7);
        }
        if (i8 != 0) {
            view.setTranslationY(-i8);
        }
        this.f2143j.add(new b(b0Var, translationX, translationY, i5, i6));
        return true;
    }

    public void j(List<RecyclerView.b0> list) {
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                list.get(size).f1937d.animate().cancel();
            }
        }
    }

    public void k() {
        if (g()) {
            return;
        }
        d();
    }

    public final void l(List<a> list, RecyclerView.b0 b0Var) {
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            a aVar = list.get(size);
            if (m(aVar, b0Var) && aVar.f2152a == null && aVar.f2153b == null) {
                list.remove(aVar);
            }
        }
    }

    public final boolean m(a aVar, RecyclerView.b0 b0Var) {
        if (aVar.f2153b == b0Var) {
            aVar.f2153b = null;
        } else {
            if (aVar.f2152a != b0Var) {
                return false;
            }
            aVar.f2152a = null;
        }
        b0Var.f1937d.setAlpha(1.0f);
        b0Var.f1937d.setTranslationX(0.0f);
        b0Var.f1937d.setTranslationY(0.0f);
        c(b0Var);
        return true;
    }

    public final void n(RecyclerView.b0 b0Var) {
        if (f2140s == null) {
            f2140s = new ValueAnimator().getInterpolator();
        }
        b0Var.f1937d.animate().setInterpolator(f2140s);
        e(b0Var);
    }
}

package androidx.lifecycle;

import android.annotation.SuppressLint;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference<g> f1613c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l.a<f, a> f1611a = new l.a<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1614d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1615e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1616f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList<d.c> f1617g = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d.c f1612b = d.c.INITIALIZED;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1618h = true;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public d.c f1619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e f1620b;

        public a(f fVar, d.c cVar) {
            e reflectiveGenericLifecycleObserver;
            Map<Class<?>, Integer> map = j.f1621a;
            boolean z3 = fVar instanceof e;
            boolean z4 = fVar instanceof b;
            if (z3 && z4) {
                reflectiveGenericLifecycleObserver = new FullLifecycleObserverAdapter((b) fVar, (e) fVar);
            } else if (z4) {
                reflectiveGenericLifecycleObserver = new FullLifecycleObserverAdapter((b) fVar, null);
            } else if (z3) {
                reflectiveGenericLifecycleObserver = (e) fVar;
            } else {
                Class<?> cls = fVar.getClass();
                if (j.c(cls) == 2) {
                    List list = (List) ((HashMap) j.f1622b).get(cls);
                    if (list.size() == 1) {
                        reflectiveGenericLifecycleObserver = new SingleGeneratedAdapterObserver(j.a((Constructor) list.get(0), fVar));
                    } else {
                        c[] cVarArr = new c[list.size()];
                        for (int i3 = 0; i3 < list.size(); i3++) {
                            cVarArr[i3] = j.a((Constructor) list.get(i3), fVar);
                        }
                        reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(cVarArr);
                    }
                } else {
                    reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(fVar);
                }
            }
            this.f1620b = reflectiveGenericLifecycleObserver;
            this.f1619a = cVar;
        }

        public void a(g gVar, d.b bVar) {
            d.c cVarA = bVar.a();
            this.f1619a = h.f(this.f1619a, cVarA);
            this.f1620b.g(gVar, bVar);
            this.f1619a = cVarA;
        }
    }

    public h(g gVar) {
        this.f1613c = new WeakReference<>(gVar);
    }

    public static d.c f(d.c cVar, d.c cVar2) {
        return (cVar2 == null || cVar2.compareTo(cVar) >= 0) ? cVar : cVar2;
    }

    @Override // androidx.lifecycle.d
    public void a(f fVar) {
        g gVar;
        d("addObserver");
        d.c cVar = this.f1612b;
        d.c cVar2 = d.c.DESTROYED;
        if (cVar != cVar2) {
            cVar2 = d.c.INITIALIZED;
        }
        a aVar = new a(fVar, cVar2);
        if (this.f1611a.d(fVar, aVar) == null && (gVar = this.f1613c.get()) != null) {
            boolean z3 = this.f1614d != 0 || this.f1615e;
            d.c cVarC = c(fVar);
            this.f1614d++;
            while (aVar.f1619a.compareTo(cVarC) < 0 && this.f1611a.f4291h.containsKey(fVar)) {
                this.f1617g.add(aVar.f1619a);
                d.b bVarB = d.b.b(aVar.f1619a);
                if (bVarB == null) {
                    StringBuilder sbA = android.support.v4.media.b.a("no event up from ");
                    sbA.append(aVar.f1619a);
                    throw new IllegalStateException(sbA.toString());
                }
                aVar.a(gVar, bVarB);
                h();
                cVarC = c(fVar);
            }
            if (!z3) {
                j();
            }
            this.f1614d--;
        }
    }

    @Override // androidx.lifecycle.d
    public void b(f fVar) {
        d("removeObserver");
        this.f1611a.e(fVar);
    }

    public final d.c c(f fVar) {
        l.a<f, a> aVar = this.f1611a;
        d.c cVar = null;
        l.b.c<f, a> cVar2 = aVar.f4291h.containsKey(fVar) ? aVar.f4291h.get(fVar).f4299g : null;
        d.c cVar3 = cVar2 != null ? cVar2.f4297e.f1619a : null;
        if (!this.f1617g.isEmpty()) {
            ArrayList<d.c> arrayList = this.f1617g;
            cVar = arrayList.get(arrayList.size() - 1);
        }
        return f(f(this.f1612b, cVar3), cVar);
    }

    @SuppressLint({"RestrictedApi"})
    public final void d(String str) {
        if (this.f1618h && !k.a.e().b()) {
            throw new IllegalStateException(b0.c.a("Method ", str, " must be called on the main thread"));
        }
    }

    public void e(d.b bVar) {
        d("handleLifecycleEvent");
        g(bVar.a());
    }

    public final void g(d.c cVar) {
        if (this.f1612b == cVar) {
            return;
        }
        this.f1612b = cVar;
        if (this.f1615e || this.f1614d != 0) {
            this.f1616f = true;
            return;
        }
        this.f1615e = true;
        j();
        this.f1615e = false;
    }

    public final void h() {
        ArrayList<d.c> arrayList = this.f1617g;
        arrayList.remove(arrayList.size() - 1);
    }

    public void i(d.c cVar) {
        d("setCurrentState");
        g(cVar);
    }

    public final void j() {
        d.b bVar;
        g gVar = this.f1613c.get();
        if (gVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            l.a<f, a> aVar = this.f1611a;
            boolean z3 = true;
            if (aVar.f4295g != 0) {
                d.c cVar = aVar.f4292d.f4297e.f1619a;
                d.c cVar2 = aVar.f4293e.f4297e.f1619a;
                if (cVar != cVar2 || this.f1612b != cVar2) {
                    z3 = false;
                }
            }
            if (z3) {
                this.f1616f = false;
                return;
            }
            this.f1616f = false;
            if (this.f1612b.compareTo(aVar.f4292d.f4297e.f1619a) < 0) {
                l.a<f, a> aVar2 = this.f1611a;
                l.b.C0062b c0062b = new l.b.C0062b(aVar2.f4293e, aVar2.f4292d);
                aVar2.f4294f.put(c0062b, Boolean.FALSE);
                while (true) {
                    if (!c0062b.hasNext() || this.f1616f) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) c0062b.next();
                    a aVar3 = (a) entry.getValue();
                    while (aVar3.f1619a.compareTo(this.f1612b) > 0 && !this.f1616f && this.f1611a.contains((f) entry.getKey())) {
                        int iOrdinal = aVar3.f1619a.ordinal();
                        if (iOrdinal == 2) {
                            bVar = d.b.ON_DESTROY;
                        } else if (iOrdinal != 3) {
                            bVar = iOrdinal != 4 ? null : d.b.ON_PAUSE;
                        } else {
                            bVar = d.b.ON_STOP;
                        }
                        if (bVar == null) {
                            StringBuilder sbA = android.support.v4.media.b.a("no event down from ");
                            sbA.append(aVar3.f1619a);
                            throw new IllegalStateException(sbA.toString());
                        }
                        this.f1617g.add(bVar.a());
                        aVar3.a(gVar, bVar);
                        h();
                    }
                }
            }
            l.b.c<f, a> cVar3 = this.f1611a.f4293e;
            if (!this.f1616f && cVar3 != null && this.f1612b.compareTo(cVar3.f4297e.f1619a) > 0) {
                l.b<f, a>.d dVarB = this.f1611a.b();
                while (dVarB.hasNext() && !this.f1616f) {
                    Map.Entry entry2 = (Map.Entry) dVarB.next();
                    a aVar4 = (a) entry2.getValue();
                    while (aVar4.f1619a.compareTo(this.f1612b) < 0 && !this.f1616f && this.f1611a.contains((f) entry2.getKey())) {
                        this.f1617g.add(aVar4.f1619a);
                        d.b bVarB = d.b.b(aVar4.f1619a);
                        if (bVarB == null) {
                            StringBuilder sbA2 = android.support.v4.media.b.a("no event up from ");
                            sbA2.append(aVar4.f1619a);
                            throw new IllegalStateException(sbA2.toString());
                        }
                        aVar4.a(gVar, bVarB);
                        h();
                    }
                }
            }
        }
    }
}

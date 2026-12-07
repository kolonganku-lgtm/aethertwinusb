package l;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c<K, V> f4292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c<K, V> f4293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakHashMap<f<K, V>, Boolean> f4294f = new WeakHashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4295g = 0;

    public static class a<K, V> extends e<K, V> {
        public a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // l.b.e
        public c<K, V> b(c<K, V> cVar) {
            return cVar.f4299g;
        }

        @Override // l.b.e
        public c<K, V> c(c<K, V> cVar) {
            return cVar.f4298f;
        }
    }

    /* JADX INFO: renamed from: l.b$b, reason: collision with other inner class name */
    public static class C0062b<K, V> extends e<K, V> {
        public C0062b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // l.b.e
        public c<K, V> b(c<K, V> cVar) {
            return cVar.f4298f;
        }

        @Override // l.b.e
        public c<K, V> c(c<K, V> cVar) {
            return cVar.f4299g;
        }
    }

    public static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final K f4296d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final V f4297e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c<K, V> f4298f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public c<K, V> f4299g;

        public c(K k3, V v3) {
            this.f4296d = k3;
            this.f4297e = v3;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f4296d.equals(cVar.f4296d) && this.f4297e.equals(cVar.f4297e);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f4296d;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f4297e;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f4296d.hashCode() ^ this.f4297e.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v3) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f4296d + "=" + this.f4297e;
        }
    }

    public class d implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c<K, V> f4300d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f4301e = true;

        public d() {
        }

        @Override // l.b.f
        public void a(c<K, V> cVar) {
            c<K, V> cVar2 = this.f4300d;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f4299g;
                this.f4300d = cVar3;
                this.f4301e = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f4301e) {
                return b.this.f4292d != null;
            }
            c<K, V> cVar = this.f4300d;
            return (cVar == null || cVar.f4298f == null) ? false : true;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f4301e) {
                this.f4301e = false;
                this.f4300d = b.this.f4292d;
            } else {
                c<K, V> cVar = this.f4300d;
                this.f4300d = cVar != null ? cVar.f4298f : null;
            }
            return this.f4300d;
        }
    }

    public static abstract class e<K, V> implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c<K, V> f4303d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c<K, V> f4304e;

        public e(c<K, V> cVar, c<K, V> cVar2) {
            this.f4303d = cVar2;
            this.f4304e = cVar;
        }

        @Override // l.b.f
        public void a(c<K, V> cVar) {
            c<K, V> cVarC = null;
            if (this.f4303d == cVar && cVar == this.f4304e) {
                this.f4304e = null;
                this.f4303d = null;
            }
            c<K, V> cVar2 = this.f4303d;
            if (cVar2 == cVar) {
                this.f4303d = b(cVar2);
            }
            c<K, V> cVar3 = this.f4304e;
            if (cVar3 == cVar) {
                c<K, V> cVar4 = this.f4303d;
                if (cVar3 != cVar4 && cVar4 != null) {
                    cVarC = c(cVar3);
                }
                this.f4304e = cVarC;
            }
        }

        public abstract c<K, V> b(c<K, V> cVar);

        public abstract c<K, V> c(c<K, V> cVar);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4304e != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            c<K, V> cVar = this.f4304e;
            c<K, V> cVar2 = this.f4303d;
            this.f4304e = (cVar == cVar2 || cVar2 == null) ? null : c(cVar);
            return cVar;
        }
    }

    public interface f<K, V> {
        void a(c<K, V> cVar);
    }

    public c<K, V> a(K k3) {
        c<K, V> cVar = this.f4292d;
        while (cVar != null && !cVar.f4296d.equals(k3)) {
            cVar = cVar.f4298f;
        }
        return cVar;
    }

    public b<K, V>.d b() {
        b<K, V>.d dVar = new d();
        this.f4294f.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public c<K, V> c(K k3, V v3) {
        c<K, V> cVar = new c<>(k3, v3);
        this.f4295g++;
        c<K, V> cVar2 = this.f4293e;
        if (cVar2 == null) {
            this.f4292d = cVar;
            this.f4293e = cVar;
            return cVar;
        }
        cVar2.f4298f = cVar;
        cVar.f4299g = cVar2;
        this.f4293e = cVar;
        return cVar;
    }

    public V d(K k3, V v3) {
        c<K, V> cVarA = a(k3);
        if (cVarA != null) {
            return cVarA.f4297e;
        }
        c(k3, v3);
        return null;
    }

    public V e(K k3) {
        c<K, V> cVarA = a(k3);
        if (cVarA == null) {
            return null;
        }
        this.f4295g--;
        if (!this.f4294f.isEmpty()) {
            Iterator<f<K, V>> it = this.f4294f.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(cVarA);
            }
        }
        c<K, V> cVar = cVarA.f4299g;
        if (cVar != null) {
            cVar.f4298f = cVarA.f4298f;
        } else {
            this.f4292d = cVarA.f4298f;
        }
        c<K, V> cVar2 = cVarA.f4298f;
        if (cVar2 != null) {
            cVar2.f4299g = cVar;
        } else {
            this.f4293e = cVar;
        }
        cVarA.f4298f = null;
        cVarA.f4299g = null;
        return cVarA.f4297e;
    }

    public boolean equals(Object obj) {
        e eVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f4295g != bVar.f4295g) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
        while (true) {
            eVar = (e) it;
            if (!eVar.hasNext()) {
                break;
            }
            e eVar2 = (e) it2;
            if (!eVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) eVar.next();
            Object next = eVar2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (eVar.hasNext() || ((e) it2).hasNext()) ? false : true;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) eVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f4292d, this.f4293e);
        this.f4294f.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public String toString() {
        StringBuilder sbA = android.support.v4.media.b.a("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                sbA.append("]");
                return sbA.toString();
            }
            sbA.append(((Map.Entry) eVar.next()).toString());
            if (eVar.hasNext()) {
                sbA.append(", ");
            }
        }
    }
}

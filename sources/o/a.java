package o;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import o.g.b;
import o.g.c;
import o.g.e;

/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends h<K, V> implements Map<K, V> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g<K, V> f4402k;

    /* JADX INFO: renamed from: o.a$a, reason: collision with other inner class name */
    public class C0067a extends g<K, V> {
        public C0067a() {
        }

        @Override // o.g
        public void a() {
            a.this.clear();
        }

        @Override // o.g
        public Object b(int i3, int i4) {
            return a.this.f4450e[(i3 << 1) + i4];
        }

        @Override // o.g
        public Map<K, V> c() {
            return a.this;
        }

        @Override // o.g
        public int d() {
            return a.this.f4451f;
        }

        @Override // o.g
        public int e(Object obj) {
            return a.this.m(obj);
        }

        @Override // o.g
        public int f(Object obj) {
            return a.this.o(obj);
        }

        @Override // o.g
        public void g(K k3, V v3) {
            a.this.put(k3, v3);
        }

        @Override // o.g
        public void h(int i3) {
            a.this.q(i3);
        }

        @Override // o.g
        public V i(int i3, V v3) {
            int i4 = (i3 << 1) + 1;
            Object[] objArr = a.this.f4450e;
            V v4 = (V) objArr[i4];
            objArr[i4] = v3;
            return v4;
        }
    }

    public a() {
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        g<K, V> gVarT = t();
        if (gVarT.f4430a == null) {
            gVarT.f4430a = gVarT.new b();
        }
        return gVarT.f4430a;
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        g<K, V> gVarT = t();
        if (gVarT.f4431b == null) {
            gVarT.f4431b = gVarT.new c();
        }
        return gVarT.f4431b;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        j(map.size() + this.f4451f);
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public final g<K, V> t() {
        if (this.f4402k == null) {
            this.f4402k = new C0067a();
        }
        return this.f4402k;
    }

    @Override // java.util.Map
    public Collection<V> values() {
        g<K, V> gVarT = t();
        if (gVarT.f4432c == null) {
            gVarT.f4432c = gVarT.new e();
        }
        return gVarT.f4432c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(h hVar) {
        if (hVar != null) {
            int i3 = hVar.f4451f;
            j(this.f4451f + i3);
            if (this.f4451f != 0) {
                for (int i4 = 0; i4 < i3; i4++) {
                    put(hVar.p(i4), hVar.s(i4));
                }
            } else if (i3 > 0) {
                System.arraycopy(hVar.f4449d, 0, this.f4449d, 0, i3);
                System.arraycopy(hVar.f4450e, 0, this.f4450e, 0, i3 << 1);
                this.f4451f = i3;
            }
        }
    }
}

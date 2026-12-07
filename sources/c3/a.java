package c3;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class a<K, V> implements j<K, V>, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<K, List<V>> f2611d = new LinkedHashMap();

    /* JADX INFO: renamed from: c3.a$a, reason: collision with other inner class name */
    public class C0032a implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final K f2612d;

        public C0032a(K k3) {
            this.f2612d = k3;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f2612d;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return (V) a.this.get(this.f2612d);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v3) {
            return (V) a.this.put(this.f2612d, v3);
        }
    }

    @Override // c3.j
    public int b(Object obj) {
        List<V> listI = i(obj, false);
        if (listI == null) {
            return 0;
        }
        return listI.size();
    }

    @Override // c3.j
    public V c(Object obj, int i3) {
        List<V> listI = i(obj, false);
        if (listI == null) {
            return null;
        }
        return listI.get(i3);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f2611d.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Iterator<List<V>> it = this.f2611d.values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // c3.j
    public List<V> e(Object obj) {
        return this.f2611d.get(obj);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator<K> it = keySet().iterator();
        while (it.hasNext()) {
            hashSet.add(new C0032a(it.next()));
        }
        return hashSet;
    }

    @Override // java.util.Map
    public V get(Object obj) {
        List<V> listI = i(obj, false);
        if (listI == null) {
            return null;
        }
        return listI.get(listI.size() - 1);
    }

    @Override // c3.j
    public void h(K k3, V v3) {
        i(k3, true).add(v3);
    }

    public final List<V> i(Object obj, boolean z3) {
        List<V> list = this.f2611d.get(obj);
        if (list != null || !z3) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        this.f2611d.put(obj, arrayList);
        return arrayList;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f2611d.isEmpty();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return this.f2611d.keySet();
    }

    @Override // java.util.Map
    public V put(K k3, V v3) {
        List<V> listI = i(k3, true);
        if (!listI.isEmpty()) {
            return listI.set(listI.size() - 1, v3);
        }
        listI.add(v3);
        return null;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        if (!(map instanceof j)) {
            for (K k3 : map.keySet()) {
                put(k3, map.get(k3));
            }
            return;
        }
        j jVar = (j) map;
        for (K k4 : jVar.keySet()) {
            List<V> listE = jVar.e(k4);
            this.f2611d.get(k4);
            this.f2611d.put(k4, new ArrayList(listE));
        }
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        List<V> listRemove = this.f2611d.remove(obj);
        if (listRemove == null) {
            return null;
        }
        return listRemove.get(0);
    }

    @Override // java.util.Map
    public int size() {
        return this.f2611d.size();
    }

    public String toString() {
        return this.f2611d.toString();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        ArrayList arrayList = new ArrayList(this.f2611d.size());
        Iterator<List<V>> it = this.f2611d.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next());
        }
        return arrayList;
    }
}

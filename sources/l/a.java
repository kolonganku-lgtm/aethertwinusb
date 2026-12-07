package l;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends b<K, V> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HashMap<K, b.c<K, V>> f4291h = new HashMap<>();

    @Override // l.b
    public b.c<K, V> a(K k3) {
        return this.f4291h.get(k3);
    }

    public boolean contains(K k3) {
        return this.f4291h.containsKey(k3);
    }

    @Override // l.b
    public V d(K k3, V v3) {
        b.c<K, V> cVar = this.f4291h.get(k3);
        if (cVar != null) {
            return cVar.f4297e;
        }
        this.f4291h.put(k3, c(k3, v3));
        return null;
    }

    @Override // l.b
    public V e(K k3) {
        V v3 = (V) super.e(k3);
        this.f4291h.remove(k3);
        return v3;
    }
}

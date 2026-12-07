package o;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b extends g<Object, Object> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f4404d;

    public b(c cVar) {
        this.f4404d = cVar;
    }

    @Override // o.g
    public void a() {
        this.f4404d.clear();
    }

    @Override // o.g
    public Object b(int i3, int i4) {
        return this.f4404d.f4412e[i3];
    }

    @Override // o.g
    public Map<Object, Object> c() {
        throw new UnsupportedOperationException("not a map");
    }

    @Override // o.g
    public int d() {
        return this.f4404d.f4413f;
    }

    @Override // o.g
    public int e(Object obj) {
        return this.f4404d.indexOf(obj);
    }

    @Override // o.g
    public int f(Object obj) {
        return this.f4404d.indexOf(obj);
    }

    @Override // o.g
    public void g(Object obj, Object obj2) {
        this.f4404d.add(obj);
    }

    @Override // o.g
    public void h(int i3) {
        this.f4404d.e(i3);
    }

    @Override // o.g
    public Object i(int i3, Object obj) {
        throw new UnsupportedOperationException("not a map");
    }
}

package p2;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f4585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f.a f4586e;

    public static final class a extends s2.b implements r2.b<String, f.a, String> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f4587d = new a();

        public a() {
            super(2);
        }

        @Override // r2.b
        public String a(String str, f.a aVar) {
            String str2 = str;
            f.a aVar2 = aVar;
            g2.e.d(str2, "acc");
            g2.e.d(aVar2, "element");
            if (str2.length() == 0) {
                return aVar2.toString();
            }
            return str2 + ", " + aVar2;
        }
    }

    public c(f fVar, f.a aVar) {
        g2.e.d(fVar, "left");
        g2.e.d(aVar, "element");
        this.f4585d = fVar;
        this.f4586e = aVar;
    }

    public final int a() {
        int i3 = 2;
        c cVar = this;
        while (true) {
            f fVar = cVar.f4585d;
            if (!(fVar instanceof c)) {
                fVar = null;
            }
            cVar = (c) fVar;
            if (cVar == null) {
                return i3;
            }
            i3++;
        }
    }

    public boolean equals(Object obj) {
        boolean zA;
        if (this != obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (cVar.a() != a()) {
                return false;
            }
            Objects.requireNonNull(cVar);
            c cVar2 = this;
            while (true) {
                f.a aVar = cVar2.f4586e;
                if (!g2.e.a(cVar.get(aVar.getKey()), aVar)) {
                    zA = false;
                    break;
                }
                f fVar = cVar2.f4585d;
                if (!(fVar instanceof c)) {
                    Objects.requireNonNull(fVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                    f.a aVar2 = (f.a) fVar;
                    zA = g2.e.a(cVar.get(aVar2.getKey()), aVar2);
                    break;
                }
                cVar2 = (c) fVar;
            }
            if (!zA) {
                return false;
            }
        }
        return true;
    }

    @Override // p2.f
    public <R> R fold(R r3, r2.b<? super R, ? super f.a, ? extends R> bVar) {
        g2.e.d(bVar, "operation");
        return bVar.a((Object) this.f4585d.fold(r3, bVar), this.f4586e);
    }

    @Override // p2.f
    public <E extends f.a> E get(f.b<E> bVar) {
        g2.e.d(bVar, "key");
        c cVar = this;
        while (true) {
            E e4 = (E) cVar.f4586e.get(bVar);
            if (e4 != null) {
                return e4;
            }
            f fVar = cVar.f4585d;
            if (!(fVar instanceof c)) {
                return (E) fVar.get(bVar);
            }
            cVar = (c) fVar;
        }
    }

    public int hashCode() {
        return this.f4586e.hashCode() + this.f4585d.hashCode();
    }

    @Override // p2.f
    public f minusKey(f.b<?> bVar) {
        g2.e.d(bVar, "key");
        if (this.f4586e.get(bVar) != null) {
            return this.f4585d;
        }
        f fVarMinusKey = this.f4585d.minusKey(bVar);
        if (fVarMinusKey == this.f4585d) {
            return this;
        }
        return fVarMinusKey == h.f4591d ? this.f4586e : new c(fVarMinusKey, this.f4586e);
    }

    public String toString() {
        return androidx.activity.b.a(android.support.v4.media.b.a("["), (String) fold("", a.f4587d), "]");
    }
}

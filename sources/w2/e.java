package w2;

import java.util.Iterator;
import z1.q;

/* JADX INFO: loaded from: classes.dex */
public class e extends q {
    public static final <T> b<T> v(Iterator<? extends T> it) {
        g2.e.d(it, "$this$asSequence");
        b dVar = new d(it);
        g2.e.d(dVar, "$this$constrainOnce");
        return dVar instanceof a ? (a) dVar : new a(dVar);
    }
}

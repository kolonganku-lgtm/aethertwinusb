package w2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import z1.q;

/* JADX INFO: loaded from: classes.dex */
public final class c extends e {
    public static final <T> List<T> w(b<? extends T> bVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = ((a) bVar).iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return q.o(arrayList);
    }
}

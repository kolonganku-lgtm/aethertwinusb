package p;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f4536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f4537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f4538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f4539d;

    /* JADX WARN: Type inference failed for: r3v2, types: [o.h, p.e] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList, p.e] */
    /* JADX WARN: Type inference failed for: r3v5, types: [o.a, p.e] */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.util.SparseArray, p.e] */
    /* JADX WARN: Type inference failed for: r3v7, types: [o.e, p.e] */
    public c(int i3) {
        if (i3 == 1) {
            this.f4536a = new e(10, 1);
            this.f4537b = new o.h();
            this.f4538c = new ArrayList();
            this.f4539d = new HashSet();
            return;
        }
        if (i3 != 2) {
            this.f4536a = new e(256, 0);
            this.f4537b = new e(256, 0);
            this.f4538c = new e(256, 0);
            this.f4539d = new h[32];
            return;
        }
        this.f4536a = new o.a();
        this.f4537b = new SparseArray();
        this.f4538c = new o.e();
        this.f4539d = new o.a();
    }

    public void a(T t3) {
        if (((o.h) this.f4537b).m(t3) >= 0) {
            return;
        }
        ((o.h) this.f4537b).put(t3, null);
    }

    public void b(T t3, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t3)) {
            return;
        }
        if (hashSet.contains(t3)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t3);
        ArrayList arrayList2 = (ArrayList) ((o.h) this.f4537b).getOrDefault(t3, null);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                b(arrayList2.get(i3), arrayList, hashSet);
            }
        }
        hashSet.remove(t3);
        arrayList.add(t3);
    }

    public ArrayList<T> c() {
        ArrayList<T> arrayList = (ArrayList) this.f4536a.a();
        return arrayList == 0 ? new ArrayList<>() : arrayList;
    }

    public void d(ArrayList<T> arrayList) {
        arrayList.clear();
        this.f4536a.c(arrayList);
    }
}

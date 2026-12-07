package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class u0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f1528e;

    public u0(s0 s0Var, ArrayList arrayList, Map map) {
        this.f1527d = arrayList;
        this.f1528e = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        int size = this.f1527d.size();
        for (int i3 = 0; i3 < size; i3++) {
            View view = (View) this.f1527d.get(i3);
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            view.setTransitionName((String) this.f1528e.get(view.getTransitionName()));
        }
    }
}

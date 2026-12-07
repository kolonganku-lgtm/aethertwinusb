package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class t0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f1519e;

    public t0(s0 s0Var, ArrayList arrayList, Map map) {
        this.f1518d = arrayList;
        this.f1519e = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        int size = this.f1518d.size();
        for (int i3 = 0; i3 < size; i3++) {
            View view = (View) this.f1518d.get(i3);
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            String transitionName = view.getTransitionName();
            if (transitionName != null) {
                Iterator it = this.f1519e.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = null;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    if (transitionName.equals(entry.getValue())) {
                        str = (String) entry.getKey();
                        break;
                    }
                }
                view.setTransitionName(str);
            }
        }
    }
}

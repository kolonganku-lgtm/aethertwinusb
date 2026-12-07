package f0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class i implements h0.a<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f3743a;

    public i(String str) {
        this.f3743a = str;
    }

    @Override // h0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(j.a aVar) {
        synchronized (j.f3746c) {
            o.h<String, ArrayList<h0.a<j.a>>> hVar = j.f3747d;
            ArrayList<h0.a<j.a>> arrayList = hVar.get(this.f3743a);
            if (arrayList == null) {
                return;
            }
            hVar.remove(this.f3743a);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList.get(i3).a(aVar);
            }
        }
    }
}

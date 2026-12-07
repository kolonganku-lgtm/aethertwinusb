package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class j implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1352d;

    public j(c cVar, ArrayList arrayList) {
        this.f1352d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        q0.o(this.f1352d, 4);
    }
}

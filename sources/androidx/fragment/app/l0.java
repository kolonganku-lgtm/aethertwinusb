package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class l0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1400d;

    public l0(ArrayList arrayList) {
        this.f1400d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        q0.o(this.f1400d, 4);
    }
}

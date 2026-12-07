package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class i implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f1345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f1346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Rect f1347f;

    public i(c cVar, s0 s0Var, View view, Rect rect) {
        this.f1345d = s0Var;
        this.f1346e = view;
        this.f1347f = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1345d.j(this.f1346e, this.f1347f);
    }
}

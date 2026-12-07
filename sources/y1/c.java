package y1;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public class c implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.floatingactionbutton.d f5261d;

    public c(com.google.android.material.floatingactionbutton.d dVar) {
        this.f5261d = dVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        com.google.android.material.floatingactionbutton.d dVar = this.f5261d;
        float rotation = dVar.f3006y.getRotation();
        if (dVar.f2999r == rotation) {
            return true;
        }
        dVar.f2999r = rotation;
        dVar.u();
        return true;
    }
}

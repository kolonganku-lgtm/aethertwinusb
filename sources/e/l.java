package e;

import android.view.View;
import i0.t;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class l extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f3435a;

    public l(h hVar) {
        this.f3435a = hVar;
    }

    @Override // i0.s
    public void a(View view) {
        this.f3435a.f3392s.setAlpha(1.0f);
        this.f3435a.f3395v.d(null);
        this.f3435a.f3395v = null;
    }

    @Override // i0.t, i0.s
    public void b(View view) {
        this.f3435a.f3392s.setVisibility(0);
        this.f3435a.f3392s.sendAccessibilityEvent(32);
        if (this.f3435a.f3392s.getParent() instanceof View) {
            View view2 = (View) this.f3435a.f3392s.getParent();
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            view2.requestApplyInsets();
        }
    }
}

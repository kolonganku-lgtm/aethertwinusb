package i0;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class n implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f4059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ViewTreeObserver f4060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Runnable f4061f;

    public n(View view, Runnable runnable) {
        this.f4059d = view;
        this.f4060e = view.getViewTreeObserver();
        this.f4061f = runnable;
    }

    public static n a(View view, Runnable runnable) {
        Objects.requireNonNull(view, "view == null");
        n nVar = new n(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(nVar);
        view.addOnAttachStateChangeListener(nVar);
        return nVar;
    }

    public void b() {
        if (this.f4060e.isAlive()) {
            this.f4060e.removeOnPreDrawListener(this);
        } else {
            this.f4059d.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f4059d.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f4061f.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f4060e = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}

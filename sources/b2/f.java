package b2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f2518a;

    public f(g gVar) {
        this.f2518a = gVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        super/*android.graphics.drawable.Drawable*/.setVisible(false, false);
        g gVar = this.f2518a;
        List<c1.a> list = gVar.f2525i;
        if (list == null || gVar.f2526j) {
            return;
        }
        Iterator<c1.a> it = list.iterator();
        while (it.hasNext()) {
            it.next().a(gVar);
        }
    }
}

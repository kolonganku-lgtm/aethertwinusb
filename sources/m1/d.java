package m1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomappbar.BottomAppBar;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f4366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f4368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f4369e;

    public d(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i3, boolean z3) {
        this.f4369e = bottomAppBar;
        this.f4366b = actionMenuView;
        this.f4367c = i3;
        this.f4368d = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f4365a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.f4365a) {
            return;
        }
        BottomAppBar bottomAppBar = this.f4369e;
        int i3 = bottomAppBar.f2699b0;
        boolean z3 = i3 != 0;
        if (i3 != 0) {
            bottomAppBar.f2699b0 = 0;
            bottomAppBar.getMenu().clear();
            bottomAppBar.n(i3);
        }
        BottomAppBar bottomAppBar2 = this.f4369e;
        ActionMenuView actionMenuView = this.f4366b;
        int i4 = this.f4367c;
        boolean z4 = this.f4368d;
        Objects.requireNonNull(bottomAppBar2);
        e eVar = new e(bottomAppBar2, actionMenuView, i4, z4);
        if (z3) {
            actionMenuView.post(eVar);
        } else {
            eVar.run();
        }
    }
}

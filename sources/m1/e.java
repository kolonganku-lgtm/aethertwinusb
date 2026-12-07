package m1;

import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomappbar.BottomAppBar;

/* JADX INFO: loaded from: classes.dex */
public class e implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f4370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f4372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f4373g;

    public e(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i3, boolean z3) {
        this.f4373g = bottomAppBar;
        this.f4370d = actionMenuView;
        this.f4371e = i3;
        this.f4372f = z3;
    }

    @Override // java.lang.Runnable
    public void run() {
        ActionMenuView actionMenuView = this.f4370d;
        actionMenuView.setTranslationX(this.f4373g.C(actionMenuView, this.f4371e, this.f4372f));
    }
}

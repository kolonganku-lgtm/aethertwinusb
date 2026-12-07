package z0;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: loaded from: classes.dex */
public class e extends Animation {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwipeRefreshLayout f5321d;

    public e(SwipeRefreshLayout swipeRefreshLayout) {
        this.f5321d = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f4, Transformation transformation) {
        this.f5321d.setAnimationProgress(f4);
    }
}

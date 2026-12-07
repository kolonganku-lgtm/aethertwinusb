package j1;

import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import i0.k;
import i0.o;
import i0.r;
import i0.v;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class a implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f4184a;

    public a(AppBarLayout appBarLayout) {
        this.f4184a = appBarLayout;
    }

    @Override // i0.k
    public v a(View view, v vVar) {
        AppBarLayout appBarLayout = this.f4184a;
        Objects.requireNonNull(appBarLayout);
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        v vVar2 = appBarLayout.getFitsSystemWindows() ? vVar : null;
        if (!Objects.equals(appBarLayout.f2648j, vVar2)) {
            appBarLayout.f2648j = vVar2;
            appBarLayout.f();
            appBarLayout.requestLayout();
        }
        return vVar;
    }
}

package n1;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import j0.d;

/* JADX INFO: loaded from: classes.dex */
public class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f4399b;

    public c(BottomSheetBehavior bottomSheetBehavior, int i3) {
        this.f4399b = bottomSheetBehavior;
        this.f4398a = i3;
    }

    @Override // j0.d
    public boolean a(View view, d.a aVar) {
        this.f4399b.A(this.f4398a);
        return true;
    }
}

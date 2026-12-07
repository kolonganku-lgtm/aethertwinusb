package b1;

import android.view.View;
import android.view.WindowId;

/* JADX INFO: loaded from: classes.dex */
public class y implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowId f2488a;

    public y(View view) {
        this.f2488a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof y) && ((y) obj).f2488a.equals(this.f2488a);
    }

    public int hashCode() {
        return this.f2488a.hashCode();
    }
}

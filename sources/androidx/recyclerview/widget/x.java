package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class x implements c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f2237a;

    public x(RecyclerView recyclerView) {
        this.f2237a = recyclerView;
    }

    public View a(int i3) {
        return this.f2237a.getChildAt(i3);
    }

    public int b() {
        return this.f2237a.getChildCount();
    }

    public void c(int i3) {
        View childAt = this.f2237a.getChildAt(i3);
        if (childAt != null) {
            this.f2237a.p(childAt);
            childAt.clearAnimation();
        }
        this.f2237a.removeViewAt(i3);
    }
}

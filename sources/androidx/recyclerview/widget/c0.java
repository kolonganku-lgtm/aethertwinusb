package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 extends RecyclerView.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f2095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecyclerView.r f2096b = new a();

    public class a extends RecyclerView.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2097a = false;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public void a(RecyclerView recyclerView, int i3) {
            if (i3 == 0 && this.f2097a) {
                this.f2097a = false;
                c0.this.d();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public void b(RecyclerView recyclerView, int i3, int i4) {
            if (i3 == 0 && i4 == 0) {
                return;
            }
            this.f2097a = true;
        }
    }

    public void a(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f2095a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            RecyclerView.r rVar = this.f2096b;
            List<RecyclerView.r> list = recyclerView2.f1898l0;
            if (list != null) {
                list.remove(rVar);
            }
            this.f2095a.setOnFlingListener(null);
        }
        this.f2095a = recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getOnFlingListener() != null) {
                throw new IllegalStateException("An instance of OnFlingListener already set.");
            }
            this.f2095a.h(this.f2096b);
            this.f2095a.setOnFlingListener(this);
            new Scroller(this.f2095a.getContext(), new DecelerateInterpolator());
            d();
        }
    }

    public abstract int[] b(RecyclerView.m mVar, View view);

    public abstract View c(RecyclerView.m mVar);

    public void d() {
        RecyclerView.m layoutManager;
        View viewC;
        RecyclerView recyclerView = this.f2095a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewC = c(layoutManager)) == null) {
            return;
        }
        int[] iArrB = b(layoutManager, viewC);
        if (iArrB[0] == 0 && iArrB[1] == 0) {
            return;
        }
        this.f2095a.i0(iArrB[0], iArrB[1], null, Integer.MIN_VALUE, false);
    }
}

package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class a0 {
    public static int a(RecyclerView.y yVar, u uVar, View view, View view2, RecyclerView.m mVar, boolean z3) {
        if (mVar.x() == 0 || yVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z3) {
            return Math.abs(mVar.P(view) - mVar.P(view2)) + 1;
        }
        return Math.min(uVar.l(), uVar.b(view2) - uVar.e(view));
    }

    public static int b(RecyclerView.y yVar, u uVar, View view, View view2, RecyclerView.m mVar, boolean z3, boolean z4) {
        if (mVar.x() == 0 || yVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z4 ? Math.max(0, (yVar.b() - Math.max(mVar.P(view), mVar.P(view2))) - 1) : Math.max(0, Math.min(mVar.P(view), mVar.P(view2)));
        if (z3) {
            return Math.round((iMax * (Math.abs(uVar.b(view2) - uVar.e(view)) / (Math.abs(mVar.P(view) - mVar.P(view2)) + 1))) + (uVar.k() - uVar.e(view)));
        }
        return iMax;
    }

    public static int c(RecyclerView.y yVar, u uVar, View view, View view2, RecyclerView.m mVar, boolean z3) {
        if (mVar.x() == 0 || yVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z3) {
            return yVar.b();
        }
        return (int) (((uVar.b(view2) - uVar.e(view)) / (Math.abs(mVar.P(view) - mVar.P(view2)) + 1)) * yVar.b());
    }
}

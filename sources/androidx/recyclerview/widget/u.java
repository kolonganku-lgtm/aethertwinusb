package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView.m f2231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2232b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f2233c = new Rect();

    public u(RecyclerView.m mVar, s sVar) {
        this.f2231a = mVar;
    }

    public static u a(RecyclerView.m mVar, int i3) {
        if (i3 == 0) {
            return new s(mVar);
        }
        if (i3 == 1) {
            return new t(mVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public int m() {
        if (Integer.MIN_VALUE == this.f2232b) {
            return 0;
        }
        return l() - this.f2232b;
    }

    public abstract int n(View view);

    public abstract int o(View view);

    public abstract void p(int i3);
}

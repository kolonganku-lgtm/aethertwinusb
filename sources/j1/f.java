package j1;

import android.view.View;
import i0.o;
import i0.r;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f4202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4206e;

    public f(View view) {
        this.f4202a = view;
    }

    public void a() {
        View view = this.f4202a;
        int top = this.f4205d - (view.getTop() - this.f4203b);
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        view.offsetTopAndBottom(top);
        View view2 = this.f4202a;
        view2.offsetLeftAndRight(this.f4206e - (view2.getLeft() - this.f4204c));
    }
}

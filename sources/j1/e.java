package j1;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
public class e<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f4200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4201b;

    public e() {
        this.f4201b = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, V v3, int i3) {
        t(coordinatorLayout, v3, i3);
        if (this.f4200a == null) {
            this.f4200a = new f(v3);
        }
        f fVar = this.f4200a;
        fVar.f4203b = fVar.f4202a.getTop();
        fVar.f4204c = fVar.f4202a.getLeft();
        this.f4200a.a();
        int i4 = this.f4201b;
        if (i4 == 0) {
            return true;
        }
        f fVar2 = this.f4200a;
        if (fVar2.f4205d != i4) {
            fVar2.f4205d = i4;
            fVar2.a();
        }
        this.f4201b = 0;
        return true;
    }

    public int s() {
        f fVar = this.f4200a;
        if (fVar != null) {
            return fVar.f4205d;
        }
        return 0;
    }

    public void t(CoordinatorLayout coordinatorLayout, V v3, int i3) {
        coordinatorLayout.s(v3, i3);
    }

    public boolean u(int i3) {
        f fVar = this.f4200a;
        if (fVar == null) {
            this.f4201b = i3;
            return false;
        }
        if (fVar.f4205d == i3) {
            return false;
        }
        fVar.f4205d = i3;
        fVar.a();
        return true;
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4201b = 0;
    }
}

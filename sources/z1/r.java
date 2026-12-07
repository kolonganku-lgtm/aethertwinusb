package z1;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import i0.v;

/* JADX INFO: loaded from: classes.dex */
public final class r implements i0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t.a f5415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t.b f5416b;

    public r(t.a aVar, t.b bVar) {
        this.f5415a = aVar;
        this.f5416b = bVar;
    }

    @Override // i0.k
    public v a(View view, v vVar) {
        t.a aVar = this.f5415a;
        t.b bVar = this.f5416b;
        int i3 = bVar.f5417a;
        int i4 = bVar.f5419c;
        int i5 = bVar.f5420d;
        n1.b bVar2 = (n1.b) aVar;
        bVar2.f4397b.f2726r = vVar.e();
        boolean zB = t.b(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        BottomSheetBehavior bottomSheetBehavior = bVar2.f4397b;
        if (bottomSheetBehavior.f2721m) {
            bottomSheetBehavior.f2725q = vVar.b();
            paddingBottom = bVar2.f4397b.f2725q + i5;
        }
        if (bVar2.f4397b.f2722n) {
            paddingLeft = vVar.c() + (zB ? i4 : i3);
        }
        if (bVar2.f4397b.f2723o) {
            if (!zB) {
                i3 = i4;
            }
            paddingRight = vVar.d() + i3;
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        if (bVar2.f4396a) {
            bVar2.f4397b.f2719k = vVar.f4083a.f().f2375d;
        }
        BottomSheetBehavior bottomSheetBehavior2 = bVar2.f4397b;
        if (bottomSheetBehavior2.f2721m || bVar2.f4396a) {
            bottomSheetBehavior2.J(false);
        }
        return vVar;
    }
}

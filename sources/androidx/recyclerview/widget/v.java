package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class v extends q {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ w f2234q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, Context context) {
        super(context);
        this.f2234q = wVar;
    }

    @Override // androidx.recyclerview.widget.q, androidx.recyclerview.widget.RecyclerView.x
    public void c(View view, RecyclerView.y yVar, RecyclerView.x.a aVar) {
        w wVar = this.f2234q;
        int[] iArrB = wVar.b(wVar.f2095a.getLayoutManager(), view);
        int i3 = iArrB[0];
        int i4 = iArrB[1];
        int iCeil = (int) Math.ceil(((double) g(Math.max(Math.abs(i3), Math.abs(i4)))) / 0.3356d);
        if (iCeil > 0) {
            aVar.b(i3, i4, iCeil, this.f2223j);
        }
    }

    @Override // androidx.recyclerview.widget.q
    public float f(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.q
    public int g(int i3) {
        return Math.min(100, super.g(i3));
    }
}

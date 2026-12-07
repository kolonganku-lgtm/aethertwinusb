package d2;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public class d extends a0.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k.c f3322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f3323b;

    public d(f fVar, k.c cVar) {
        this.f3323b = fVar;
        this.f3322a = cVar;
    }

    @Override // a0.b.a
    public void d(int i3) {
        this.f3323b.f3339m = true;
        this.f3322a.c(i3);
    }

    @Override // a0.b.a
    public void e(Typeface typeface) {
        f fVar = this.f3323b;
        fVar.f3340n = Typeface.create(typeface, fVar.f3330d);
        f fVar2 = this.f3323b;
        fVar2.f3339m = true;
        this.f3322a.d(fVar2.f3340n, false);
    }
}

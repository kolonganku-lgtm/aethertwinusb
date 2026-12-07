package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 extends RecyclerView.j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2089g = true;

    @Override // androidx.recyclerview.widget.RecyclerView.j
    public boolean a(RecyclerView.b0 b0Var, RecyclerView.b0 b0Var2, RecyclerView.j.c cVar, RecyclerView.j.c cVar2) {
        int i3;
        int i4;
        int i5 = cVar.f1964a;
        int i6 = cVar.f1965b;
        if (b0Var2.u()) {
            int i7 = cVar.f1964a;
            i4 = cVar.f1965b;
            i3 = i7;
        } else {
            i3 = cVar2.f1964a;
            i4 = cVar2.f1965b;
        }
        l lVar = (l) this;
        if (b0Var == b0Var2) {
            return lVar.i(b0Var, i5, i6, i3, i4);
        }
        float translationX = b0Var.f1937d.getTranslationX();
        float translationY = b0Var.f1937d.getTranslationY();
        float alpha = b0Var.f1937d.getAlpha();
        lVar.n(b0Var);
        b0Var.f1937d.setTranslationX(translationX);
        b0Var.f1937d.setTranslationY(translationY);
        b0Var.f1937d.setAlpha(alpha);
        lVar.n(b0Var2);
        b0Var2.f1937d.setTranslationX(-((int) ((i3 - i5) - translationX)));
        b0Var2.f1937d.setTranslationY(-((int) ((i4 - i6) - translationY)));
        b0Var2.f1937d.setAlpha(0.0f);
        lVar.f2144k.add(new l.a(b0Var, b0Var2, i5, i6, i3, i4));
        return true;
    }

    public abstract boolean i(RecyclerView.b0 b0Var, int i3, int i4, int i5, int i6);
}

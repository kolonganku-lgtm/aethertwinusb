package n;

import androidx.cardview.widget.CardView;

/* JADX INFO: loaded from: classes.dex */
public class a implements c {
    public final d a(b bVar) {
        return (d) ((CardView.a) bVar).f891a;
    }

    public float b(b bVar) {
        return a(bVar).f4385e;
    }

    public float c(b bVar) {
        return a(bVar).f4381a;
    }

    public void d(b bVar, float f4) {
        d dVarA = a(bVar);
        CardView.a aVar = (CardView.a) bVar;
        boolean useCompatPadding = CardView.this.getUseCompatPadding();
        boolean zA = aVar.a();
        if (f4 != dVarA.f4385e || dVarA.f4386f != useCompatPadding || dVarA.f4387g != zA) {
            dVarA.f4385e = f4;
            dVarA.f4386f = useCompatPadding;
            dVarA.f4387g = zA;
            dVarA.c(null);
            dVarA.invalidateSelf();
        }
        if (!CardView.this.getUseCompatPadding()) {
            aVar.b(0, 0, 0, 0);
            return;
        }
        float f5 = a(bVar).f4385e;
        float f6 = a(bVar).f4381a;
        int iCeil = (int) Math.ceil(e.a(f5, f6, aVar.a()));
        int iCeil2 = (int) Math.ceil(e.b(f5, f6, aVar.a()));
        aVar.b(iCeil, iCeil2, iCeil, iCeil2);
    }
}

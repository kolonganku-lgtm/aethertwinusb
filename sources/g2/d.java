package g2;

/* JADX INFO: loaded from: classes.dex */
public class d extends u.d {
    public d() {
        super(1);
    }

    @Override // u.d
    public void a(l lVar, float f4, float f5, float f6) {
        lVar.e(0.0f, f6 * f5, 180.0f, 180.0f - f4);
        double d4 = f6;
        double d5 = f5;
        lVar.d((float) (Math.sin(Math.toRadians(f4)) * d4 * d5), (float) (Math.sin(Math.toRadians(90.0f - f4)) * d4 * d5));
    }
}

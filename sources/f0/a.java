package f0;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f3722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Typeface f3723e;

    public a(c cVar, m mVar, Typeface typeface) {
        this.f3722d = mVar;
        this.f3723e = typeface;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f3722d;
        Typeface typeface = this.f3723e;
        a0.b.a aVar = ((b0.d.a) mVar).f2378a;
        if (aVar != null) {
            aVar.e(typeface);
        }
    }
}

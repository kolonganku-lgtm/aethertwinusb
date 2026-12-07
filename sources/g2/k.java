package g2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class k extends l.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f3903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Matrix f3904c;

    public k(l lVar, List list, Matrix matrix) {
        this.f3903b = list;
        this.f3904c = matrix;
    }

    @Override // g2.l.f
    public void a(Matrix matrix, f2.a aVar, int i3, Canvas canvas) {
        Iterator it = this.f3903b.iterator();
        while (it.hasNext()) {
            ((l.f) it.next()).a(this.f3904c, aVar, i3, canvas);
        }
    }
}

package z2;

import android.os.Handler;
import i.f;
import y2.p;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {
    public volatile a _immediate;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f5422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f5423f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5424g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f5425h;

    public a(Handler handler, String str, boolean z3) {
        super(null);
        this.f5423f = handler;
        this.f5424g = str;
        this.f5425h = z3;
        this._immediate = z3 ? this : null;
        a aVar = this._immediate;
        if (aVar == null) {
            aVar = new a(handler, str, true);
            this._immediate = aVar;
        }
        this.f5422e = aVar;
    }

    @Override // y2.p
    public p c() {
        return this.f5422e;
    }

    public boolean equals(Object obj) {
        return (obj instanceof a) && ((a) obj).f5423f == this.f5423f;
    }

    public int hashCode() {
        return System.identityHashCode(this.f5423f);
    }

    @Override // y2.p, y2.d
    public String toString() {
        String strD = d();
        if (strD != null) {
            return strD;
        }
        String string = this.f5424g;
        if (string == null) {
            string = this.f5423f.toString();
        }
        return this.f5425h ? f.a(string, ".immediate") : string;
    }
}

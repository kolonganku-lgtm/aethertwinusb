package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f2101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f2102b = new a();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2103a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2104b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2105c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2106d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2107e;

        public boolean a() {
            int i3 = this.f2103a;
            if ((i3 & 7) != 0 && (i3 & (b(this.f2106d, this.f2104b) << 0)) == 0) {
                return false;
            }
            int i4 = this.f2103a;
            if ((i4 & 112) != 0 && (i4 & (b(this.f2106d, this.f2105c) << 4)) == 0) {
                return false;
            }
            int i5 = this.f2103a;
            if ((i5 & 1792) != 0 && (i5 & (b(this.f2107e, this.f2104b) << 8)) == 0) {
                return false;
            }
            int i6 = this.f2103a;
            return (i6 & 28672) == 0 || (i6 & (b(this.f2107e, this.f2105c) << 12)) != 0;
        }

        public int b(int i3, int i4) {
            if (i3 > i4) {
                return 1;
            }
            return i3 == i4 ? 2 : 4;
        }
    }

    public interface b {
        int a();

        int b();

        int c(View view);

        int d(View view);

        View e(int i3);
    }

    public d0(b bVar) {
        this.f2101a = bVar;
    }

    public View a(int i3, int i4, int i5, int i6) {
        int iB = this.f2101a.b();
        int iA = this.f2101a.a();
        int i7 = i4 > i3 ? 1 : -1;
        View view = null;
        while (i3 != i4) {
            View viewE = this.f2101a.e(i3);
            int iD = this.f2101a.d(viewE);
            int iC = this.f2101a.c(viewE);
            a aVar = this.f2102b;
            aVar.f2104b = iB;
            aVar.f2105c = iA;
            aVar.f2106d = iD;
            aVar.f2107e = iC;
            if (i5 != 0) {
                aVar.f2103a = 0;
                aVar.f2103a = i5 | 0;
                if (aVar.a()) {
                    return viewE;
                }
            }
            if (i6 != 0) {
                a aVar2 = this.f2102b;
                aVar2.f2103a = 0;
                aVar2.f2103a = i6 | 0;
                if (aVar2.a()) {
                    view = viewE;
                }
            }
            i3 += i7;
        }
        return view;
    }

    public boolean b(View view, int i3) {
        a aVar = this.f2102b;
        int iB = this.f2101a.b();
        int iA = this.f2101a.a();
        int iD = this.f2101a.d(view);
        int iC = this.f2101a.c(view);
        aVar.f2104b = iB;
        aVar.f2105c = iA;
        aVar.f2106d = iD;
        aVar.f2107e = iC;
        if (i3 == 0) {
            return false;
        }
        a aVar2 = this.f2102b;
        aVar2.f2103a = 0;
        aVar2.f2103a = 0 | i3;
        return aVar2.a();
    }
}

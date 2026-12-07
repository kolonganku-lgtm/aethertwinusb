package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f2090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f2091b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<View> f2092c = new ArrayList();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f2093a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f2094b;

        public void a(int i3) {
            if (i3 < 64) {
                this.f2093a &= ~(1 << i3);
                return;
            }
            a aVar = this.f2094b;
            if (aVar != null) {
                aVar.a(i3 - 64);
            }
        }

        public int b(int i3) {
            a aVar = this.f2094b;
            if (aVar == null) {
                return i3 >= 64 ? Long.bitCount(this.f2093a) : Long.bitCount(this.f2093a & ((1 << i3) - 1));
            }
            if (i3 < 64) {
                return Long.bitCount(this.f2093a & ((1 << i3) - 1));
            }
            return Long.bitCount(this.f2093a) + aVar.b(i3 - 64);
        }

        public final void c() {
            if (this.f2094b == null) {
                this.f2094b = new a();
            }
        }

        public boolean d(int i3) {
            if (i3 < 64) {
                return (this.f2093a & (1 << i3)) != 0;
            }
            c();
            return this.f2094b.d(i3 - 64);
        }

        public void e(int i3, boolean z3) {
            if (i3 >= 64) {
                c();
                this.f2094b.e(i3 - 64, z3);
                return;
            }
            long j3 = this.f2093a;
            boolean z4 = (Long.MIN_VALUE & j3) != 0;
            long j4 = (1 << i3) - 1;
            this.f2093a = ((j3 & (~j4)) << 1) | (j3 & j4);
            if (z3) {
                h(i3);
            } else {
                a(i3);
            }
            if (z4 || this.f2094b != null) {
                c();
                this.f2094b.e(0, z4);
            }
        }

        public boolean f(int i3) {
            if (i3 >= 64) {
                c();
                return this.f2094b.f(i3 - 64);
            }
            long j3 = 1 << i3;
            long j4 = this.f2093a;
            boolean z3 = (j4 & j3) != 0;
            long j5 = j4 & (~j3);
            this.f2093a = j5;
            long j6 = j3 - 1;
            this.f2093a = (j5 & j6) | Long.rotateRight((~j6) & j5, 1);
            a aVar = this.f2094b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f2094b.f(0);
            }
            return z3;
        }

        public void g() {
            this.f2093a = 0L;
            a aVar = this.f2094b;
            if (aVar != null) {
                aVar.g();
            }
        }

        public void h(int i3) {
            if (i3 < 64) {
                this.f2093a |= 1 << i3;
            } else {
                c();
                this.f2094b.h(i3 - 64);
            }
        }

        public String toString() {
            if (this.f2094b == null) {
                return Long.toBinaryString(this.f2093a);
            }
            return this.f2094b.toString() + "xx" + Long.toBinaryString(this.f2093a);
        }
    }

    public interface b {
    }

    public c(b bVar) {
        this.f2090a = bVar;
    }

    public void a(View view, int i3, boolean z3) {
        int iB = i3 < 0 ? ((x) this.f2090a).b() : f(i3);
        this.f2091b.e(iB, z3);
        if (z3) {
            i(view);
        }
        x xVar = (x) this.f2090a;
        xVar.f2237a.addView(view, iB);
        RecyclerView recyclerView = xVar.f2237a;
        Objects.requireNonNull(recyclerView);
        RecyclerView.b0 b0VarK = RecyclerView.K(view);
        RecyclerView.e eVar = recyclerView.f1903o;
        if (eVar != null && b0VarK != null) {
            eVar.k(b0VarK);
        }
        List<RecyclerView.o> list = recyclerView.E;
        if (list == null) {
            return;
        }
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                recyclerView.E.get(size).b(view);
            }
        }
    }

    public void b(View view, int i3, ViewGroup.LayoutParams layoutParams, boolean z3) {
        int iB = i3 < 0 ? ((x) this.f2090a).b() : f(i3);
        this.f2091b.e(iB, z3);
        if (z3) {
            i(view);
        }
        x xVar = (x) this.f2090a;
        Objects.requireNonNull(xVar);
        RecyclerView.b0 b0VarK = RecyclerView.K(view);
        if (b0VarK != null) {
            if (!b0VarK.o() && !b0VarK.u()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Called attach on a child which is not detached: ");
                sb.append(b0VarK);
                throw new IllegalArgumentException(androidx.recyclerview.widget.b.a(xVar.f2237a, sb));
            }
            b0VarK.f1946m &= -257;
        }
        xVar.f2237a.attachViewToParent(view, iB, layoutParams);
    }

    public void c(int i3) {
        RecyclerView.b0 b0VarK;
        int iF = f(i3);
        this.f2091b.f(iF);
        x xVar = (x) this.f2090a;
        View childAt = xVar.f2237a.getChildAt(iF);
        if (childAt != null && (b0VarK = RecyclerView.K(childAt)) != null) {
            if (b0VarK.o() && !b0VarK.u()) {
                StringBuilder sb = new StringBuilder();
                sb.append("called detach on an already detached child ");
                sb.append(b0VarK);
                throw new IllegalArgumentException(androidx.recyclerview.widget.b.a(xVar.f2237a, sb));
            }
            b0VarK.b(256);
        }
        xVar.f2237a.detachViewFromParent(iF);
    }

    public View d(int i3) {
        return ((x) this.f2090a).a(f(i3));
    }

    public int e() {
        return ((x) this.f2090a).b() - this.f2092c.size();
    }

    public final int f(int i3) {
        if (i3 < 0) {
            return -1;
        }
        int iB = ((x) this.f2090a).b();
        int i4 = i3;
        while (i4 < iB) {
            int iB2 = i3 - (i4 - this.f2091b.b(i4));
            if (iB2 == 0) {
                while (this.f2091b.d(i4)) {
                    i4++;
                }
                return i4;
            }
            i4 += iB2;
        }
        return -1;
    }

    public View g(int i3) {
        return ((x) this.f2090a).f2237a.getChildAt(i3);
    }

    public int h() {
        return ((x) this.f2090a).b();
    }

    public final void i(View view) {
        this.f2092c.add(view);
        x xVar = (x) this.f2090a;
        Objects.requireNonNull(xVar);
        RecyclerView.b0 b0VarK = RecyclerView.K(view);
        if (b0VarK != null) {
            RecyclerView recyclerView = xVar.f2237a;
            int i3 = b0VarK.f1953t;
            if (i3 != -1) {
                b0VarK.f1952s = i3;
            } else {
                View view2 = b0VarK.f1937d;
                WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                b0VarK.f1952s = view2.getImportantForAccessibility();
            }
            recyclerView.h0(b0VarK, 4);
        }
    }

    public int j(View view) {
        int iIndexOfChild = ((x) this.f2090a).f2237a.indexOfChild(view);
        if (iIndexOfChild == -1 || this.f2091b.d(iIndexOfChild)) {
            return -1;
        }
        return iIndexOfChild - this.f2091b.b(iIndexOfChild);
    }

    public boolean k(View view) {
        return this.f2092c.contains(view);
    }

    public final boolean l(View view) {
        if (!this.f2092c.remove(view)) {
            return false;
        }
        x xVar = (x) this.f2090a;
        Objects.requireNonNull(xVar);
        RecyclerView.b0 b0VarK = RecyclerView.K(view);
        if (b0VarK == null) {
            return true;
        }
        xVar.f2237a.h0(b0VarK, b0VarK.f1952s);
        b0VarK.f1952s = 0;
        return true;
    }

    public String toString() {
        return this.f2091b.toString() + ", hidden list:" + this.f2092c.size();
    }
}

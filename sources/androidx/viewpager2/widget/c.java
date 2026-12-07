package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c extends RecyclerView.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewPager2.e f2351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewPager2 f2352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RecyclerView f2353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayoutManager f2354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f2357g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2359i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2360j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2361k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2362l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2363m;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f2365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2366c;

        public void a() {
            this.f2364a = -1;
            this.f2365b = 0.0f;
            this.f2366c = 0;
        }
    }

    public c(ViewPager2 viewPager2) {
        this.f2352b = viewPager2;
        RecyclerView recyclerView = viewPager2.f2323m;
        this.f2353c = recyclerView;
        this.f2354d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.f2357g = new a();
        e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public void a(RecyclerView recyclerView, int i3) {
        ViewPager2.e eVar;
        int i4 = this.f2355e;
        boolean z3 = true;
        if (!(i4 == 1 && this.f2356f == 1) && i3 == 1) {
            this.f2363m = false;
            this.f2355e = 1;
            int i5 = this.f2359i;
            if (i5 != -1) {
                this.f2358h = i5;
                this.f2359i = -1;
            } else if (this.f2358h == -1) {
                this.f2358h = this.f2354d.V0();
            }
            d(1);
            return;
        }
        if ((i4 == 1 || i4 == 4) && i3 == 2) {
            if (this.f2361k) {
                d(2);
                this.f2360j = true;
                return;
            }
            return;
        }
        if ((i4 == 1 || i4 == 4) && i3 == 0) {
            f();
            if (this.f2361k) {
                a aVar = this.f2357g;
                if (aVar.f2366c == 0) {
                    int i6 = this.f2358h;
                    int i7 = aVar.f2364a;
                    if (i6 != i7) {
                        c(i7);
                    }
                } else {
                    z3 = false;
                }
            } else {
                int i8 = this.f2357g.f2364a;
                if (i8 != -1 && (eVar = this.f2351a) != null) {
                    eVar.b(i8, 0.0f, 0);
                }
            }
            if (z3) {
                d(0);
                e();
            }
        }
        if (this.f2355e == 2 && i3 == 0 && this.f2362l) {
            f();
            a aVar2 = this.f2357g;
            if (aVar2.f2366c == 0) {
                int i9 = this.f2359i;
                int i10 = aVar2.f2364a;
                if (i9 != i10) {
                    if (i10 == -1) {
                        i10 = 0;
                    }
                    c(i10);
                }
                d(0);
                e();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Code duplicated, block: B:19:0x002f  */
    @Override // androidx.recyclerview.widget.RecyclerView.r
    public void b(RecyclerView recyclerView, int i3, int i4) {
        boolean z3;
        int i5;
        this.f2361k = true;
        f();
        if (this.f2360j) {
            this.f2360j = false;
            if (i4 > 0) {
                z3 = true;
            } else {
                if (i4 == 0) {
                    if ((i3 < 0) == this.f2352b.a()) {
                        z3 = true;
                    }
                }
                z3 = false;
            }
            if (z3) {
                a aVar = this.f2357g;
                if (aVar.f2366c != 0) {
                    i5 = aVar.f2364a + 1;
                } else {
                    i5 = this.f2357g.f2364a;
                }
            } else {
                i5 = this.f2357g.f2364a;
            }
            this.f2359i = i5;
            if (this.f2358h != i5) {
                c(i5);
            }
        } else if (this.f2355e == 0) {
            int i6 = this.f2357g.f2364a;
            if (i6 == -1) {
                i6 = 0;
            }
            c(i6);
        }
        a aVar2 = this.f2357g;
        int i7 = aVar2.f2364a;
        if (i7 == -1) {
            i7 = 0;
        }
        float f4 = aVar2.f2365b;
        int i8 = aVar2.f2366c;
        ViewPager2.e eVar = this.f2351a;
        if (eVar != null) {
            eVar.b(i7, f4, i8);
        }
        a aVar3 = this.f2357g;
        int i9 = aVar3.f2364a;
        int i10 = this.f2359i;
        if ((i9 == i10 || i10 == -1) && aVar3.f2366c == 0 && this.f2356f != 1) {
            d(0);
            e();
        }
    }

    public final void c(int i3) {
        ViewPager2.e eVar = this.f2351a;
        if (eVar != null) {
            eVar.c(i3);
        }
    }

    public final void d(int i3) {
        if ((this.f2355e == 3 && this.f2356f == 0) || this.f2356f == i3) {
            return;
        }
        this.f2356f = i3;
        ViewPager2.e eVar = this.f2351a;
        if (eVar != null) {
            eVar.a(i3);
        }
    }

    public final void e() {
        this.f2355e = 0;
        this.f2356f = 0;
        this.f2357g.a();
        this.f2358h = -1;
        this.f2359i = -1;
        this.f2360j = false;
        this.f2361k = false;
        this.f2363m = false;
        this.f2362l = false;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0154  */
    /* JADX WARN: Code duplicated, block: B:76:0x0180  */
    public final void f() {
        int top;
        boolean z3;
        boolean z4;
        boolean z5;
        int top2;
        int i3;
        int bottom;
        int i4;
        a aVar = this.f2357g;
        int iV0 = this.f2354d.V0();
        aVar.f2364a = iV0;
        if (iV0 == -1) {
            aVar.a();
            return;
        }
        View viewS = this.f2354d.s(iV0);
        if (viewS == null) {
            aVar.a();
            return;
        }
        Objects.requireNonNull(this.f2354d);
        int i5 = ((RecyclerView.n) viewS.getLayoutParams()).f1989b.left;
        Objects.requireNonNull(this.f2354d);
        int i6 = ((RecyclerView.n) viewS.getLayoutParams()).f1989b.right;
        Objects.requireNonNull(this.f2354d);
        int i7 = ((RecyclerView.n) viewS.getLayoutParams()).f1989b.top;
        Objects.requireNonNull(this.f2354d);
        int i8 = ((RecyclerView.n) viewS.getLayoutParams()).f1989b.bottom;
        ViewGroup.LayoutParams layoutParams = viewS.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i5 += marginLayoutParams.leftMargin;
            i6 += marginLayoutParams.rightMargin;
            i7 += marginLayoutParams.topMargin;
            i8 += marginLayoutParams.bottomMargin;
        }
        int height = viewS.getHeight() + i7 + i8;
        int width = viewS.getWidth() + i5 + i6;
        if (this.f2354d.f1843p == 0) {
            top = (viewS.getLeft() - i5) - this.f2353c.getPaddingLeft();
            if (this.f2352b.a()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewS.getTop() - i7) - this.f2353c.getPaddingTop();
        }
        int i9 = -top;
        aVar.f2366c = i9;
        if (i9 >= 0) {
            aVar.f2365b = height == 0 ? 0.0f : i9 / height;
            return;
        }
        LinearLayoutManager linearLayoutManager = this.f2354d;
        g1.b bVar = new g1.b(linearLayoutManager);
        int iX = linearLayoutManager.x();
        if (iX != 0) {
            boolean z6 = bVar.f3814a.f1843p == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, iX, 2);
            for (int i10 = 0; i10 < iX; i10++) {
                View viewW = bVar.f3814a.w(i10);
                if (viewW == null) {
                    throw new IllegalStateException("null view contained in the view hierarchy");
                }
                ViewGroup.LayoutParams layoutParams2 = viewW.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : g1.b.f3813b;
                int[] iArr2 = iArr[i10];
                if (z6) {
                    top2 = viewW.getLeft();
                    i3 = marginLayoutParams2.leftMargin;
                } else {
                    top2 = viewW.getTop();
                    i3 = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i3;
                int[] iArr3 = iArr[i10];
                if (z6) {
                    bottom = viewW.getRight();
                    i4 = marginLayoutParams2.rightMargin;
                } else {
                    bottom = viewW.getBottom();
                    i4 = marginLayoutParams2.bottomMargin;
                }
                iArr3[1] = bottom + i4;
            }
            Arrays.sort(iArr, new g1.a(bVar));
            int i11 = 1;
            while (true) {
                if (i11 >= iX) {
                    int i12 = iArr[0][1] - iArr[0][0];
                    if (iArr[0][0] <= 0 && iArr[iX - 1][1] >= i12) {
                        z3 = true;
                    }
                } else if (iArr[i11 - 1][1] == iArr[i11][0]) {
                    i11++;
                }
                z3 = false;
            }
        } else {
            z3 = true;
        }
        if (!z3 || bVar.f3814a.x() <= 1) {
            int iX2 = bVar.f3814a.x();
            int i13 = 0;
            while (true) {
                if (i13 >= iX2) {
                    z4 = false;
                    break;
                } else {
                    if (g1.b.a(bVar.f3814a.w(i13))) {
                        z4 = true;
                        break;
                    }
                    i13++;
                }
            }
            if (z4) {
                z5 = true;
            } else {
                z5 = false;
            }
        } else {
            z5 = false;
        }
        if (!z5) {
            throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.f2366c)));
        }
        throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
    }
}

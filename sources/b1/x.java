package b1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class x extends g {
    public static final String[] B = {"android:visibility:visibility", "android:visibility:parent"};
    public int A = 3;

    public static class a extends AnimatorListenerAdapter implements g.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f2476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ViewGroup f2478c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f2479d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f2480e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f2481f = false;

        public a(View view, int i3, boolean z3) {
            this.f2476a = view;
            this.f2477b = i3;
            this.f2478c = (ViewGroup) view.getParent();
            this.f2479d = z3;
            g(true);
        }

        @Override // b1.g.d
        public void a(g gVar) {
        }

        @Override // b1.g.d
        public void b(g gVar) {
        }

        @Override // b1.g.d
        public void c(g gVar) {
            g(true);
        }

        @Override // b1.g.d
        public void d(g gVar) {
            f();
            gVar.w(this);
        }

        @Override // b1.g.d
        public void e(g gVar) {
            g(false);
        }

        public final void f() {
            if (!this.f2481f) {
                p.f2463a.f(this.f2476a, this.f2477b);
                ViewGroup viewGroup = this.f2478c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }

        public final void g(boolean z3) {
            ViewGroup viewGroup;
            if (!this.f2479d || this.f2480e == z3 || (viewGroup = this.f2478c) == null) {
                return;
            }
            this.f2480e = z3;
            o.a(viewGroup, z3);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f2481f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (this.f2481f) {
                return;
            }
            p.f2463a.f(this.f2476a, this.f2477b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f2481f) {
                return;
            }
            p.f2463a.f(this.f2476a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f2483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2485d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ViewGroup f2486e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ViewGroup f2487f;
    }

    public final void I(n nVar) {
        nVar.f2459a.put("android:visibility:visibility", Integer.valueOf(nVar.f2460b.getVisibility()));
        nVar.f2459a.put("android:visibility:parent", nVar.f2460b.getParent());
        int[] iArr = new int[2];
        nVar.f2460b.getLocationOnScreen(iArr);
        nVar.f2459a.put("android:visibility:screenLocation", iArr);
    }

    public final b J(n nVar, n nVar2) {
        b bVar = new b();
        bVar.f2482a = false;
        bVar.f2483b = false;
        if (nVar == null || !nVar.f2459a.containsKey("android:visibility:visibility")) {
            bVar.f2484c = -1;
            bVar.f2486e = null;
        } else {
            bVar.f2484c = ((Integer) nVar.f2459a.get("android:visibility:visibility")).intValue();
            bVar.f2486e = (ViewGroup) nVar.f2459a.get("android:visibility:parent");
        }
        if (nVar2 == null || !nVar2.f2459a.containsKey("android:visibility:visibility")) {
            bVar.f2485d = -1;
            bVar.f2487f = null;
        } else {
            bVar.f2485d = ((Integer) nVar2.f2459a.get("android:visibility:visibility")).intValue();
            bVar.f2487f = (ViewGroup) nVar2.f2459a.get("android:visibility:parent");
        }
        if (nVar != null && nVar2 != null) {
            int i3 = bVar.f2484c;
            int i4 = bVar.f2485d;
            if (i3 == i4 && bVar.f2486e == bVar.f2487f) {
                return bVar;
            }
            if (i3 != i4) {
                if (i3 == 0) {
                    bVar.f2483b = false;
                    bVar.f2482a = true;
                } else if (i4 == 0) {
                    bVar.f2483b = true;
                    bVar.f2482a = true;
                }
            } else if (bVar.f2487f == null) {
                bVar.f2483b = false;
                bVar.f2482a = true;
            } else if (bVar.f2486e == null) {
                bVar.f2483b = true;
                bVar.f2482a = true;
            }
        } else if (nVar == null && bVar.f2485d == 0) {
            bVar.f2483b = true;
            bVar.f2482a = true;
        } else if (nVar2 == null && bVar.f2484c == 0) {
            bVar.f2483b = false;
            bVar.f2482a = true;
        }
        return bVar;
    }

    public abstract Animator K(ViewGroup viewGroup, View view, n nVar, n nVar2);

    @Override // b1.g
    public void e(n nVar) {
        I(nVar);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x0131  */
    /* JADX WARN: Code duplicated, block: B:70:0x0139  */
    /* JADX WARN: Code duplicated, block: B:71:0x013e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0145 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x016e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0186 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x01da  */
    /* JADX WARN: Code duplicated, block: B:89:0x01dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:94:0x0204  */
    /* JADX WARN: Code duplicated, block: B:96:0x0212  */
    /* JADX WARN: Code duplicated, block: B:99:0x0219  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if (J(o(r1, false), r(r1, false)).f2482a != false) goto L29;
     */
    @Override // b1.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator l(android.view.ViewGroup r22, b1.n r23, b1.n r24) {
        /*
            Method dump skipped, instruction units count: 685
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.x.l(android.view.ViewGroup, b1.n, b1.n):android.animation.Animator");
    }

    @Override // b1.g
    public String[] q() {
        return B;
    }

    @Override // b1.g
    public boolean s(n nVar, n nVar2) {
        if (nVar == null && nVar2 == null) {
            return false;
        }
        if (nVar != null && nVar2 != null && nVar2.f2459a.containsKey("android:visibility:visibility") != nVar.f2459a.containsKey("android:visibility:visibility")) {
            return false;
        }
        b bVarJ = J(nVar, nVar2);
        if (bVarJ.f2482a) {
            return bVarJ.f2484c == 0 || bVarJ.f2485d == 0;
        }
        return false;
    }
}

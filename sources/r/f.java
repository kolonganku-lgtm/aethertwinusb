package r;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import s.p;
import s.q;

/* JADX INFO: loaded from: classes.dex */
public class f extends l {

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f4686t0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f4690x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f4691y0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public s.b f4684r0 = new s.b(this);

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public s.f f4685s0 = new s.f(this);

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public s.b.InterfaceC0077b f4687u0 = null;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f4688v0 = false;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public p.d f4689w0 = new p.d();

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f4692z0 = 0;
    public int A0 = 0;
    public c[] B0 = new c[4];
    public c[] C0 = new c[4];
    public int D0 = 257;
    public boolean E0 = false;
    public boolean F0 = false;
    public WeakReference<d> G0 = null;
    public WeakReference<d> H0 = null;
    public WeakReference<d> I0 = null;
    public WeakReference<d> J0 = null;
    public HashSet<e> K0 = new HashSet<>();
    public s.b.a L0 = new s.b.a();

    public static boolean Z(e eVar, s.b.InterfaceC0077b interfaceC0077b, s.b.a aVar, int i3) {
        int i4;
        int i5;
        if (interfaceC0077b == null) {
            return false;
        }
        if (eVar.f4657h0 == 8 || (eVar instanceof g) || (eVar instanceof a)) {
            aVar.f4754e = 0;
            aVar.f4755f = 0;
            return false;
        }
        aVar.f4750a = eVar.m();
        aVar.f4751b = eVar.q();
        aVar.f4752c = eVar.r();
        aVar.f4753d = eVar.l();
        aVar.f4758i = false;
        aVar.f4759j = i3;
        boolean z3 = aVar.f4750a == 3;
        boolean z4 = aVar.f4751b == 3;
        boolean z5 = z3 && eVar.X > 0.0f;
        boolean z6 = z4 && eVar.X > 0.0f;
        if (z3 && eVar.u(0) && eVar.f4674q == 0 && !z5) {
            aVar.f4750a = 2;
            if (z4 && eVar.f4675r == 0) {
                aVar.f4750a = 1;
            }
            z3 = false;
        }
        if (z4 && eVar.u(1) && eVar.f4675r == 0 && !z6) {
            aVar.f4751b = 2;
            if (z3 && eVar.f4674q == 0) {
                aVar.f4751b = 1;
            }
            z4 = false;
        }
        if (eVar.A()) {
            aVar.f4750a = 1;
            z3 = false;
        }
        if (eVar.B()) {
            aVar.f4751b = 1;
            z4 = false;
        }
        if (z5) {
            if (eVar.f4676s[0] == 4) {
                aVar.f4750a = 1;
            } else if (!z4) {
                if (aVar.f4751b == 1) {
                    i5 = aVar.f4753d;
                } else {
                    aVar.f4750a = 2;
                    ((ConstraintLayout.b) interfaceC0077b).b(eVar, aVar);
                    i5 = aVar.f4755f;
                }
                aVar.f4750a = 1;
                aVar.f4752c = (int) (eVar.X * i5);
            }
        }
        if (z6) {
            if (eVar.f4676s[1] == 4) {
                aVar.f4751b = 1;
            } else if (!z3) {
                if (aVar.f4750a == 1) {
                    i4 = aVar.f4752c;
                } else {
                    aVar.f4751b = 2;
                    ((ConstraintLayout.b) interfaceC0077b).b(eVar, aVar);
                    i4 = aVar.f4754e;
                }
                aVar.f4751b = 1;
                if (eVar.Y == -1) {
                    aVar.f4753d = (int) (i4 / eVar.X);
                } else {
                    aVar.f4753d = (int) (eVar.X * i4);
                }
            }
        }
        ((ConstraintLayout.b) interfaceC0077b).b(eVar, aVar);
        eVar.N(aVar.f4754e);
        eVar.I(aVar.f4755f);
        eVar.D = aVar.f4757h;
        eVar.F(aVar.f4756g);
        aVar.f4759j = 0;
        return aVar.f4758i;
    }

    @Override // r.l, r.e
    public void C() {
        this.f4689w0.u();
        this.f4690x0 = 0;
        this.f4691y0 = 0;
        super.C();
    }

    @Override // r.e
    public void O(boolean z3, boolean z4) {
        super.O(z3, z4);
        int size = this.f4702q0.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f4702q0.get(i3).O(z3, z4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:327:0x0592  */
    /* JADX WARN: Code duplicated, block: B:342:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:360:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:365:0x060d  */
    /* JADX WARN: Code duplicated, block: B:377:0x0637  */
    /* JADX WARN: Code duplicated, block: B:388:0x065c  */
    /* JADX WARN: Code duplicated, block: B:391:0x0667  */
    /* JADX WARN: Code duplicated, block: B:393:0x0673  */
    /* JADX WARN: Code duplicated, block: B:397:0x0684  */
    /* JADX WARN: Code duplicated, block: B:400:0x0699 A[Catch: Exception -> 0x0764, LOOP:12: B:399:0x0697->B:400:0x0699, LOOP_END, TryCatch #1 {Exception -> 0x0764, blocks: (B:398:0x0687, B:400:0x0699, B:401:0x06a9), top: B:503:0x0687 }] */
    /* JADX WARN: Code duplicated, block: B:427:0x0759  */
    /* JADX WARN: Code duplicated, block: B:436:0x0781  */
    /* JADX WARN: Code duplicated, block: B:438:0x079d  */
    /* JADX WARN: Code duplicated, block: B:444:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:446:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:449:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:451:0x07d1 A[LOOP:15: B:450:0x07cf->B:451:0x07d1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:460:0x07f5 A[LOOP:14: B:459:0x07f3->B:460:0x07f5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:472:0x085d  */
    /* JADX WARN: Code duplicated, block: B:473:0x086b  */
    /* JADX WARN: Code duplicated, block: B:476:0x087e  */
    /* JADX WARN: Code duplicated, block: B:477:0x0889  */
    /* JADX WARN: Code duplicated, block: B:479:0x088d  */
    /* JADX WARN: Code duplicated, block: B:484:0x089d  */
    /* JADX WARN: Code duplicated, block: B:491:0x08c7  */
    /* JADX WARN: Code duplicated, block: B:494:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:498:0x08da  */
    /* JADX WARN: Code duplicated, block: B:555:0x0678 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:558:0x08cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:562:0x07bd A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v108 */
    /* JADX WARN: Type inference failed for: r0v109 */
    /* JADX WARN: Type inference failed for: r0v110 */
    /* JADX WARN: Type inference failed for: r0v111 */
    /* JADX WARN: Type inference failed for: r0v112 */
    /* JADX WARN: Type inference failed for: r0v113 */
    /* JADX WARN: Type inference failed for: r0v114 */
    /* JADX WARN: Type inference failed for: r0v115 */
    /* JADX WARN: Type inference failed for: r0v116 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29, types: [int[]] */
    /* JADX WARN: Type inference failed for: r0v31, types: [int[]] */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33, types: [int[]] */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v41 */
    /* JADX WARN: Type inference failed for: r11v42 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r6v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // r.l
    public void Q() {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z3;
        boolean z4;
        p.d dVar;
        int i8;
        boolean z5;
        int i9;
        int i10;
        boolean zA0;
        ?? r11;
        int i11;
        boolean z6;
        int i12;
        boolean z7;
        boolean z8;
        int i13;
        boolean z9;
        int iMax;
        ?? r6;
        ?? r20;
        boolean z10;
        int iMax2;
        ?? r3;
        boolean z11;
        boolean z12;
        ?? r4;
        ?? r12;
        int i14;
        boolean z13;
        boolean z14;
        ?? r5;
        ?? r7;
        int i15;
        int iMax3;
        int iMax4;
        int iMax5;
        int iMax6;
        p.d dVar2;
        boolean zA1;
        int size;
        int i16;
        boolean z15;
        e eVar;
        boolean z16;
        int i17;
        WeakReference<d> weakReference;
        WeakReference<d> weakReference2;
        WeakReference<d> weakReference3;
        WeakReference<d> weakReference4;
        e eVar2;
        int i18;
        int i19;
        int i20;
        int i21;
        p pVar;
        p pVar2;
        boolean z17;
        int iC;
        int iC2;
        int i22;
        int iR;
        int i23;
        int iL;
        this.Z = 0;
        this.f4643a0 = 0;
        this.E0 = false;
        this.F0 = false;
        int size2 = this.f4702q0.size();
        int iMax7 = Math.max(0, r());
        int iMax8 = Math.max(0, l());
        int[] iArr = this.T;
        int i24 = iArr[1];
        int i25 = iArr[0];
        int i26 = -1;
        if (this.f4686t0 == 0 && j.b(this.D0, 1)) {
            s.b.InterfaceC0077b interfaceC0077b = this.f4687u0;
            int iM = m();
            int iQ = q();
            s.i.f4793b = 0;
            s.i.f4794c = 0;
            D();
            ArrayList<e> arrayList = this.f4702q0;
            int size3 = arrayList.size();
            for (int i27 = 0; i27 < size3; i27++) {
                arrayList.get(i27).D();
            }
            boolean z18 = this.f4688v0;
            if (iM == 1) {
                G(0, r());
            } else {
                d dVar3 = this.I;
                dVar3.f4625b = 0;
                dVar3.f4626c = true;
                this.Z = 0;
            }
            int i28 = 0;
            boolean z19 = false;
            boolean z20 = false;
            while (i28 < size3) {
                e eVar3 = arrayList.get(i28);
                if (eVar3 instanceof g) {
                    g gVar = (g) eVar3;
                    if (gVar.f4697u0 == 1) {
                        int i29 = gVar.f4694r0;
                        if (i29 != i26) {
                            gVar.Q(i29);
                        } else if (gVar.f4695s0 != i26 && A()) {
                            gVar.Q(r() - gVar.f4695s0);
                        } else if (A()) {
                            gVar.Q((int) ((gVar.f4693q0 * r()) + 0.5f));
                        }
                        z19 = true;
                    }
                } else if ((eVar3 instanceof a) && ((a) eVar3).S() == 0) {
                    z20 = true;
                }
                i28++;
                i26 = -1;
                z19 = z19;
                z20 = z20;
            }
            if (z19) {
                for (int i30 = 0; i30 < size3; i30++) {
                    e eVar4 = arrayList.get(i30);
                    if (eVar4 instanceof g) {
                        g gVar2 = (g) eVar4;
                        if (gVar2.f4697u0 == 1) {
                            s.i.b(0, gVar2, interfaceC0077b, z18);
                        }
                    }
                }
            }
            s.i.b(0, this, interfaceC0077b, z18);
            if (z20) {
                for (int i31 = 0; i31 < size3; i31++) {
                    e eVar5 = arrayList.get(i31);
                    if (eVar5 instanceof a) {
                        a aVar = (a) eVar5;
                        if (aVar.S() == 0 && aVar.R()) {
                            s.i.b(1, aVar, interfaceC0077b, z18);
                        }
                    }
                }
            }
            if (iQ == 1) {
                H(0, l());
            } else {
                d dVar4 = this.J;
                dVar4.f4625b = 0;
                dVar4.f4626c = true;
                this.f4643a0 = 0;
            }
            boolean z21 = false;
            boolean z22 = false;
            for (int i32 = 0; i32 < size3; i32++) {
                e eVar6 = arrayList.get(i32);
                if (eVar6 instanceof g) {
                    g gVar3 = (g) eVar6;
                    if (gVar3.f4697u0 == 0) {
                        int i33 = gVar3.f4694r0;
                        if (i33 != -1) {
                            gVar3.Q(i33);
                        } else if (gVar3.f4695s0 != -1 && B()) {
                            gVar3.Q(l() - gVar3.f4695s0);
                        } else if (B()) {
                            gVar3.Q((int) ((gVar3.f4693q0 * l()) + 0.5f));
                        }
                        z21 = true;
                    }
                } else if ((eVar6 instanceof a) && ((a) eVar6).S() == 1) {
                    z22 = true;
                }
            }
            if (z21) {
                for (int i34 = 0; i34 < size3; i34++) {
                    e eVar7 = arrayList.get(i34);
                    if (eVar7 instanceof g) {
                        g gVar4 = (g) eVar7;
                        if (gVar4.f4697u0 == 0) {
                            s.i.g(1, gVar4, interfaceC0077b);
                        }
                    }
                }
            }
            s.i.g(0, this, interfaceC0077b);
            if (z22) {
                for (int i35 = 0; i35 < size3; i35++) {
                    e eVar8 = arrayList.get(i35);
                    if (eVar8 instanceof a) {
                        a aVar2 = (a) eVar8;
                        if (aVar2.S() == 1 && aVar2.R()) {
                            s.i.g(1, aVar2, interfaceC0077b);
                        }
                    }
                }
            }
            for (int i36 = 0; i36 < size3; i36++) {
                e eVar9 = arrayList.get(i36);
                if (eVar9.z() && s.i.a(eVar9)) {
                    Z(eVar9, interfaceC0077b, s.i.f4792a, 0);
                    if (!(eVar9 instanceof g)) {
                        s.i.b(0, eVar9, interfaceC0077b, z18);
                        s.i.g(0, eVar9, interfaceC0077b);
                    } else if (((g) eVar9).f4697u0 == 0) {
                        s.i.g(0, eVar9, interfaceC0077b);
                    } else {
                        s.i.b(0, eVar9, interfaceC0077b, z18);
                    }
                }
            }
            for (int i37 = 0; i37 < size2; i37++) {
                e eVar10 = this.f4702q0.get(i37);
                if (eVar10.z() && !(eVar10 instanceof g) && !(eVar10 instanceof a) && !(eVar10 instanceof k) && !eVar10.F) {
                    if (!(eVar10.k(0) == 3 && eVar10.f4674q != 1 && eVar10.k(1) == 3 && eVar10.f4675r != 1)) {
                        Z(eVar10, this.f4687u0, new s.b.a(), 0);
                    }
                }
            }
        }
        if (size2 > 2 && ((i25 == 2 || i24 == 2) && j.b(this.D0, 1024))) {
            s.b.InterfaceC0077b interfaceC0077b2 = this.f4687u0;
            d.a aVar3 = d.a.CENTER;
            ArrayList<e> arrayList2 = this.f4702q0;
            int size4 = arrayList2.size();
            int i38 = 0;
            while (true) {
                if (i38 >= size4) {
                    ArrayList arrayList3 = null;
                    int i39 = 0;
                    ArrayList<i> arrayList4 = null;
                    ArrayList arrayList5 = null;
                    ArrayList<i> arrayList6 = null;
                    ArrayList arrayList7 = null;
                    ArrayList arrayList8 = null;
                    while (i39 < size4) {
                        int i40 = size2;
                        e eVar11 = arrayList2.get(i39);
                        int i41 = iMax8;
                        int i42 = i24;
                        int i43 = iMax7;
                        int i44 = i25;
                        if (!s.j.c(m(), q(), eVar11.m(), eVar11.q())) {
                            Z(eVar11, interfaceC0077b2, this.L0, 0);
                        }
                        boolean z23 = eVar11 instanceof g;
                        if (z23) {
                            g gVar5 = (g) eVar11;
                            if (gVar5.f4697u0 == 0) {
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                }
                                arrayList5.add(gVar5);
                            }
                            if (gVar5.f4697u0 == 1) {
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList3.add(gVar5);
                            }
                        }
                        if (eVar11 instanceof i) {
                            if (eVar11 instanceof a) {
                                a aVar4 = (a) eVar11;
                                if (aVar4.S() == 0) {
                                    if (arrayList4 == null) {
                                        arrayList4 = new ArrayList();
                                    }
                                    arrayList4.add(aVar4);
                                }
                                if (aVar4.S() == 1) {
                                    if (arrayList6 == null) {
                                        arrayList6 = new ArrayList();
                                    }
                                    arrayList6.add(aVar4);
                                }
                            } else {
                                i iVar = (i) eVar11;
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                arrayList4.add(iVar);
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                arrayList6.add(iVar);
                            }
                        }
                        if (eVar11.I.f4629f == null && eVar11.K.f4629f == null && !z23 && !(eVar11 instanceof a)) {
                            if (arrayList7 == null) {
                                arrayList7 = new ArrayList();
                            }
                            arrayList7.add(eVar11);
                        }
                        if (eVar11.J.f4629f == null && eVar11.L.f4629f == null && eVar11.M.f4629f == null && !z23 && !(eVar11 instanceof a)) {
                            if (arrayList8 == null) {
                                arrayList8 = new ArrayList();
                            }
                            ArrayList arrayList9 = arrayList8;
                            arrayList9.add(eVar11);
                            arrayList8 = arrayList9;
                        }
                        i39++;
                        iMax8 = i41;
                        size2 = i40;
                        i24 = i42;
                        iMax7 = i43;
                        i25 = i44;
                    }
                    i18 = iMax7;
                    i3 = size2;
                    i19 = iMax8;
                    i20 = i25;
                    i21 = i24;
                    ArrayList<p> arrayList10 = new ArrayList<>();
                    if (arrayList3 != null) {
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            s.j.a((g) it.next(), 0, arrayList10, null);
                        }
                    }
                    p pVar3 = null;
                    int i45 = 0;
                    if (arrayList4 != null) {
                        for (i iVar2 : arrayList4) {
                            p pVarA = s.j.a(iVar2, i45, arrayList10, pVar3);
                            iVar2.Q(arrayList10, i45, pVarA);
                            pVarA.b(arrayList10);
                            pVar3 = null;
                            i45 = 0;
                        }
                    }
                    HashSet<d> hashSet = i(d.a.LEFT).f4624a;
                    if (hashSet != null) {
                        Iterator<d> it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            s.j.a(it2.next().f4627d, 0, arrayList10, null);
                        }
                    }
                    HashSet<d> hashSet2 = i(d.a.RIGHT).f4624a;
                    if (hashSet2 != null) {
                        Iterator<d> it3 = hashSet2.iterator();
                        while (it3.hasNext()) {
                            s.j.a(it3.next().f4627d, 0, arrayList10, null);
                        }
                    }
                    HashSet<d> hashSet3 = i(aVar3).f4624a;
                    if (hashSet3 != null) {
                        Iterator<d> it4 = hashSet3.iterator();
                        while (it4.hasNext()) {
                            s.j.a(it4.next().f4627d, 0, arrayList10, null);
                        }
                    }
                    p pVar4 = null;
                    if (arrayList7 != null) {
                        Iterator it5 = arrayList7.iterator();
                        while (it5.hasNext()) {
                            s.j.a((e) it5.next(), 0, arrayList10, null);
                        }
                    }
                    if (arrayList5 != null) {
                        Iterator it6 = arrayList5.iterator();
                        while (it6.hasNext()) {
                            s.j.a((g) it6.next(), 1, arrayList10, null);
                        }
                    }
                    int i46 = 1;
                    if (arrayList6 != null) {
                        for (i iVar3 : arrayList6) {
                            p pVarA2 = s.j.a(iVar3, i46, arrayList10, pVar4);
                            iVar3.Q(arrayList10, i46, pVarA2);
                            pVarA2.b(arrayList10);
                            pVar4 = null;
                            i46 = 1;
                        }
                    }
                    HashSet<d> hashSet4 = i(d.a.TOP).f4624a;
                    if (hashSet4 != null) {
                        Iterator<d> it7 = hashSet4.iterator();
                        while (it7.hasNext()) {
                            s.j.a(it7.next().f4627d, 1, arrayList10, null);
                        }
                    }
                    HashSet<d> hashSet5 = i(d.a.BASELINE).f4624a;
                    if (hashSet5 != null) {
                        Iterator<d> it8 = hashSet5.iterator();
                        while (it8.hasNext()) {
                            s.j.a(it8.next().f4627d, 1, arrayList10, null);
                        }
                    }
                    HashSet<d> hashSet6 = i(d.a.BOTTOM).f4624a;
                    if (hashSet6 != null) {
                        Iterator<d> it9 = hashSet6.iterator();
                        while (it9.hasNext()) {
                            s.j.a(it9.next().f4627d, 1, arrayList10, null);
                        }
                    }
                    HashSet<d> hashSet7 = i(aVar3).f4624a;
                    if (hashSet7 != null) {
                        Iterator<d> it10 = hashSet7.iterator();
                        while (it10.hasNext()) {
                            s.j.a(it10.next().f4627d, 1, arrayList10, null);
                        }
                    }
                    char c4 = 1;
                    if (arrayList8 != null) {
                        Iterator it11 = arrayList8.iterator();
                        while (it11.hasNext()) {
                            s.j.a((e) it11.next(), 1, arrayList10, null);
                        }
                    }
                    int i47 = 0;
                    while (i47 < size4) {
                        e eVar12 = arrayList2.get(i47);
                        int[] iArr2 = eVar12.T;
                        if (iArr2[0] == 3 && iArr2[c4] == 3) {
                            p pVarB = s.j.b(arrayList10, eVar12.f4671o0);
                            p pVarB2 = s.j.b(arrayList10, eVar12.f4673p0);
                            if (pVarB != null && pVarB2 != null) {
                                pVarB.d(0, pVarB2);
                                pVarB2.f4804c = 2;
                                arrayList10.remove(pVarB);
                            }
                        }
                        i47++;
                        c4 = 1;
                    }
                    if (arrayList10.size() > 1) {
                        if (m() == 2) {
                            pVar = null;
                            int i48 = 0;
                            for (p pVar5 : arrayList10) {
                                if (pVar5.f4804c != 1 && (iC2 = pVar5.c(this.f4689w0, 0)) > i48) {
                                    pVar = pVar5;
                                    i48 = iC2;
                                }
                            }
                            if (pVar != null) {
                                this.T[0] = 1;
                                N(i48);
                            } else {
                                pVar = null;
                            }
                        } else {
                            pVar = null;
                        }
                        if (q() == 2) {
                            pVar2 = null;
                            int i49 = 0;
                            for (p pVar6 : arrayList10) {
                                if (pVar6.f4804c != 0 && (iC = pVar6.c(this.f4689w0, 1)) > i49) {
                                    pVar2 = pVar6;
                                    i49 = iC;
                                }
                            }
                            if (pVar2 != null) {
                                this.T[1] = 1;
                                I(i49);
                            } else {
                                pVar2 = null;
                            }
                        } else {
                            pVar2 = null;
                        }
                        if (pVar != null || pVar2 != null) {
                            z17 = true;
                            break;
                        }
                    }
                } else {
                    e eVar13 = arrayList2.get(i38);
                    if (s.j.c(m(), q(), eVar13.m(), eVar13.q())) {
                        i38++;
                    } else {
                        i18 = iMax7;
                        i3 = size2;
                        i19 = iMax8;
                        i20 = i25;
                        i21 = i24;
                    }
                }
                z17 = false;
                break;
            }
            if (z17) {
                i4 = i20;
                if (i4 == 2) {
                    i22 = i18;
                    if (i22 >= r() || i22 <= 0) {
                        iR = r();
                    } else {
                        N(i22);
                        this.E0 = true;
                    }
                    i7 = i21;
                    if (i7 == 2) {
                        i23 = i19;
                        if (i23 < l() || i23 <= 0) {
                            iL = l();
                        } else {
                            I(i23);
                            this.F0 = true;
                        }
                        i6 = iL;
                        i5 = iR;
                        z3 = true;
                    } else {
                        i23 = i19;
                    }
                    iL = i23;
                    i6 = iL;
                    i5 = iR;
                    z3 = true;
                } else {
                    i22 = i18;
                }
                iR = i22;
                i7 = i21;
                if (i7 == 2) {
                    i23 = i19;
                    if (i23 < l()) {
                    }
                    iL = l();
                    i6 = iL;
                    i5 = iR;
                    z3 = true;
                } else {
                    i23 = i19;
                }
                iL = i23;
                i6 = iL;
                i5 = iR;
                z3 = true;
            } else {
                i6 = i19;
                i7 = i21;
                i5 = i18;
                i4 = i20;
            }
            if (!a0(64) || a0(128)) {
                z4 = true;
            } else {
                z4 = false;
            }
            dVar = this.f4689w0;
            Objects.requireNonNull(dVar);
            dVar.f4549g = false;
            if (this.D0 != 0 && z4) {
                dVar.f4549g = true;
            }
            ArrayList<e> arrayList11 = this.f4702q0;
            if (m() != 2 || q() == 2) {
                i8 = 0;
                z5 = true;
            } else {
                i8 = 0;
                z5 = false;
            }
            this.f4692z0 = i8;
            this.A0 = i8;
            i9 = i3;
            for (i10 = 0; i10 < i9; i10++) {
                eVar2 = this.f4702q0.get(i10);
                if (eVar2 instanceof l) {
                    ((l) eVar2).Q();
                }
            }
            zA0 = a0(64);
            r11 = z3;
            i11 = 0;
            z6 = true;
            while (z6) {
                i12 = i11 + 1;
                try {
                    this.f4689w0.u();
                    this.f4692z0 = 0;
                    this.A0 = 0;
                    g(this.f4689w0);
                    for (i17 = 0; i17 < i9; i17++) {
                        this.f4702q0.get(i17).g(this.f4689w0);
                    }
                    S(this.f4689w0);
                    try {
                        weakReference = this.G0;
                        if (weakReference != null && weakReference.get() != null) {
                            this.f4689w0.f(this.f4689w0.l(this.G0.get()), this.f4689w0.l(this.J), 0, 5);
                            this.G0 = null;
                        }
                        weakReference2 = this.I0;
                        if (weakReference2 != null && weakReference2.get() != null) {
                            this.f4689w0.f(this.f4689w0.l(this.L), this.f4689w0.l(this.I0.get()), 0, 5);
                            this.I0 = null;
                        }
                        weakReference3 = this.H0;
                        if (weakReference3 != null && weakReference3.get() != null) {
                            this.f4689w0.f(this.f4689w0.l(this.H0.get()), this.f4689w0.l(this.I), 0, 5);
                            this.H0 = null;
                        }
                        weakReference4 = this.J0;
                        if (weakReference4 == null && weakReference4.get() != null) {
                            this.f4689w0.f(this.f4689w0.l(this.K), this.f4689w0.l(this.J0.get()), 0, 5);
                            try {
                                this.J0 = null;
                            } catch (Exception e4) {
                                e = e4;
                                z7 = true;
                                e.printStackTrace();
                                System.out.println("EXCEPTION : " + e);
                                z8 = z7;
                            }
                        }
                        this.f4689w0.q();
                        z8 = true;
                    } catch (Exception e5) {
                        e = e5;
                    }
                } catch (Exception e6) {
                    e = e6;
                    z7 = z6;
                }
                if (z8) {
                    dVar2 = this.f4689w0;
                    j.f4701a[2] = false;
                    zA1 = a0(64);
                    P(dVar2, zA1);
                    size = this.f4702q0.size();
                    i16 = 0;
                    z15 = false;
                    while (i16 < size) {
                        eVar = this.f4702q0.get(i16);
                        eVar.P(dVar2, zA1);
                        p.d dVar5 = dVar2;
                        boolean z24 = zA1;
                        if (eVar.f4656h == -1 || eVar.f4658i != -1) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        if (z16) {
                            z15 = true;
                        }
                        i16++;
                        dVar2 = dVar5;
                        zA1 = z24;
                        z15 = z15;
                    }
                    z9 = z15;
                } else {
                    P(this.f4689w0, zA0);
                    for (i13 = 0; i13 < i9; i13++) {
                        this.f4702q0.get(i13).P(this.f4689w0, zA0);
                    }
                    z9 = false;
                }
                if (z5 && i12 < 8 && j.f4701a[2]) {
                    iMax3 = 0;
                    iMax4 = 0;
                    for (i15 = 0; i15 < i9; i15++) {
                        e eVar14 = this.f4702q0.get(i15);
                        iMax3 = Math.max(iMax3, eVar14.r() + eVar14.Z);
                        iMax4 = Math.max(iMax4, eVar14.l() + eVar14.f4643a0);
                    }
                    iMax5 = Math.max(this.f4647c0, iMax3);
                    iMax6 = Math.max(this.f4649d0, iMax4);
                    r11 = r11;
                    z9 = z9;
                    if (i4 == 2 && r() < iMax5) {
                        r11 = r11;
                        z9 = z9;
                        N(iMax5);
                        this.T[0] = 2;
                        r11 = 1;
                        z9 = true;
                    }
                    if (i7 == 2 && l() < iMax6) {
                        I(iMax6);
                        this.T[1] = 2;
                        r11 = 1;
                        z9 = true;
                    }
                }
                iMax = Math.max(this.f4647c0, r());
                if (iMax > r()) {
                    N(iMax);
                    r6 = 1;
                    this.T[0] = 1;
                    z10 = true;
                    r20 = 1;
                } else {
                    r6 = 1;
                    r20 = r11;
                    z10 = z9;
                }
                iMax2 = Math.max(this.f4649d0, l());
                if (iMax2 > l()) {
                    I(iMax2);
                    this.T[r6] = r6;
                    r7 = r6;
                    z11 = r7 == true ? 1 : 0;
                } else {
                    r3 = r20;
                }
                if (r3 == 0) {
                    z11 = z10;
                    if (this.T[0] == 2 && i5 > 0) {
                        r5 = r3;
                        z14 = z11;
                        if (r() > i5) {
                            this.E0 = r6;
                            this.T[0] = r6;
                            N(i5);
                            ?? r8 = r6;
                            z14 = r8 == true ? 1 : 0;
                            r5 = r8;
                        }
                    }
                    r3 = r7;
                    r5 = r3;
                    r5 = r3;
                    z14 = z11;
                    z14 = z11;
                    r4 = r5;
                    r4 = r5;
                    z12 = z14;
                    z12 = z14;
                    if (this.T[r6] != 2 && i6 > 0 && l() > i6) {
                        this.F0 = r6;
                        this.T[r6] = r6;
                        I(i6);
                        i14 = 8;
                        r12 = 1;
                        z13 = true;
                    }
                    if (i12 > i14) {
                        r4 = r5;
                        z12 = z14;
                        z13 = false;
                    } else {
                        r4 = r5;
                        z12 = z14;
                    }
                    i11 = i12;
                    z6 = z13;
                    r11 = r12;
                } else {
                    z11 = z10;
                    r3 = r7;
                    r4 = r3;
                    z12 = z11;
                }
                r4 = r5;
                z12 = z14;
                r12 = r4;
                i14 = 8;
                z13 = z12;
                if (i12 > i14) {
                    r4 = r5;
                    z12 = z14;
                    z13 = false;
                } else {
                    r4 = r5;
                    z12 = z14;
                }
                i11 = i12;
                z6 = z13;
                r11 = r12;
            }
            this.f4702q0 = arrayList11;
            if (r11 != 0) {
                int[] iArr3 = this.T;
                iArr3[0] = i4;
                iArr3[1] = i7;
            }
            E(this.f4689w0.f4554l);
        }
        i3 = size2;
        i4 = i25;
        i5 = iMax7;
        i6 = iMax8;
        i7 = i24;
        z3 = false;
        if (a0(64)) {
            z4 = true;
        } else {
            z4 = true;
        }
        dVar = this.f4689w0;
        Objects.requireNonNull(dVar);
        dVar.f4549g = false;
        if (this.D0 != 0) {
            dVar.f4549g = true;
        }
        ArrayList<e> arrayList12 = this.f4702q0;
        if (m() != 2) {
            i8 = 0;
            z5 = true;
        } else {
            i8 = 0;
            z5 = true;
        }
        this.f4692z0 = i8;
        this.A0 = i8;
        i9 = i3;
        while (i10 < i9) {
            eVar2 = this.f4702q0.get(i10);
            if (eVar2 instanceof l) {
                ((l) eVar2).Q();
            }
        }
        zA0 = a0(64);
        r11 = z3;
        i11 = 0;
        z6 = true;
        while (z6) {
            i12 = i11 + 1;
            this.f4689w0.u();
            this.f4692z0 = 0;
            this.A0 = 0;
            g(this.f4689w0);
            while (i17 < i9) {
                this.f4702q0.get(i17).g(this.f4689w0);
            }
            S(this.f4689w0);
            weakReference = this.G0;
            if (weakReference != null) {
                this.f4689w0.f(this.f4689w0.l(this.G0.get()), this.f4689w0.l(this.J), 0, 5);
                this.G0 = null;
            }
            weakReference2 = this.I0;
            if (weakReference2 != null) {
                this.f4689w0.f(this.f4689w0.l(this.L), this.f4689w0.l(this.I0.get()), 0, 5);
                this.I0 = null;
            }
            weakReference3 = this.H0;
            if (weakReference3 != null) {
                this.f4689w0.f(this.f4689w0.l(this.H0.get()), this.f4689w0.l(this.I), 0, 5);
                this.H0 = null;
            }
            weakReference4 = this.J0;
            if (weakReference4 == null) {
            }
            this.f4689w0.q();
            z8 = true;
            if (z8) {
                dVar2 = this.f4689w0;
                j.f4701a[2] = false;
                zA1 = a0(64);
                P(dVar2, zA1);
                size = this.f4702q0.size();
                i16 = 0;
                z15 = false;
                while (i16 < size) {
                    eVar = this.f4702q0.get(i16);
                    eVar.P(dVar2, zA1);
                    p.d dVar6 = dVar2;
                    boolean z25 = zA1;
                    if (eVar.f4656h == -1) {
                        z16 = true;
                    } else {
                        z16 = true;
                    }
                    if (z16) {
                        z15 = true;
                    }
                    i16++;
                    dVar2 = dVar6;
                    zA1 = z25;
                    z15 = z15;
                }
                z9 = z15;
            } else {
                P(this.f4689w0, zA0);
                while (i13 < i9) {
                    this.f4702q0.get(i13).P(this.f4689w0, zA0);
                }
                z9 = false;
            }
            if (z5) {
                iMax3 = 0;
                iMax4 = 0;
                while (i15 < i9) {
                    e eVar15 = this.f4702q0.get(i15);
                    iMax3 = Math.max(iMax3, eVar15.r() + eVar15.Z);
                    iMax4 = Math.max(iMax4, eVar15.l() + eVar15.f4643a0);
                }
                iMax5 = Math.max(this.f4647c0, iMax3);
                iMax6 = Math.max(this.f4649d0, iMax4);
                r11 = r11;
                z9 = z9;
                if (i4 == 2) {
                    r11 = r11;
                    z9 = z9;
                    N(iMax5);
                    this.T[0] = 2;
                    r11 = 1;
                    z9 = true;
                }
                if (i7 == 2) {
                    I(iMax6);
                    this.T[1] = 2;
                    r11 = 1;
                    z9 = true;
                }
            }
            iMax = Math.max(this.f4647c0, r());
            if (iMax > r()) {
                N(iMax);
                r6 = 1;
                this.T[0] = 1;
                z10 = true;
                r20 = 1;
            } else {
                r6 = 1;
                r20 = r11;
                z10 = z9;
            }
            iMax2 = Math.max(this.f4649d0, l());
            if (iMax2 > l()) {
                I(iMax2);
                this.T[r6] = r6;
                r7 = r6;
                z11 = r7 == true ? 1 : 0;
            } else {
                r3 = r20;
            }
            if (r3 == 0) {
                z11 = z10;
                if (this.T[0] == 2) {
                    r5 = r3;
                    z14 = z11;
                    if (r() > i5) {
                        this.E0 = r6;
                        this.T[0] = r6;
                        N(i5);
                        ?? r9 = r6;
                        z14 = r9 == true ? 1 : 0;
                        r5 = r9;
                    }
                }
                r3 = r7;
                r5 = r3;
                r5 = r3;
                z14 = z11;
                z14 = z11;
                r4 = r5;
                r4 = r5;
                z12 = z14;
                z12 = z14;
                if (this.T[r6] != 2) {
                }
                if (i12 > i14) {
                    r4 = r5;
                    z12 = z14;
                    z13 = false;
                } else {
                    r4 = r5;
                    z12 = z14;
                }
                i11 = i12;
                z6 = z13;
                r11 = r12;
            } else {
                z11 = z10;
                r3 = r7;
                r4 = r3;
                z12 = z11;
            }
            r4 = r5;
            z12 = z14;
            r12 = r4;
            i14 = 8;
            z13 = z12;
            if (i12 > i14) {
                r4 = r5;
                z12 = z14;
                z13 = false;
            } else {
                r4 = r5;
                z12 = z14;
            }
            i11 = i12;
            z6 = z13;
            r11 = r12;
        }
        this.f4702q0 = arrayList12;
        if (r11 != 0) {
            int[] iArr4 = this.T;
            iArr4[0] = i4;
            iArr4[1] = i7;
        }
        E(this.f4689w0.f4554l);
    }

    public void R(e eVar, int i3) {
        if (i3 == 0) {
            int i4 = this.f4692z0 + 1;
            c[] cVarArr = this.C0;
            if (i4 >= cVarArr.length) {
                this.C0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
            }
            c[] cVarArr2 = this.C0;
            int i5 = this.f4692z0;
            cVarArr2[i5] = new c(eVar, 0, this.f4688v0);
            this.f4692z0 = i5 + 1;
            return;
        }
        if (i3 == 1) {
            int i6 = this.A0 + 1;
            c[] cVarArr3 = this.B0;
            if (i6 >= cVarArr3.length) {
                this.B0 = (c[]) Arrays.copyOf(cVarArr3, cVarArr3.length * 2);
            }
            c[] cVarArr4 = this.B0;
            int i7 = this.A0;
            cVarArr4[i7] = new c(eVar, 1, this.f4688v0);
            this.A0 = i7 + 1;
        }
    }

    public boolean S(p.d dVar) {
        boolean z3;
        boolean zA0 = a0(64);
        d(dVar, zA0);
        int size = this.f4702q0.size();
        boolean z4 = false;
        for (int i3 = 0; i3 < size; i3++) {
            e eVar = this.f4702q0.get(i3);
            boolean[] zArr = eVar.S;
            zArr[0] = false;
            zArr[1] = false;
            if (eVar instanceof a) {
                z4 = true;
            }
        }
        if (z4) {
            for (int i4 = 0; i4 < size; i4++) {
                e eVar2 = this.f4702q0.get(i4);
                if (eVar2 instanceof a) {
                    a aVar = (a) eVar2;
                    for (int i5 = 0; i5 < aVar.f4700r0; i5++) {
                        e eVar3 = aVar.f4699q0[i5];
                        if (aVar.f4601t0 || eVar3.e()) {
                            int i6 = aVar.f4600s0;
                            if (i6 == 0 || i6 == 1) {
                                eVar3.S[0] = true;
                            } else if (i6 == 2 || i6 == 3) {
                                eVar3.S[1] = true;
                            }
                        }
                    }
                }
            }
        }
        this.K0.clear();
        for (int i7 = 0; i7 < size; i7++) {
            e eVar4 = this.f4702q0.get(i7);
            if (eVar4.c()) {
                if (eVar4 instanceof k) {
                    this.K0.add(eVar4);
                } else {
                    eVar4.d(dVar, zA0);
                }
            }
        }
        while (this.K0.size() > 0) {
            int size2 = this.K0.size();
            Iterator<e> it = this.K0.iterator();
            while (it.hasNext()) {
                k kVar = (k) it.next();
                HashSet<e> hashSet = this.K0;
                int i8 = 0;
                while (true) {
                    if (i8 >= kVar.f4700r0) {
                        z3 = false;
                        break;
                    }
                    if (hashSet.contains(kVar.f4699q0[i8])) {
                        z3 = true;
                        break;
                    }
                    i8++;
                }
                if (z3) {
                    kVar.d(dVar, zA0);
                    this.K0.remove(kVar);
                    break;
                }
            }
            if (size2 == this.K0.size()) {
                Iterator<e> it2 = this.K0.iterator();
                while (it2.hasNext()) {
                    it2.next().d(dVar, zA0);
                }
                this.K0.clear();
            }
        }
        if (p.d.f4540p) {
            HashSet<e> hashSet2 = new HashSet<>();
            for (int i9 = 0; i9 < size; i9++) {
                e eVar5 = this.f4702q0.get(i9);
                if (!eVar5.c()) {
                    hashSet2.add(eVar5);
                }
            }
            b(this, dVar, hashSet2, m() == 2 ? 0 : 1, false);
            for (e eVar6 : hashSet2) {
                j.a(this, dVar, eVar6);
                eVar6.d(dVar, zA0);
            }
        } else {
            for (int i10 = 0; i10 < size; i10++) {
                e eVar7 = this.f4702q0.get(i10);
                if (eVar7 instanceof f) {
                    int[] iArr = eVar7.T;
                    int i11 = iArr[0];
                    int i12 = iArr[1];
                    if (i11 == 2) {
                        iArr[0] = 1;
                    }
                    if (i12 == 2) {
                        iArr[1] = 1;
                    }
                    eVar7.d(dVar, zA0);
                    if (i11 == 2) {
                        eVar7.J(i11);
                    }
                    if (i12 == 2) {
                        eVar7.M(i12);
                    }
                } else {
                    j.a(this, dVar, eVar7);
                    if (!eVar7.c()) {
                        eVar7.d(dVar, zA0);
                    }
                }
            }
        }
        if (this.f4692z0 > 0) {
            b.a(this, dVar, null, 0);
        }
        if (this.A0 > 0) {
            b.a(this, dVar, null, 1);
        }
        return true;
    }

    public void T(d dVar) {
        WeakReference<d> weakReference = this.J0;
        if (weakReference == null || weakReference.get() == null || dVar.c() > this.J0.get().c()) {
            this.J0 = new WeakReference<>(dVar);
        }
    }

    public void U(d dVar) {
        WeakReference<d> weakReference = this.H0;
        if (weakReference == null || weakReference.get() == null || dVar.c() > this.H0.get().c()) {
            this.H0 = new WeakReference<>(dVar);
        }
    }

    public void V(d dVar) {
        WeakReference<d> weakReference = this.I0;
        if (weakReference == null || weakReference.get() == null || dVar.c() > this.I0.get().c()) {
            this.I0 = new WeakReference<>(dVar);
        }
    }

    public void W(d dVar) {
        WeakReference<d> weakReference = this.G0;
        if (weakReference == null || weakReference.get() == null || dVar.c() > this.G0.get().c()) {
            this.G0 = new WeakReference<>(dVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b5  */
    public boolean X(boolean z3, int i3) {
        boolean z4;
        s.f fVar = this.f4685s0;
        boolean z5 = true;
        boolean z6 = z3 & true;
        int iK = fVar.f4762a.k(0);
        int iK2 = fVar.f4762a.k(1);
        int iS = fVar.f4762a.s();
        int iT = fVar.f4762a.t();
        if (z6 && (iK == 2 || iK2 == 2)) {
            for (q qVar : fVar.f4766e) {
                if (qVar.f4812f == i3 && !qVar.k()) {
                    z6 = false;
                    break;
                }
            }
            if (i3 == 0) {
                if (z6 && iK == 2) {
                    f fVar2 = fVar.f4762a;
                    fVar2.T[0] = 1;
                    fVar2.N(fVar.d(fVar2, 0));
                    f fVar3 = fVar.f4762a;
                    fVar3.f4648d.f4811e.c(fVar3.r());
                }
            } else if (z6 && iK2 == 2) {
                f fVar4 = fVar.f4762a;
                fVar4.T[1] = 1;
                fVar4.I(fVar.d(fVar4, 1));
                f fVar5 = fVar.f4762a;
                fVar5.f4650e.f4811e.c(fVar5.l());
            }
        }
        if (i3 == 0) {
            f fVar6 = fVar.f4762a;
            int[] iArr = fVar6.T;
            if (iArr[0] == 1 || iArr[0] == 4) {
                int iR = fVar6.r() + iS;
                fVar.f4762a.f4648d.f4815i.c(iR);
                fVar.f4762a.f4648d.f4811e.c(iR - iS);
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            f fVar7 = fVar.f4762a;
            int[] iArr2 = fVar7.T;
            if (iArr2[1] == 1 || iArr2[1] == 4) {
                int iL = fVar7.l() + iT;
                fVar.f4762a.f4650e.f4815i.c(iL);
                fVar.f4762a.f4650e.f4811e.c(iL - iT);
                z4 = true;
            } else {
                z4 = false;
            }
        }
        fVar.g();
        for (q qVar2 : fVar.f4766e) {
            if (qVar2.f4812f == i3 && (qVar2.f4808b != fVar.f4762a || qVar2.f4813g)) {
                qVar2.e();
            }
        }
        for (q qVar3 : fVar.f4766e) {
            if (qVar3.f4812f == i3 && (z4 || qVar3.f4808b != fVar.f4762a)) {
                if (!qVar3.f4814h.f4779j || !qVar3.f4815i.f4779j || (!(qVar3 instanceof s.c) && !qVar3.f4811e.f4779j)) {
                    z5 = false;
                    break;
                }
            }
        }
        fVar.f4762a.J(iK);
        fVar.f4762a.M(iK2);
        return z5;
    }

    public void Y() {
        this.f4685s0.f4763b = true;
    }

    public boolean a0(int i3) {
        return (this.D0 & i3) == i3;
    }

    public void b0(int i3) {
        this.D0 = i3;
        p.d.f4540p = a0(512);
    }
}

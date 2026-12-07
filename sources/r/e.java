package r;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import s.m;
import s.o;
import xyz.aethersx2.android.FileHelper;
import xyz.aethersx2.android.MemoryCardInfo;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public float A;
    public int[] B;
    public float C;
    public boolean D;
    public boolean E;
    public boolean F;
    public int G;
    public int H;
    public d I;
    public d J;
    public d K;
    public d L;
    public d M;
    public d N;
    public d O;
    public d P;
    public d[] Q;
    public ArrayList<d> R;
    public boolean[] S;
    public int[] T;
    public e U;
    public int V;
    public int W;
    public float X;
    public int Y;
    public int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f4643a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s.c f4644b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f4645b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s.c f4646c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f4647c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f4649d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f4651e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f4653f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Object f4655g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f4657h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public String f4659i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4660j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f4661j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4662k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f4663k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4664l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public float[] f4665l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4666m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public e[] f4667m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4668n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public e[] f4669n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4670o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f4671o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4672p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f4673p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4674q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4675r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int[] f4676s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4677t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4678u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f4679v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4680w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4681x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f4682y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4683z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4642a = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f4648d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o f4650e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean[] f4652f = {true, true};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4654g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4656h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4658i = -1;

    public e() {
        new HashMap();
        this.f4660j = false;
        this.f4662k = false;
        this.f4664l = false;
        this.f4666m = false;
        this.f4668n = -1;
        this.f4670o = -1;
        this.f4672p = 0;
        this.f4674q = 0;
        this.f4675r = 0;
        this.f4676s = new int[2];
        this.f4677t = 0;
        this.f4678u = 0;
        this.f4679v = 1.0f;
        this.f4680w = 0;
        this.f4681x = 0;
        this.f4682y = 1.0f;
        this.f4683z = -1;
        this.A = 1.0f;
        this.B = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.C = 0.0f;
        this.D = false;
        this.F = false;
        this.G = 0;
        this.H = 0;
        d dVar = new d(this, d.a.LEFT);
        this.I = dVar;
        d dVar2 = new d(this, d.a.TOP);
        this.J = dVar2;
        d dVar3 = new d(this, d.a.RIGHT);
        this.K = dVar3;
        d dVar4 = new d(this, d.a.BOTTOM);
        this.L = dVar4;
        d dVar5 = new d(this, d.a.BASELINE);
        this.M = dVar5;
        this.N = new d(this, d.a.CENTER_X);
        this.O = new d(this, d.a.CENTER_Y);
        d dVar6 = new d(this, d.a.CENTER);
        this.P = dVar6;
        this.Q = new d[]{dVar, dVar3, dVar2, dVar4, dVar5, dVar6};
        ArrayList<d> arrayList = new ArrayList<>();
        this.R = arrayList;
        this.S = new boolean[2];
        this.T = new int[]{1, 1};
        this.U = null;
        this.V = 0;
        this.W = 0;
        this.X = 0.0f;
        this.Y = -1;
        this.Z = 0;
        this.f4643a0 = 0;
        this.f4645b0 = 0;
        this.f4651e0 = 0.5f;
        this.f4653f0 = 0.5f;
        this.f4657h0 = 0;
        this.f4659i0 = null;
        this.f4661j0 = 0;
        this.f4663k0 = 0;
        this.f4665l0 = new float[]{-1.0f, -1.0f};
        this.f4667m0 = new e[]{null, null};
        this.f4669n0 = new e[]{null, null};
        this.f4671o0 = -1;
        this.f4673p0 = -1;
        arrayList.add(this.I);
        this.R.add(this.J);
        this.R.add(this.K);
        this.R.add(this.L);
        this.R.add(this.N);
        this.R.add(this.O);
        this.R.add(this.P);
        this.R.add(this.M);
    }

    public boolean A() {
        return this.f4660j || (this.I.f4626c && this.K.f4626c);
    }

    public boolean B() {
        return this.f4662k || (this.J.f4626c && this.L.f4626c);
    }

    public void C() {
        this.I.h();
        this.J.h();
        this.K.h();
        this.L.h();
        this.M.h();
        this.N.h();
        this.O.h();
        this.P.h();
        this.U = null;
        this.C = 0.0f;
        this.V = 0;
        this.W = 0;
        this.X = 0.0f;
        this.Y = -1;
        this.Z = 0;
        this.f4643a0 = 0;
        this.f4645b0 = 0;
        this.f4647c0 = 0;
        this.f4649d0 = 0;
        this.f4651e0 = 0.5f;
        this.f4653f0 = 0.5f;
        int[] iArr = this.T;
        iArr[0] = 1;
        iArr[1] = 1;
        this.f4655g0 = null;
        this.f4657h0 = 0;
        this.f4661j0 = 0;
        this.f4663k0 = 0;
        float[] fArr = this.f4665l0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f4668n = -1;
        this.f4670o = -1;
        int[] iArr2 = this.B;
        iArr2[0] = Integer.MAX_VALUE;
        iArr2[1] = Integer.MAX_VALUE;
        this.f4674q = 0;
        this.f4675r = 0;
        this.f4679v = 1.0f;
        this.f4682y = 1.0f;
        this.f4678u = Integer.MAX_VALUE;
        this.f4681x = Integer.MAX_VALUE;
        this.f4677t = 0;
        this.f4680w = 0;
        this.f4683z = -1;
        this.A = 1.0f;
        boolean[] zArr = this.f4652f;
        zArr[0] = true;
        zArr[1] = true;
        this.F = false;
        boolean[] zArr2 = this.S;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f4654g = true;
        int[] iArr3 = this.f4676s;
        iArr3[0] = 0;
        iArr3[1] = 0;
        this.f4656h = -1;
        this.f4658i = -1;
    }

    public void D() {
        this.f4660j = false;
        this.f4662k = false;
        this.f4664l = false;
        this.f4666m = false;
        int size = this.R.size();
        for (int i3 = 0; i3 < size; i3++) {
            d dVar = this.R.get(i3);
            dVar.f4626c = false;
            dVar.f4625b = 0;
        }
    }

    public void E(p.c cVar) {
        this.I.i();
        this.J.i();
        this.K.i();
        this.L.i();
        this.M.i();
        this.P.i();
        this.N.i();
        this.O.i();
    }

    public void F(int i3) {
        this.f4645b0 = i3;
        this.D = i3 > 0;
    }

    public void G(int i3, int i4) {
        if (this.f4660j) {
            return;
        }
        d dVar = this.I;
        dVar.f4625b = i3;
        dVar.f4626c = true;
        d dVar2 = this.K;
        dVar2.f4625b = i4;
        dVar2.f4626c = true;
        this.Z = i3;
        this.V = i4 - i3;
        this.f4660j = true;
    }

    public void H(int i3, int i4) {
        if (this.f4662k) {
            return;
        }
        d dVar = this.J;
        dVar.f4625b = i3;
        dVar.f4626c = true;
        d dVar2 = this.L;
        dVar2.f4625b = i4;
        dVar2.f4626c = true;
        this.f4643a0 = i3;
        this.W = i4 - i3;
        if (this.D) {
            this.M.j(i3 + this.f4645b0);
        }
        this.f4662k = true;
    }

    public void I(int i3) {
        this.W = i3;
        int i4 = this.f4649d0;
        if (i3 < i4) {
            this.W = i4;
        }
    }

    public void J(int i3) {
        this.T[0] = i3;
    }

    public void K(int i3) {
        if (i3 < 0) {
            this.f4649d0 = 0;
        } else {
            this.f4649d0 = i3;
        }
    }

    public void L(int i3) {
        if (i3 < 0) {
            this.f4647c0 = 0;
        } else {
            this.f4647c0 = i3;
        }
    }

    public void M(int i3) {
        this.T[1] = i3;
    }

    public void N(int i3) {
        this.V = i3;
        int i4 = this.f4647c0;
        if (i3 < i4) {
            this.V = i4;
        }
    }

    public void O(boolean z3, boolean z4) {
        int i3;
        int i4;
        m mVar = this.f4648d;
        boolean z5 = z3 & mVar.f4813g;
        o oVar = this.f4650e;
        boolean z6 = z4 & oVar.f4813g;
        int i5 = mVar.f4814h.f4776g;
        int i6 = oVar.f4814h.f4776g;
        int i7 = mVar.f4815i.f4776g;
        int i8 = oVar.f4815i.f4776g;
        int i9 = i8 - i6;
        if (i7 - i5 < 0 || i9 < 0 || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE || i7 == Integer.MIN_VALUE || i7 == Integer.MAX_VALUE || i8 == Integer.MIN_VALUE || i8 == Integer.MAX_VALUE) {
            i7 = 0;
            i8 = 0;
            i5 = 0;
            i6 = 0;
        }
        int i10 = i7 - i5;
        int i11 = i8 - i6;
        if (z5) {
            this.Z = i5;
        }
        if (z6) {
            this.f4643a0 = i6;
        }
        if (this.f4657h0 == 8) {
            this.V = 0;
            this.W = 0;
            return;
        }
        if (z5) {
            if (this.T[0] == 1 && i10 < (i4 = this.V)) {
                i10 = i4;
            }
            this.V = i10;
            int i12 = this.f4647c0;
            if (i10 < i12) {
                this.V = i12;
            }
        }
        if (z6) {
            if (this.T[1] == 1 && i11 < (i3 = this.W)) {
                i11 = i3;
            }
            this.W = i11;
            int i13 = this.f4649d0;
            if (i11 < i13) {
                this.W = i13;
            }
        }
    }

    public void P(p.d dVar, boolean z3) {
        int i3;
        int i4;
        o oVar;
        m mVar;
        int iO = dVar.o(this.I);
        int iO2 = dVar.o(this.J);
        int iO3 = dVar.o(this.K);
        int iO4 = dVar.o(this.L);
        if (z3 && (mVar = this.f4648d) != null) {
            s.g gVar = mVar.f4814h;
            if (gVar.f4779j) {
                s.g gVar2 = mVar.f4815i;
                if (gVar2.f4779j) {
                    iO = gVar.f4776g;
                    iO3 = gVar2.f4776g;
                }
            }
        }
        if (z3 && (oVar = this.f4650e) != null) {
            s.g gVar3 = oVar.f4814h;
            if (gVar3.f4779j) {
                s.g gVar4 = oVar.f4815i;
                if (gVar4.f4779j) {
                    iO2 = gVar3.f4776g;
                    iO4 = gVar4.f4776g;
                }
            }
        }
        int i5 = iO4 - iO2;
        if (iO3 - iO < 0 || i5 < 0 || iO == Integer.MIN_VALUE || iO == Integer.MAX_VALUE || iO2 == Integer.MIN_VALUE || iO2 == Integer.MAX_VALUE || iO3 == Integer.MIN_VALUE || iO3 == Integer.MAX_VALUE || iO4 == Integer.MIN_VALUE || iO4 == Integer.MAX_VALUE) {
            iO4 = 0;
            iO = 0;
            iO2 = 0;
            iO3 = 0;
        }
        int i6 = iO3 - iO;
        int i7 = iO4 - iO2;
        this.Z = iO;
        this.f4643a0 = iO2;
        if (this.f4657h0 == 8) {
            this.V = 0;
            this.W = 0;
            return;
        }
        int[] iArr = this.T;
        if (iArr[0] == 1 && i6 < (i4 = this.V)) {
            i6 = i4;
        }
        if (iArr[1] == 1 && i7 < (i3 = this.W)) {
            i7 = i3;
        }
        this.V = i6;
        this.W = i7;
        int i8 = this.f4649d0;
        if (i7 < i8) {
            this.W = i8;
        }
        int i9 = this.f4647c0;
        if (i6 < i9) {
            this.V = i9;
        }
        int i10 = this.f4678u;
        if (i10 > 0 && iArr[0] == 3) {
            this.V = Math.min(this.V, i10);
        }
        int i11 = this.f4681x;
        if (i11 > 0 && this.T[1] == 3) {
            this.W = Math.min(this.W, i11);
        }
        int i12 = this.V;
        if (i6 != i12) {
            this.f4656h = i12;
        }
        int i13 = this.W;
        if (i7 != i13) {
            this.f4658i = i13;
        }
    }

    public void b(f fVar, p.d dVar, HashSet<e> hashSet, int i3, boolean z3) {
        if (z3) {
            if (!hashSet.contains(this)) {
                return;
            }
            j.a(fVar, dVar, this);
            hashSet.remove(this);
            d(dVar, fVar.a0(64));
        }
        if (i3 == 0) {
            HashSet<d> hashSet2 = this.I.f4624a;
            if (hashSet2 != null) {
                Iterator<d> it = hashSet2.iterator();
                while (it.hasNext()) {
                    it.next().f4627d.b(fVar, dVar, hashSet, i3, true);
                }
            }
            HashSet<d> hashSet3 = this.K.f4624a;
            if (hashSet3 != null) {
                Iterator<d> it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    it2.next().f4627d.b(fVar, dVar, hashSet, i3, true);
                }
                return;
            }
            return;
        }
        HashSet<d> hashSet4 = this.J.f4624a;
        if (hashSet4 != null) {
            Iterator<d> it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                it3.next().f4627d.b(fVar, dVar, hashSet, i3, true);
            }
        }
        HashSet<d> hashSet5 = this.L.f4624a;
        if (hashSet5 != null) {
            Iterator<d> it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                it4.next().f4627d.b(fVar, dVar, hashSet, i3, true);
            }
        }
        HashSet<d> hashSet6 = this.M.f4624a;
        if (hashSet6 != null) {
            Iterator<d> it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                it5.next().f4627d.b(fVar, dVar, hashSet, i3, true);
            }
        }
    }

    public boolean c() {
        return (this instanceof k) || (this instanceof g);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 17431. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public void d(p.d r49, boolean r50) {
        /*
            Method dump skipped, instruction units count: 1743
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r.e.d(p.d, boolean):void");
    }

    public boolean e() {
        return this.f4657h0 != 8;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x019c  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:117:0x01c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x01c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x01e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x0200  */
    /* JADX WARN: Code duplicated, block: B:133:0x0207 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:191:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:268:0x045b  */
    /* JADX WARN: Code duplicated, block: B:279:0x0470  */
    /* JADX WARN: Code duplicated, block: B:284:0x047a  */
    /* JADX WARN: Code duplicated, block: B:286:0x047e  */
    /* JADX WARN: Code duplicated, block: B:287:0x0480  */
    /* JADX WARN: Code duplicated, block: B:291:0x0489  */
    /* JADX WARN: Code duplicated, block: B:299:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:301:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:302:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:304:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:305:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:315:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:320:0x04e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:328:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:349:0x0541  */
    /* JADX WARN: Code duplicated, block: B:356:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    public final void f(p.d dVar, boolean z3, boolean z4, boolean z5, boolean z6, p.h hVar, p.h hVar2, int i3, boolean z7, d dVar2, d dVar3, int i4, int i5, int i6, int i7, float f4, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, int i8, int i9, int i10, int i11, float f5, boolean z13) {
        boolean z14;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z15;
        boolean z16;
        d.a aVar;
        p.h hVarL;
        p.h hVarL2;
        char c4;
        char c5;
        d dVar4;
        p.h hVar3;
        boolean z17;
        boolean z18;
        boolean z19;
        int i16;
        int i17;
        boolean z20;
        boolean z21;
        e eVar;
        boolean z22;
        int i18;
        boolean z23;
        boolean z24;
        p.h hVar4;
        e eVar2;
        int iMax;
        int i19;
        int iD;
        int iMin;
        int i20;
        int i21;
        boolean z25;
        int i22;
        boolean z26;
        int i23;
        int i24;
        int i25;
        boolean z27;
        boolean z28;
        int i26;
        int i27;
        int i28 = i10;
        int i29 = i11;
        d.a aVar2 = d.a.BOTTOM;
        p.h hVarL3 = dVar.l(dVar2);
        p.h hVarL4 = dVar.l(dVar3);
        p.h hVarL5 = dVar.l(dVar2.f4629f);
        p.h hVarL6 = dVar.l(dVar3.f4629f);
        boolean zG = dVar2.g();
        boolean zG2 = dVar3.g();
        boolean zG3 = this.P.g();
        int i30 = zG2 ? (zG ? 1 : 0) + 1 : zG ? 1 : 0;
        if (zG3) {
            i30++;
        }
        int i31 = i30;
        int i32 = z8 ? 3 : i8;
        int iA = p.g.a(i3);
        boolean z29 = (iA == 0 || iA == 1 || iA != 2 || i32 == 4) ? false : true;
        int i33 = this.f4656h;
        if (i33 != -1 && z3) {
            this.f4656h = -1;
            i5 = i33;
            z29 = false;
        }
        int iMin2 = this.f4658i;
        if (iMin2 == -1 || z3) {
            iMin2 = i5;
        } else {
            this.f4658i = -1;
            z29 = false;
        }
        boolean z30 = z29;
        if (this.f4657h0 == 8) {
            z14 = false;
            iMin2 = 0;
        } else {
            z14 = z30;
        }
        if (z13) {
            if (!zG && !zG2 && !zG3) {
                dVar.e(hVarL3, i4);
            } else if (zG && !zG2) {
                i12 = 8;
                dVar.d(hVarL3, hVarL5, dVar2.d(), 8);
            }
            i12 = 8;
        } else {
            i12 = 8;
        }
        if (z14) {
            i13 = 3;
            if (i31 == 2 || z8 || !(i32 == 1 || i32 == 0)) {
                if (i28 == -2) {
                    i28 = iMin2;
                }
                if (i29 == -2) {
                    i29 = iMin2;
                }
                if (iMin2 > 0 && i32 != 1) {
                    iMin2 = 0;
                }
                if (i28 > 0) {
                    dVar.f(hVarL4, hVarL3, i28, 8);
                    iMin2 = Math.max(iMin2, i28);
                }
                if (i29 > 0) {
                    if ((z4 && i32 == 1) ? false : true) {
                        i14 = 8;
                        dVar.g(hVarL4, hVarL3, i29, 8);
                    } else {
                        i14 = 8;
                    }
                    iMin2 = Math.min(iMin2, i29);
                } else {
                    i14 = 8;
                }
                if (i32 == 1) {
                    if (z4) {
                        dVar.d(hVarL4, hVarL3, iMin2, i14);
                    } else if (z10) {
                        dVar.d(hVarL4, hVarL3, iMin2, 5);
                        dVar.g(hVarL4, hVarL3, iMin2, i14);
                    } else {
                        dVar.d(hVarL4, hVarL3, iMin2, 5);
                        dVar.g(hVarL4, hVarL3, iMin2, i14);
                    }
                } else if (i32 == 2) {
                    d.a aVar3 = dVar2.f4628e;
                    d.a aVar4 = d.a.TOP;
                    if (aVar3 != aVar4) {
                        aVar = aVar2;
                        if (aVar3 != aVar) {
                            hVarL = dVar.l(this.U.i(d.a.LEFT));
                            hVarL2 = dVar.l(this.U.i(d.a.RIGHT));
                        }
                        p.h hVar5 = hVarL;
                        p.b bVarM = dVar.m();
                        bVarM.d(hVarL4, hVarL3, hVarL2, hVar5, f5);
                        dVar.c(bVarM);
                        if (z4) {
                            z14 = false;
                        }
                    } else {
                        aVar = aVar2;
                    }
                    hVarL = dVar.l(this.U.i(aVar4));
                    hVarL2 = dVar.l(this.U.i(aVar));
                    p.h hVar6 = hVarL;
                    p.b bVarM2 = dVar.m();
                    bVarM2.d(hVarL4, hVarL3, hVarL2, hVar6, f5);
                    dVar.c(bVarM2);
                    if (z4) {
                        z14 = false;
                    }
                } else {
                    i15 = i28;
                    z15 = z14;
                    z16 = true;
                }
            } else {
                int iMax2 = Math.max(i28, iMin2);
                if (i29 > 0) {
                    iMax2 = Math.min(i29, iMax2);
                }
                dVar.d(hVarL4, hVarL3, iMax2, 8);
                z16 = z6;
                i15 = i28;
                z15 = false;
            }
            if (z13) {
                c4 = 1;
                c5 = 2;
            } else {
                if (z10) {
                    if (!zG || zG2 || zG3) {
                        if (zG || zG2) {
                            if (zG && zG2) {
                                dVar.d(hVarL4, hVar3, -dVar3.d(), 8);
                                if (z4) {
                                    hVar3 = hVarL6;
                                    dVar.f(hVarL3, hVar, 0, 5);
                                    i19 = 5;
                                    hVar4 = hVar3;
                                    hVarL4 = hVarL4;
                                    z16 = z16;
                                }
                                z23 = z4;
                                i26 = i19;
                            } else {
                                hVar3 = hVarL6;
                                if (!zG && zG2) {
                                    e eVar3 = dVar2.f4629f.f4627d;
                                    e eVar4 = dVar3.f4629f.f4627d;
                                    e eVar5 = this.U;
                                    int i34 = 6;
                                    if (!z15) {
                                        i32 = i32;
                                        z17 = true;
                                        if (hVarL5.f4573i && hVar3.f4573i) {
                                            dVar.b(hVarL3, hVarL5, dVar2.d(), f4, hVar3, hVarL4, dVar3.d(), 8);
                                            if (z4 && z16) {
                                                int iD2 = dVar3.f4629f != null ? dVar3.d() : 0;
                                                if (hVar3 != hVar2) {
                                                    dVar.f(hVar2, hVarL4, iD2, 5);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        hVar2 = hVar2;
                                        z18 = true;
                                        z19 = true;
                                        i34 = 6;
                                        i16 = 5;
                                        i17 = 4;
                                        z20 = false;
                                    } else if (i32 == 0) {
                                        if (i29 != 0 || i15 != 0) {
                                            i24 = 5;
                                            i25 = 5;
                                            z27 = false;
                                            z28 = true;
                                            z18 = true;
                                        } else if (hVarL5.f4573i && hVar3.f4573i) {
                                            dVar.d(hVarL3, hVarL5, dVar2.d(), 8);
                                            dVar.d(hVarL4, hVar3, -dVar3.d(), 8);
                                            return;
                                        } else {
                                            i24 = 8;
                                            i25 = 8;
                                            z27 = true;
                                            z28 = false;
                                            z18 = false;
                                        }
                                        if ((eVar3 instanceof a) || (eVar4 instanceof a)) {
                                            i16 = i24;
                                            hVar2 = hVar2;
                                            i32 = i32;
                                            z20 = z27;
                                            z19 = z28;
                                            z17 = true;
                                            i17 = 4;
                                            i34 = 6;
                                        } else {
                                            i16 = i24;
                                            hVar2 = hVar2;
                                            z20 = z27;
                                            z19 = z28;
                                            i34 = 6;
                                            i17 = i25;
                                            i32 = i32;
                                            z17 = true;
                                        }
                                    } else {
                                        if (i32 == 2) {
                                            if ((eVar3 instanceof a) || (eVar4 instanceof a)) {
                                                i16 = 5;
                                            } else {
                                                hVar2 = hVar2;
                                                i32 = i32;
                                                i34 = 6;
                                                i16 = 5;
                                                z17 = true;
                                                i17 = 5;
                                            }
                                            z18 = true;
                                            z20 = false;
                                            z19 = true;
                                        } else if (i32 == 1) {
                                            i16 = 8;
                                        } else if (i32 == 3) {
                                            i32 = i32;
                                            if (this.f4683z == -1) {
                                                hVar2 = hVar2;
                                                i16 = 8;
                                                z17 = true;
                                                if (z11) {
                                                    i34 = z4 ? 5 : 4;
                                                } else {
                                                    i34 = 8;
                                                }
                                                i17 = 5;
                                                z18 = true;
                                                z20 = true;
                                                z19 = true;
                                            } else if (z8) {
                                                if (i9 != 2) {
                                                    z17 = true;
                                                    if (i9 != 1) {
                                                        z26 = false;
                                                    }
                                                    if (z26) {
                                                        i16 = 5;
                                                        i23 = 4;
                                                    } else {
                                                        i16 = 8;
                                                        i23 = 5;
                                                    }
                                                    i17 = i23;
                                                    z18 = z17;
                                                    z20 = z18;
                                                    z19 = z20;
                                                    i34 = 6;
                                                    hVar2 = hVar2;
                                                } else {
                                                    z17 = true;
                                                }
                                                z26 = z17;
                                                if (z26) {
                                                    i16 = 8;
                                                    i23 = 5;
                                                } else {
                                                    i16 = 5;
                                                    i23 = 4;
                                                }
                                                i17 = i23;
                                                z18 = z17;
                                                z20 = z18;
                                                z19 = z20;
                                                i34 = 6;
                                                hVar2 = hVar2;
                                            } else {
                                                z17 = true;
                                                if (i29 > 0) {
                                                    hVar2 = hVar2;
                                                    z18 = true;
                                                    z20 = true;
                                                    z19 = true;
                                                    i34 = 6;
                                                    i16 = 5;
                                                    i17 = 5;
                                                } else {
                                                    if (i29 != 0 || i15 != 0) {
                                                        z18 = true;
                                                        z20 = true;
                                                        z19 = true;
                                                        i16 = 5;
                                                    } else if (z11) {
                                                        i16 = (eVar3 == eVar5 || eVar4 == eVar5) ? 5 : 4;
                                                        z18 = true;
                                                        z20 = true;
                                                        z19 = true;
                                                    } else {
                                                        hVar2 = hVar2;
                                                        z18 = true;
                                                        z20 = true;
                                                        z19 = true;
                                                        i34 = 6;
                                                        i16 = 5;
                                                        i17 = 8;
                                                    }
                                                    i17 = 4;
                                                }
                                            }
                                        } else {
                                            i32 = i32;
                                            z17 = true;
                                            hVar2 = hVar2;
                                            i34 = 6;
                                            i16 = 5;
                                            i17 = 4;
                                            z18 = false;
                                            z20 = false;
                                            z19 = false;
                                        }
                                        z17 = true;
                                        i17 = 4;
                                        z18 = true;
                                        z20 = false;
                                        z19 = true;
                                    }
                                    if (z19 && hVarL5 == hVar3 && eVar3 != eVar5) {
                                        z21 = false;
                                        z19 = false;
                                    } else {
                                        z21 = z17;
                                    }
                                    if (z18) {
                                        if (z15 || z9 || z11 || hVarL5 != hVar || hVar3 != hVar2) {
                                            i21 = i16;
                                            z25 = z21;
                                            i22 = i34;
                                            z23 = z4;
                                        } else {
                                            z23 = false;
                                            i21 = 8;
                                            i22 = 8;
                                            z25 = false;
                                        }
                                        i18 = 4;
                                        z22 = true;
                                        eVar = eVar5;
                                        dVar.b(hVarL3, hVarL5, dVar2.d(), f4, hVar3, hVarL4, dVar3.d(), i22);
                                        i16 = i21;
                                        z24 = z25;
                                    } else {
                                        eVar = eVar5;
                                        z22 = z17;
                                        i18 = 4;
                                        z23 = z4;
                                        z24 = z21;
                                    }
                                    if (this.f4657h0 == 8 && !dVar3.f()) {
                                        return;
                                    }
                                    if (z19) {
                                        if (z23) {
                                            hVar4 = hVar3;
                                            if (hVarL5 != hVar4 && !z15 && ((eVar3 instanceof a) || (eVar4 instanceof a))) {
                                                i16 = 6;
                                            }
                                        } else {
                                            hVar4 = hVar3;
                                        }
                                        dVar.f(hVarL3, hVarL5, dVar2.d(), i16);
                                        dVar.g(hVarL4, hVar4, -dVar3.d(), i16);
                                    } else {
                                        hVar4 = hVar3;
                                    }
                                    if (!z23 || !z12 || (eVar3 instanceof a) || (eVar4 instanceof a)) {
                                        eVar2 = eVar;
                                    } else {
                                        eVar2 = eVar;
                                        if (eVar4 != eVar2) {
                                            iMax = 6;
                                            i16 = 6;
                                            z24 = z22;
                                        }
                                        if (z24) {
                                            if (z20 && (!z11 || z5)) {
                                                if (eVar3 != eVar2 && eVar4 != eVar2) {
                                                    i34 = iMax;
                                                }
                                                if ((eVar3 instanceof g) || (eVar4 instanceof g)) {
                                                    i34 = 5;
                                                }
                                                if ((eVar3 instanceof a) || (eVar4 instanceof a)) {
                                                    i34 = 5;
                                                }
                                                if (z11) {
                                                    i20 = 5;
                                                } else {
                                                    i20 = i34;
                                                }
                                                iMax = Math.max(i20, iMax);
                                            }
                                            iMin = iMax;
                                            if (z23) {
                                                iMin = Math.min(i16, iMin);
                                                if (z8 && !z11 && (eVar3 == eVar2 || eVar4 == eVar2)) {
                                                    iMin = i18;
                                                }
                                            }
                                            dVar.d(hVarL3, hVarL5, dVar2.d(), iMin);
                                            dVar.d(hVarL4, hVar4, -dVar3.d(), iMin);
                                        }
                                        if (z23) {
                                            hVarL4 = hVarL4;
                                            if (hVar == hVarL5) {
                                                iD = dVar2.d();
                                            } else {
                                                iD = 0;
                                            }
                                            if (hVarL5 != hVar) {
                                                dVar.f(hVarL3, hVar, iD, 5);
                                            }
                                        } else {
                                            hVarL4 = hVarL4;
                                        }
                                        if (z23 || !z15 || i6 != 0 || i15 != 0) {
                                            i19 = 5;
                                        } else if (z15 && i32 == 3) {
                                            dVar.f(hVarL4, hVarL3, 0, 8);
                                            i19 = 5;
                                        } else {
                                            i19 = 5;
                                            dVar.f(hVarL4, hVarL3, 0, 5);
                                        }
                                    }
                                    iMax = i17;
                                    if (z24) {
                                        if (z20) {
                                            if (eVar3 != eVar2) {
                                                i34 = iMax;
                                            }
                                            if (eVar3 instanceof g) {
                                                i34 = 5;
                                            } else {
                                                i34 = 5;
                                            }
                                            if (eVar3 instanceof a) {
                                                i34 = 5;
                                            } else {
                                                i34 = 5;
                                            }
                                            if (z11) {
                                                i20 = 5;
                                            } else {
                                                i20 = i34;
                                            }
                                            iMax = Math.max(i20, iMax);
                                        }
                                        iMin = iMax;
                                        if (z23) {
                                            iMin = Math.min(i16, iMin);
                                            if (z8) {
                                                iMin = i18;
                                            }
                                        }
                                        dVar.d(hVarL3, hVarL5, dVar2.d(), iMin);
                                        dVar.d(hVarL4, hVar4, -dVar3.d(), iMin);
                                    }
                                    if (z23) {
                                        hVarL4 = hVarL4;
                                        if (hVar == hVarL5) {
                                            iD = dVar2.d();
                                        } else {
                                            iD = 0;
                                        }
                                        if (hVarL5 != hVar) {
                                            dVar.f(hVarL3, hVar, iD, 5);
                                        }
                                    } else {
                                        hVarL4 = hVarL4;
                                    }
                                    if (z23) {
                                        i19 = 5;
                                    } else {
                                        i19 = 5;
                                    }
                                }
                                i26 = i19;
                            }
                            hVar3 = hVarL6;
                            hVar4 = hVar3;
                        } else {
                            i26 = (z4 && (dVar2.f4629f.f4627d instanceof a)) ? 8 : 5;
                            z23 = z4;
                            hVarL4 = hVarL4;
                            z16 = z16;
                            hVar4 = hVarL6;
                        }
                        if (z23 || !z16) {
                            return;
                        }
                        int iD3 = dVar3.f4629f != null ? dVar3.d() : 0;
                        if (hVar4 != hVar2) {
                            dVar.f(hVar2, hVarL4, iD3, i26);
                            return;
                        }
                        return;
                    }
                    hVar4 = hVarL6;
                    i19 = 5;
                    z23 = z4;
                    i26 = i19;
                    if (z23) {
                        return;
                    } else {
                        return;
                    }
                }
                c5 = 2;
                c4 = 1;
            }
            if (i31 >= c5 && z4 && z16) {
                dVar.f(hVarL3, hVar, 0, 8);
                char c6 = (z3 || this.M.f4629f == null) ? c4 : (char) 0;
                if (!z3 && (dVar4 = this.M.f4629f) != null) {
                    e eVar6 = dVar4.f4627d;
                    if (eVar6.X != 0.0f) {
                        int[] iArr = eVar6.T;
                        if (iArr[0] == i13 && iArr[c4] == i13) {
                            c6 = c4;
                        } else {
                            c6 = 0;
                        }
                    } else {
                        c6 = 0;
                    }
                }
                if (c6 != 0) {
                    dVar.f(hVar2, hVarL4, 0, 8);
                    return;
                }
                return;
            }
            return;
        }
        if (z7) {
            i13 = 3;
            dVar.d(hVarL4, hVarL3, 0, 3);
            if (i6 > 0) {
                i27 = 8;
                dVar.f(hVarL4, hVarL3, i6, 8);
            } else {
                i27 = 8;
            }
            if (i7 < Integer.MAX_VALUE) {
                dVar.g(hVarL4, hVarL3, i7, i27);
            }
        } else {
            i13 = 3;
            dVar.d(hVarL4, hVarL3, iMin2, i12);
        }
        z16 = z6;
        i15 = i28;
        z15 = z14;
        if (z13) {
            c4 = 1;
            c5 = 2;
        } else {
            if (z10) {
                if (zG) {
                    if (zG) {
                    }
                    if (zG) {
                        hVar3 = hVarL6;
                        if (!zG) {
                        }
                        hVar3 = hVarL6;
                        hVar4 = hVar3;
                        i19 = 5;
                        z23 = z4;
                    } else {
                        hVar3 = hVarL6;
                        if (!zG) {
                        }
                        hVar3 = hVarL6;
                        hVar4 = hVar3;
                        i19 = 5;
                        z23 = z4;
                    }
                    i26 = i19;
                } else {
                    if (zG) {
                    }
                    if (zG) {
                        hVar3 = hVarL6;
                        if (!zG) {
                        }
                        hVar3 = hVarL6;
                        hVar4 = hVar3;
                        i19 = 5;
                        z23 = z4;
                    } else {
                        hVar3 = hVarL6;
                        if (!zG) {
                        }
                        hVar3 = hVarL6;
                        hVar4 = hVar3;
                        i19 = 5;
                        z23 = z4;
                    }
                    i26 = i19;
                }
                if (z23) {
                    return;
                } else {
                    return;
                }
            }
            c5 = 2;
            c4 = 1;
        }
        if (i31 >= c5) {
        }
    }

    public void g(p.d dVar) {
        dVar.l(this.I);
        dVar.l(this.J);
        dVar.l(this.K);
        dVar.l(this.L);
        if (this.f4645b0 > 0) {
            dVar.l(this.M);
        }
    }

    public void h() {
        if (this.f4648d == null) {
            this.f4648d = new m(this);
        }
        if (this.f4650e == null) {
            this.f4650e = new o(this);
        }
    }

    public d i(d.a aVar) {
        switch (aVar.ordinal()) {
            case 0:
                return null;
            case 1:
                return this.I;
            case 2:
                return this.J;
            case 3:
                return this.K;
            case 4:
                return this.L;
            case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                return this.M;
            case 6:
                return this.P;
            case 7:
                return this.N;
            case FileHelper.FILESYSTEM_FIND_FOLDERS /* 8 */:
                return this.O;
            default:
                throw new AssertionError(aVar.name());
        }
    }

    public int j() {
        return t() + this.W;
    }

    public int k(int i3) {
        if (i3 == 0) {
            return m();
        }
        if (i3 == 1) {
            return q();
        }
        return 0;
    }

    public int l() {
        if (this.f4657h0 == 8) {
            return 0;
        }
        return this.W;
    }

    public int m() {
        return this.T[0];
    }

    public e n(int i3) {
        d dVar;
        d dVar2;
        if (i3 != 0) {
            if (i3 == 1 && (dVar2 = (dVar = this.L).f4629f) != null && dVar2.f4629f == dVar) {
                return dVar2.f4627d;
            }
            return null;
        }
        d dVar3 = this.K;
        d dVar4 = dVar3.f4629f;
        if (dVar4 == null || dVar4.f4629f != dVar3) {
            return null;
        }
        return dVar4.f4627d;
    }

    public e o(int i3) {
        d dVar;
        d dVar2;
        if (i3 != 0) {
            if (i3 == 1 && (dVar2 = (dVar = this.J).f4629f) != null && dVar2.f4629f == dVar) {
                return dVar2.f4627d;
            }
            return null;
        }
        d dVar3 = this.I;
        d dVar4 = dVar3.f4629f;
        if (dVar4 == null || dVar4.f4629f != dVar3) {
            return null;
        }
        return dVar4.f4627d;
    }

    public int p() {
        return s() + this.V;
    }

    public int q() {
        return this.T[1];
    }

    public int r() {
        if (this.f4657h0 == 8) {
            return 0;
        }
        return this.V;
    }

    public int s() {
        e eVar = this.U;
        return (eVar == null || !(eVar instanceof f)) ? this.Z : ((f) eVar).f4690x0 + this.Z;
    }

    public int t() {
        e eVar = this.U;
        return (eVar == null || !(eVar instanceof f)) ? this.f4643a0 : ((f) eVar).f4691y0 + this.f4643a0;
    }

    public String toString() {
        StringBuilder sbA = android.support.v4.media.b.a("");
        sbA.append(this.f4659i0 != null ? androidx.activity.b.a(android.support.v4.media.b.a("id: "), this.f4659i0, " ") : "");
        sbA.append("(");
        sbA.append(this.Z);
        sbA.append(", ");
        sbA.append(this.f4643a0);
        sbA.append(") - (");
        sbA.append(this.V);
        sbA.append(" x ");
        sbA.append(this.W);
        sbA.append(")");
        return sbA.toString();
    }

    public boolean u(int i3) {
        if (i3 == 0) {
            return (this.I.f4629f != null ? 1 : 0) + (this.K.f4629f != null ? 1 : 0) < 2;
        }
        return ((this.J.f4629f != null ? 1 : 0) + (this.L.f4629f != null ? 1 : 0)) + (this.M.f4629f != null ? 1 : 0) < 2;
    }

    public boolean v(int i3, int i4) {
        d dVar;
        d dVar2;
        if (i3 == 0) {
            d dVar3 = this.I.f4629f;
            if (dVar3 != null && dVar3.f4626c && (dVar2 = this.K.f4629f) != null && dVar2.f4626c) {
                return (dVar2.c() - this.K.d()) - (this.I.d() + this.I.f4629f.c()) >= i4;
            }
        } else {
            d dVar4 = this.J.f4629f;
            if (dVar4 != null && dVar4.f4626c && (dVar = this.L.f4629f) != null && dVar.f4626c) {
                return (dVar.c() - this.L.d()) - (this.J.d() + this.J.f4629f.c()) >= i4;
            }
        }
        return false;
    }

    public final boolean w(int i3) {
        int i4 = i3 * 2;
        d[] dVarArr = this.Q;
        if (dVarArr[i4].f4629f != null && dVarArr[i4].f4629f.f4629f != dVarArr[i4]) {
            int i5 = i4 + 1;
            if (dVarArr[i5].f4629f != null && dVarArr[i5].f4629f.f4629f == dVarArr[i5]) {
                return true;
            }
        }
        return false;
    }

    public boolean x() {
        d dVar = this.I;
        d dVar2 = dVar.f4629f;
        if (dVar2 != null && dVar2.f4629f == dVar) {
            return true;
        }
        d dVar3 = this.K;
        d dVar4 = dVar3.f4629f;
        return dVar4 != null && dVar4.f4629f == dVar3;
    }

    public boolean y() {
        d dVar = this.J;
        d dVar2 = dVar.f4629f;
        if (dVar2 != null && dVar2.f4629f == dVar) {
            return true;
        }
        d dVar3 = this.L;
        d dVar4 = dVar3.f4629f;
        return dVar4 != null && dVar4.f4629f == dVar3;
    }

    public boolean z() {
        return this.f4654g && this.f4657h0 != 8;
    }
}

package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import xyz.aethersx2.android.FileHelper;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public ArrayList<androidx.fragment.app.a> F;
    public ArrayList<Boolean> G;
    public ArrayList<androidx.fragment.app.n> H;
    public ArrayList<o> I;
    public e0 J;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1241b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<androidx.fragment.app.a> f1243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<androidx.fragment.app.n> f1244e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public OnBackPressedDispatcher f1246g;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public y<?> f1256q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public v f1257r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public androidx.fragment.app.n f1258s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public androidx.fragment.app.n f1259t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public androidx.activity.result.c<Intent> f1262w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public androidx.activity.result.c<androidx.activity.result.g> f1263x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public androidx.activity.result.c<String[]> f1264y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<m> f1240a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i0 f1242c = new i0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z f1245f = new z(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.activity.e f1247h = new c(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f1248i = new AtomicInteger();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map<String, Bundle> f1249j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map<String, Object> f1250k = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Map<androidx.fragment.app.n, HashSet<e0.a>> f1251l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q0.a f1252m = new d();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a0 f1253n = new a0(this);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final CopyOnWriteArrayList<f0> f1254o = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1255p = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public x f1260u = new e();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public y0 f1261v = new f(this);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ArrayDeque<l> f1265z = new ArrayDeque<>();
    public Runnable K = new g();

    public class a implements androidx.activity.result.b<androidx.activity.result.a> {
        public a() {
        }

        @Override // androidx.activity.result.b
        public void a(androidx.activity.result.a aVar) {
            androidx.activity.result.a aVar2 = aVar;
            l lVarPollFirst = b0.this.f1265z.pollFirst();
            if (lVarPollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = lVarPollFirst.f1274d;
            int i3 = lVarPollFirst.f1275e;
            androidx.fragment.app.n nVarE = b0.this.f1242c.e(str);
            if (nVarE != null) {
                nVarE.K(i3, aVar2.f114d, aVar2.f115e);
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    public class b implements androidx.activity.result.b<Map<String, Boolean>> {
        public b() {
        }

        @Override // androidx.activity.result.b
        @SuppressLint({"SyntheticAccessor"})
        public void a(Map<String, Boolean> map) {
            Map<String, Boolean> map2 = map;
            ArrayList arrayList = new ArrayList(map2.values());
            int[] iArr = new int[arrayList.size()];
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                iArr[i3] = ((Boolean) arrayList.get(i3)).booleanValue() ? 0 : -1;
            }
            l lVarPollFirst = b0.this.f1265z.pollFirst();
            if (lVarPollFirst == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = lVarPollFirst.f1274d;
            if (b0.this.f1242c.e(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    public class c extends androidx.activity.e {
        public c(boolean z3) {
            super(z3);
        }

        @Override // androidx.activity.e
        public void a() {
            b0 b0Var = b0.this;
            b0Var.C(true);
            if (b0Var.f1247h.f112a) {
                b0Var.V();
            } else {
                b0Var.f1246g.b();
            }
        }
    }

    public class d implements q0.a {
        public d() {
        }

        public void a(androidx.fragment.app.n nVar, e0.a aVar) {
            boolean z3;
            synchronized (aVar) {
                z3 = aVar.f3507a;
            }
            if (z3) {
                return;
            }
            b0 b0Var = b0.this;
            HashSet<e0.a> hashSet = b0Var.f1251l.get(nVar);
            if (hashSet != null && hashSet.remove(aVar) && hashSet.isEmpty()) {
                b0Var.f1251l.remove(nVar);
                if (nVar.f1404d < 5) {
                    b0Var.i(nVar);
                    b0Var.T(nVar, b0Var.f1255p);
                }
            }
        }

        public void b(androidx.fragment.app.n nVar, e0.a aVar) {
            b0 b0Var = b0.this;
            if (b0Var.f1251l.get(nVar) == null) {
                b0Var.f1251l.put(nVar, new HashSet<>());
            }
            b0Var.f1251l.get(nVar).add(aVar);
        }
    }

    public class e extends x {
        public e() {
        }

        @Override // androidx.fragment.app.x
        public androidx.fragment.app.n a(ClassLoader classLoader, String str) {
            y<?> yVar = b0.this.f1256q;
            Context context = yVar.f1564e;
            Objects.requireNonNull(yVar);
            Object obj = androidx.fragment.app.n.W;
            try {
                return x.c(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (IllegalAccessException e4) {
                throw new androidx.fragment.app.n.c(b0.c.a("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e4);
            } catch (InstantiationException e5) {
                throw new androidx.fragment.app.n.c(b0.c.a("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e5);
            } catch (NoSuchMethodException e6) {
                throw new androidx.fragment.app.n.c(b0.c.a("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e6);
            } catch (InvocationTargetException e7) {
                throw new androidx.fragment.app.n.c(b0.c.a("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e7);
            }
        }
    }

    public class f implements y0 {
        public f(b0 b0Var) {
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b0.this.C(true);
        }
    }

    public class h implements f0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.n f1272d;

        public h(b0 b0Var, androidx.fragment.app.n nVar) {
            this.f1272d = nVar;
        }

        @Override // androidx.fragment.app.f0
        public void b(b0 b0Var, androidx.fragment.app.n nVar) {
            this.f1272d.M(nVar);
        }
    }

    public class i implements androidx.activity.result.b<androidx.activity.result.a> {
        public i() {
        }

        @Override // androidx.activity.result.b
        public void a(androidx.activity.result.a aVar) {
            androidx.activity.result.a aVar2 = aVar;
            l lVarPollFirst = b0.this.f1265z.pollFirst();
            if (lVarPollFirst == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = lVarPollFirst.f1274d;
            int i3 = lVarPollFirst.f1275e;
            androidx.fragment.app.n nVarE = b0.this.f1242c.e(str);
            if (nVarE != null) {
                nVarE.K(i3, aVar2.f114d, aVar2.f115e);
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    public static class j extends c.a<androidx.activity.result.g, androidx.activity.result.a> {
        @Override // c.a
        public Intent a(Context context, androidx.activity.result.g gVar) {
            Bundle bundleExtra;
            androidx.activity.result.g gVar2 = gVar;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intent2 = gVar2.f131e;
            if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    gVar2 = new androidx.activity.result.g(gVar2.f130d, null, gVar2.f132f, gVar2.f133g);
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", gVar2);
            if (b0.N(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // c.a
        public androidx.activity.result.a c(int i3, Intent intent) {
            return new androidx.activity.result.a(i3, intent);
        }
    }

    public static abstract class k {
    }

    public interface m {
        boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    public class n implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f1276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1278c;

        public n(String str, int i3, int i4) {
            this.f1276a = str;
            this.f1277b = i3;
            this.f1278c = i4;
        }

        @Override // androidx.fragment.app.b0.m
        public boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            androidx.fragment.app.n nVar = b0.this.f1259t;
            if (nVar == null || this.f1277b >= 0 || this.f1276a != null || !nVar.l().V()) {
                return b0.this.W(arrayList, arrayList2, this.f1276a, this.f1277b, this.f1278c);
            }
            return false;
        }
    }

    public static class o implements androidx.fragment.app.n.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f1280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.fragment.app.a f1281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1282c;

        public void a() {
            boolean z3 = this.f1282c > 0;
            Iterator<androidx.fragment.app.n> it = this.f1281b.f1219q.f1242c.i().iterator();
            while (it.hasNext()) {
                it.next().n0(null);
            }
            androidx.fragment.app.a aVar = this.f1281b;
            aVar.f1219q.g(aVar, this.f1280a, !z3, true);
        }
    }

    public static boolean N(int i3) {
        return Log.isLoggable("FragmentManager", i3);
    }

    public void A(m mVar, boolean z3) {
        if (!z3) {
            if (this.f1256q == null) {
                if (!this.D) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (R()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f1240a) {
            if (this.f1256q == null) {
                if (!z3) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.f1240a.add(mVar);
                b0();
            }
        }
    }

    public final void B(boolean z3) {
        if (this.f1241b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f1256q == null) {
            if (!this.D) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f1256q.f1565f.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z3 && R()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.F == null) {
            this.F = new ArrayList<>();
            this.G = new ArrayList<>();
        }
        this.f1241b = true;
        try {
            F(null, null);
        } finally {
            this.f1241b = false;
        }
    }

    public boolean C(boolean z3) {
        boolean zA;
        B(z3);
        boolean z4 = false;
        while (true) {
            ArrayList<androidx.fragment.app.a> arrayList = this.F;
            ArrayList<Boolean> arrayList2 = this.G;
            synchronized (this.f1240a) {
                if (this.f1240a.isEmpty()) {
                    zA = false;
                } else {
                    int size = this.f1240a.size();
                    zA = false;
                    for (int i3 = 0; i3 < size; i3++) {
                        zA |= this.f1240a.get(i3).a(arrayList, arrayList2);
                    }
                    this.f1240a.clear();
                    this.f1256q.f1565f.removeCallbacks(this.K);
                }
            }
            if (!zA) {
                j0();
                x();
                this.f1242c.b();
                return z4;
            }
            this.f1241b = true;
            try {
                Y(this.F, this.G);
                e();
                z4 = true;
            } catch (Throwable th) {
                e();
                throw th;
            }
        }
    }

    public void D(m mVar, boolean z3) {
        if (z3 && (this.f1256q == null || this.D)) {
            return;
        }
        B(z3);
        ((androidx.fragment.app.a) mVar).a(this.F, this.G);
        this.f1241b = true;
        try {
            Y(this.F, this.G);
            e();
            j0();
            x();
            this.f1242c.b();
        } catch (Throwable th) {
            e();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x014f  */
    public final void E(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i3, int i4) {
        ViewGroup viewGroup;
        int i5;
        boolean z3 = arrayList.get(i3).f1368p;
        ArrayList<androidx.fragment.app.n> arrayList3 = this.H;
        if (arrayList3 == null) {
            this.H = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.H.addAll(this.f1242c.i());
        androidx.fragment.app.n nVar = this.f1259t;
        int i6 = i3;
        boolean z4 = false;
        while (true) {
            int i7 = 1;
            if (i6 >= i4) {
                break;
            }
            androidx.fragment.app.a aVar = arrayList.get(i6);
            int i8 = 3;
            if (arrayList2.get(i6).booleanValue()) {
                int i9 = 1;
                ArrayList<androidx.fragment.app.n> arrayList4 = this.H;
                int size = aVar.f1353a.size() - 1;
                while (size >= 0) {
                    j0.a aVar2 = aVar.f1353a.get(size);
                    int i10 = aVar2.f1369a;
                    if (i10 != i9) {
                        if (i10 != 3) {
                            switch (i10) {
                                case 6:
                                    arrayList4.add(aVar2.f1370b);
                                    break;
                                case FileHelper.FILESYSTEM_FIND_FOLDERS /* 8 */:
                                    nVar = null;
                                    break;
                                case 9:
                                    nVar = aVar2.f1370b;
                                    break;
                                case 10:
                                    aVar2.f1376h = aVar2.f1375g;
                                    break;
                            }
                        } else {
                            arrayList4.add(aVar2.f1370b);
                        }
                        size--;
                        i9 = 1;
                    }
                    arrayList4.remove(aVar2.f1370b);
                    size--;
                    i9 = 1;
                }
            } else {
                ArrayList<androidx.fragment.app.n> arrayList5 = this.H;
                int i11 = 0;
                while (i11 < aVar.f1353a.size()) {
                    j0.a aVar3 = aVar.f1353a.get(i11);
                    int i12 = aVar3.f1369a;
                    if (i12 != i7) {
                        if (i12 != 2) {
                            if (i12 == i8 || i12 == 6) {
                                arrayList5.remove(aVar3.f1370b);
                                androidx.fragment.app.n nVar2 = aVar3.f1370b;
                                if (nVar2 == nVar) {
                                    aVar.f1353a.add(i11, new j0.a(9, nVar2));
                                    i11++;
                                    i5 = 1;
                                    nVar = null;
                                }
                            } else if (i12 == 7) {
                                i5 = 1;
                            } else if (i12 == 8) {
                                aVar.f1353a.add(i11, new j0.a(9, nVar));
                                i11++;
                                nVar = aVar3.f1370b;
                            }
                            i5 = 1;
                        } else {
                            androidx.fragment.app.n nVar3 = aVar3.f1370b;
                            int i13 = nVar3.f1426z;
                            int size2 = arrayList5.size() - 1;
                            boolean z5 = false;
                            while (size2 >= 0) {
                                androidx.fragment.app.n nVar4 = arrayList5.get(size2);
                                if (nVar4.f1426z != i13) {
                                    i13 = i13;
                                } else if (nVar4 == nVar3) {
                                    i13 = i13;
                                    z5 = true;
                                } else {
                                    if (nVar4 == nVar) {
                                        aVar.f1353a.add(i11, new j0.a(9, nVar4));
                                        i11++;
                                        nVar = null;
                                    }
                                    j0.a aVar4 = new j0.a(3, nVar4);
                                    aVar4.f1371c = aVar3.f1371c;
                                    aVar4.f1373e = aVar3.f1373e;
                                    aVar4.f1372d = aVar3.f1372d;
                                    aVar4.f1374f = aVar3.f1374f;
                                    aVar.f1353a.add(i11, aVar4);
                                    arrayList5.remove(nVar4);
                                    i11++;
                                }
                                size2--;
                                i13 = i13;
                            }
                            if (z5) {
                                aVar.f1353a.remove(i11);
                                i11--;
                                i5 = 1;
                            } else {
                                i5 = 1;
                                aVar3.f1369a = 1;
                                arrayList5.add(nVar3);
                            }
                        }
                        i11 += i5;
                        i7 = i5;
                        i8 = 3;
                    } else {
                        i5 = i7;
                    }
                    arrayList5.add(aVar3.f1370b);
                    i11 += i5;
                    i7 = i5;
                    i8 = 3;
                }
            }
            z4 = z4 || aVar.f1359g;
            i6++;
        }
        this.H.clear();
        if (!z3 && this.f1255p >= 1) {
            for (int i14 = i3; i14 < i4; i14++) {
                Iterator<j0.a> it = arrayList.get(i14).f1353a.iterator();
                while (it.hasNext()) {
                    androidx.fragment.app.n nVar5 = it.next().f1370b;
                    if (nVar5 != null && nVar5.f1421u != null) {
                        this.f1242c.j(h(nVar5));
                    }
                }
            }
        }
        int i15 = i3;
        while (i15 < i4) {
            androidx.fragment.app.a aVar5 = arrayList.get(i15);
            if (arrayList2.get(i15).booleanValue()) {
                aVar5.h(-1);
                aVar5.l(i15 == i4 + (-1));
            } else {
                aVar5.h(1);
                aVar5.k();
            }
            i15++;
        }
        boolean zBooleanValue = arrayList2.get(i4 - 1).booleanValue();
        for (int i16 = i3; i16 < i4; i16++) {
            androidx.fragment.app.a aVar6 = arrayList.get(i16);
            if (zBooleanValue) {
                for (int size3 = aVar6.f1353a.size() - 1; size3 >= 0; size3--) {
                    androidx.fragment.app.n nVar6 = aVar6.f1353a.get(size3).f1370b;
                    if (nVar6 != null) {
                        h(nVar6).k();
                    }
                }
            } else {
                Iterator<j0.a> it2 = aVar6.f1353a.iterator();
                while (it2.hasNext()) {
                    androidx.fragment.app.n nVar7 = it2.next().f1370b;
                    if (nVar7 != null) {
                        h(nVar7).k();
                    }
                }
            }
        }
        S(this.f1255p, true);
        HashSet<x0> hashSet = new HashSet();
        for (int i17 = i3; i17 < i4; i17++) {
            Iterator<j0.a> it3 = arrayList.get(i17).f1353a.iterator();
            while (it3.hasNext()) {
                androidx.fragment.app.n nVar8 = it3.next().f1370b;
                if (nVar8 != null && (viewGroup = nVar8.G) != null) {
                    hashSet.add(x0.g(viewGroup, L()));
                }
            }
        }
        for (x0 x0Var : hashSet) {
            x0Var.f1539d = zBooleanValue;
            x0Var.h();
            x0Var.c();
        }
        for (int i18 = i3; i18 < i4; i18++) {
            androidx.fragment.app.a aVar7 = arrayList.get(i18);
            if (arrayList2.get(i18).booleanValue() && aVar7.f1221s >= 0) {
                aVar7.f1221s = -1;
            }
            Objects.requireNonNull(aVar7);
        }
    }

    public final void F(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        int iIndexOf;
        int iIndexOf2;
        ArrayList<o> arrayList3 = this.I;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i3 = 0;
        while (i3 < size) {
            o oVar = this.I.get(i3);
            if (arrayList == null || oVar.f1280a || (iIndexOf2 = arrayList.indexOf(oVar.f1281b)) == -1 || arrayList2 == null || !arrayList2.get(iIndexOf2).booleanValue()) {
                if ((oVar.f1282c == 0) || (arrayList != null && oVar.f1281b.n(arrayList, 0, arrayList.size()))) {
                    this.I.remove(i3);
                    i3--;
                    size--;
                    if (arrayList == null || oVar.f1280a || (iIndexOf = arrayList.indexOf(oVar.f1281b)) == -1 || arrayList2 == null || !arrayList2.get(iIndexOf).booleanValue()) {
                        oVar.a();
                    } else {
                        androidx.fragment.app.a aVar = oVar.f1281b;
                        aVar.f1219q.g(aVar, oVar.f1280a, false, false);
                    }
                }
            } else {
                this.I.remove(i3);
                i3--;
                size--;
                androidx.fragment.app.a aVar2 = oVar.f1281b;
                aVar2.f1219q.g(aVar2, oVar.f1280a, false, false);
            }
            i3++;
        }
    }

    public androidx.fragment.app.n G(String str) {
        return this.f1242c.d(str);
    }

    public androidx.fragment.app.n H(int i3) {
        i0 i0Var = this.f1242c;
        int size = i0Var.f1349b.size();
        while (true) {
            size--;
            if (size >= 0) {
                androidx.fragment.app.n nVar = i0Var.f1349b.get(size);
                if (nVar != null && nVar.f1425y == i3) {
                    return nVar;
                }
            } else {
                Iterator<h0> it = i0Var.f1350c.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        return null;
                    }
                    h0 next = it.next();
                    if (next != null) {
                        androidx.fragment.app.n nVar2 = next.f1341c;
                        if (nVar2.f1425y == i3) {
                            return nVar2;
                        }
                    }
                }
            }
        }
    }

    public androidx.fragment.app.n I(String str) {
        i0 i0Var = this.f1242c;
        Objects.requireNonNull(i0Var);
        if (str != null) {
            int size = i0Var.f1349b.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                androidx.fragment.app.n nVar = i0Var.f1349b.get(size);
                if (nVar != null && str.equals(nVar.A)) {
                    return nVar;
                }
            }
        }
        if (str != null) {
            for (h0 h0Var : i0Var.f1350c.values()) {
                if (h0Var != null) {
                    androidx.fragment.app.n nVar2 = h0Var.f1341c;
                    if (str.equals(nVar2.A)) {
                        return nVar2;
                    }
                }
            }
        }
        return null;
    }

    public final ViewGroup J(androidx.fragment.app.n nVar) {
        ViewGroup viewGroup = nVar.G;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (nVar.f1426z > 0 && this.f1257r.g()) {
            View viewC = this.f1257r.c(nVar.f1426z);
            if (viewC instanceof ViewGroup) {
                return (ViewGroup) viewC;
            }
        }
        return null;
    }

    public x K() {
        androidx.fragment.app.n nVar = this.f1258s;
        return nVar != null ? nVar.f1421u.K() : this.f1260u;
    }

    public y0 L() {
        androidx.fragment.app.n nVar = this.f1258s;
        return nVar != null ? nVar.f1421u.L() : this.f1261v;
    }

    public void M(androidx.fragment.app.n nVar) {
        if (N(2)) {
            Log.v("FragmentManager", "hide: " + nVar);
        }
        if (nVar.B) {
            return;
        }
        nVar.B = true;
        nVar.L = true ^ nVar.L;
        f0(nVar);
    }

    public final boolean O(androidx.fragment.app.n nVar) {
        b0 b0Var = nVar.f1423w;
        boolean zO = false;
        for (androidx.fragment.app.n nVar2 : (ArrayList) b0Var.f1242c.g()) {
            if (nVar2 != null) {
                zO = b0Var.O(nVar2);
            }
            if (zO) {
                return true;
            }
        }
        return false;
    }

    public boolean P(androidx.fragment.app.n nVar) {
        b0 b0Var;
        if (nVar == null) {
            return true;
        }
        return nVar.E && ((b0Var = nVar.f1421u) == null || b0Var.P(nVar.f1424x));
    }

    public boolean Q(androidx.fragment.app.n nVar) {
        if (nVar == null) {
            return true;
        }
        b0 b0Var = nVar.f1421u;
        return nVar.equals(b0Var.f1259t) && Q(b0Var.f1258s);
    }

    public boolean R() {
        return this.B || this.C;
    }

    public void S(int i3, boolean z3) {
        y<?> yVar;
        if (this.f1256q == null && i3 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z3 || i3 != this.f1255p) {
            this.f1255p = i3;
            i0 i0Var = this.f1242c;
            Iterator<androidx.fragment.app.n> it = i0Var.f1349b.iterator();
            while (it.hasNext()) {
                h0 h0Var = i0Var.f1350c.get(it.next().f1408h);
                if (h0Var != null) {
                    h0Var.k();
                }
            }
            Iterator<h0> it2 = i0Var.f1350c.values().iterator();
            while (true) {
                boolean z4 = false;
                if (!it2.hasNext()) {
                    break;
                }
                h0 next = it2.next();
                if (next != null) {
                    next.k();
                    androidx.fragment.app.n nVar = next.f1341c;
                    if (nVar.f1415o && !nVar.H()) {
                        z4 = true;
                    }
                    if (z4) {
                        i0Var.k(next);
                    }
                }
            }
            h0();
            if (this.A && (yVar = this.f1256q) != null && this.f1255p == 7) {
                yVar.m();
                this.A = false;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:102:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Code duplicated, block: B:36:0x0076  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a8  */
    public void T(androidx.fragment.app.n nVar, int i3) {
        int i4;
        int i5;
        ViewGroup viewGroup;
        h0 h0VarH = this.f1242c.h(nVar.f1408h);
        if (h0VarH == null) {
            h0VarH = new h0(this.f1253n, this.f1242c, nVar);
            h0VarH.f1343e = 1;
        }
        h0 h0Var = h0VarH;
        int iMin = Math.min((nVar.f1416p && nVar.f1417q && nVar.f1404d == 2) ? Math.max(i3, 2) : i3, h0Var.d());
        int i6 = nVar.f1404d;
        if (i6 <= iMin) {
            if (i6 < iMin && !this.f1251l.isEmpty()) {
                d(nVar);
            }
            int i7 = nVar.f1404d;
            if (i7 != -1) {
                if (i7 != 0) {
                    if (i7 != 1) {
                        if (i7 != 2) {
                            if (i7 != 4) {
                                if (i7 == 5) {
                                }
                            }
                            if (iMin > 5) {
                                h0Var.n();
                            }
                        }
                        if (iMin > 4) {
                            h0Var.q();
                        }
                        if (iMin > 5) {
                            h0Var.n();
                        }
                    }
                    if (iMin > 2) {
                        h0Var.a();
                    }
                    if (iMin > 4) {
                        h0Var.q();
                    }
                    if (iMin > 5) {
                        h0Var.n();
                    }
                }
                if (iMin > -1) {
                    h0Var.j();
                }
                if (iMin > 1) {
                    h0Var.f();
                }
                if (iMin > 2) {
                    h0Var.a();
                }
                if (iMin > 4) {
                    h0Var.q();
                }
                if (iMin > 5) {
                    h0Var.n();
                }
            } else if (iMin > -1) {
                h0Var.c();
            }
            if (iMin > 0) {
                h0Var.e();
            }
            if (iMin > -1) {
                h0Var.j();
            }
            if (iMin > 1) {
                h0Var.f();
            }
            if (iMin > 2) {
                h0Var.a();
            }
            if (iMin > 4) {
                h0Var.q();
            }
            if (iMin > 5) {
                h0Var.n();
            }
        } else if (i6 > iMin) {
            if (i6 == 0) {
                i4 = iMin;
                if (i4 < 0) {
                    h0Var.i();
                }
                iMin = i4;
            } else if (i6 == 1) {
                i5 = 1;
                if (iMin >= i5) {
                    i4 = iMin;
                } else if (this.f1251l.get(nVar) != null) {
                    i4 = i5;
                } else {
                    h0Var.g();
                    i4 = iMin;
                }
                if (i4 < 0) {
                    h0Var.i();
                }
                iMin = i4;
            } else {
                if (i6 != 2) {
                    if (i6 != 4) {
                        if (i6 != 5) {
                            if (i6 == 7) {
                                if (iMin < 7) {
                                    h0Var.l();
                                }
                            }
                        }
                        if (iMin < 5) {
                            h0Var.r();
                        }
                    }
                    if (iMin < 4) {
                        if (N(3)) {
                            Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + nVar);
                        }
                        if (nVar.H != null && this.f1256q.l(nVar) && nVar.f1406f == null) {
                            h0Var.p();
                        }
                    }
                }
                if (iMin < 2) {
                    u.a aVarA = null;
                    View view = nVar.H;
                    if (view != null && (viewGroup = nVar.G) != null) {
                        viewGroup.endViewTransition(view);
                        nVar.H.clearAnimation();
                        if (!nVar.J()) {
                            if (this.f1255p > -1 && !this.D && nVar.H.getVisibility() == 0 && nVar.M >= 0.0f) {
                                aVarA = u.a(this.f1256q.f1564e, nVar, false, nVar.v());
                            }
                            nVar.M = 0.0f;
                            ViewGroup viewGroup2 = nVar.G;
                            View view2 = nVar.H;
                            if (aVarA != null) {
                                q0.a aVar = this.f1252m;
                                viewGroup2.startViewTransition(view2);
                                e0.a aVar2 = new e0.a();
                                aVar2.b(new r(nVar));
                                d dVar = (d) aVar;
                                dVar.b(nVar, aVar2);
                                if (aVarA.f1520a != null) {
                                    u.b bVar = new u.b(aVarA.f1520a, viewGroup2, view2);
                                    nVar.h0(nVar.H);
                                    bVar.setAnimationListener(new s(viewGroup2, nVar, dVar, aVar2));
                                    nVar.H.startAnimation(bVar);
                                } else {
                                    Animator animator = aVarA.f1521b;
                                    nVar.j0(animator);
                                    animator.addListener(new t(viewGroup2, view2, nVar, dVar, aVar2));
                                    animator.setTarget(nVar.H);
                                    animator.start();
                                }
                            }
                            viewGroup2.removeView(view2);
                            if (N(2)) {
                                Log.v("FragmentManager", "Removing view " + view2 + " for fragment " + nVar + " from container " + viewGroup2);
                            }
                            if (viewGroup2 != nVar.G) {
                                return;
                            }
                        }
                    }
                    if (this.f1251l.get(nVar) == null) {
                        h0Var.h();
                    }
                    i5 = 1;
                } else {
                    i5 = 1;
                }
                if (iMin >= i5) {
                    i4 = iMin;
                } else if (this.f1251l.get(nVar) != null) {
                    i4 = i5;
                } else {
                    h0Var.g();
                    i4 = iMin;
                }
                if (i4 < 0) {
                    h0Var.i();
                }
                iMin = i4;
            }
        }
        if (nVar.f1404d != iMin) {
            if (N(3)) {
                Log.d("FragmentManager", "moveToState: Fragment state for " + nVar + " not updated inline; expected state " + iMin + " found " + nVar.f1404d);
            }
            nVar.f1404d = iMin;
        }
    }

    public void U() {
        if (this.f1256q == null) {
            return;
        }
        this.B = false;
        this.C = false;
        this.J.f1314g = false;
        for (androidx.fragment.app.n nVar : this.f1242c.i()) {
            if (nVar != null) {
                nVar.f1423w.U();
            }
        }
    }

    public boolean V() {
        C(false);
        B(true);
        androidx.fragment.app.n nVar = this.f1259t;
        if (nVar != null && nVar.l().V()) {
            return true;
        }
        boolean zW = W(this.F, this.G, null, -1, 0);
        if (zW) {
            this.f1241b = true;
            try {
                Y(this.F, this.G);
                e();
            } catch (Throwable th) {
                e();
                throw th;
            }
        }
        j0();
        x();
        this.f1242c.b();
        return zW;
    }

    public boolean W(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, String str, int i3, int i4) {
        ArrayList<androidx.fragment.app.a> arrayList3 = this.f1243d;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i3 < 0 && (i4 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f1243d.remove(size));
            arrayList2.add(Boolean.TRUE);
        } else {
            int i5 = -1;
            if (str != null || i3 >= 0) {
                int size2 = arrayList3.size() - 1;
                while (size2 >= 0) {
                    androidx.fragment.app.a aVar = this.f1243d.get(size2);
                    if ((str != null && str.equals(aVar.f1361i)) || (i3 >= 0 && i3 == aVar.f1221s)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i4 & 1) != 0) {
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        androidx.fragment.app.a aVar2 = this.f1243d.get(size2);
                        if (str == null || !str.equals(aVar2.f1361i)) {
                            if (i3 < 0 || i3 != aVar2.f1221s) {
                                break;
                            }
                        }
                    }
                }
                i5 = size2;
            }
            if (i5 == this.f1243d.size() - 1) {
                return false;
            }
            for (int size3 = this.f1243d.size() - 1; size3 > i5; size3--) {
                arrayList.add(this.f1243d.remove(size3));
                arrayList2.add(Boolean.TRUE);
            }
        }
        return true;
    }

    public void X(androidx.fragment.app.n nVar) {
        if (N(2)) {
            Log.v("FragmentManager", "remove: " + nVar + " nesting=" + nVar.f1420t);
        }
        boolean z3 = !nVar.H();
        if (!nVar.C || z3) {
            this.f1242c.l(nVar);
            if (O(nVar)) {
                this.A = true;
            }
            nVar.f1415o = true;
            f0(nVar);
        }
    }

    public final void Y(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        F(arrayList, arrayList2);
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i3 < size) {
            if (!arrayList.get(i3).f1368p) {
                if (i4 != i3) {
                    E(arrayList, arrayList2, i4, i3);
                }
                i4 = i3 + 1;
                if (arrayList2.get(i3).booleanValue()) {
                    while (i4 < size && arrayList2.get(i4).booleanValue() && !arrayList.get(i4).f1368p) {
                        i4++;
                    }
                }
                E(arrayList, arrayList2, i3, i4);
                i3 = i4 - 1;
            }
            i3++;
        }
        if (i4 != size) {
            E(arrayList, arrayList2, i4, size);
        }
    }

    public void Z(Parcelable parcelable) {
        h0 h0Var;
        if (parcelable == null) {
            return;
        }
        d0 d0Var = (d0) parcelable;
        if (d0Var.f1299d == null) {
            return;
        }
        this.f1242c.f1350c.clear();
        for (g0 g0Var : d0Var.f1299d) {
            if (g0Var != null) {
                androidx.fragment.app.n nVar = this.J.f1309b.get(g0Var.f1323e);
                if (nVar != null) {
                    if (N(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + nVar);
                    }
                    h0Var = new h0(this.f1253n, this.f1242c, nVar, g0Var);
                } else {
                    h0Var = new h0(this.f1253n, this.f1242c, this.f1256q.f1564e.getClassLoader(), K(), g0Var);
                }
                androidx.fragment.app.n nVar2 = h0Var.f1341c;
                nVar2.f1421u = this;
                if (N(2)) {
                    StringBuilder sbA = android.support.v4.media.b.a("restoreSaveState: active (");
                    sbA.append(nVar2.f1408h);
                    sbA.append("): ");
                    sbA.append(nVar2);
                    Log.v("FragmentManager", sbA.toString());
                }
                h0Var.m(this.f1256q.f1564e.getClassLoader());
                this.f1242c.j(h0Var);
                h0Var.f1343e = this.f1255p;
            }
        }
        e0 e0Var = this.J;
        Objects.requireNonNull(e0Var);
        for (androidx.fragment.app.n nVar3 : new ArrayList(e0Var.f1309b.values())) {
            if (!this.f1242c.c(nVar3.f1408h)) {
                if (N(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + nVar3 + " that was not found in the set of active Fragments " + d0Var.f1299d);
                }
                this.J.b(nVar3);
                nVar3.f1421u = this;
                h0 h0Var2 = new h0(this.f1253n, this.f1242c, nVar3);
                h0Var2.f1343e = 1;
                h0Var2.k();
                nVar3.f1415o = true;
                h0Var2.k();
            }
        }
        i0 i0Var = this.f1242c;
        ArrayList<String> arrayList = d0Var.f1300e;
        i0Var.f1349b.clear();
        if (arrayList != null) {
            for (String str : arrayList) {
                androidx.fragment.app.n nVarD = i0Var.d(str);
                if (nVarD == null) {
                    throw new IllegalStateException(b0.c.a("No instantiated fragment for (", str, ")"));
                }
                if (N(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + nVarD);
                }
                i0Var.a(nVarD);
            }
        }
        androidx.fragment.app.n nVar4 = null;
        if (d0Var.f1301f != null) {
            this.f1243d = new ArrayList<>(d0Var.f1301f.length);
            int i3 = 0;
            while (true) {
                androidx.fragment.app.b[] bVarArr = d0Var.f1301f;
                if (i3 >= bVarArr.length) {
                    break;
                }
                androidx.fragment.app.b bVar = bVarArr[i3];
                Objects.requireNonNull(bVar);
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(this);
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    int[] iArr = bVar.f1226d;
                    if (i4 >= iArr.length) {
                        break;
                    }
                    j0.a aVar2 = new j0.a();
                    int i6 = i4 + 1;
                    aVar2.f1369a = iArr[i4];
                    if (N(2)) {
                        Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i5 + " base fragment #" + bVar.f1226d[i6]);
                    }
                    String str2 = bVar.f1227e.get(i5);
                    if (str2 != null) {
                        aVar2.f1370b = this.f1242c.d(str2);
                    } else {
                        aVar2.f1370b = nVar4;
                    }
                    aVar2.f1375g = androidx.lifecycle.d.c.values()[bVar.f1228f[i5]];
                    aVar2.f1376h = androidx.lifecycle.d.c.values()[bVar.f1229g[i5]];
                    int[] iArr2 = bVar.f1226d;
                    int i7 = i6 + 1;
                    int i8 = iArr2[i6];
                    aVar2.f1371c = i8;
                    int i9 = i7 + 1;
                    int i10 = iArr2[i7];
                    aVar2.f1372d = i10;
                    int i11 = i9 + 1;
                    int i12 = iArr2[i9];
                    aVar2.f1373e = i12;
                    int i13 = iArr2[i11];
                    aVar2.f1374f = i13;
                    aVar.f1354b = i8;
                    aVar.f1355c = i10;
                    aVar.f1356d = i12;
                    aVar.f1357e = i13;
                    aVar.b(aVar2);
                    i5++;
                    nVar4 = null;
                    i4 = i11 + 1;
                }
                aVar.f1358f = bVar.f1230h;
                aVar.f1361i = bVar.f1231i;
                aVar.f1221s = bVar.f1232j;
                aVar.f1359g = true;
                aVar.f1362j = bVar.f1233k;
                aVar.f1363k = bVar.f1234l;
                aVar.f1364l = bVar.f1235m;
                aVar.f1365m = bVar.f1236n;
                aVar.f1366n = bVar.f1237o;
                aVar.f1367o = bVar.f1238p;
                aVar.f1368p = bVar.f1239q;
                aVar.h(1);
                if (N(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i3 + " (index " + aVar.f1221s + "): " + aVar);
                    PrintWriter printWriter = new PrintWriter(new w0("FragmentManager"));
                    aVar.j("  ", printWriter, false);
                    printWriter.close();
                }
                this.f1243d.add(aVar);
                i3++;
                nVar4 = null;
            }
        } else {
            this.f1243d = null;
        }
        this.f1248i.set(d0Var.f1302g);
        String str3 = d0Var.f1303h;
        if (str3 != null) {
            androidx.fragment.app.n nVarG = G(str3);
            this.f1259t = nVarG;
            t(nVarG);
        }
        ArrayList<String> arrayList2 = d0Var.f1304i;
        if (arrayList2 != null) {
            for (int i14 = 0; i14 < arrayList2.size(); i14++) {
                Bundle bundle = d0Var.f1305j.get(i14);
                bundle.setClassLoader(this.f1256q.f1564e.getClassLoader());
                this.f1249j.put(arrayList2.get(i14), bundle);
            }
        }
        this.f1265z = new ArrayDeque<>(d0Var.f1306k);
    }

    public h0 a(androidx.fragment.app.n nVar) {
        if (N(2)) {
            Log.v("FragmentManager", "add: " + nVar);
        }
        h0 h0VarH = h(nVar);
        nVar.f1421u = this;
        this.f1242c.j(h0VarH);
        if (!nVar.C) {
            this.f1242c.a(nVar);
            nVar.f1415o = false;
            if (nVar.H == null) {
                nVar.L = false;
            }
            if (O(nVar)) {
                this.A = true;
            }
        }
        return h0VarH;
    }

    public Parcelable a0() {
        int i3;
        ArrayList<String> arrayList;
        int size;
        Iterator it = ((HashSet) f()).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            x0 x0Var = (x0) it.next();
            if (x0Var.f1540e) {
                x0Var.f1540e = false;
                x0Var.c();
            }
        }
        z();
        C(true);
        this.B = true;
        this.J.f1314g = true;
        i0 i0Var = this.f1242c;
        Objects.requireNonNull(i0Var);
        ArrayList<g0> arrayList2 = new ArrayList<>(i0Var.f1350c.size());
        for (h0 h0Var : i0Var.f1350c.values()) {
            if (h0Var != null) {
                androidx.fragment.app.n nVar = h0Var.f1341c;
                g0 g0Var = new g0(nVar);
                androidx.fragment.app.n nVar2 = h0Var.f1341c;
                if (nVar2.f1404d <= -1 || g0Var.f1334p != null) {
                    g0Var.f1334p = nVar2.f1405e;
                } else {
                    Bundle bundleO = h0Var.o();
                    g0Var.f1334p = bundleO;
                    if (h0Var.f1341c.f1411k != null) {
                        if (bundleO == null) {
                            g0Var.f1334p = new Bundle();
                        }
                        g0Var.f1334p.putString("android:target_state", h0Var.f1341c.f1411k);
                        int i4 = h0Var.f1341c.f1412l;
                        if (i4 != 0) {
                            g0Var.f1334p.putInt("android:target_req_state", i4);
                        }
                    }
                }
                arrayList2.add(g0Var);
                if (N(2)) {
                    Log.v("FragmentManager", "Saved state of " + nVar + ": " + g0Var.f1334p);
                }
            }
        }
        androidx.fragment.app.b[] bVarArr = null;
        if (arrayList2.isEmpty()) {
            if (N(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        i0 i0Var2 = this.f1242c;
        synchronized (i0Var2.f1349b) {
            if (i0Var2.f1349b.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = new ArrayList<>(i0Var2.f1349b.size());
                for (androidx.fragment.app.n nVar3 : i0Var2.f1349b) {
                    arrayList.add(nVar3.f1408h);
                    if (N(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + nVar3.f1408h + "): " + nVar3);
                    }
                }
            }
        }
        ArrayList<androidx.fragment.app.a> arrayList3 = this.f1243d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            bVarArr = new androidx.fragment.app.b[size];
            for (i3 = 0; i3 < size; i3++) {
                bVarArr[i3] = new androidx.fragment.app.b(this.f1243d.get(i3));
                if (N(2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i3 + ": " + this.f1243d.get(i3));
                }
            }
        }
        d0 d0Var = new d0();
        d0Var.f1299d = arrayList2;
        d0Var.f1300e = arrayList;
        d0Var.f1301f = bVarArr;
        d0Var.f1302g = this.f1248i.get();
        androidx.fragment.app.n nVar4 = this.f1259t;
        if (nVar4 != null) {
            d0Var.f1303h = nVar4.f1408h;
        }
        d0Var.f1304i.addAll(this.f1249j.keySet());
        d0Var.f1305j.addAll(this.f1249j.values());
        d0Var.f1306k = new ArrayList<>(this.f1265z);
        return d0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SyntheticAccessor"})
    public void b(y<?> yVar, v vVar, androidx.fragment.app.n nVar) {
        androidx.lifecycle.g gVar;
        if (this.f1256q != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f1256q = yVar;
        this.f1257r = vVar;
        this.f1258s = nVar;
        if (nVar != null) {
            this.f1254o.add(new h(this, nVar));
        } else if (yVar instanceof f0) {
            this.f1254o.add((f0) yVar);
        }
        if (this.f1258s != null) {
            j0();
        }
        if (yVar instanceof androidx.activity.f) {
            androidx.activity.f fVar = (androidx.activity.f) yVar;
            OnBackPressedDispatcher onBackPressedDispatcherD = fVar.d();
            this.f1246g = onBackPressedDispatcherD;
            if (nVar != null) {
                gVar = fVar;
                gVar = nVar;
            }
            gVar = fVar;
            onBackPressedDispatcherD.a(gVar, this.f1247h);
        }
        if (nVar != null) {
            e0 e0Var = nVar.f1421u.J;
            e0 e0Var2 = e0Var.f1310c.get(nVar.f1408h);
            if (e0Var2 == null) {
                e0Var2 = new e0(e0Var.f1312e);
                e0Var.f1310c.put(nVar.f1408h, e0Var2);
            }
            this.J = e0Var2;
        } else if (yVar instanceof androidx.lifecycle.t) {
            androidx.lifecycle.s sVarF = ((androidx.lifecycle.t) yVar).f();
            Object obj = e0.f1308h;
            String canonicalName = e0.class.getCanonicalName();
            if (canonicalName == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            String strA = i.f.a("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
            androidx.lifecycle.o oVarB = sVarF.f1624a.get(strA);
            if (!e0.class.isInstance(oVarB)) {
                oVarB = obj instanceof androidx.lifecycle.q ? ((androidx.lifecycle.q) obj).b(strA, e0.class) : ((e0.a) obj).a(e0.class);
                androidx.lifecycle.o oVarPut = sVarF.f1624a.put(strA, oVarB);
                if (oVarPut != null) {
                    oVarPut.a();
                }
            } else if (obj instanceof androidx.lifecycle.r) {
            }
            this.J = (e0) oVarB;
        } else {
            this.J = new e0(false);
        }
        this.J.f1314g = R();
        this.f1242c.f1351d = this.J;
        Object obj2 = this.f1256q;
        if (obj2 instanceof androidx.activity.result.f) {
            androidx.activity.result.e eVarH = ((androidx.activity.result.f) obj2).h();
            String strA2 = i.f.a("FragmentManager:", nVar != null ? androidx.activity.b.a(new StringBuilder(), nVar.f1408h, ":") : "");
            this.f1262w = eVarH.b(i.f.a(strA2, "StartActivityForResult"), new c.c(), new i());
            this.f1263x = eVarH.b(i.f.a(strA2, "StartIntentSenderForResult"), new j(), new a());
            this.f1264y = eVarH.b(i.f.a(strA2, "RequestPermissions"), new c.b(), new b());
        }
    }

    public void b0() {
        synchronized (this.f1240a) {
            ArrayList<o> arrayList = this.I;
            boolean z3 = (arrayList == null || arrayList.isEmpty()) ? false : true;
            boolean z4 = this.f1240a.size() == 1;
            if (z3 || z4) {
                this.f1256q.f1565f.removeCallbacks(this.K);
                this.f1256q.f1565f.post(this.K);
                j0();
            }
        }
    }

    public void c(androidx.fragment.app.n nVar) {
        if (N(2)) {
            Log.v("FragmentManager", "attach: " + nVar);
        }
        if (nVar.C) {
            nVar.C = false;
            if (nVar.f1414n) {
                return;
            }
            this.f1242c.a(nVar);
            if (N(2)) {
                Log.v("FragmentManager", "add from attach: " + nVar);
            }
            if (O(nVar)) {
                this.A = true;
            }
        }
    }

    public void c0(androidx.fragment.app.n nVar, boolean z3) {
        ViewGroup viewGroupJ = J(nVar);
        if (viewGroupJ == null || !(viewGroupJ instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupJ).setDrawDisappearingViewsLast(!z3);
    }

    public final void d(androidx.fragment.app.n nVar) {
        HashSet<e0.a> hashSet = this.f1251l.get(nVar);
        if (hashSet != null) {
            Iterator<e0.a> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            hashSet.clear();
            i(nVar);
            this.f1251l.remove(nVar);
        }
    }

    public void d0(androidx.fragment.app.n nVar, androidx.lifecycle.d.c cVar) {
        if (nVar.equals(G(nVar.f1408h)) && (nVar.f1422v == null || nVar.f1421u == this)) {
            nVar.P = cVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + nVar + " is not an active fragment of FragmentManager " + this);
    }

    public final void e() {
        this.f1241b = false;
        this.G.clear();
        this.F.clear();
    }

    public void e0(androidx.fragment.app.n nVar) {
        if (nVar == null || (nVar.equals(G(nVar.f1408h)) && (nVar.f1422v == null || nVar.f1421u == this))) {
            androidx.fragment.app.n nVar2 = this.f1259t;
            this.f1259t = nVar;
            t(nVar2);
            t(this.f1259t);
            return;
        }
        throw new IllegalArgumentException("Fragment " + nVar + " is not an active fragment of FragmentManager " + this);
    }

    public final Set<x0> f() {
        HashSet hashSet = new HashSet();
        Iterator it = ((ArrayList) this.f1242c.f()).iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((h0) it.next()).f1341c.G;
            if (viewGroup != null) {
                hashSet.add(x0.g(viewGroup, L()));
            }
        }
        return hashSet;
    }

    public final void f0(androidx.fragment.app.n nVar) {
        ViewGroup viewGroupJ = J(nVar);
        if (viewGroupJ != null) {
            if (nVar.x() + nVar.w() + nVar.q() + nVar.n() > 0) {
                if (viewGroupJ.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupJ.setTag(R.id.visible_removing_fragment_view_tag, nVar);
                }
                ((androidx.fragment.app.n) viewGroupJ.getTag(R.id.visible_removing_fragment_view_tag)).o0(nVar.v());
            }
        }
    }

    public void g(androidx.fragment.app.a aVar, boolean z3, boolean z4, boolean z5) {
        if (z3) {
            aVar.l(z5);
        } else {
            aVar.k();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z3));
        if (z4 && this.f1255p >= 1) {
            q0.p(this.f1256q.f1564e, this.f1257r, arrayList, arrayList2, 0, 1, true, this.f1252m);
        }
        if (z5) {
            S(this.f1255p, true);
        }
        for (androidx.fragment.app.n nVar : (ArrayList) this.f1242c.g()) {
            if (nVar != null) {
                View view = nVar.H;
            }
        }
    }

    public void g0(androidx.fragment.app.n nVar) {
        if (N(2)) {
            Log.v("FragmentManager", "show: " + nVar);
        }
        if (nVar.B) {
            nVar.B = false;
            nVar.L = !nVar.L;
        }
    }

    public h0 h(androidx.fragment.app.n nVar) {
        h0 h0VarH = this.f1242c.h(nVar.f1408h);
        if (h0VarH != null) {
            return h0VarH;
        }
        h0 h0Var = new h0(this.f1253n, this.f1242c, nVar);
        h0Var.m(this.f1256q.f1564e.getClassLoader());
        h0Var.f1343e = this.f1255p;
        return h0Var;
    }

    public final void h0() {
        for (h0 h0Var : (ArrayList) this.f1242c.f()) {
            androidx.fragment.app.n nVar = h0Var.f1341c;
            if (nVar.I) {
                if (this.f1241b) {
                    this.E = true;
                } else {
                    nVar.I = false;
                    h0Var.k();
                }
            }
        }
    }

    public final void i(androidx.fragment.app.n nVar) {
        nVar.a0();
        this.f1253n.n(nVar, false);
        nVar.G = null;
        nVar.H = null;
        nVar.R = null;
        nVar.S.h(null);
        nVar.f1417q = false;
    }

    public final void i0(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new w0("FragmentManager"));
        y<?> yVar = this.f1256q;
        if (yVar != null) {
            try {
                yVar.i("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e4) {
                Log.e("FragmentManager", "Failed dumping state", e4);
                throw runtimeException;
            }
        }
        try {
            y("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e5) {
            Log.e("FragmentManager", "Failed dumping state", e5);
            throw runtimeException;
        }
    }

    public void j(androidx.fragment.app.n nVar) {
        if (N(2)) {
            Log.v("FragmentManager", "detach: " + nVar);
        }
        if (nVar.C) {
            return;
        }
        nVar.C = true;
        if (nVar.f1414n) {
            if (N(2)) {
                Log.v("FragmentManager", "remove from detach: " + nVar);
            }
            this.f1242c.l(nVar);
            if (O(nVar)) {
                this.A = true;
            }
            f0(nVar);
        }
    }

    public final void j0() {
        synchronized (this.f1240a) {
            if (!this.f1240a.isEmpty()) {
                this.f1247h.f112a = true;
                return;
            }
            androidx.activity.e eVar = this.f1247h;
            ArrayList<androidx.fragment.app.a> arrayList = this.f1243d;
            eVar.f112a = (arrayList != null ? arrayList.size() : 0) > 0 && Q(this.f1258s);
        }
    }

    public void k(Configuration configuration) {
        for (androidx.fragment.app.n nVar : this.f1242c.i()) {
            if (nVar != null) {
                nVar.onConfigurationChanged(configuration);
                nVar.f1423w.k(configuration);
            }
        }
    }

    public boolean l(MenuItem menuItem) {
        if (this.f1255p < 1) {
            return false;
        }
        for (androidx.fragment.app.n nVar : this.f1242c.i()) {
            if (nVar != null) {
                if (!nVar.B ? nVar.f1423w.l(menuItem) : false) {
                    return true;
                }
            }
        }
        return false;
    }

    public void m() {
        this.B = false;
        this.C = false;
        this.J.f1314g = false;
        w(1);
    }

    public boolean n(Menu menu, MenuInflater menuInflater) {
        if (this.f1255p < 1) {
            return false;
        }
        ArrayList<androidx.fragment.app.n> arrayList = null;
        boolean z3 = false;
        for (androidx.fragment.app.n nVar : this.f1242c.i()) {
            if (nVar != null && P(nVar)) {
                if (!nVar.B ? nVar.f1423w.n(menu, menuInflater) | false : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(nVar);
                    z3 = true;
                }
            }
        }
        if (this.f1244e != null) {
            for (int i3 = 0; i3 < this.f1244e.size(); i3++) {
                androidx.fragment.app.n nVar2 = this.f1244e.get(i3);
                if (arrayList == null || !arrayList.contains(nVar2)) {
                    Objects.requireNonNull(nVar2);
                }
            }
        }
        this.f1244e = arrayList;
        return z3;
    }

    public void o() {
        this.D = true;
        C(true);
        z();
        w(-1);
        this.f1256q = null;
        this.f1257r = null;
        this.f1258s = null;
        if (this.f1246g != null) {
            this.f1247h.b();
            this.f1246g = null;
        }
        androidx.activity.result.c<Intent> cVar = this.f1262w;
        if (cVar != null) {
            cVar.a();
            this.f1263x.a();
            this.f1264y.a();
        }
    }

    public void p() {
        for (androidx.fragment.app.n nVar : this.f1242c.i()) {
            if (nVar != null) {
                nVar.c0();
            }
        }
    }

    public void q(boolean z3) {
        for (androidx.fragment.app.n nVar : this.f1242c.i()) {
            if (nVar != null) {
                nVar.f1423w.q(z3);
            }
        }
    }

    public boolean r(MenuItem menuItem) {
        if (this.f1255p < 1) {
            return false;
        }
        for (androidx.fragment.app.n nVar : this.f1242c.i()) {
            if (nVar != null) {
                if (!nVar.B ? nVar.f1423w.r(menuItem) : false) {
                    return true;
                }
            }
        }
        return false;
    }

    public void s(Menu menu) {
        if (this.f1255p < 1) {
            return;
        }
        for (androidx.fragment.app.n nVar : this.f1242c.i()) {
            if (nVar != null && !nVar.B) {
                nVar.f1423w.s(menu);
            }
        }
    }

    public final void t(androidx.fragment.app.n nVar) {
        if (nVar == null || !nVar.equals(G(nVar.f1408h))) {
            return;
        }
        boolean zQ = nVar.f1421u.Q(nVar);
        Boolean bool = nVar.f1413m;
        if (bool == null || bool.booleanValue() != zQ) {
            nVar.f1413m = Boolean.valueOf(zQ);
            nVar.T(zQ);
            b0 b0Var = nVar.f1423w;
            b0Var.j0();
            b0Var.t(b0Var.f1259t);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        androidx.fragment.app.n nVar = this.f1258s;
        if (nVar != null) {
            sb.append(nVar.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f1258s)));
            sb.append("}");
        } else {
            y<?> yVar = this.f1256q;
            if (yVar != null) {
                sb.append(yVar.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f1256q)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public void u(boolean z3) {
        for (androidx.fragment.app.n nVar : this.f1242c.i()) {
            if (nVar != null) {
                nVar.f1423w.u(z3);
            }
        }
    }

    public boolean v(Menu menu) {
        boolean z3 = false;
        if (this.f1255p < 1) {
            return false;
        }
        for (androidx.fragment.app.n nVar : this.f1242c.i()) {
            if (nVar != null && P(nVar) && nVar.d0(menu)) {
                z3 = true;
            }
        }
        return z3;
    }

    public final void w(int i3) {
        try {
            this.f1241b = true;
            for (h0 h0Var : this.f1242c.f1350c.values()) {
                if (h0Var != null) {
                    h0Var.f1343e = i3;
                }
            }
            S(i3, false);
            Iterator it = ((HashSet) f()).iterator();
            while (it.hasNext()) {
                ((x0) it.next()).e();
            }
            this.f1241b = false;
            C(true);
        } catch (Throwable th) {
            this.f1241b = false;
            throw th;
        }
    }

    public final void x() {
        if (this.E) {
            this.E = false;
            h0();
        }
    }

    public void y(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String strA = i.f.a(str, "    ");
        i0 i0Var = this.f1242c;
        Objects.requireNonNull(i0Var);
        String str2 = str + "    ";
        if (!i0Var.f1350c.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (h0 h0Var : i0Var.f1350c.values()) {
                printWriter.print(str);
                if (h0Var != null) {
                    androidx.fragment.app.n nVar = h0Var.f1341c;
                    printWriter.println(nVar);
                    Objects.requireNonNull(nVar);
                    printWriter.print(str2);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(nVar.f1425y));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(nVar.f1426z));
                    printWriter.print(" mTag=");
                    printWriter.println(nVar.A);
                    printWriter.print(str2);
                    printWriter.print("mState=");
                    printWriter.print(nVar.f1404d);
                    printWriter.print(" mWho=");
                    printWriter.print(nVar.f1408h);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(nVar.f1420t);
                    printWriter.print(str2);
                    printWriter.print("mAdded=");
                    printWriter.print(nVar.f1414n);
                    printWriter.print(" mRemoving=");
                    printWriter.print(nVar.f1415o);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(nVar.f1416p);
                    printWriter.print(" mInLayout=");
                    printWriter.println(nVar.f1417q);
                    printWriter.print(str2);
                    printWriter.print("mHidden=");
                    printWriter.print(nVar.B);
                    printWriter.print(" mDetached=");
                    printWriter.print(nVar.C);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(nVar.E);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(str2);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(nVar.D);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(nVar.J);
                    if (nVar.f1421u != null) {
                        printWriter.print(str2);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(nVar.f1421u);
                    }
                    if (nVar.f1422v != null) {
                        printWriter.print(str2);
                        printWriter.print("mHost=");
                        printWriter.println(nVar.f1422v);
                    }
                    if (nVar.f1424x != null) {
                        printWriter.print(str2);
                        printWriter.print("mParentFragment=");
                        printWriter.println(nVar.f1424x);
                    }
                    if (nVar.f1409i != null) {
                        printWriter.print(str2);
                        printWriter.print("mArguments=");
                        printWriter.println(nVar.f1409i);
                    }
                    if (nVar.f1405e != null) {
                        printWriter.print(str2);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(nVar.f1405e);
                    }
                    if (nVar.f1406f != null) {
                        printWriter.print(str2);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(nVar.f1406f);
                    }
                    if (nVar.f1407g != null) {
                        printWriter.print(str2);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(nVar.f1407g);
                    }
                    Object objF = nVar.F();
                    if (objF != null) {
                        printWriter.print(str2);
                        printWriter.print("mTarget=");
                        printWriter.print(objF);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(nVar.f1412l);
                    }
                    printWriter.print(str2);
                    printWriter.print("mPopDirection=");
                    printWriter.println(nVar.v());
                    if (nVar.n() != 0) {
                        printWriter.print(str2);
                        printWriter.print("getEnterAnim=");
                        printWriter.println(nVar.n());
                    }
                    if (nVar.q() != 0) {
                        printWriter.print(str2);
                        printWriter.print("getExitAnim=");
                        printWriter.println(nVar.q());
                    }
                    if (nVar.w() != 0) {
                        printWriter.print(str2);
                        printWriter.print("getPopEnterAnim=");
                        printWriter.println(nVar.w());
                    }
                    if (nVar.x() != 0) {
                        printWriter.print(str2);
                        printWriter.print("getPopExitAnim=");
                        printWriter.println(nVar.x());
                    }
                    if (nVar.G != null) {
                        printWriter.print(str2);
                        printWriter.print("mContainer=");
                        printWriter.println(nVar.G);
                    }
                    if (nVar.H != null) {
                        printWriter.print(str2);
                        printWriter.print("mView=");
                        printWriter.println(nVar.H);
                    }
                    if (nVar.k() != null) {
                        printWriter.print(str2);
                        printWriter.print("mAnimatingAway=");
                        printWriter.println(nVar.k());
                    }
                    if (nVar.m() != null) {
                        v0.a.b(nVar).a(str2, fileDescriptor, printWriter, strArr);
                    }
                    printWriter.print(str2);
                    printWriter.println("Child " + nVar.f1423w + ":");
                    nVar.f1423w.y(i.f.a(str2, "  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = i0Var.f1349b.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i3 = 0; i3 < size3; i3++) {
                androidx.fragment.app.n nVar2 = i0Var.f1349b.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(nVar2.toString());
            }
        }
        ArrayList<androidx.fragment.app.n> arrayList = this.f1244e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i4 = 0; i4 < size2; i4++) {
                androidx.fragment.app.n nVar3 = this.f1244e.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(nVar3.toString());
            }
        }
        ArrayList<androidx.fragment.app.a> arrayList2 = this.f1243d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i5 = 0; i5 < size; i5++) {
                androidx.fragment.app.a aVar = this.f1243d.get(i5);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i5);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.j(strA, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f1248i.get());
        synchronized (this.f1240a) {
            int size4 = this.f1240a.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i6 = 0; i6 < size4; i6++) {
                    Object obj = (m) this.f1240a.get(i6);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i6);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f1256q);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f1257r);
        if (this.f1258s != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f1258s);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f1255p);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.B);
        printWriter.print(" mStopped=");
        printWriter.print(this.C);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.D);
        if (this.A) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.A);
        }
    }

    public final void z() {
        Iterator it = ((HashSet) f()).iterator();
        while (it.hasNext()) {
            ((x0) it.next()).e();
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class l implements Parcelable {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f1274d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1275e;

        public class a implements Parcelable.Creator<l> {
            @Override // android.os.Parcelable.Creator
            public l createFromParcel(Parcel parcel) {
                return new l(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public l[] newArray(int i3) {
                return new l[i3];
            }
        }

        public l(String str, int i3) {
            this.f1274d = str;
            this.f1275e = i3;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeString(this.f1274d);
            parcel.writeInt(this.f1275e);
        }

        public l(Parcel parcel) {
            this.f1274d = parcel.readString();
            this.f1275e = parcel.readInt();
        }
    }
}

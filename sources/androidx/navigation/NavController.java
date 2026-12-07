package androidx.navigation;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.fragment.app.i0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import xyz.aethersx2.android.MemoryCardInfo;

/* JADX INFO: loaded from: classes.dex */
public class NavController {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Activity f1634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f1635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f1636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bundle f1637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Parcelable[] f1638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1639g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.lifecycle.g f1641i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public g f1642j;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Deque<e> f1640h = new ArrayDeque();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public r f1643k = new r();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CopyOnWriteArrayList<b> f1644l = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.lifecycle.f f1645m = new androidx.lifecycle.e() { // from class: androidx.navigation.NavController.1
        @Override // androidx.lifecycle.e
        public void g(androidx.lifecycle.g gVar, androidx.lifecycle.d.b bVar) {
            androidx.lifecycle.d.c cVar;
            NavController navController = NavController.this;
            if (navController.f1636d != null) {
                for (e eVar : navController.f1640h) {
                    Objects.requireNonNull(eVar);
                    switch (e.a.f1666a[bVar.ordinal()]) {
                        case 1:
                        case 2:
                            cVar = androidx.lifecycle.d.c.CREATED;
                            break;
                        case 3:
                        case 4:
                            cVar = androidx.lifecycle.d.c.STARTED;
                            break;
                        case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                            cVar = androidx.lifecycle.d.c.RESUMED;
                            break;
                        case 6:
                            cVar = androidx.lifecycle.d.c.DESTROYED;
                            break;
                        default:
                            throw new IllegalArgumentException("Unexpected event value " + bVar);
                    }
                    eVar.f1663i = cVar;
                    eVar.b();
                }
            }
        }
    };

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final androidx.activity.e f1646n = new a(false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1647o = true;

    public class a extends androidx.activity.e {
        public a(boolean z3) {
            super(z3);
        }

        @Override // androidx.activity.e
        public void a() {
            NavController.this.e();
        }
    }

    public interface b {
        void a(NavController navController, i iVar, Bundle bundle);
    }

    public NavController(Context context) {
        this.f1633a = context;
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                this.f1634b = (Activity) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        r rVar = this.f1643k;
        rVar.a(new k(rVar));
        this.f1643k.a(new androidx.navigation.a(this.f1633a));
    }

    public final boolean a() {
        androidx.lifecycle.d.c cVar = androidx.lifecycle.d.c.STARTED;
        androidx.lifecycle.d.c cVar2 = androidx.lifecycle.d.c.RESUMED;
        while (!this.f1640h.isEmpty() && (this.f1640h.peekLast().f1658d instanceof j) && f(this.f1640h.peekLast().f1658d.f1705f, true)) {
        }
        if (this.f1640h.isEmpty()) {
            return false;
        }
        i iVar = this.f1640h.peekLast().f1658d;
        i iVar2 = null;
        if (iVar instanceof androidx.navigation.b) {
            Iterator<e> itDescendingIterator = this.f1640h.descendingIterator();
            while (itDescendingIterator.hasNext()) {
                i iVar3 = itDescendingIterator.next().f1658d;
                if (!(iVar3 instanceof j) && !(iVar3 instanceof androidx.navigation.b)) {
                    iVar2 = iVar3;
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        Iterator<e> itDescendingIterator2 = this.f1640h.descendingIterator();
        while (itDescendingIterator2.hasNext()) {
            e next = itDescendingIterator2.next();
            androidx.lifecycle.d.c cVar3 = next.f1664j;
            i iVar4 = next.f1658d;
            if (iVar != null && iVar4.f1705f == iVar.f1705f) {
                if (cVar3 != cVar2) {
                    map.put(next, cVar2);
                }
                iVar = iVar.f1704e;
            } else if (iVar2 == null || iVar4.f1705f != iVar2.f1705f) {
                next.f1664j = androidx.lifecycle.d.c.CREATED;
                next.b();
            } else {
                if (cVar3 == cVar2) {
                    next.f1664j = cVar;
                    next.b();
                } else if (cVar3 != cVar) {
                    map.put(next, cVar);
                }
                iVar2 = iVar2.f1704e;
            }
        }
        for (e eVar : this.f1640h) {
            androidx.lifecycle.d.c cVar4 = (androidx.lifecycle.d.c) map.get(eVar);
            if (cVar4 != null) {
                eVar.f1664j = cVar4;
                eVar.b();
            } else {
                eVar.b();
            }
        }
        e eVarPeekLast = this.f1640h.peekLast();
        Iterator<b> it = this.f1644l.iterator();
        while (it.hasNext()) {
            it.next().a(this, eVarPeekLast.f1658d, eVarPeekLast.f1659e);
        }
        return true;
    }

    public i b(int i3) {
        j jVar = this.f1636d;
        if (jVar == null) {
            return null;
        }
        if (jVar.f1705f == i3) {
            return jVar;
        }
        i iVar = this.f1640h.isEmpty() ? this.f1636d : this.f1640h.getLast().f1658d;
        return (iVar instanceof j ? (j) iVar : iVar.f1704e).g(i3, true);
    }

    public i c() {
        e last = this.f1640h.isEmpty() ? null : this.f1640h.getLast();
        if (last != null) {
            return last.f1658d;
        }
        return null;
    }

    public final void d(i iVar, Bundle bundle, n nVar, q.a aVar) {
        int i3;
        boolean z3 = false;
        boolean zF = (nVar == null || (i3 = nVar.f1727b) == -1) ? false : f(i3, nVar.f1728c);
        q qVarC = this.f1643k.c(iVar.f1703d);
        Bundle bundleA = iVar.a(bundle);
        i iVarB = qVarC.b(iVar, bundleA, nVar, null);
        if (iVarB != null) {
            if (!(iVarB instanceof androidx.navigation.b)) {
                while (!this.f1640h.isEmpty() && (this.f1640h.peekLast().f1658d instanceof androidx.navigation.b) && f(this.f1640h.peekLast().f1658d.f1705f, true)) {
                }
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            if (iVar instanceof j) {
                i iVar2 = iVarB;
                while (true) {
                    j jVar = iVar2.f1704e;
                    if (jVar != null) {
                        arrayDeque.addFirst(new e(this.f1633a, jVar, bundleA, this.f1641i, this.f1642j));
                        if (!this.f1640h.isEmpty() && this.f1640h.getLast().f1658d == jVar) {
                            f(jVar.f1705f, true);
                        }
                    }
                    if (jVar == null || jVar == iVar) {
                        break;
                    } else {
                        iVar2 = jVar;
                    }
                }
            }
            i iVar3 = arrayDeque.isEmpty() ? iVarB : ((e) arrayDeque.getFirst()).f1658d;
            while (iVar3 != null && b(iVar3.f1705f) == null) {
                iVar3 = iVar3.f1704e;
                if (iVar3 != null) {
                    arrayDeque.addFirst(new e(this.f1633a, iVar3, bundleA, this.f1641i, this.f1642j));
                }
            }
            i iVar4 = arrayDeque.isEmpty() ? iVarB : ((e) arrayDeque.getLast()).f1658d;
            while (!this.f1640h.isEmpty() && (this.f1640h.getLast().f1658d instanceof j) && ((j) this.f1640h.getLast().f1658d).g(iVar4.f1705f, false) == null && f(this.f1640h.getLast().f1658d.f1705f, true)) {
            }
            this.f1640h.addAll(arrayDeque);
            if (this.f1640h.isEmpty() || this.f1640h.getFirst().f1658d != this.f1636d) {
                this.f1640h.addFirst(new e(this.f1633a, this.f1636d, bundleA, this.f1641i, this.f1642j));
            }
            this.f1640h.add(new e(this.f1633a, iVarB, iVarB.a(bundleA), this.f1641i, this.f1642j));
        } else if (nVar != null && nVar.f1726a) {
            e eVarPeekLast = this.f1640h.peekLast();
            if (eVarPeekLast != null) {
                eVarPeekLast.f1659e = bundleA;
            }
            z3 = true;
        }
        h();
        if (zF || iVarB != null || z3) {
            a();
        }
    }

    public boolean e() {
        return !this.f1640h.isEmpty() && f(c().f1705f, true) && a();
    }

    public boolean f(int i3, boolean z3) {
        boolean z4;
        if (this.f1640h.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<e> itDescendingIterator = this.f1640h.descendingIterator();
        while (true) {
            if (!itDescendingIterator.hasNext()) {
                z4 = false;
                break;
            }
            i iVar = itDescendingIterator.next().f1658d;
            q qVarC = this.f1643k.c(iVar.f1703d);
            if (z3 || iVar.f1705f != i3) {
                arrayList.add(qVarC);
            }
            if (iVar.f1705f == i3) {
                z4 = true;
                break;
            }
        }
        if (!z4) {
            Log.i("NavController", "Ignoring popBackStack to destination " + i.b(this.f1633a, i3) + " as it was not found on the current back stack");
            return false;
        }
        Iterator it = arrayList.iterator();
        boolean z5 = false;
        while (it.hasNext() && ((q) it.next()).e()) {
            e eVarRemoveLast = this.f1640h.removeLast();
            if (eVarRemoveLast.f1660f.f1612b.compareTo(androidx.lifecycle.d.c.CREATED) >= 0) {
                eVarRemoveLast.f1664j = androidx.lifecycle.d.c.DESTROYED;
                eVarRemoveLast.b();
            }
            g gVar = this.f1642j;
            if (gVar != null) {
                androidx.lifecycle.s sVarRemove = gVar.f1689b.remove(eVarRemoveLast.f1662h);
                if (sVarRemove != null) {
                    sVarRemove.a();
                }
            }
            z5 = true;
        }
        h();
        return z5;
    }

    /* JADX WARN: Code duplicated, block: B:156:0x0314  */
    /* JADX WARN: Code duplicated, block: B:159:0x0318  */
    public void g(int i3, Bundle bundle) {
        boolean z3;
        Activity activity;
        boolean z4;
        i.a aVarC;
        String strB;
        j jVar;
        i iVarF;
        j jVar2;
        ArrayList<String> stringArrayList;
        if (this.f1635c == null) {
            this.f1635c = new m(this.f1633a, this.f1643k);
        }
        j jVarC = this.f1635c.c(i3);
        j jVar3 = this.f1636d;
        if (jVar3 != null) {
            f(jVar3.f1705f, true);
        }
        this.f1636d = jVarC;
        Bundle bundle2 = this.f1637e;
        if (bundle2 != null && (stringArrayList = bundle2.getStringArrayList("android-support-nav:controller:navigatorState:names")) != null) {
            for (String str : stringArrayList) {
                q qVarC = this.f1643k.c(str);
                Bundle bundle3 = this.f1637e.getBundle(str);
                if (bundle3 != null) {
                    qVarC.c(bundle3);
                }
            }
        }
        Parcelable[] parcelableArr = this.f1638f;
        if (parcelableArr != null) {
            for (Parcelable parcelable : parcelableArr) {
                f fVar = (f) parcelable;
                i iVarB = b(fVar.f1668e);
                if (iVarB == null) {
                    StringBuilder sbA = androidx.activity.result.d.a("Restoring the Navigation back stack failed: destination ", i.b(this.f1633a, fVar.f1668e), " cannot be found from the current destination ");
                    sbA.append(c());
                    throw new IllegalStateException(sbA.toString());
                }
                Bundle bundle4 = fVar.f1669f;
                if (bundle4 != null) {
                    bundle4.setClassLoader(this.f1633a.getClassLoader());
                }
                this.f1640h.add(new e(this.f1633a, iVarB, bundle4, this.f1641i, this.f1642j, fVar.f1667d, fVar.f1670g));
            }
            h();
            this.f1638f = null;
        }
        if (this.f1636d == null || !this.f1640h.isEmpty()) {
            a();
            return;
        }
        if (!this.f1639g && (activity = this.f1634b) != null) {
            Intent intent = activity.getIntent();
            if (intent != null) {
                Bundle extras = intent.getExtras();
                int[] intArray = extras != null ? extras.getIntArray("android-support-nav:controller:deepLinkIds") : null;
                Bundle bundle5 = new Bundle();
                Bundle bundle6 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
                if (bundle6 != null) {
                    bundle5.putAll(bundle6);
                }
                if ((intArray == null || intArray.length == 0) && intent.getData() != null && (aVarC = this.f1636d.c(new i0(intent))) != null) {
                    i iVar = aVarC.f1711d;
                    Objects.requireNonNull(iVar);
                    ArrayDeque arrayDeque = new ArrayDeque();
                    i iVar2 = iVar;
                    while (true) {
                        j jVar4 = iVar2.f1704e;
                        if (jVar4 == null || jVar4.f1717m != iVar2.f1705f) {
                            arrayDeque.addFirst(iVar2);
                        }
                        if (jVar4 == null) {
                            break;
                        } else {
                            iVar2 = jVar4;
                        }
                    }
                    intArray = new int[arrayDeque.size()];
                    Iterator it = arrayDeque.iterator();
                    int i4 = 0;
                    while (it.hasNext()) {
                        intArray[i4] = ((i) it.next()).f1705f;
                        i4++;
                    }
                    bundle5.putAll(iVar.a(aVarC.f1712e));
                }
                if (intArray == null || intArray.length == 0) {
                    z4 = false;
                } else {
                    j jVar5 = this.f1636d;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= intArray.length) {
                            strB = null;
                            break;
                        }
                        int i6 = intArray[i5];
                        if (i5 == 0) {
                            iVarF = this.f1636d;
                            if (iVarF.f1705f != i6) {
                                iVarF = null;
                            }
                        } else {
                            iVarF = jVar5.f(i6);
                        }
                        if (iVarF == null) {
                            strB = i.b(this.f1633a, i6);
                            break;
                        }
                        if (i5 != intArray.length - 1) {
                            while (true) {
                                jVar2 = (j) iVarF;
                                if (!(jVar2.f(jVar2.f1717m) instanceof j)) {
                                    break;
                                } else {
                                    iVarF = jVar2.f(jVar2.f1717m);
                                }
                            }
                            jVar5 = jVar2;
                        }
                        i5++;
                    }
                    if (strB != null) {
                        Log.i("NavController", "Could not find destination " + strB + " in the navigation graph, ignoring the deep link from " + intent);
                        z4 = false;
                    } else {
                        bundle5.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                        int flags = intent.getFlags();
                        int i7 = 268435456 & flags;
                        if (i7 != 0 && (flags & 32768) == 0) {
                            intent.addFlags(32768);
                            Context context = this.f1633a;
                            ArrayList arrayList = new ArrayList();
                            ComponentName component = intent.getComponent();
                            if (component == null) {
                                component = intent.resolveActivity(context.getPackageManager());
                            }
                            if (component != null) {
                                int size = arrayList.size();
                                try {
                                    for (Intent intentB = y.e.b(context, component); intentB != null; intentB = y.e.b(context, intentB.getComponent())) {
                                        arrayList.add(size, intentB);
                                    }
                                } catch (PackageManager.NameNotFoundException e4) {
                                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                                    throw new IllegalArgumentException(e4);
                                }
                            }
                            arrayList.add(intent);
                            if (arrayList.isEmpty()) {
                                throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
                            }
                            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
                            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                            Object obj = z.a.f5284a;
                            context.startActivities(intentArr, null);
                            Activity activity2 = this.f1634b;
                            if (activity2 != null) {
                                activity2.finish();
                                this.f1634b.overridePendingTransition(0, 0);
                            }
                        } else if (i7 != 0) {
                            if (!this.f1640h.isEmpty()) {
                                f(this.f1636d.f1705f, true);
                            }
                            int i8 = 0;
                            while (i8 < intArray.length) {
                                int i9 = i8 + 1;
                                int i10 = intArray[i8];
                                i iVarB2 = b(i10);
                                if (iVarB2 == null) {
                                    StringBuilder sbA2 = androidx.activity.result.d.a("Deep Linking failed: destination ", i.b(this.f1633a, i10), " cannot be found from the current destination ");
                                    sbA2.append(c());
                                    throw new IllegalStateException(sbA2.toString());
                                }
                                d(iVarB2, bundle5, new n(false, -1, false, 0, 0, -1, -1), null);
                                i8 = i9;
                            }
                        } else {
                            j jVar6 = this.f1636d;
                            int i11 = 0;
                            while (i11 < intArray.length) {
                                int i12 = intArray[i11];
                                i iVarF2 = i11 == 0 ? this.f1636d : jVar6.f(i12);
                                if (iVarF2 == null) {
                                    throw new IllegalStateException("Deep Linking failed: destination " + i.b(this.f1633a, i12) + " cannot be found in graph " + jVar6);
                                }
                                if (i11 != intArray.length - 1) {
                                    while (true) {
                                        jVar = (j) iVarF2;
                                        if (!(jVar.f(jVar.f1717m) instanceof j)) {
                                            break;
                                        } else {
                                            iVarF2 = jVar.f(jVar.f1717m);
                                        }
                                    }
                                    jVar6 = jVar;
                                } else {
                                    d(iVarF2, iVarF2.a(bundle5), new n(false, this.f1636d.f1705f, true, 0, 0, -1, -1), null);
                                }
                                i11++;
                            }
                            this.f1639g = true;
                        }
                        z4 = true;
                    }
                }
            } else {
                z4 = false;
            }
            z3 = z4;
        }
        if (z3) {
            return;
        }
        d(this.f1636d, bundle, null, null);
    }

    public final void h() {
        androidx.activity.e eVar = this.f1646n;
        boolean z3 = false;
        if (this.f1647o) {
            Iterator<e> it = this.f1640h.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                if (!(it.next().f1658d instanceof j)) {
                    i3++;
                }
            }
            if (i3 > 1) {
                z3 = true;
            }
        }
        eVar.f112a = z3;
    }
}

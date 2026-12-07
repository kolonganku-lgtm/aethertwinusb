package androidx.fragment.app;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import xyz.aethersx2.android.FileHelper;
import xyz.aethersx2.android.MemoryCardInfo;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j0 implements b0.m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b0 f1219q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1220r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1221s;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(b0 b0Var) {
        x xVarK = b0Var.K();
        y<?> yVar = b0Var.f1256q;
        super(xVarK, yVar != null ? yVar.f1564e.getClassLoader() : null);
        this.f1221s = -1;
        this.f1219q = b0Var;
    }

    @Override // androidx.fragment.app.b0.m
    public boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (b0.N(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f1359g) {
            return true;
        }
        b0 b0Var = this.f1219q;
        if (b0Var.f1243d == null) {
            b0Var.f1243d = new ArrayList<>();
        }
        b0Var.f1243d.add(this);
        return true;
    }

    @Override // androidx.fragment.app.j0
    public int d() {
        return i(false);
    }

    @Override // androidx.fragment.app.j0
    public void e() {
        if (this.f1359g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f1360h = false;
        this.f1219q.D(this, false);
    }

    @Override // androidx.fragment.app.j0
    public void f(int i3, n nVar, String str, int i4) {
        Class<?> cls = nVar.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            StringBuilder sbA = android.support.v4.media.b.a("Fragment ");
            sbA.append(cls.getCanonicalName());
            sbA.append(" must be a public static class to be  properly recreated from instance state.");
            throw new IllegalStateException(sbA.toString());
        }
        if (str != null) {
            String str2 = nVar.A;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + nVar + ": was " + nVar.A + " now " + str);
            }
            nVar.A = str;
        }
        if (i3 != 0) {
            if (i3 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + nVar + " with tag " + str + " to container view with no id");
            }
            int i5 = nVar.f1425y;
            if (i5 != 0 && i5 != i3) {
                throw new IllegalStateException("Can't change container ID of fragment " + nVar + ": was " + nVar.f1425y + " now " + i3);
            }
            nVar.f1425y = i3;
            nVar.f1426z = i3;
        }
        b(new j0.a(i4, nVar));
        nVar.f1421u = this.f1219q;
    }

    public void h(int i3) {
        if (this.f1359g) {
            if (b0.N(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i3);
            }
            int size = this.f1353a.size();
            for (int i4 = 0; i4 < size; i4++) {
                j0.a aVar = this.f1353a.get(i4);
                n nVar = aVar.f1370b;
                if (nVar != null) {
                    nVar.f1420t += i3;
                    if (b0.N(2)) {
                        StringBuilder sbA = android.support.v4.media.b.a("Bump nesting of ");
                        sbA.append(aVar.f1370b);
                        sbA.append(" to ");
                        sbA.append(aVar.f1370b.f1420t);
                        Log.v("FragmentManager", sbA.toString());
                    }
                }
            }
        }
    }

    public int i(boolean z3) {
        if (this.f1220r) {
            throw new IllegalStateException("commit already called");
        }
        if (b0.N(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new w0("FragmentManager"));
            j("  ", printWriter, true);
            printWriter.close();
        }
        this.f1220r = true;
        if (this.f1359g) {
            this.f1221s = this.f1219q.f1248i.getAndIncrement();
        } else {
            this.f1221s = -1;
        }
        this.f1219q.A(this, z3);
        return this.f1221s;
    }

    public void j(String str, PrintWriter printWriter, boolean z3) {
        String string;
        if (z3) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f1361i);
            printWriter.print(" mIndex=");
            printWriter.print(this.f1221s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f1220r);
            if (this.f1358f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f1358f));
            }
            if (this.f1354b != 0 || this.f1355c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1354b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1355c));
            }
            if (this.f1356d != 0 || this.f1357e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1356d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1357e));
            }
            if (this.f1362j != 0 || this.f1363k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1362j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f1363k);
            }
            if (this.f1364l != 0 || this.f1365m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1364l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f1365m);
            }
        }
        if (this.f1353a.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f1353a.size();
        for (int i3 = 0; i3 < size; i3++) {
            j0.a aVar = this.f1353a.get(i3);
            switch (aVar.f1369a) {
                case 0:
                    string = "NULL";
                    break;
                case 1:
                    string = "ADD";
                    break;
                case 2:
                    string = "REPLACE";
                    break;
                case 3:
                    string = "REMOVE";
                    break;
                case 4:
                    string = "HIDE";
                    break;
                case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                    string = "SHOW";
                    break;
                case 6:
                    string = "DETACH";
                    break;
                case 7:
                    string = "ATTACH";
                    break;
                case FileHelper.FILESYSTEM_FIND_FOLDERS /* 8 */:
                    string = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    string = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    string = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    StringBuilder sbA = android.support.v4.media.b.a("cmd=");
                    sbA.append(aVar.f1369a);
                    string = sbA.toString();
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i3);
            printWriter.print(": ");
            printWriter.print(string);
            printWriter.print(" ");
            printWriter.println(aVar.f1370b);
            if (z3) {
                if (aVar.f1371c != 0 || aVar.f1372d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f1371c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f1372d));
                }
                if (aVar.f1373e != 0 || aVar.f1374f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f1373e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f1374f));
                }
            }
        }
    }

    public void k() {
        int size = this.f1353a.size();
        for (int i3 = 0; i3 < size; i3++) {
            j0.a aVar = this.f1353a.get(i3);
            n nVar = aVar.f1370b;
            if (nVar != null) {
                nVar.o0(false);
                int i4 = this.f1358f;
                if (nVar.K != null || i4 != 0) {
                    nVar.i();
                    nVar.K.f1435h = i4;
                }
                ArrayList<String> arrayList = this.f1366n;
                ArrayList<String> arrayList2 = this.f1367o;
                nVar.i();
                n.b bVar = nVar.K;
                bVar.f1436i = arrayList;
                bVar.f1437j = arrayList2;
            }
            switch (aVar.f1369a) {
                case 1:
                    nVar.i0(aVar.f1371c, aVar.f1372d, aVar.f1373e, aVar.f1374f);
                    this.f1219q.c0(nVar, false);
                    this.f1219q.a(nVar);
                    break;
                case 2:
                default:
                    StringBuilder sbA = android.support.v4.media.b.a("Unknown cmd: ");
                    sbA.append(aVar.f1369a);
                    throw new IllegalArgumentException(sbA.toString());
                case 3:
                    nVar.i0(aVar.f1371c, aVar.f1372d, aVar.f1373e, aVar.f1374f);
                    this.f1219q.X(nVar);
                    break;
                case 4:
                    nVar.i0(aVar.f1371c, aVar.f1372d, aVar.f1373e, aVar.f1374f);
                    this.f1219q.M(nVar);
                    break;
                case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                    nVar.i0(aVar.f1371c, aVar.f1372d, aVar.f1373e, aVar.f1374f);
                    this.f1219q.c0(nVar, false);
                    this.f1219q.g0(nVar);
                    break;
                case 6:
                    nVar.i0(aVar.f1371c, aVar.f1372d, aVar.f1373e, aVar.f1374f);
                    this.f1219q.j(nVar);
                    break;
                case 7:
                    nVar.i0(aVar.f1371c, aVar.f1372d, aVar.f1373e, aVar.f1374f);
                    this.f1219q.c0(nVar, false);
                    this.f1219q.c(nVar);
                    break;
                case FileHelper.FILESYSTEM_FIND_FOLDERS /* 8 */:
                    this.f1219q.e0(nVar);
                    break;
                case 9:
                    this.f1219q.e0(null);
                    break;
                case 10:
                    this.f1219q.d0(nVar, aVar.f1376h);
                    break;
            }
        }
    }

    public void l(boolean z3) {
        for (int size = this.f1353a.size() - 1; size >= 0; size--) {
            j0.a aVar = this.f1353a.get(size);
            n nVar = aVar.f1370b;
            if (nVar != null) {
                nVar.o0(true);
                int i3 = this.f1358f;
                int i4 = 8194;
                if (i3 != 4097) {
                    i4 = i3 != 4099 ? i3 != 8194 ? 0 : 4097 : 4099;
                }
                if (nVar.K != null || i4 != 0) {
                    nVar.i();
                    nVar.K.f1435h = i4;
                }
                ArrayList<String> arrayList = this.f1367o;
                ArrayList<String> arrayList2 = this.f1366n;
                nVar.i();
                n.b bVar = nVar.K;
                bVar.f1436i = arrayList;
                bVar.f1437j = arrayList2;
            }
            switch (aVar.f1369a) {
                case 1:
                    nVar.i0(aVar.f1371c, aVar.f1372d, aVar.f1373e, aVar.f1374f);
                    this.f1219q.c0(nVar, true);
                    this.f1219q.X(nVar);
                    break;
                case 2:
                default:
                    StringBuilder sbA = android.support.v4.media.b.a("Unknown cmd: ");
                    sbA.append(aVar.f1369a);
                    throw new IllegalArgumentException(sbA.toString());
                case 3:
                    nVar.i0(aVar.f1371c, aVar.f1372d, aVar.f1373e, aVar.f1374f);
                    this.f1219q.a(nVar);
                    break;
                case 4:
                    nVar.i0(aVar.f1371c, aVar.f1372d, aVar.f1373e, aVar.f1374f);
                    this.f1219q.g0(nVar);
                    break;
                case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                    nVar.i0(aVar.f1371c, aVar.f1372d, aVar.f1373e, aVar.f1374f);
                    this.f1219q.c0(nVar, true);
                    this.f1219q.M(nVar);
                    break;
                case 6:
                    nVar.i0(aVar.f1371c, aVar.f1372d, aVar.f1373e, aVar.f1374f);
                    this.f1219q.c(nVar);
                    break;
                case 7:
                    nVar.i0(aVar.f1371c, aVar.f1372d, aVar.f1373e, aVar.f1374f);
                    this.f1219q.c0(nVar, true);
                    this.f1219q.j(nVar);
                    break;
                case FileHelper.FILESYSTEM_FIND_FOLDERS /* 8 */:
                    this.f1219q.e0(null);
                    break;
                case 9:
                    this.f1219q.e0(nVar);
                    break;
                case 10:
                    this.f1219q.d0(nVar, aVar.f1375g);
                    break;
            }
        }
    }

    public boolean m(int i3) {
        int size = this.f1353a.size();
        for (int i4 = 0; i4 < size; i4++) {
            n nVar = this.f1353a.get(i4).f1370b;
            int i5 = nVar != null ? nVar.f1426z : 0;
            if (i5 != 0 && i5 == i3) {
                return true;
            }
        }
        return false;
    }

    public boolean n(ArrayList<a> arrayList, int i3, int i4) {
        if (i4 == i3) {
            return false;
        }
        int size = this.f1353a.size();
        int i5 = -1;
        for (int i6 = 0; i6 < size; i6++) {
            n nVar = this.f1353a.get(i6).f1370b;
            int i7 = nVar != null ? nVar.f1426z : 0;
            if (i7 != 0 && i7 != i5) {
                for (int i8 = i3; i8 < i4; i8++) {
                    a aVar = arrayList.get(i8);
                    int size2 = aVar.f1353a.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        n nVar2 = aVar.f1353a.get(i9).f1370b;
                        if ((nVar2 != null ? nVar2.f1426z : 0) == i7) {
                            return true;
                        }
                    }
                }
                i5 = i7;
            }
        }
        return false;
    }

    public j0 o(n nVar) {
        b0 b0Var = nVar.f1421u;
        if (b0Var == null || b0Var == this.f1219q) {
            b(new j0.a(3, nVar));
            return this;
        }
        StringBuilder sbA = android.support.v4.media.b.a("Cannot remove Fragment attached to a different FragmentManager. Fragment ");
        sbA.append(nVar.toString());
        sbA.append(" is already attached to a FragmentManager.");
        throw new IllegalStateException(sbA.toString());
    }

    public j0 p(n nVar, androidx.lifecycle.d.c cVar) {
        if (nVar.f1421u != this.f1219q) {
            StringBuilder sbA = android.support.v4.media.b.a("Cannot setMaxLifecycle for Fragment not attached to FragmentManager ");
            sbA.append(this.f1219q);
            throw new IllegalArgumentException(sbA.toString());
        }
        if (cVar == androidx.lifecycle.d.c.INITIALIZED && nVar.f1404d > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + cVar + " after the Fragment has been created");
        }
        if (cVar != androidx.lifecycle.d.c.DESTROYED) {
            b(new j0.a(10, nVar, cVar));
            return this;
        }
        throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + cVar + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
    }

    public j0 q(n nVar) {
        b0 b0Var = nVar.f1421u;
        if (b0Var == null || b0Var == this.f1219q) {
            b(new j0.a(8, nVar));
            return this;
        }
        StringBuilder sbA = android.support.v4.media.b.a("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment ");
        sbA.append(nVar.toString());
        sbA.append(" is already attached to a FragmentManager.");
        throw new IllegalStateException(sbA.toString());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f1221s >= 0) {
            sb.append(" #");
            sb.append(this.f1221s);
        }
        if (this.f1361i != null) {
            sb.append(" ");
            sb.append(this.f1361i);
        }
        sb.append("}");
        return sb.toString();
    }
}

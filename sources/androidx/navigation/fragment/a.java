package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.b0;
import androidx.fragment.app.b0.n;
import androidx.fragment.app.q0;
import androidx.navigation.i;
import androidx.navigation.n;
import androidx.navigation.q;
import i0.o;
import i0.r;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@q.b("fragment")
public class a extends q<C0016a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f1678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayDeque<Integer> f1680d = new ArrayDeque<>();

    /* JADX INFO: renamed from: androidx.navigation.fragment.a$a, reason: collision with other inner class name */
    public static class C0016a extends i {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f1681l;

        public C0016a(q<? extends C0016a> qVar) {
            super(qVar);
        }

        @Override // androidx.navigation.i
        public void d(Context context, AttributeSet attributeSet) {
            super.d(context, attributeSet);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, c.f1686b);
            String string = typedArrayObtainAttributes.getString(0);
            if (string != null) {
                this.f1681l = string;
            }
            typedArrayObtainAttributes.recycle();
        }

        @Override // androidx.navigation.i
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            sb.append(" class=");
            String str = this.f1681l;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            return sb.toString();
        }
    }

    public static final class b implements q.a {
    }

    public a(Context context, b0 b0Var, int i3) {
        this.f1677a = context;
        this.f1678b = b0Var;
        this.f1679c = i3;
    }

    @Override // androidx.navigation.q
    public i a() {
        return new C0016a(this);
    }

    @Override // androidx.navigation.q
    public i b(i iVar, Bundle bundle, n nVar, q.a aVar) {
        C0016a c0016a = (C0016a) iVar;
        if (this.f1678b.R()) {
            Log.i("FragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
        } else {
            String str = c0016a.f1681l;
            if (str == null) {
                throw new IllegalStateException("Fragment class was not set");
            }
            boolean z3 = false;
            if (str.charAt(0) == '.') {
                str = this.f1677a.getPackageName() + str;
            }
            androidx.fragment.app.n nVarA = this.f1678b.K().a(this.f1677a.getClassLoader(), str);
            nVarA.k0(bundle);
            androidx.fragment.app.a aVar2 = new androidx.fragment.app.a(this.f1678b);
            int i3 = nVar != null ? nVar.f1729d : -1;
            int i4 = nVar != null ? nVar.f1730e : -1;
            int i5 = nVar != null ? nVar.f1731f : -1;
            int i6 = nVar != null ? nVar.f1732g : -1;
            if (i3 != -1 || i4 != -1 || i5 != -1 || i6 != -1) {
                if (i3 == -1) {
                    i3 = 0;
                }
                if (i4 == -1) {
                    i4 = 0;
                }
                if (i5 == -1) {
                    i5 = 0;
                }
                if (i6 == -1) {
                    i6 = 0;
                }
                aVar2.f1354b = i3;
                aVar2.f1355c = i4;
                aVar2.f1356d = i5;
                aVar2.f1357e = i6;
            }
            aVar2.g(this.f1679c, nVarA);
            aVar2.q(nVarA);
            int i7 = c0016a.f1705f;
            boolean zIsEmpty = this.f1680d.isEmpty();
            boolean z4 = nVar != null && !zIsEmpty && nVar.f1726a && this.f1680d.peekLast().intValue() == i7;
            if (zIsEmpty) {
                z3 = true;
            } else if (!z4) {
                aVar2.c(f(this.f1680d.size() + 1, i7));
                z3 = true;
            } else if (this.f1680d.size() > 1) {
                b0 b0Var = this.f1678b;
                b0Var.A(b0Var.new n(f(this.f1680d.size(), this.f1680d.peekLast().intValue()), -1, 1), false);
                aVar2.c(f(this.f1680d.size(), i7));
            }
            if (aVar instanceof b) {
                Objects.requireNonNull((b) aVar);
                for (Map.Entry entry : Collections.unmodifiableMap(null).entrySet()) {
                    View view = (View) entry.getKey();
                    String str2 = (String) entry.getValue();
                    int[] iArr = q0.f1481a;
                    WeakHashMap<View, r> weakHashMap = o.f4062a;
                    String transitionName = view.getTransitionName();
                    if (transitionName == null) {
                        throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
                    }
                    if (aVar2.f1366n == null) {
                        aVar2.f1366n = new ArrayList<>();
                        aVar2.f1367o = new ArrayList<>();
                    } else {
                        if (aVar2.f1367o.contains(str2)) {
                            throw new IllegalArgumentException(b0.c.a("A shared element with the target name '", str2, "' has already been added to the transaction."));
                        }
                        if (aVar2.f1366n.contains(transitionName)) {
                            throw new IllegalArgumentException(b0.c.a("A shared element with the source name '", transitionName, "' has already been added to the transaction."));
                        }
                    }
                    aVar2.f1366n.add(transitionName);
                    aVar2.f1367o.add(str2);
                }
            }
            aVar2.f1368p = true;
            aVar2.d();
            if (z3) {
                this.f1680d.add(Integer.valueOf(i7));
                return c0016a;
            }
        }
        return null;
    }

    @Override // androidx.navigation.q
    public void c(Bundle bundle) {
        int[] intArray = bundle.getIntArray("androidx-nav-fragment:navigator:backStackIds");
        if (intArray != null) {
            this.f1680d.clear();
            for (int i3 : intArray) {
                this.f1680d.add(Integer.valueOf(i3));
            }
        }
    }

    @Override // androidx.navigation.q
    public Bundle d() {
        Bundle bundle = new Bundle();
        int[] iArr = new int[this.f1680d.size()];
        Iterator<Integer> it = this.f1680d.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            iArr[i3] = it.next().intValue();
            i3++;
        }
        bundle.putIntArray("androidx-nav-fragment:navigator:backStackIds", iArr);
        return bundle;
    }

    @Override // androidx.navigation.q
    public boolean e() {
        if (this.f1680d.isEmpty()) {
            return false;
        }
        if (this.f1678b.R()) {
            Log.i("FragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return false;
        }
        b0 b0Var = this.f1678b;
        b0Var.A(b0Var.new n(f(this.f1680d.size(), this.f1680d.peekLast().intValue()), -1, 1), false);
        this.f1680d.removeLast();
        return true;
    }

    public final String f(int i3, int i4) {
        return i3 + "-" + i4;
    }
}

package androidx.preference;

import android.R;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import i0.o;
import i0.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import x0.h;
import x0.i;

/* JADX INFO: loaded from: classes.dex */
public class c extends RecyclerView.e<h> implements Preference.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PreferenceGroup f1825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<Preference> f1826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<Preference> f1827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<b> f1828f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f1830h = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Handler f1829g = new Handler();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.r();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1833b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f1834c;

        public b(Preference preference) {
            this.f1834c = preference.getClass().getName();
            this.f1832a = preference.I;
            this.f1833b = preference.J;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f1832a == bVar.f1832a && this.f1833b == bVar.f1833b && TextUtils.equals(this.f1834c, bVar.f1834c);
        }

        public int hashCode() {
            return this.f1834c.hashCode() + ((((527 + this.f1832a) * 31) + this.f1833b) * 31);
        }
    }

    public c(PreferenceGroup preferenceGroup) {
        this.f1825c = preferenceGroup;
        this.f1825c.K = this;
        this.f1826d = new ArrayList();
        this.f1827e = new ArrayList();
        this.f1828f = new ArrayList();
        PreferenceGroup preferenceGroup2 = this.f1825c;
        if (preferenceGroup2 instanceof PreferenceScreen) {
            m(((PreferenceScreen) preferenceGroup2).Z);
        } else {
            m(true);
        }
        r();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public int c() {
        return this.f1827e.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public long d(int i3) {
        if (this.f1957b) {
            return p(i3).d();
        }
        return -1L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public int e(int i3) {
        b bVar = new b(p(i3));
        int iIndexOf = this.f1828f.indexOf(bVar);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        int size = this.f1828f.size();
        this.f1828f.add(bVar);
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public void g(RecyclerView.b0 b0Var, int i3) {
        p(i3).t((h) b0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public RecyclerView.b0 h(ViewGroup viewGroup, int i3) {
        b bVar = this.f1828f.get(i3);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        TypedArray typedArrayObtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes((AttributeSet) null, i.f4953a);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        if (drawable == null) {
            drawable = f.a.a(viewGroup.getContext(), R.drawable.list_selector_background);
        }
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = layoutInflaterFrom.inflate(bVar.f1832a, viewGroup, false);
        if (viewInflate.getBackground() == null) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            viewInflate.setBackground(drawable);
        }
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.widget_frame);
        if (viewGroup2 != null) {
            int i4 = bVar.f1833b;
            if (i4 != 0) {
                layoutInflaterFrom.inflate(i4, viewGroup2);
            } else {
                viewGroup2.setVisibility(8);
            }
        }
        return new h(viewInflate);
    }

    public final List<Preference> n(PreferenceGroup preferenceGroup) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iU = preferenceGroup.U();
        int i3 = 0;
        for (int i4 = 0; i4 < iU; i4++) {
            Preference preferenceT = preferenceGroup.T(i4);
            if (preferenceT.A) {
                if (!q(preferenceGroup) || i3 < preferenceGroup.X) {
                    arrayList.add(preferenceT);
                } else {
                    arrayList2.add(preferenceT);
                }
                if (preferenceT instanceof PreferenceGroup) {
                    PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceT;
                    if (!(!(preferenceGroup2 instanceof PreferenceScreen))) {
                        continue;
                    } else {
                        if (q(preferenceGroup) && q(preferenceGroup2)) {
                            throw new IllegalStateException("Nesting an expandable group inside of another expandable group is not supported!");
                        }
                        for (Preference preference : (ArrayList) n(preferenceGroup2)) {
                            if (!q(preferenceGroup) || i3 < preferenceGroup.X) {
                                arrayList.add(preference);
                            } else {
                                arrayList2.add(preference);
                            }
                            i3++;
                        }
                    }
                } else {
                    i3++;
                }
            }
        }
        if (q(preferenceGroup) && i3 > preferenceGroup.X) {
            x0.b bVar = new x0.b(preferenceGroup.f1768d, arrayList2, preferenceGroup.f1770f);
            bVar.f1773i = new d(this, preferenceGroup);
            arrayList.add(bVar);
        }
        return arrayList;
    }

    public final void o(List<Preference> list, PreferenceGroup preferenceGroup) {
        synchronized (preferenceGroup) {
            Collections.sort(preferenceGroup.T);
        }
        int iU = preferenceGroup.U();
        for (int i3 = 0; i3 < iU; i3++) {
            Preference preferenceT = preferenceGroup.T(i3);
            list.add(preferenceT);
            b bVar = new b(preferenceT);
            if (!this.f1828f.contains(bVar)) {
                this.f1828f.add(bVar);
            }
            if (preferenceT instanceof PreferenceGroup) {
                PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceT;
                if (!(preferenceGroup2 instanceof PreferenceScreen)) {
                    o(list, preferenceGroup2);
                }
            }
            preferenceT.K = this;
        }
    }

    public Preference p(int i3) {
        if (i3 < 0 || i3 >= c()) {
            return null;
        }
        return this.f1827e.get(i3);
    }

    public final boolean q(PreferenceGroup preferenceGroup) {
        return preferenceGroup.X != Integer.MAX_VALUE;
    }

    public void r() {
        Iterator<Preference> it = this.f1826d.iterator();
        while (it.hasNext()) {
            it.next().K = null;
        }
        ArrayList arrayList = new ArrayList(this.f1826d.size());
        this.f1826d = arrayList;
        o(arrayList, this.f1825c);
        this.f1827e = n(this.f1825c);
        PreferenceManager preferenceManager = this.f1825c.f1769e;
        if (preferenceManager != null) {
            preferenceManager.getPreferenceComparisonCallback();
        }
        this.f1956a.b();
        Iterator<Preference> it2 = this.f1826d.iterator();
        while (it2.hasNext()) {
            Objects.requireNonNull(it2.next());
        }
    }
}

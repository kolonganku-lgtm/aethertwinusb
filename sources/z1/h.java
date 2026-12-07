package z1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.z;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.material.internal.NavigationMenuView;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class h implements androidx.appcompat.view.menu.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public NavigationMenuView f5362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LinearLayout f5363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.appcompat.view.menu.e f5364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f5366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LayoutInflater f5367i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5368j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5369k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f5370l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ColorStateList f5371m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f5372n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5373o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5374p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5375q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5376r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5378t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5379u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5380v;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5377s = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f5381w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final View.OnClickListener f5382x = new a();

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z3 = true;
            h.this.i(true);
            androidx.appcompat.view.menu.g itemData = ((NavigationMenuItemView) view).getItemData();
            h hVar = h.this;
            boolean zR = hVar.f5364f.r(itemData, hVar, 0);
            if (itemData != null && itemData.isCheckable() && zR) {
                h.this.f5366h.o(itemData);
            } else {
                z3 = false;
            }
            h.this.i(false);
            if (z3) {
                h.this.k(false);
            }
        }
    }

    public static class b extends l {
        public b(View view) {
            super(view);
        }
    }

    public class c extends RecyclerView.e<l> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList<e> f5384c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public androidx.appcompat.view.menu.g f5385d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f5386e;

        public c() {
            n();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public int c() {
            return this.f5384c.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public long d(int i3) {
            return i3;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public int e(int i3) {
            e eVar = this.f5384c.get(i3);
            if (eVar instanceof f) {
                return 2;
            }
            if (eVar instanceof d) {
                return 3;
            }
            if (eVar instanceof g) {
                return ((g) eVar).f5390a.hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public void g(RecyclerView.b0 b0Var, int i3) {
            l lVar = (l) b0Var;
            int iE = e(i3);
            if (iE != 0) {
                if (iE == 1) {
                    ((TextView) lVar.f1937d).setText(((g) this.f5384c.get(i3)).f5390a.f316e);
                    return;
                } else {
                    if (iE != 2) {
                        return;
                    }
                    f fVar = (f) this.f5384c.get(i3);
                    lVar.f1937d.setPadding(0, fVar.f5388a, 0, fVar.f5389b);
                    return;
                }
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar.f1937d;
            navigationMenuItemView.setIconTintList(h.this.f5371m);
            h hVar = h.this;
            if (hVar.f5369k) {
                navigationMenuItemView.setTextAppearance(hVar.f5368j);
            }
            ColorStateList colorStateList = h.this.f5370l;
            if (colorStateList != null) {
                navigationMenuItemView.setTextColor(colorStateList);
            }
            Drawable drawable = h.this.f5372n;
            Drawable drawableNewDrawable = drawable != null ? drawable.getConstantState().newDrawable() : null;
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            navigationMenuItemView.setBackground(drawableNewDrawable);
            g gVar = (g) this.f5384c.get(i3);
            navigationMenuItemView.setNeedsEmptyIcon(gVar.f5391b);
            navigationMenuItemView.setHorizontalPadding(h.this.f5373o);
            navigationMenuItemView.setIconPadding(h.this.f5374p);
            h hVar2 = h.this;
            if (hVar2.f5376r) {
                navigationMenuItemView.setIconSize(hVar2.f5375q);
            }
            navigationMenuItemView.setMaxLines(h.this.f5378t);
            navigationMenuItemView.d(gVar.f5390a, 0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public RecyclerView.b0 h(ViewGroup viewGroup, int i3) {
            RecyclerView.b0 iVar;
            if (i3 == 0) {
                h hVar = h.this;
                iVar = new i(hVar.f5367i, viewGroup, hVar.f5382x);
            } else if (i3 == 1) {
                iVar = new k(h.this.f5367i, viewGroup);
            } else {
                if (i3 != 2) {
                    if (i3 != 3) {
                        return null;
                    }
                    return new b(h.this.f5363e);
                }
                iVar = new j(h.this.f5367i, viewGroup);
            }
            return iVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public void l(RecyclerView.b0 b0Var) {
            l lVar = (l) b0Var;
            if (lVar instanceof i) {
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar.f1937d;
                FrameLayout frameLayout = navigationMenuItemView.C;
                if (frameLayout != null) {
                    frameLayout.removeAllViews();
                }
                navigationMenuItemView.B.setCompoundDrawables(null, null, null, null);
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void n() {
            if (this.f5386e) {
                return;
            }
            this.f5386e = true;
            this.f5384c.clear();
            this.f5384c.add(new d());
            int i3 = -1;
            int size = h.this.f5364f.l().size();
            boolean z3 = false;
            int i4 = 0;
            boolean z4 = false;
            int size2 = 0;
            while (i4 < size) {
                androidx.appcompat.view.menu.g gVar = h.this.f5364f.l().get(i4);
                if (gVar.isChecked()) {
                    o(gVar);
                }
                if (gVar.isCheckable()) {
                    gVar.k(z3);
                }
                if (gVar.hasSubMenu()) {
                    androidx.appcompat.view.menu.l lVar = gVar.f326o;
                    if (lVar.hasVisibleItems()) {
                        if (i4 != 0) {
                            this.f5384c.add(new f(h.this.f5380v, z3 ? 1 : 0));
                        }
                        this.f5384c.add(new g(gVar));
                        int size3 = lVar.size();
                        int i5 = z3 ? 1 : 0;
                        int i6 = i5;
                        while (i5 < size3) {
                            androidx.appcompat.view.menu.g gVar2 = (androidx.appcompat.view.menu.g) lVar.getItem(i5);
                            if (gVar2.isVisible()) {
                                if (i6 == 0 && gVar2.getIcon() != null) {
                                    i6 = 1;
                                }
                                if (gVar2.isCheckable()) {
                                    gVar2.k(z3);
                                }
                                if (gVar.isChecked()) {
                                    o(gVar);
                                }
                                this.f5384c.add(new g(gVar2));
                            }
                            i5++;
                            z3 = false;
                        }
                        if (i6 != 0) {
                            int size4 = this.f5384c.size();
                            for (int size5 = this.f5384c.size(); size5 < size4; size5++) {
                                ((g) this.f5384c.get(size5)).f5391b = true;
                            }
                        }
                    }
                } else {
                    int i7 = gVar.f313b;
                    if (i7 != i3) {
                        size2 = this.f5384c.size();
                        z4 = gVar.getIcon() != null;
                        if (i4 != 0) {
                            size2++;
                            ArrayList<e> arrayList = this.f5384c;
                            int i8 = h.this.f5380v;
                            arrayList.add(new f(i8, i8));
                        }
                    } else if (!z4 && gVar.getIcon() != null) {
                        int size6 = this.f5384c.size();
                        for (int i9 = size2; i9 < size6; i9++) {
                            ((g) this.f5384c.get(i9)).f5391b = true;
                        }
                        z4 = true;
                    }
                    g gVar3 = new g(gVar);
                    gVar3.f5391b = z4;
                    this.f5384c.add(gVar3);
                    i3 = i7;
                }
                i4++;
                z3 = false;
            }
            this.f5386e = z3 ? 1 : 0;
        }

        public void o(androidx.appcompat.view.menu.g gVar) {
            if (this.f5385d == gVar || !gVar.isCheckable()) {
                return;
            }
            androidx.appcompat.view.menu.g gVar2 = this.f5385d;
            if (gVar2 != null) {
                gVar2.setChecked(false);
            }
            this.f5385d = gVar;
            gVar.setChecked(true);
        }
    }

    public static class d implements e {
    }

    public interface e {
    }

    public static class f implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5389b;

        public f(int i3, int i4) {
            this.f5388a = i3;
            this.f5389b = i4;
        }
    }

    public static class g implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.appcompat.view.menu.g f5390a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f5391b;

        public g(androidx.appcompat.view.menu.g gVar) {
            this.f5390a = gVar;
        }
    }

    /* JADX INFO: renamed from: z1.h$h, reason: collision with other inner class name */
    public class C0087h extends z {
        public C0087h(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // androidx.recyclerview.widget.z, i0.a
        public void d(View view, j0.b bVar) {
            int i3;
            int i4;
            super.d(view, bVar);
            c cVar = h.this.f5366h;
            if (h.this.f5363e.getChildCount() == 0) {
                i3 = 0;
                i4 = 0;
            } else {
                i3 = 1;
                i4 = 0;
            }
            while (i4 < h.this.f5366h.c()) {
                if (h.this.f5366h.e(i4) == 0) {
                    i3++;
                }
                i4++;
            }
            bVar.f4163a.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(i3, 0, false));
        }
    }

    public static class i extends l {
        /* JADX WARN: Illegal instructions before constructor call */
        public i(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            View viewInflate = layoutInflater.inflate(R.layout.design_navigation_item, viewGroup, false);
            super(viewInflate);
            viewInflate.setOnClickListener(onClickListener);
        }
    }

    public static class j extends l {
        public j(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R.layout.design_navigation_item_separator, viewGroup, false));
        }
    }

    public static class k extends l {
        public k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R.layout.design_navigation_item_subheader, viewGroup, false));
        }
    }

    public static abstract class l extends RecyclerView.b0 {
        public l(View view) {
            super(view);
        }
    }

    public void a(int i3) {
        this.f5373o = i3;
        k(false);
    }

    @Override // androidx.appcompat.view.menu.i
    public void b(androidx.appcompat.view.menu.e eVar, boolean z3) {
    }

    @Override // androidx.appcompat.view.menu.i
    public int c() {
        return this.f5365g;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean d(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
        return false;
    }

    public void e(int i3) {
        this.f5374p = i3;
        k(false);
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean g(androidx.appcompat.view.menu.l lVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean h() {
        return false;
    }

    public void i(boolean z3) {
        c cVar = this.f5366h;
        if (cVar != null) {
            cVar.f5386e = z3;
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public Parcelable j() {
        Bundle bundle = new Bundle();
        if (this.f5362d != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f5362d.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        c cVar = this.f5366h;
        if (cVar != null) {
            Objects.requireNonNull(cVar);
            Bundle bundle2 = new Bundle();
            androidx.appcompat.view.menu.g gVar = cVar.f5385d;
            if (gVar != null) {
                bundle2.putInt("android:menu:checked", gVar.f312a);
            }
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            int size = cVar.f5384c.size();
            for (int i3 = 0; i3 < size; i3++) {
                e eVar = cVar.f5384c.get(i3);
                if (eVar instanceof g) {
                    androidx.appcompat.view.menu.g gVar2 = ((g) eVar).f5390a;
                    View actionView = gVar2 != null ? gVar2.getActionView() : null;
                    if (actionView != null) {
                        z1.j jVar = new z1.j();
                        actionView.saveHierarchyState(jVar);
                        sparseArray2.put(gVar2.f312a, jVar);
                    }
                }
            }
            bundle2.putSparseParcelableArray("android:menu:action_views", sparseArray2);
            bundle.putBundle("android:menu:adapter", bundle2);
        }
        if (this.f5363e != null) {
            SparseArray<? extends Parcelable> sparseArray3 = new SparseArray<>();
            this.f5363e.saveHierarchyState(sparseArray3);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray3);
        }
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.i
    public void k(boolean z3) {
        c cVar = this.f5366h;
        if (cVar != null) {
            cVar.n();
            cVar.f1956a.b();
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void l(Context context, androidx.appcompat.view.menu.e eVar) {
        this.f5367i = LayoutInflater.from(context);
        this.f5364f = eVar;
        this.f5380v = context.getResources().getDimensionPixelOffset(R.dimen.design_navigation_separator_vertical_padding);
    }

    @Override // androidx.appcompat.view.menu.i
    public void m(Parcelable parcelable) {
        androidx.appcompat.view.menu.g gVar;
        View actionView;
        z1.j jVar;
        androidx.appcompat.view.menu.g gVar2;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f5362d.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                c cVar = this.f5366h;
                Objects.requireNonNull(cVar);
                int i3 = bundle2.getInt("android:menu:checked", 0);
                if (i3 != 0) {
                    cVar.f5386e = true;
                    int size = cVar.f5384c.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        e eVar = cVar.f5384c.get(i4);
                        if ((eVar instanceof g) && (gVar2 = ((g) eVar).f5390a) != null && gVar2.f312a == i3) {
                            cVar.o(gVar2);
                            break;
                        }
                    }
                    cVar.f5386e = false;
                    cVar.n();
                }
                SparseArray sparseParcelableArray2 = bundle2.getSparseParcelableArray("android:menu:action_views");
                if (sparseParcelableArray2 != null) {
                    int size2 = cVar.f5384c.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        e eVar2 = cVar.f5384c.get(i5);
                        if ((eVar2 instanceof g) && (gVar = ((g) eVar2).f5390a) != null && (actionView = gVar.getActionView()) != null && (jVar = (z1.j) sparseParcelableArray2.get(gVar.f312a)) != null) {
                            actionView.restoreHierarchyState(jVar);
                        }
                    }
                }
            }
            SparseArray sparseParcelableArray3 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray3 != null) {
                this.f5363e.restoreHierarchyState(sparseParcelableArray3);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean n(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
        return false;
    }

    public final void o() {
        int i3 = (this.f5363e.getChildCount() == 0 && this.f5377s) ? this.f5379u : 0;
        NavigationMenuView navigationMenuView = this.f5362d;
        navigationMenuView.setPadding(0, i3, 0, navigationMenuView.getPaddingBottom());
    }
}

package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController;
import java.util.ArrayList;
import java.util.Objects;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class c implements i, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LayoutInflater f271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ExpandedMenuView f273g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i.a f274h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f275i;

    public class a extends BaseAdapter {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f276d = -1;

        public a() {
            a();
        }

        public void a() {
            e eVar = c.this.f272f;
            g gVar = eVar.f306v;
            if (gVar != null) {
                eVar.i();
                ArrayList<g> arrayList = eVar.f294j;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    if (arrayList.get(i3) == gVar) {
                        this.f276d = i3;
                        return;
                    }
                }
            }
            this.f276d = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g getItem(int i3) {
            e eVar = c.this.f272f;
            eVar.i();
            ArrayList<g> arrayList = eVar.f294j;
            Objects.requireNonNull(c.this);
            int i4 = i3 + 0;
            int i5 = this.f276d;
            if (i5 >= 0 && i4 >= i5) {
                i4++;
            }
            return arrayList.get(i4);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            e eVar = c.this.f272f;
            eVar.i();
            int size = eVar.f294j.size();
            Objects.requireNonNull(c.this);
            int i3 = size + 0;
            return this.f276d < 0 ? i3 : i3 - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i3) {
            return i3;
        }

        @Override // android.widget.Adapter
        public View getView(int i3, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = c.this.f271e.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
            }
            ((j.a) view).d(getItem(i3), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public c(Context context, int i3) {
        this.f270d = context;
        this.f271e = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        if (this.f275i == null) {
            this.f275i = new a();
        }
        return this.f275i;
    }

    @Override // androidx.appcompat.view.menu.i
    public void b(e eVar, boolean z3) {
        i.a aVar = this.f274h;
        if (aVar != null) {
            aVar.b(eVar, z3);
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public int c() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean d(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public void f(i.a aVar) {
        this.f274h = aVar;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean g(l lVar) {
        if (!lVar.hasVisibleItems()) {
            return false;
        }
        f fVar = new f(lVar);
        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(lVar.f285a);
        c cVar = new c(aVar.f196a.f163a, R.layout.abc_list_menu_item_layout);
        fVar.f311f = cVar;
        cVar.f274h = fVar;
        e eVar = fVar.f309d;
        eVar.b(cVar, eVar.f285a);
        ListAdapter listAdapterA = fVar.f311f.a();
        AlertController.b bVar = aVar.f196a;
        bVar.f179q = listAdapterA;
        bVar.f180r = fVar;
        View view = lVar.f299o;
        if (view != null) {
            bVar.f167e = view;
        } else {
            bVar.f165c = lVar.f298n;
            bVar.f166d = lVar.f297m;
        }
        bVar.f177o = fVar;
        androidx.appcompat.app.d dVarA = aVar.a();
        fVar.f310e = dVarA;
        dVarA.setOnDismissListener(fVar);
        WindowManager.LayoutParams attributes = fVar.f310e.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        fVar.f310e.show();
        i.a aVar2 = this.f274h;
        if (aVar2 == null) {
            return true;
        }
        aVar2.c(lVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean h() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public Parcelable j() {
        if (this.f273g == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f273g;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.i
    public void k(boolean z3) {
        a aVar = this.f275i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void l(Context context, e eVar) {
        if (this.f270d != null) {
            this.f270d = context;
            if (this.f271e == null) {
                this.f271e = LayoutInflater.from(context);
            }
        }
        this.f272f = eVar;
        a aVar = this.f275i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void m(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f273g.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean n(e eVar, g gVar) {
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j3) {
        this.f272f.r(this.f275i.getItem(i3), this, 0);
    }
}

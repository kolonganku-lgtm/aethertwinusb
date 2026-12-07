package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class d extends BaseAdapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f279e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LayoutInflater f282h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f283i;

    public d(e eVar, LayoutInflater layoutInflater, boolean z3, int i3) {
        this.f281g = z3;
        this.f282h = layoutInflater;
        this.f278d = eVar;
        this.f283i = i3;
        a();
    }

    public void a() {
        e eVar = this.f278d;
        g gVar = eVar.f306v;
        if (gVar != null) {
            eVar.i();
            ArrayList<g> arrayList = eVar.f294j;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (arrayList.get(i3) == gVar) {
                    this.f279e = i3;
                    return;
                }
            }
        }
        this.f279e = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g getItem(int i3) {
        ArrayList<g> arrayListL;
        if (this.f281g) {
            e eVar = this.f278d;
            eVar.i();
            arrayListL = eVar.f294j;
        } else {
            arrayListL = this.f278d.l();
        }
        int i4 = this.f279e;
        if (i4 >= 0 && i3 >= i4) {
            i3++;
        }
        return arrayListL.get(i3);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<g> arrayListL;
        if (this.f281g) {
            e eVar = this.f278d;
            eVar.i();
            arrayListL = eVar.f294j;
        } else {
            arrayListL = this.f278d.l();
        }
        return this.f279e < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i3) {
        return i3;
    }

    @Override // android.widget.Adapter
    public View getView(int i3, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f282h.inflate(this.f283i, viewGroup, false);
        }
        int i4 = getItem(i3).f313b;
        int i5 = i3 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f278d.m() && i4 != (i5 >= 0 ? getItem(i5).f313b : i4));
        j.a aVar = (j.a) view;
        if (this.f280f) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.d(getItem(i3), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}

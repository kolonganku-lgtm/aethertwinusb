package m0;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, m0.b.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Cursor f4348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Context f4349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0064a f4351i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public DataSetObserver f4352j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public m0.b f4353k;

    /* JADX INFO: renamed from: m0.a$a, reason: collision with other inner class name */
    public class C0064a extends ContentObserver {
        public C0064a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z3) {
            Cursor cursor;
            a aVar = a.this;
            if (!aVar.f4347e || (cursor = aVar.f4348f) == null || cursor.isClosed()) {
                return;
            }
            aVar.f4346d = aVar.f4348f.requery();
        }
    }

    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f4346d = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f4346d = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z3) {
        int i3 = z3 ? 1 : 2;
        if ((i3 & 1) == 1) {
            i3 |= 2;
            this.f4347e = true;
        } else {
            this.f4347e = false;
        }
        boolean z4 = cursor != null;
        this.f4348f = cursor;
        this.f4346d = z4;
        this.f4349g = context;
        this.f4350h = z4 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i3 & 2) == 2) {
            this.f4351i = new C0064a();
            this.f4352j = new b();
        } else {
            this.f4351i = null;
            this.f4352j = null;
        }
        if (z4) {
            C0064a c0064a = this.f4351i;
            if (c0064a != null) {
                cursor.registerContentObserver(c0064a);
            }
            DataSetObserver dataSetObserver = this.f4352j;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract void a(View view, Context context, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.f4348f;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                C0064a c0064a = this.f4351i;
                if (c0064a != null) {
                    cursor2.unregisterContentObserver(c0064a);
                }
                DataSetObserver dataSetObserver = this.f4352j;
                if (dataSetObserver != null) {
                    cursor2.unregisterDataSetObserver(dataSetObserver);
                }
            }
            this.f4348f = cursor;
            if (cursor != null) {
                C0064a c0064a2 = this.f4351i;
                if (c0064a2 != null) {
                    cursor.registerContentObserver(c0064a2);
                }
                DataSetObserver dataSetObserver2 = this.f4352j;
                if (dataSetObserver2 != null) {
                    cursor.registerDataSetObserver(dataSetObserver2);
                }
                this.f4350h = cursor.getColumnIndexOrThrow("_id");
                this.f4346d = true;
                notifyDataSetChanged();
            } else {
                this.f4350h = -1;
                this.f4346d = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract CharSequence c(Cursor cursor);

    public abstract View d(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f4346d || (cursor = this.f4348f) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i3, View view, ViewGroup viewGroup) {
        if (!this.f4346d) {
            return null;
        }
        this.f4348f.moveToPosition(i3);
        if (view == null) {
            c cVar = (c) this;
            view = cVar.f4359n.inflate(cVar.f4358m, viewGroup, false);
        }
        a(view, this.f4349g, this.f4348f);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f4353k == null) {
            this.f4353k = new m0.b(this);
        }
        return this.f4353k;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i3) {
        Cursor cursor;
        if (!this.f4346d || (cursor = this.f4348f) == null) {
            return null;
        }
        cursor.moveToPosition(i3);
        return this.f4348f;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i3) {
        Cursor cursor;
        if (this.f4346d && (cursor = this.f4348f) != null && cursor.moveToPosition(i3)) {
            return this.f4348f.getLong(this.f4350h);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i3, View view, ViewGroup viewGroup) {
        if (!this.f4346d) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f4348f.moveToPosition(i3)) {
            if (view == null) {
                view = d(this.f4349g, this.f4348f, viewGroup);
            }
            a(view, this.f4349g, this.f4348f);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i3);
    }
}

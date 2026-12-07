package m0;

import android.database.Cursor;
import android.util.Log;
import android.widget.Filter;
import androidx.appcompat.widget.v0;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b extends Filter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f4356a;

    public interface a {
    }

    public b(a aVar) {
        this.f4356a = aVar;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return ((v0) this.f4356a).c((Cursor) obj);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorG;
        v0 v0Var = (v0) this.f4356a;
        Objects.requireNonNull(v0Var);
        String string = charSequence == null ? "" : charSequence.toString();
        if (v0Var.f810o.getVisibility() == 0 && v0Var.f810o.getWindowVisibility() == 0) {
            try {
                cursorG = v0Var.g(v0Var.f811p, string, 50);
                if (cursorG != null) {
                    cursorG.getCount();
                } else {
                    cursorG = null;
                }
            } catch (RuntimeException e4) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e4);
            }
        } else {
            cursorG = null;
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorG != null) {
            filterResults.count = cursorG.getCount();
            filterResults.values = cursorG;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        a aVar = this.f4356a;
        Cursor cursor = ((m0.a) aVar).f4348f;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        ((v0) aVar).b((Cursor) obj);
    }
}

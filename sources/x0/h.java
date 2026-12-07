package x0;

import android.R;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class h extends RecyclerView.b0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final SparseArray<View> f4950w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f4951x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f4952y;

    public h(View view) {
        super(view);
        SparseArray<View> sparseArray = new SparseArray<>(4);
        this.f4950w = sparseArray;
        sparseArray.put(R.id.title, view.findViewById(R.id.title));
        sparseArray.put(R.id.summary, view.findViewById(R.id.summary));
        sparseArray.put(R.id.icon, view.findViewById(R.id.icon));
        sparseArray.put(xyz.aethersx2.custom.R.id.icon_frame, view.findViewById(xyz.aethersx2.custom.R.id.icon_frame));
        sparseArray.put(R.id.icon_frame, view.findViewById(R.id.icon_frame));
    }

    public View w(int i3) {
        View view = this.f4950w.get(i3);
        if (view != null) {
            return view;
        }
        View viewFindViewById = this.f1937d.findViewById(i3);
        if (viewFindViewById != null) {
            this.f4950w.put(i3, viewFindViewById);
        }
        return viewFindViewById;
    }
}

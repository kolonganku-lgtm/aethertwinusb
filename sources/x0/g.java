package x0;

import android.os.Bundle;
import android.view.View;
import androidx.preference.Preference;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.z;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class g extends z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RecyclerView f4946f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i0.a f4947g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i0.a f4948h;

    public class a extends i0.a {
        public a() {
        }

        @Override // i0.a
        public void d(View view, j0.b bVar) {
            Preference preferenceP;
            g.this.f4947g.d(view, bVar);
            Objects.requireNonNull(g.this.f4946f);
            RecyclerView.b0 b0VarK = RecyclerView.K(view);
            int iE = b0VarK != null ? b0VarK.e() : -1;
            RecyclerView.e adapter = g.this.f4946f.getAdapter();
            if ((adapter instanceof androidx.preference.c) && (preferenceP = ((androidx.preference.c) adapter).p(iE)) != null) {
                preferenceP.y(bVar);
            }
        }

        @Override // i0.a
        public boolean g(View view, int i3, Bundle bundle) {
            return g.this.f4947g.g(view, i3, bundle);
        }
    }

    public g(RecyclerView recyclerView) {
        super(recyclerView);
        this.f4947g = this.f2240e;
        this.f4948h = new a();
        this.f4946f = recyclerView;
    }

    @Override // androidx.recyclerview.widget.z
    public i0.a j() {
        return this.f4948h;
    }
}

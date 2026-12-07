package xyz.aethersx2.android;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.n;
import androidx.preference.PreferenceManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import e3.s;
import java.util.ArrayList;
import java.util.Objects;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class c extends n implements d.c {
    public final MainActivity X;
    public SwipeRefreshLayout Y;
    public RecyclerView Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public a f5140a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public GridLayoutManager f5141b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public GridLayoutManager f5142c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Drawable f5143d0;

    public static class a extends RecyclerView.e<b> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final MainActivity f5144c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final LayoutInflater f5145d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final d f5146e;

        public a(MainActivity mainActivity, d dVar) {
            this.f5144c = mainActivity;
            this.f5145d = LayoutInflater.from(mainActivity);
            this.f5146e = dVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public int c() {
            d dVar = this.f5146e;
            ArrayList<GameListEntry> arrayList = dVar.f5153d;
            return arrayList != null ? arrayList.size() : dVar.f5151b.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public int e(int i3) {
            return R.layout.layout_game_grid_entry;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public void g(RecyclerView.b0 b0Var, int i3) {
            b bVar = (b) b0Var;
            d dVar = this.f5146e;
            ArrayList<GameListEntry> arrayList = dVar.f5153d;
            GameListEntry gameListEntry = arrayList != null ? arrayList.get(i3) : dVar.f5151b[i3];
            bVar.f5149y = gameListEntry;
            dVar.b(gameListEntry, bVar.f5148x, true);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public RecyclerView.b0 h(ViewGroup viewGroup, int i3) {
            return new b(this.f5144c, this.f5145d.inflate(R.layout.layout_game_grid_entry, viewGroup, false));
        }
    }

    public static class b extends RecyclerView.b0 implements View.OnClickListener, View.OnLongClickListener {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final MainActivity f5147w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final ImageView f5148x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public GameListEntry f5149y;

        public b(MainActivity mainActivity, View view) {
            super(view);
            this.f5147w = mainActivity;
            ImageView imageView = (ImageView) view.findViewById(R.id.imageView);
            this.f5148x = imageView;
            imageView.setOnClickListener(this);
            imageView.setOnLongClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainActivity mainActivity = this.f5147w;
            String path = this.f5149y.getPath();
            MainActivity mainActivity2 = this.f5147w;
            Objects.requireNonNull(mainActivity2);
            PreferenceManager.getDefaultSharedPreferences(mainActivity2).getBoolean("UI/SaveStateOnExit", true);
            mainActivity.C(path);
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            this.f5147w.y(view, this.f5149y);
            return true;
        }
    }

    public c(MainActivity mainActivity) {
        this.U = R.layout.fragment_game_grid;
        this.f5143d0 = null;
        this.X = mainActivity;
    }

    @Override // androidx.fragment.app.n
    public void P() {
        this.F = true;
        this.X.f5043u.f5152c.remove(this);
    }

    @Override // androidx.fragment.app.n
    public void X(View view, Bundle bundle) {
        MainActivity mainActivity = this.X;
        this.f5140a0 = new a(mainActivity, mainActivity.f5043u);
        this.X.f5043u.f5152c.add(this);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.game_list_view);
        this.Z = recyclerView;
        recyclerView.setAdapter(this.f5140a0);
        this.Z.setBackground(this.f5143d0);
        this.f5141b0 = new GridLayoutManager(m(), 2);
        this.f5142c0 = new GridLayoutManager(m(), 4);
        r0();
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) view.findViewById(R.id.swipe_refresh_layout);
        this.Y = swipeRefreshLayout;
        swipeRefreshLayout.setOnRefreshListener(new s(this));
    }

    @Override // xyz.aethersx2.android.d.c
    public void c() {
        this.f5140a0.f1956a.b();
    }

    @Override // androidx.fragment.app.n, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.F = true;
        r0();
    }

    public final void r0() {
        if (m().getResources().getConfiguration().orientation == 1) {
            this.Z.setLayoutManager(this.f5141b0);
        } else {
            this.Z.setLayoutManager(this.f5142c0);
        }
    }
}

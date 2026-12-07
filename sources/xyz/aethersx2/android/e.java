package xyz.aethersx2.android;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.n;
import androidx.preference.PreferenceManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import e3.s;
import java.util.ArrayList;
import java.util.Objects;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class e extends n implements d.c {
    public MainActivity X;
    public SwipeRefreshLayout Y;
    public RecyclerView Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public a f5158a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Drawable f5159b0;

    public static class a extends RecyclerView.e<b> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public MainActivity f5160c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public LayoutInflater f5161d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public d f5162e;

        public a(MainActivity mainActivity, d dVar) {
            this.f5160c = mainActivity;
            this.f5161d = LayoutInflater.from(mainActivity);
            this.f5162e = dVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public int c() {
            d dVar = this.f5162e;
            ArrayList<GameListEntry> arrayList = dVar.f5153d;
            return arrayList != null ? arrayList.size() : dVar.f5151b.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public int e(int i3) {
            return R.layout.layout_game_list_entry;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public void g(RecyclerView.b0 b0Var, int i3) {
            int i4;
            int i5;
            b bVar = (b) b0Var;
            d dVar = this.f5162e;
            ArrayList<GameListEntry> arrayList = dVar.f5153d;
            GameListEntry gameListEntry = arrayList != null ? arrayList.get(i3) : dVar.f5151b[i3];
            bVar.f5165y = gameListEntry;
            ((TextView) bVar.f5164x.findViewById(R.id.game_list_view_entry_title)).setText(gameListEntry.getTitle());
            ((TextView) bVar.f5164x.findViewById(R.id.game_list_view_entry_subtitle)).setText(String.format("%s (%s)", FileHelper.getFileNameForPath(bVar.f5165y.getPath()), String.format("%.2f MB", Double.valueOf(bVar.f5165y.getSize() / 1048576.0d))));
            int iOrdinal = gameListEntry.getRegion().ordinal();
            if (iOrdinal == 1) {
                i4 = R.drawable.flag_jp;
            } else if (iOrdinal != 2) {
                i4 = iOrdinal != 3 ? R.drawable.flag_us : R.drawable.ic_baseline_help_24;
            } else {
                i4 = R.drawable.flag_eu;
            }
            ImageView imageView = (ImageView) bVar.f5164x.findViewById(R.id.game_list_view_entry_region_icon);
            Context context = bVar.f5164x.getContext();
            Object obj = z.a.f5284a;
            imageView.setImageDrawable(context.getDrawable(i4));
            dVar.b(gameListEntry, (ImageView) bVar.f5164x.findViewById(R.id.game_list_view_entry_type_icon), false);
            int iOrdinal2 = gameListEntry.getCompatibilityRating().ordinal();
            if (iOrdinal2 == 2) {
                i5 = R.drawable.ic_star_1;
            } else if (iOrdinal2 == 3) {
                i5 = R.drawable.ic_star_2;
            } else if (iOrdinal2 == 4) {
                i5 = R.drawable.ic_star_3;
            } else if (iOrdinal2 != 5) {
                i5 = iOrdinal2 != 6 ? R.drawable.ic_star_0 : R.drawable.ic_star_5;
            } else {
                i5 = R.drawable.ic_star_4;
            }
            ((ImageView) bVar.f5164x.findViewById(R.id.game_list_view_compatibility_icon)).setImageDrawable(bVar.f5164x.getContext().getDrawable(i5));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public RecyclerView.b0 h(ViewGroup viewGroup, int i3) {
            return new b(this.f5160c, this.f5161d.inflate(R.layout.layout_game_list_entry, viewGroup, false));
        }
    }

    public static class b extends RecyclerView.b0 implements View.OnClickListener, View.OnLongClickListener {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public MainActivity f5163w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public View f5164x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public GameListEntry f5165y;

        public b(MainActivity mainActivity, View view) {
            super(view);
            this.f5163w = mainActivity;
            this.f5164x = view;
            view.setOnClickListener(this);
            this.f5164x.setOnLongClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainActivity mainActivity = this.f5163w;
            String path = this.f5165y.getPath();
            MainActivity mainActivity2 = this.f5163w;
            Objects.requireNonNull(mainActivity2);
            PreferenceManager.getDefaultSharedPreferences(mainActivity2).getBoolean("UI/SaveStateOnExit", true);
            mainActivity.C(path);
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            this.f5163w.y(view, this.f5165y);
            return true;
        }
    }

    public e(MainActivity mainActivity) {
        this.U = R.layout.fragment_game_list;
        this.f5159b0 = null;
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
        this.f5158a0 = new a(mainActivity, mainActivity.f5043u);
        this.X.f5043u.f5152c.add(this);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.game_list_view);
        this.Z = recyclerView;
        recyclerView.setAdapter(this.f5158a0);
        this.Z.setLayoutManager(new LinearLayoutManager(this.X));
        RecyclerView recyclerView2 = this.Z;
        recyclerView2.g(new m(recyclerView2.getContext(), 1));
        this.Z.setBackground(this.f5159b0);
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) view.findViewById(R.id.swipe_refresh_layout);
        this.Y = swipeRefreshLayout;
        swipeRefreshLayout.setOnRefreshListener(new s(this));
    }

    @Override // xyz.aethersx2.android.d.c
    public void c() {
        this.f5158a0.f1956a.b();
    }
}

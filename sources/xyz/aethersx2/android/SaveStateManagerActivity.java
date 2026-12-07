package xyz.aethersx2.android;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import e3.s;
import java.io.File;
import java.nio.file.Paths;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import xyz.aethersx2.android.EmulationActivity;
import xyz.aethersx2.android.NativeLibrary;
import xyz.aethersx2.android.SaveStateManagerActivity;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class SaveStateManagerActivity extends e.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f5056s = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public x f5057q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public a f5058r;

    public static class a extends RecyclerView.e<b> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SaveStateManagerActivity f5059c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final LruCache<String, Bitmap> f5060d = new LruCache<>(100);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List<h> f5061e = n();

        public a(SaveStateManagerActivity saveStateManagerActivity) {
            this.f5059c = saveStateManagerActivity;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public int c() {
            return this.f5061e.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public void g(RecyclerView.b0 b0Var, int i3) {
            final int i4;
            final int i5;
            b bVar = (b) b0Var;
            final h hVar = this.f5061e.get(i3);
            if (hVar == null) {
                return;
            }
            bVar.f5062w.setImageDrawable(this.f5059c.getDrawable(R.drawable.ic_placeholder));
            synchronized (bVar.f5062w) {
                bVar.f5062w.setTag(hVar.f5187d);
                i4 = 0;
                i5 = 1;
                if (hVar.f5187d != null) {
                    new h.b(bVar.f5062w, this.f5060d, hVar.f5187d).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, hVar.f5187d);
                }
            }
            String strB = hVar.b();
            String strLookupGameNameBySerial = strB != null ? NativeLibrary.lookupGameNameBySerial(strB) : "Unknown Game";
            String str = String.format("%.2f MB", Double.valueOf(hVar.f5185b / 1048576.0d));
            bVar.f5063x.setText(strLookupGameNameBySerial);
            TextView textView = bVar.f5064y;
            Object[] objArr = new Object[3];
            if (strB == null) {
                strB = "UNKNOWN";
            }
            objArr[0] = strB;
            objArr[1] = hVar.f5188e;
            objArr[2] = str;
            textView.setText(String.format("%s %s (%s)", objArr));
            bVar.f5065z.setText(hVar.f5189f);
            bVar.A.setOnClickListener(new View.OnClickListener(this) { // from class: e3.d1

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ SaveStateManagerActivity.a f3593e;

                {
                    this.f3593e = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i4) {
                        case 0:
                            SaveStateManagerActivity.a aVar = this.f3593e;
                            xyz.aethersx2.android.h hVar2 = hVar;
                            androidx.appcompat.app.d.a aVar2 = new androidx.appcompat.app.d.a(aVar.f5059c);
                            aVar2.h(R.string.confirm_deletion);
                            aVar2.b(R.string.confirm_delete_save_state);
                            aVar2.e(R.string.dialog_yes, new l(aVar, hVar2));
                            aVar2.c(R.string.dialog_no, d.f3583u);
                            aVar2.a().show();
                            break;
                        default:
                            SaveStateManagerActivity.a aVar3 = this.f3593e;
                            xyz.aethersx2.android.h hVar3 = hVar;
                            Objects.requireNonNull(aVar3);
                            String strB2 = hVar3.b();
                            int unsignedInt = 0;
                            Matcher matcher = xyz.aethersx2.android.h.f5183g.matcher(Paths.get(hVar3.f5187d, new String[0]).getFileName().toString());
                            if (matcher.matches()) {
                                try {
                                    unsignedInt = Integer.parseUnsignedInt(matcher.group(2), 16);
                                    break;
                                } catch (NumberFormatException unused) {
                                }
                            }
                            if (TextUtils.isEmpty(strB2) || unsignedInt == 0) {
                                Toast.makeText(aVar3.f5059c, R.string.save_state_load_failed_to_parse_filename, 1).show();
                            } else {
                                String pathForSerialAndCRC = NativeLibrary.getPathForSerialAndCRC(strB2, unsignedInt);
                                if (!TextUtils.isEmpty(pathForSerialAndCRC)) {
                                    Intent intent = new Intent(aVar3.f5059c, (Class<?>) EmulationActivity.class);
                                    intent.putExtra("bootPath", pathForSerialAndCRC);
                                    intent.putExtra("saveStatePath", hVar3.f5187d);
                                    aVar3.f5059c.startActivityForResult(intent, 1);
                                } else {
                                    Toast.makeText(aVar3.f5059c, R.string.save_state_load_failed_to_find_game, 1).show();
                                }
                            }
                            break;
                    }
                }
            });
            bVar.B.setOnClickListener(new View.OnClickListener(this) { // from class: e3.d1

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ SaveStateManagerActivity.a f3593e;

                {
                    this.f3593e = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i5) {
                        case 0:
                            SaveStateManagerActivity.a aVar = this.f3593e;
                            xyz.aethersx2.android.h hVar2 = hVar;
                            androidx.appcompat.app.d.a aVar2 = new androidx.appcompat.app.d.a(aVar.f5059c);
                            aVar2.h(R.string.confirm_deletion);
                            aVar2.b(R.string.confirm_delete_save_state);
                            aVar2.e(R.string.dialog_yes, new l(aVar, hVar2));
                            aVar2.c(R.string.dialog_no, d.f3583u);
                            aVar2.a().show();
                            break;
                        default:
                            SaveStateManagerActivity.a aVar3 = this.f3593e;
                            xyz.aethersx2.android.h hVar3 = hVar;
                            Objects.requireNonNull(aVar3);
                            String strB2 = hVar3.b();
                            int unsignedInt = 0;
                            Matcher matcher = xyz.aethersx2.android.h.f5183g.matcher(Paths.get(hVar3.f5187d, new String[0]).getFileName().toString());
                            if (matcher.matches()) {
                                try {
                                    unsignedInt = Integer.parseUnsignedInt(matcher.group(2), 16);
                                    break;
                                } catch (NumberFormatException unused) {
                                }
                            }
                            if (TextUtils.isEmpty(strB2) || unsignedInt == 0) {
                                Toast.makeText(aVar3.f5059c, R.string.save_state_load_failed_to_parse_filename, 1).show();
                            } else {
                                String pathForSerialAndCRC = NativeLibrary.getPathForSerialAndCRC(strB2, unsignedInt);
                                if (!TextUtils.isEmpty(pathForSerialAndCRC)) {
                                    Intent intent = new Intent(aVar3.f5059c, (Class<?>) EmulationActivity.class);
                                    intent.putExtra("bootPath", pathForSerialAndCRC);
                                    intent.putExtra("saveStatePath", hVar3.f5187d);
                                    aVar3.f5059c.startActivityForResult(intent, 1);
                                } else {
                                    Toast.makeText(aVar3.f5059c, R.string.save_state_load_failed_to_find_game, 1).show();
                                }
                            }
                            break;
                    }
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.e
        public RecyclerView.b0 h(ViewGroup viewGroup, int i3) {
            return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_save_state_manager_item, viewGroup, false));
        }

        public final List<h> n() {
            SaveStateManagerActivity saveStateManagerActivity = this.f5059c;
            Pattern pattern = h.f5183g;
            ArrayList arrayList = new ArrayList();
            DateFormat dateTimeInstance = DateFormat.getDateTimeInstance(0, 2);
            File file = NativeLibrary.getSaveStateDirectory().toFile();
            if (file != null && file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    Matcher matcher = h.f5183g.matcher(file2.getName());
                    if (matcher.matches()) {
                        try {
                            int iIntValue = Integer.valueOf(matcher.group(3)).intValue();
                            String string = iIntValue > 0 ? saveStateManagerActivity.getString(R.string.save_slot_n, Integer.valueOf(iIntValue)) : saveStateManagerActivity.getString(R.string.save_slot_quick_save);
                            long jLastModified = file2.lastModified();
                            arrayList.add(new h(iIntValue, file2.length(), jLastModified, file2.getAbsolutePath(), string, dateTimeInstance.format(new Date(jLastModified))));
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
            }
            arrayList.sort(new Comparator() { // from class: e3.e1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    long j3 = ((xyz.aethersx2.android.h) obj2).f5186c - ((xyz.aethersx2.android.h) obj).f5186c;
                    if (j3 < 0) {
                        return -1;
                    }
                    return j3 > 0 ? 1 : 0;
                }
            });
            return arrayList;
        }
    }

    public static class b extends RecyclerView.b0 {
        public final Button A;
        public final Button B;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final ImageView f5062w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final TextView f5063x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final TextView f5064y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public final TextView f5065z;

        public b(View view) {
            super(view);
            this.f5062w = (ImageView) view.findViewById(R.id.screenshot);
            this.f5063x = (TextView) view.findViewById(R.id.title);
            this.f5064y = (TextView) view.findViewById(R.id.slot);
            this.f5065z = (TextView) view.findViewById(R.id.date);
            this.A = (Button) view.findViewById(R.id.delete);
            this.B = (Button) view.findViewById(R.id.load);
        }
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i3, int i4, Intent intent) {
        if (i3 != 1) {
            super.onActivityResult(i3, i4, intent);
        } else {
            u();
        }
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, y.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_save_state_manager, (ViewGroup) null, false);
        RecyclerView recyclerView = (RecyclerView) u0.a.b(viewInflate, R.id.recycler_view);
        if (recyclerView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.recycler_view)));
        }
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) viewInflate;
        this.f5057q = new x(swipeRefreshLayout, recyclerView);
        setContentView(swipeRefreshLayout);
        ((SwipeRefreshLayout) this.f5057q.f855a).setOnRefreshListener(new s(this));
        e.a aVarS = s();
        if (aVarS != null) {
            aVarS.m(true);
        }
        this.f5058r = new a(this);
        ((RecyclerView) this.f5057q.f856b).setLayoutManager(new LinearLayoutManager(1, false));
        ((RecyclerView) this.f5057q.f856b).setItemAnimator(new l());
        ((RecyclerView) this.f5057q.f856b).setAdapter(this.f5058r);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_save_state_manager, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        if (menuItem.getItemId() != R.id.menu_refresh) {
            return super.onOptionsItemSelected(menuItem);
        }
        u();
        return true;
    }

    public final void u() {
        ((SwipeRefreshLayout) this.f5057q.f855a).setRefreshing(true);
        a aVar = this.f5058r;
        aVar.f5061e = aVar.n();
        aVar.f1956a.b();
        ((SwipeRefreshLayout) this.f5057q.f855a).setRefreshing(false);
    }
}

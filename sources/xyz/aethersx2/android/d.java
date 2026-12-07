package xyz.aethersx2.android;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.util.LruCache;
import android.widget.ImageView;
import e3.q0;
import e3.r0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Objects;
import xyz.aethersx2.android.AndroidProgressCallback;
import xyz.aethersx2.android.GameListEntry;
import xyz.aethersx2.android.NativeLibrary;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f5150a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<c> f5152c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<GameListEntry> f5153d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LruCache<String, Bitmap> f5154e = new LruCache<>(100);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f5155f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public GameListEntry.c f5156g = GameListEntry.c.Disc;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5157h = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public GameListEntry[] f5151b = new GameListEntry[0];

    public class b implements Comparator<GameListEntry> {
        public b(d dVar, a aVar) {
        }

        @Override // java.util.Comparator
        public int compare(GameListEntry gameListEntry, GameListEntry gameListEntry2) {
            return gameListEntry.getTitle().compareTo(gameListEntry2.getTitle());
        }
    }

    public interface c {
        void c();
    }

    public d(Activity activity) {
        this.f5150a = activity;
    }

    public void a() {
        Iterator<c> it = this.f5152c.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
    }

    public void b(GameListEntry gameListEntry, ImageView imageView, boolean z3) {
        Bitmap bitmap;
        synchronized (this.f5154e) {
            bitmap = this.f5154e.get(gameListEntry.getPath());
        }
        if (bitmap != null) {
            imageView.setImageBitmap(bitmap);
            return;
        }
        Activity activity = this.f5150a;
        int typeDrawableId = gameListEntry.getTypeDrawableId(z3);
        Object obj = z.a.f5284a;
        imageView.setImageDrawable(activity.getDrawable(typeDrawableId));
        String coverPath = gameListEntry.getCoverPath();
        if (coverPath != null) {
            new r0(imageView, this.f5154e, gameListEntry.getPath()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, coverPath);
        } else if (z3) {
            new q0(this.f5150a, this.f5154e, imageView, gameListEntry.getPath(), gameListEntry.getTitle()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public void c(final boolean z3) {
        final AndroidProgressCallback androidProgressCallback = new AndroidProgressCallback(this.f5150a);
        AsyncTask.execute(new Runnable() { // from class: e3.m0
            @Override // java.lang.Runnable
            public final void run() {
                xyz.aethersx2.android.d dVar = this.f3650d;
                boolean z4 = z3;
                AndroidProgressCallback androidProgressCallback2 = androidProgressCallback;
                Objects.requireNonNull(dVar);
                NativeLibrary.refreshGameList(z4, androidProgressCallback2);
                GameListEntry[] gameListEntries = NativeLibrary.getGameListEntries();
                Arrays.sort(gameListEntries, new xyz.aethersx2.android.d.b(dVar, null));
                dVar.f5150a.runOnUiThread(new i(dVar, androidProgressCallback2, gameListEntries));
            }
        });
    }

    public final void d() {
        boolean z3 = this.f5157h;
        String str = this.f5155f;
        boolean z4 = str != null && str.length() > 0;
        if (!z3 && !z4) {
            if (this.f5153d != null) {
                this.f5153d = null;
                a();
                return;
            }
            return;
        }
        this.f5153d = new ArrayList<>();
        for (GameListEntry gameListEntry : this.f5151b) {
            if ((!z3 || gameListEntry.getType() == this.f5156g) && (!z4 || gameListEntry.titleMatchesForSearch(this.f5155f))) {
                this.f5153d.add(gameListEntry);
            }
        }
        a();
    }
}

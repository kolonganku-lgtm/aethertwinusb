package e3;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.util.LruCache;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import xyz.aethersx2.android.GameListEntry;

/* JADX INFO: loaded from: classes.dex */
public class q0 extends AsyncTask<Void, Void, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LruCache<String, Bitmap> f3679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference<ImageView> f3680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3682e;

    public q0(Context context, LruCache<String, Bitmap> lruCache, ImageView imageView, String str, String str2) {
        this.f3678a = context;
        this.f3679b = lruCache;
        this.f3680c = new WeakReference<>(imageView);
        this.f3681d = str;
        this.f3682e = str2;
    }

    @Override // android.os.AsyncTask
    public Bitmap doInBackground(Void[] voidArr) {
        try {
            Bitmap bitmapGenerateCover = GameListEntry.generateCover(this.f3678a, this.f3682e);
            LruCache<String, Bitmap> lruCache = this.f3679b;
            if (lruCache == null) {
                return bitmapGenerateCover;
            }
            synchronized (lruCache) {
                this.f3679b.put(this.f3681d, bitmapGenerateCover);
            }
            return bitmapGenerateCover;
        } catch (Exception e4) {
            e4.printStackTrace();
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap;
        ImageView imageView = this.f3680c.get();
        if (imageView != null) {
            imageView.setImageBitmap(bitmap2);
        }
    }
}

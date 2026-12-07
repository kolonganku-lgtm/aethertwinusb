package e3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.util.LruCache;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class r0 extends AsyncTask<String, Void, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<ImageView> f3686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LruCache<String, Bitmap> f3687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3688c;

    public r0(ImageView imageView) {
        this.f3686a = new WeakReference<>(imageView);
        this.f3687b = null;
    }

    @Override // android.os.AsyncTask
    public Bitmap doInBackground(String[] strArr) {
        LruCache<String, Bitmap> lruCache;
        try {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(strArr[0]);
            if (bitmapDecodeFile == null || (lruCache = this.f3687b) == null) {
                return bitmapDecodeFile;
            }
            synchronized (lruCache) {
                this.f3687b.put(this.f3688c, bitmapDecodeFile);
            }
            return bitmapDecodeFile;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap;
        ImageView imageView = this.f3686a.get();
        if (imageView != null) {
            imageView.setImageBitmap(bitmap2);
        }
    }

    public r0(ImageView imageView, LruCache<String, Bitmap> lruCache, String str) {
        this.f3686a = new WeakReference<>(imageView);
        this.f3687b = lruCache;
        this.f3688c = str;
    }
}

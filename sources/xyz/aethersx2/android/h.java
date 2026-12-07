package xyz.aethersx2.android;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.util.LruCache;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.file.Paths;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f5183g = Pattern.compile("^([^ ]+) \\(([A-Fa-f0-9]{8})\\).([0-9]{2})\\.p2s$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5189f;

    public static class a extends BaseAdapter {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Context f5190d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List<h> f5191e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final LruCache<String, Bitmap> f5192f = new LruCache<>(16);

        public a(Context context, List<h> list) {
            this.f5190d = context;
            this.f5191e = list;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f5191e.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i3) {
            return this.f5191e.get(i3);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i3) {
            return i3;
        }

        @Override // android.widget.Adapter
        public View getView(int i3, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = LayoutInflater.from(this.f5190d).inflate(R.layout.layout_save_state_item, viewGroup, false);
            }
            h hVar = this.f5191e.get(i3);
            Context context = this.f5190d;
            LruCache<String, Bitmap> lruCache = this.f5192f;
            Pattern pattern = h.f5183g;
            Objects.requireNonNull(hVar);
            ImageView imageView = (ImageView) view.findViewById(R.id.image);
            TextView textView = (TextView) view.findViewById(R.id.summary);
            TextView textView2 = (TextView) view.findViewById(R.id.timestamp);
            imageView.setImageDrawable(context.getDrawable(R.drawable.ic_placeholder));
            synchronized (imageView) {
                imageView.setTag(hVar.f5187d);
                if (hVar.f5187d != null) {
                    new b(imageView, lruCache, hVar.f5187d).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, hVar.f5187d);
                }
            }
            textView.setText(hVar.f5188e);
            textView2.setText(hVar.f5189f);
            return view;
        }
    }

    public static class b extends AsyncTask<String, Void, Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<ImageView> f5193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public LruCache<String, Bitmap> f5194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f5195c;

        public b(ImageView imageView, LruCache<String, Bitmap> lruCache, String str) {
            this.f5193a = new WeakReference<>(imageView);
            this.f5194b = lruCache;
            this.f5195c = str;
        }

        @Override // android.os.AsyncTask
        public Bitmap doInBackground(String[] strArr) {
            Bitmap bitmapC;
            LruCache<String, Bitmap> lruCache = this.f5194b;
            if (lruCache == null) {
                return h.c(this.f5195c);
            }
            synchronized (lruCache) {
                Bitmap bitmap = this.f5194b.get(this.f5195c);
                if (bitmap != null) {
                    bitmapC = bitmap;
                } else {
                    bitmapC = h.c(this.f5195c);
                    if (bitmapC == null) {
                        bitmapC = null;
                    } else {
                        synchronized (this.f5194b) {
                            Bitmap bitmap2 = this.f5194b.get(this.f5195c);
                            if (bitmap2 != null) {
                                bitmapC = bitmap2;
                            } else {
                                this.f5194b.put(this.f5195c, bitmapC);
                            }
                        }
                    }
                }
            }
            return bitmapC;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Bitmap bitmap) {
            ImageView imageView;
            Bitmap bitmap2 = bitmap;
            if (bitmap2 == null || (imageView = this.f5193a.get()) == null) {
                return;
            }
            synchronized (imageView) {
                if (this.f5195c.equals(imageView.getTag())) {
                    imageView.setImageBitmap(bitmap2);
                }
            }
        }
    }

    public h(int i3, long j3, long j4, String str, String str2, String str3) {
        this.f5184a = i3;
        this.f5185b = j3;
        this.f5186c = j4;
        this.f5187d = str;
        this.f5188e = str2;
        this.f5189f = str3;
    }

    public static List<h> a(Context context, String str, int i3, boolean z3) {
        String string;
        ArrayList arrayList = new ArrayList();
        char c4 = 0;
        DateFormat dateTimeInstance = DateFormat.getDateTimeInstance(0, 2);
        int i4 = 0;
        while (i4 <= 10) {
            String string2 = NativeLibrary.getSaveStatePath(str, i3, i4).toString();
            File file = new File(string2);
            boolean zExists = file.exists();
            if (i4 > 0) {
                Object[] objArr = new Object[1];
                objArr[c4] = Integer.valueOf(i4);
                string = context.getString(R.string.save_slot_n, objArr);
            } else {
                string = context.getString(R.string.save_slot_quick_save);
            }
            String str2 = string;
            if (zExists) {
                long jLastModified = file.lastModified();
                arrayList.add(new h(i4, file.length(), jLastModified, string2, str2, dateTimeInstance.format(new Date(jLastModified))));
            } else if (z3) {
                arrayList.add(new h(i4, 0L, 0L, null, str2, context.getString(R.string.save_slot_not_present)));
            }
            i4++;
            c4 = 0;
        }
        return arrayList;
    }

    public static Bitmap c(String str) {
        try {
            ZipFile zipFile = new ZipFile(str);
            try {
                ZipEntry entry = zipFile.getEntry("Screenshot.png");
                if (entry == null) {
                    zipFile.close();
                    return null;
                }
                try {
                    InputStream inputStream = zipFile.getInputStream(entry);
                    try {
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        zipFile.close();
                        return bitmapDecodeStream;
                    } catch (Throwable th) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                    zipFile.close();
                    return null;
                }
            } catch (Throwable th3) {
                try {
                    zipFile.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Exception e5) {
            e5.printStackTrace();
            return null;
        }
        e5.printStackTrace();
        return null;
    }

    public String b() {
        Matcher matcher = f5183g.matcher(Paths.get(this.f5187d, new String[0]).getFileName().toString());
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }
}

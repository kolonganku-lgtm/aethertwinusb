package f2;

import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f3766i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f3767j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f3768k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f3769l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f3771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f3772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f3776g = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Paint f3777h = new Paint();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f3770a = new Paint();

    public a() {
        a(-16777216);
        this.f3777h.setColor(0);
        Paint paint = new Paint(4);
        this.f3771b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f3772c = new Paint(paint);
    }

    public void a(int i3) {
        this.f3773d = b0.a.c(i3, 68);
        this.f3774e = b0.a.c(i3, 20);
        this.f3775f = b0.a.c(i3, 0);
        this.f3770a.setColor(this.f3773d);
    }
}

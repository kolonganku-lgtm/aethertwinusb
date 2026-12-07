package g2;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class f extends Drawable implements m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f3819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l.f[] f3820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l.f[] f3821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BitSet f3822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3823h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Matrix f3824i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f3825j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Path f3826k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RectF f3827l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RectF f3828m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Region f3829n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Region f3830o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public i f3831p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Paint f3832q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Paint f3833r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final f2.a f3834s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final j.b f3835t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final j f3836u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public PorterDuffColorFilter f3837v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public PorterDuffColorFilter f3838w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final RectF f3839x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3840y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f3818z = f.class.getSimpleName();
    public static final Paint A = new Paint(1);

    public class a implements j.b {
        public a() {
        }
    }

    public f() {
        this(new i());
    }

    public final void b(RectF rectF, Path path) {
        c(rectF, path);
        if (this.f3819d.f3851j != 1.0f) {
            this.f3824i.reset();
            Matrix matrix = this.f3824i;
            float f4 = this.f3819d.f3851j;
            matrix.setScale(f4, f4, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f3824i);
        }
        path.computeBounds(this.f3839x, true);
    }

    public final void c(RectF rectF, Path path) {
        j jVar = this.f3836u;
        b bVar = this.f3819d;
        jVar.a(bVar.f3842a, bVar.f3852k, rectF, this.f3835t, path);
    }

    public final PorterDuffColorFilter d(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z3) {
        int color;
        int iE;
        if (colorStateList == null || mode == null) {
            return (!z3 || (iE = e((color = paint.getColor()))) == color) ? null : new PorterDuffColorFilter(iE, PorterDuff.Mode.SRC_IN);
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z3) {
            colorForState = e(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00f3  */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z3;
        this.f3832q.setColorFilter(this.f3837v);
        int alpha = this.f3832q.getAlpha();
        Paint paint = this.f3832q;
        int i3 = this.f3819d.f3854m;
        paint.setAlpha(((i3 + (i3 >>> 7)) * alpha) >>> 8);
        this.f3833r.setColorFilter(this.f3838w);
        this.f3833r.setStrokeWidth(this.f3819d.f3853l);
        int alpha2 = this.f3833r.getAlpha();
        Paint paint2 = this.f3833r;
        int i4 = this.f3819d.f3854m;
        paint2.setAlpha(((i4 + (i4 >>> 7)) * alpha2) >>> 8);
        if (this.f3823h) {
            float f4 = -k();
            i iVar = this.f3819d.f3842a;
            Objects.requireNonNull(iVar);
            i.b bVar = new i.b(iVar);
            c bVar2 = iVar.f3870e;
            if (!(bVar2 instanceof g)) {
                bVar2 = new g2.b(f4, bVar2);
            }
            bVar.f3882e = bVar2;
            c bVar3 = iVar.f3871f;
            if (!(bVar3 instanceof g)) {
                bVar3 = new g2.b(f4, bVar3);
            }
            bVar.f3883f = bVar3;
            c bVar4 = iVar.f3873h;
            if (!(bVar4 instanceof g)) {
                bVar4 = new g2.b(f4, bVar4);
            }
            bVar.f3885h = bVar4;
            c bVar5 = iVar.f3872g;
            if (!(bVar5 instanceof g)) {
                bVar5 = new g2.b(f4, bVar5);
            }
            bVar.f3884g = bVar5;
            i iVarA = bVar.a();
            this.f3831p = iVarA;
            j jVar = this.f3836u;
            float f5 = this.f3819d.f3852k;
            this.f3828m.set(h());
            float fK = k();
            this.f3828m.inset(fK, fK);
            jVar.a(iVarA, f5, this.f3828m, null, this.f3826k);
            b(h(), this.f3825j);
            this.f3823h = false;
        }
        b bVar6 = this.f3819d;
        int i5 = bVar6.f3858q;
        if (i5 == 1 || bVar6.f3859r <= 0) {
            z3 = false;
        } else {
            if (i5 != 2) {
                if (!((bVar6.f3842a.d(h()) || this.f3825j.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true)) {
                    z3 = false;
                }
            }
            z3 = true;
        }
        if (z3) {
            canvas.save();
            canvas.translate(i(), j());
            if (this.f3840y) {
                int iWidth = (int) (this.f3839x.width() - getBounds().width());
                int iHeight = (int) (this.f3839x.height() - getBounds().height());
                if (iWidth < 0 || iHeight < 0) {
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f3819d.f3859r * 2) + ((int) this.f3839x.width()) + iWidth, (this.f3819d.f3859r * 2) + ((int) this.f3839x.height()) + iHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                float f6 = (getBounds().left - this.f3819d.f3859r) - iWidth;
                float f7 = (getBounds().top - this.f3819d.f3859r) - iHeight;
                canvas2.translate(-f6, -f7);
                f(canvas2);
                canvas.drawBitmap(bitmapCreateBitmap, f6, f7, (Paint) null);
                bitmapCreateBitmap.recycle();
                canvas.restore();
            } else {
                f(canvas);
                canvas.restore();
            }
        }
        b bVar7 = this.f3819d;
        Paint.Style style = bVar7.f3863v;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            g(canvas, this.f3832q, this.f3825j, bVar7.f3842a, h());
        }
        if (m()) {
            Paint paint3 = this.f3833r;
            Path path = this.f3826k;
            i iVar2 = this.f3831p;
            this.f3828m.set(h());
            float fK2 = k();
            this.f3828m.inset(fK2, fK2);
            g(canvas, paint3, path, iVar2, this.f3828m);
        }
        this.f3832q.setAlpha(alpha);
        this.f3833r.setAlpha(alpha2);
    }

    public int e(int i3) {
        b bVar = this.f3819d;
        float f4 = bVar.f3856o + bVar.f3857p + bVar.f3855n;
        w1.a aVar = bVar.f3843b;
        if (aVar == null || !aVar.f4918a) {
            return i3;
        }
        if (!(b0.a.c(i3, 255) == aVar.f4920c)) {
            return i3;
        }
        float f5 = aVar.f4921d;
        float fMin = 0.0f;
        if (f5 > 0.0f && f4 > 0.0f) {
            fMin = Math.min(((((float) Math.log1p(f4 / f5)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        }
        return b0.a.c(u0.a.e(b0.a.c(i3, 255), aVar.f4919b, fMin), Color.alpha(i3));
    }

    public final void f(Canvas canvas) {
        if (this.f3822g.cardinality() > 0) {
            Log.w(f3818z, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f3819d.f3860s != 0) {
            canvas.drawPath(this.f3825j, this.f3834s.f3770a);
        }
        for (int i3 = 0; i3 < 4; i3++) {
            l.f fVar = this.f3820e[i3];
            f2.a aVar = this.f3834s;
            int i4 = this.f3819d.f3859r;
            Matrix matrix = l.f.f3927a;
            fVar.a(matrix, aVar, i4, canvas);
            this.f3821f[i3].a(matrix, this.f3834s, this.f3819d.f3859r, canvas);
        }
        if (this.f3840y) {
            int i5 = i();
            int iJ = j();
            canvas.translate(-i5, -iJ);
            canvas.drawPath(this.f3825j, A);
            canvas.translate(i5, iJ);
        }
    }

    public final void g(Canvas canvas, Paint paint, Path path, i iVar, RectF rectF) {
        if (!iVar.d(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = iVar.f3871f.a(rectF) * this.f3819d.f3852k;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f3819d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        b bVar = this.f3819d;
        if (bVar.f3858q == 2) {
            return;
        }
        if (bVar.f3842a.d(h())) {
            outline.setRoundRect(getBounds(), l() * this.f3819d.f3852k);
            return;
        }
        b(h(), this.f3825j);
        if (this.f3825j.isConvex() || Build.VERSION.SDK_INT >= 29) {
            try {
                outline.setConvexPath(this.f3825j);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f3819d.f3850i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f3829n.set(getBounds());
        b(h(), this.f3825j);
        this.f3830o.setPath(this.f3825j, this.f3829n);
        this.f3829n.op(this.f3830o, Region.Op.DIFFERENCE);
        return this.f3829n;
    }

    public RectF h() {
        this.f3827l.set(getBounds());
        return this.f3827l;
    }

    public int i() {
        b bVar = this.f3819d;
        return (int) (Math.sin(Math.toRadians(bVar.f3861t)) * ((double) bVar.f3860s));
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f3823h = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f3819d.f3848g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f3819d.f3847f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f3819d.f3846e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f3819d.f3845d) != null && colorStateList4.isStateful())));
    }

    public int j() {
        b bVar = this.f3819d;
        return (int) (Math.cos(Math.toRadians(bVar.f3861t)) * ((double) bVar.f3860s));
    }

    public final float k() {
        if (m()) {
            return this.f3833r.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    public float l() {
        return this.f3819d.f3842a.f3870e.a(h());
    }

    public final boolean m() {
        Paint.Style style = this.f3819d.f3863v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f3833r.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f3819d = new b(this.f3819d);
        return this;
    }

    public void n(Context context) {
        this.f3819d.f3843b = new w1.a(context);
        w();
    }

    public void o(float f4) {
        b bVar = this.f3819d;
        if (bVar.f3856o != f4) {
            bVar.f3856o = f4;
            w();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f3823h = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, z1.n.b
    public boolean onStateChange(int[] iArr) {
        boolean z3 = u(iArr) || v();
        if (z3) {
            invalidateSelf();
        }
        return z3;
    }

    public void p(ColorStateList colorStateList) {
        b bVar = this.f3819d;
        if (bVar.f3845d != colorStateList) {
            bVar.f3845d = colorStateList;
            onStateChange(getState());
        }
    }

    public void q(float f4) {
        b bVar = this.f3819d;
        if (bVar.f3852k != f4) {
            bVar.f3852k = f4;
            this.f3823h = true;
            invalidateSelf();
        }
    }

    public void r(float f4, int i3) {
        this.f3819d.f3853l = f4;
        invalidateSelf();
        t(ColorStateList.valueOf(i3));
    }

    public void s(float f4, ColorStateList colorStateList) {
        this.f3819d.f3853l = f4;
        invalidateSelf();
        t(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        b bVar = this.f3819d;
        if (bVar.f3854m != i3) {
            bVar.f3854m = i3;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3819d.f3844c = colorFilter;
        super.invalidateSelf();
    }

    @Override // g2.m
    public void setShapeAppearanceModel(i iVar) {
        this.f3819d.f3842a = iVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i3) {
        setTintList(ColorStateList.valueOf(i3));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f3819d.f3848g = colorStateList;
        v();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        b bVar = this.f3819d;
        if (bVar.f3849h != mode) {
            bVar.f3849h = mode;
            v();
            super.invalidateSelf();
        }
    }

    public void t(ColorStateList colorStateList) {
        b bVar = this.f3819d;
        if (bVar.f3846e != colorStateList) {
            bVar.f3846e = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean u(int[] iArr) {
        boolean z3;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f3819d.f3845d == null || color2 == (colorForState2 = this.f3819d.f3845d.getColorForState(iArr, (color2 = this.f3832q.getColor())))) {
            z3 = false;
        } else {
            this.f3832q.setColor(colorForState2);
            z3 = true;
        }
        if (this.f3819d.f3846e == null || color == (colorForState = this.f3819d.f3846e.getColorForState(iArr, (color = this.f3833r.getColor())))) {
            return z3;
        }
        this.f3833r.setColor(colorForState);
        return true;
    }

    public final boolean v() {
        PorterDuffColorFilter porterDuffColorFilter = this.f3837v;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f3838w;
        b bVar = this.f3819d;
        this.f3837v = d(bVar.f3848g, bVar.f3849h, this.f3832q, true);
        b bVar2 = this.f3819d;
        this.f3838w = d(bVar2.f3847f, bVar2.f3849h, this.f3833r, false);
        b bVar3 = this.f3819d;
        if (bVar3.f3862u) {
            this.f3834s.a(bVar3.f3848g.getColorForState(getState(), 0));
        }
        return (Objects.equals(porterDuffColorFilter, this.f3837v) && Objects.equals(porterDuffColorFilter2, this.f3838w)) ? false : true;
    }

    public final void w() {
        b bVar = this.f3819d;
        float f4 = bVar.f3856o + bVar.f3857p;
        bVar.f3859r = (int) Math.ceil(0.75f * f4);
        this.f3819d.f3860s = (int) Math.ceil(f4 * 0.25f);
        v();
        super.invalidateSelf();
    }

    public f(i iVar) {
        this(new b(iVar, null));
    }

    public f(b bVar) {
        j jVar;
        this.f3820e = new l.f[4];
        this.f3821f = new l.f[4];
        this.f3822g = new BitSet(8);
        this.f3824i = new Matrix();
        this.f3825j = new Path();
        this.f3826k = new Path();
        this.f3827l = new RectF();
        this.f3828m = new RectF();
        this.f3829n = new Region();
        this.f3830o = new Region();
        Paint paint = new Paint(1);
        this.f3832q = paint;
        Paint paint2 = new Paint(1);
        this.f3833r = paint2;
        this.f3834s = new f2.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            jVar = j.a.f3902a;
        } else {
            jVar = new j();
        }
        this.f3836u = jVar;
        this.f3839x = new RectF();
        this.f3840y = true;
        this.f3819d = bVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        Paint paint3 = A;
        paint3.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        v();
        u(getState());
        this.f3835t = new a();
    }

    public static final class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public i f3842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public w1.a f3843b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorFilter f3844c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ColorStateList f3845d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ColorStateList f3846e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ColorStateList f3847f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ColorStateList f3848g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public PorterDuff.Mode f3849h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Rect f3850i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f3851j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f3852k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f3853l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f3854m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f3855n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f3856o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f3857p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f3858q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f3859r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f3860s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f3861t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f3862u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Paint.Style f3863v;

        public b(i iVar, w1.a aVar) {
            this.f3845d = null;
            this.f3846e = null;
            this.f3847f = null;
            this.f3848g = null;
            this.f3849h = PorterDuff.Mode.SRC_IN;
            this.f3850i = null;
            this.f3851j = 1.0f;
            this.f3852k = 1.0f;
            this.f3854m = 255;
            this.f3855n = 0.0f;
            this.f3856o = 0.0f;
            this.f3857p = 0.0f;
            this.f3858q = 0;
            this.f3859r = 0;
            this.f3860s = 0;
            this.f3861t = 0;
            this.f3862u = false;
            this.f3863v = Paint.Style.FILL_AND_STROKE;
            this.f3842a = iVar;
            this.f3843b = null;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            f fVar = new f(this);
            fVar.f3823h = true;
            return fVar;
        }

        public b(b bVar) {
            this.f3845d = null;
            this.f3846e = null;
            this.f3847f = null;
            this.f3848g = null;
            this.f3849h = PorterDuff.Mode.SRC_IN;
            this.f3850i = null;
            this.f3851j = 1.0f;
            this.f3852k = 1.0f;
            this.f3854m = 255;
            this.f3855n = 0.0f;
            this.f3856o = 0.0f;
            this.f3857p = 0.0f;
            this.f3858q = 0;
            this.f3859r = 0;
            this.f3860s = 0;
            this.f3861t = 0;
            this.f3862u = false;
            this.f3863v = Paint.Style.FILL_AND_STROKE;
            this.f3842a = bVar.f3842a;
            this.f3843b = bVar.f3843b;
            this.f3853l = bVar.f3853l;
            this.f3844c = bVar.f3844c;
            this.f3845d = bVar.f3845d;
            this.f3846e = bVar.f3846e;
            this.f3849h = bVar.f3849h;
            this.f3848g = bVar.f3848g;
            this.f3854m = bVar.f3854m;
            this.f3851j = bVar.f3851j;
            this.f3860s = bVar.f3860s;
            this.f3858q = bVar.f3858q;
            this.f3862u = bVar.f3862u;
            this.f3852k = bVar.f3852k;
            this.f3855n = bVar.f3855n;
            this.f3856o = bVar.f3856o;
            this.f3857p = bVar.f3857p;
            this.f3859r = bVar.f3859r;
            this.f3861t = bVar.f3861t;
            this.f3847f = bVar.f3847f;
            this.f3863v = bVar.f3863v;
            if (bVar.f3850i != null) {
                this.f3850i = new Rect(bVar.f3850i);
            }
        }
    }
}

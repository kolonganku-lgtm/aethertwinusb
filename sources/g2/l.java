package g2;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public float f3905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f3906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public float f3907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public float f3908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f3909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public float f3910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<e> f3911g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<f> f3912h = new ArrayList();

    public static class a extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f3913b;

        public a(c cVar) {
            this.f3913b = cVar;
        }

        @Override // g2.l.f
        public void a(Matrix matrix, f2.a aVar, int i3, Canvas canvas) {
            c cVar = this.f3913b;
            float f4 = cVar.f3922f;
            float f5 = cVar.f3923g;
            c cVar2 = this.f3913b;
            RectF rectF = new RectF(cVar2.f3918b, cVar2.f3919c, cVar2.f3920d, cVar2.f3921e);
            boolean z3 = f5 < 0.0f;
            Path path = aVar.f3776g;
            if (z3) {
                int[] iArr = f2.a.f3768k;
                iArr[0] = 0;
                iArr[1] = aVar.f3775f;
                iArr[2] = aVar.f3774e;
                iArr[3] = aVar.f3773d;
            } else {
                path.rewind();
                path.moveTo(rectF.centerX(), rectF.centerY());
                path.arcTo(rectF, f4, f5);
                path.close();
                float f6 = -i3;
                rectF.inset(f6, f6);
                int[] iArr2 = f2.a.f3768k;
                iArr2[0] = 0;
                iArr2[1] = aVar.f3773d;
                iArr2[2] = aVar.f3774e;
                iArr2[3] = aVar.f3775f;
            }
            float fWidth = rectF.width() / 2.0f;
            if (fWidth <= 0.0f) {
                return;
            }
            float f7 = 1.0f - (i3 / fWidth);
            float[] fArr = f2.a.f3769l;
            fArr[1] = f7;
            fArr[2] = ((1.0f - f7) / 2.0f) + f7;
            aVar.f3771b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, f2.a.f3768k, fArr, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix);
            canvas.scale(1.0f, rectF.height() / rectF.width());
            if (!z3) {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
                canvas.drawPath(path, aVar.f3777h);
            }
            canvas.drawArc(rectF, f4, f5, true, aVar.f3771b);
            canvas.restore();
        }
    }

    public static class b extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f3914b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f3915c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f3916d;

        public b(d dVar, float f4, float f5) {
            this.f3914b = dVar;
            this.f3915c = f4;
            this.f3916d = f5;
        }

        @Override // g2.l.f
        public void a(Matrix matrix, f2.a aVar, int i3, Canvas canvas) {
            d dVar = this.f3914b;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(dVar.f3925c - this.f3916d, dVar.f3924b - this.f3915c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.f3915c, this.f3916d);
            matrix2.preRotate(b());
            Objects.requireNonNull(aVar);
            rectF.bottom += i3;
            rectF.offset(0.0f, -i3);
            int[] iArr = f2.a.f3766i;
            iArr[0] = aVar.f3775f;
            iArr[1] = aVar.f3774e;
            iArr[2] = aVar.f3773d;
            Paint paint = aVar.f3772c;
            float f4 = rectF.left;
            paint.setShader(new LinearGradient(f4, rectF.top, f4, rectF.bottom, iArr, f2.a.f3767j, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix2);
            canvas.drawRect(rectF, aVar.f3772c);
            canvas.restore();
        }

        public float b() {
            d dVar = this.f3914b;
            return (float) Math.toDegrees(Math.atan((dVar.f3925c - this.f3916d) / (dVar.f3924b - this.f3915c)));
        }
    }

    public static class c extends e {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final RectF f3917h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f3918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Deprecated
        public float f3919c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public float f3920d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public float f3921e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Deprecated
        public float f3922f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public float f3923g;

        public c(float f4, float f5, float f6, float f7) {
            this.f3918b = f4;
            this.f3919c = f5;
            this.f3920d = f6;
            this.f3921e = f7;
        }

        @Override // g2.l.e
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f3926a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f3917h;
            rectF.set(this.f3918b, this.f3919c, this.f3920d, this.f3921e);
            path.arcTo(rectF, this.f3922f, this.f3923g, false);
            path.transform(matrix);
        }
    }

    public static class d extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3924b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3925c;

        @Override // g2.l.e
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f3926a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f3924b, this.f3925c);
            path.transform(matrix);
        }
    }

    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f3926a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Matrix f3927a = new Matrix();

        public abstract void a(Matrix matrix, f2.a aVar, int i3, Canvas canvas);
    }

    public l() {
        e(0.0f, 0.0f, 270.0f, 0.0f);
    }

    public void a(float f4, float f5, float f6, float f7, float f8, float f9) {
        c cVar = new c(f4, f5, f6, f7);
        cVar.f3922f = f8;
        cVar.f3923g = f9;
        this.f3911g.add(cVar);
        a aVar = new a(cVar);
        float f10 = f8 + f9;
        boolean z3 = f9 < 0.0f;
        if (z3) {
            f8 = (f8 + 180.0f) % 360.0f;
        }
        float f11 = z3 ? (180.0f + f10) % 360.0f : f10;
        b(f8);
        this.f3912h.add(aVar);
        this.f3909e = f11;
        double d4 = f10;
        this.f3907c = (((f6 - f4) / 2.0f) * ((float) Math.cos(Math.toRadians(d4)))) + ((f4 + f6) * 0.5f);
        this.f3908d = (((f7 - f5) / 2.0f) * ((float) Math.sin(Math.toRadians(d4)))) + ((f5 + f7) * 0.5f);
    }

    public final void b(float f4) {
        float f5 = this.f3909e;
        if (f5 == f4) {
            return;
        }
        float f6 = ((f4 - f5) + 360.0f) % 360.0f;
        if (f6 > 180.0f) {
            return;
        }
        float f7 = this.f3907c;
        float f8 = this.f3908d;
        c cVar = new c(f7, f8, f7, f8);
        cVar.f3922f = this.f3909e;
        cVar.f3923g = f6;
        this.f3912h.add(new a(cVar));
        this.f3909e = f4;
    }

    public void c(Matrix matrix, Path path) {
        int size = this.f3911g.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f3911g.get(i3).a(matrix, path);
        }
    }

    public void d(float f4, float f5) {
        d dVar = new d();
        dVar.f3924b = f4;
        dVar.f3925c = f5;
        this.f3911g.add(dVar);
        b bVar = new b(dVar, this.f3907c, this.f3908d);
        float fB = bVar.b() + 270.0f;
        float fB2 = bVar.b() + 270.0f;
        b(fB);
        this.f3912h.add(bVar);
        this.f3909e = fB2;
        this.f3907c = f4;
        this.f3908d = f5;
    }

    public void e(float f4, float f5, float f6, float f7) {
        this.f3905a = f4;
        this.f3906b = f5;
        this.f3907c = f4;
        this.f3908d = f5;
        this.f3909e = f6;
        this.f3910f = (f6 + f7) % 360.0f;
        this.f3911g.clear();
        this.f3912h.clear();
    }
}

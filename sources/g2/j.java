package g2;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l[] f3890a = new l[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix[] f3891b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix[] f3892c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f3893d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f3894e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f3895f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f3896g = new l();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f3897h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f3898i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f3899j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Path f3900k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3901l = true;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f3902a = new j();
    }

    public interface b {
    }

    public j() {
        for (int i3 = 0; i3 < 4; i3++) {
            this.f3890a[i3] = new l();
            this.f3891b[i3] = new Matrix();
            this.f3892c[i3] = new Matrix();
        }
    }

    public void a(i iVar, float f4, RectF rectF, b bVar, Path path) {
        char c4;
        e eVar;
        c cVar;
        u.d dVar;
        path.rewind();
        this.f3894e.rewind();
        this.f3895f.rewind();
        this.f3895f.addRect(rectF, Path.Direction.CW);
        int i3 = 0;
        while (i3 < 4) {
            if (i3 == 1) {
                cVar = iVar.f3872g;
            } else if (i3 != 2) {
                cVar = i3 != 3 ? iVar.f3871f : iVar.f3870e;
            } else {
                cVar = iVar.f3873h;
            }
            if (i3 == 1) {
                dVar = iVar.f3868c;
            } else if (i3 != 2) {
                dVar = i3 != 3 ? iVar.f3867b : iVar.f3866a;
            } else {
                dVar = iVar.f3869d;
            }
            l lVar = this.f3890a[i3];
            Objects.requireNonNull(dVar);
            dVar.a(lVar, 90.0f, f4, cVar.a(rectF));
            int i4 = i3 + 1;
            float f5 = i4 * 90;
            this.f3891b[i3].reset();
            PointF pointF = this.f3893d;
            if (i3 == 1) {
                pointF.set(rectF.right, rectF.bottom);
            } else if (i3 == 2) {
                pointF.set(rectF.left, rectF.bottom);
            } else if (i3 != 3) {
                pointF.set(rectF.right, rectF.top);
            } else {
                pointF.set(rectF.left, rectF.top);
            }
            Matrix matrix = this.f3891b[i3];
            PointF pointF2 = this.f3893d;
            matrix.setTranslate(pointF2.x, pointF2.y);
            this.f3891b[i3].preRotate(f5);
            float[] fArr = this.f3897h;
            l[] lVarArr = this.f3890a;
            fArr[0] = lVarArr[i3].f3907c;
            fArr[1] = lVarArr[i3].f3908d;
            this.f3891b[i3].mapPoints(fArr);
            this.f3892c[i3].reset();
            Matrix matrix2 = this.f3892c[i3];
            float[] fArr2 = this.f3897h;
            matrix2.setTranslate(fArr2[0], fArr2[1]);
            this.f3892c[i3].preRotate(f5);
            i3 = i4;
        }
        int i5 = 0;
        while (i5 < 4) {
            float[] fArr3 = this.f3897h;
            l[] lVarArr2 = this.f3890a;
            fArr3[0] = lVarArr2[i5].f3905a;
            fArr3[1] = lVarArr2[i5].f3906b;
            this.f3891b[i5].mapPoints(fArr3);
            if (i5 == 0) {
                float[] fArr4 = this.f3897h;
                path.moveTo(fArr4[0], fArr4[1]);
            } else {
                float[] fArr5 = this.f3897h;
                path.lineTo(fArr5[0], fArr5[1]);
            }
            this.f3890a[i5].c(this.f3891b[i5], path);
            if (bVar != null) {
                l lVar2 = this.f3890a[i5];
                Matrix matrix3 = this.f3891b[i5];
                f.a aVar = (f.a) bVar;
                BitSet bitSet = f.this.f3822g;
                Objects.requireNonNull(lVar2);
                bitSet.set(i5, false);
                l.f[] fVarArr = f.this.f3820e;
                lVar2.b(lVar2.f3910f);
                fVarArr[i5] = new k(lVar2, new ArrayList(lVar2.f3912h), new Matrix(matrix3));
            }
            int i6 = i5 + 1;
            int i7 = i6 % 4;
            float[] fArr6 = this.f3897h;
            l[] lVarArr3 = this.f3890a;
            fArr6[0] = lVarArr3[i5].f3907c;
            fArr6[1] = lVarArr3[i5].f3908d;
            this.f3891b[i5].mapPoints(fArr6);
            float[] fArr7 = this.f3898i;
            l[] lVarArr4 = this.f3890a;
            fArr7[0] = lVarArr4[i7].f3905a;
            fArr7[1] = lVarArr4[i7].f3906b;
            this.f3891b[i7].mapPoints(fArr7);
            float[] fArr8 = this.f3897h;
            float f6 = fArr8[0];
            float[] fArr9 = this.f3898i;
            float fMax = Math.max(((float) Math.hypot(f6 - fArr9[0], fArr8[1] - fArr9[1])) - 0.001f, 0.0f);
            float[] fArr10 = this.f3897h;
            l[] lVarArr5 = this.f3890a;
            fArr10[0] = lVarArr5[i5].f3907c;
            fArr10[1] = lVarArr5[i5].f3908d;
            this.f3891b[i5].mapPoints(fArr10);
            float fAbs = (i5 == 1 || i5 == 3) ? Math.abs(rectF.centerX() - this.f3897h[0]) : Math.abs(rectF.centerY() - this.f3897h[1]);
            this.f3896g.e(0.0f, 0.0f, 270.0f, 0.0f);
            if (i5 == 1) {
                c4 = 3;
                eVar = iVar.f3876k;
            } else if (i5 != 2) {
                c4 = 3;
                eVar = i5 != 3 ? iVar.f3875j : iVar.f3874i;
            } else {
                c4 = 3;
                eVar = iVar.f3877l;
            }
            eVar.e(fMax, fAbs, f4, this.f3896g);
            this.f3899j.reset();
            this.f3896g.c(this.f3892c[i5], this.f3899j);
            if (this.f3901l && (b(this.f3899j, i5) || b(this.f3899j, i7))) {
                Path path2 = this.f3899j;
                path2.op(path2, this.f3895f, Path.Op.DIFFERENCE);
                float[] fArr11 = this.f3897h;
                l lVar3 = this.f3896g;
                fArr11[0] = lVar3.f3905a;
                fArr11[1] = lVar3.f3906b;
                this.f3892c[i5].mapPoints(fArr11);
                Path path3 = this.f3894e;
                float[] fArr12 = this.f3897h;
                path3.moveTo(fArr12[0], fArr12[1]);
                this.f3896g.c(this.f3892c[i5], this.f3894e);
            } else {
                this.f3896g.c(this.f3892c[i5], path);
            }
            if (bVar != null) {
                l lVar4 = this.f3896g;
                Matrix matrix4 = this.f3892c[i5];
                f.a aVar2 = (f.a) bVar;
                Objects.requireNonNull(lVar4);
                f.this.f3822g.set(i5 + 4, false);
                l.f[] fVarArr2 = f.this.f3821f;
                lVar4.b(lVar4.f3910f);
                fVarArr2[i5] = new k(lVar4, new ArrayList(lVar4.f3912h), new Matrix(matrix4));
            }
            i5 = i6;
        }
        path.close();
        this.f3894e.close();
        if (this.f3894e.isEmpty()) {
            return;
        }
        path.op(this.f3894e, Path.Op.UNION);
    }

    public final boolean b(Path path, int i3) {
        this.f3900k.reset();
        this.f3890a[i3].c(this.f3891b[i3], this.f3900k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f3900k.computeBounds(rectF, true);
        path.op(this.f3900k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }
}

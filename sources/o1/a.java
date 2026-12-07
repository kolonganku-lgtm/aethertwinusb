package o1;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import com.google.android.material.button.MaterialButton;
import g2.f;
import g2.i;
import g2.m;
import i0.o;
import i0.r;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButton f4500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f4501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f4508i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f4509j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f4510k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f4511l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f4512m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4513n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4514o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4515p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4516q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LayerDrawable f4517r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4518s;

    public a(MaterialButton materialButton, i iVar) {
        this.f4500a = materialButton;
        this.f4501b = iVar;
    }

    public m a() {
        LayerDrawable layerDrawable = this.f4517r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f4517r.getNumberOfLayers() > 2 ? (m) this.f4517r.getDrawable(2) : (m) this.f4517r.getDrawable(1);
    }

    public f b() {
        return c(false);
    }

    public final f c(boolean z3) {
        LayerDrawable layerDrawable = this.f4517r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (f) ((LayerDrawable) ((InsetDrawable) this.f4517r.getDrawable(0)).getDrawable()).getDrawable(!z3 ? 1 : 0);
    }

    public final f d() {
        return c(true);
    }

    public void e(i iVar) {
        this.f4501b = iVar;
        if (b() != null) {
            f fVarB = b();
            fVarB.f3819d.f3842a = iVar;
            fVarB.invalidateSelf();
        }
        if (d() != null) {
            f fVarD = d();
            fVarD.f3819d.f3842a = iVar;
            fVarD.invalidateSelf();
        }
        if (a() != null) {
            a().setShapeAppearanceModel(iVar);
        }
    }

    public final void f(int i3, int i4) {
        MaterialButton materialButton = this.f4500a;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = this.f4500a.getPaddingTop();
        int paddingEnd = this.f4500a.getPaddingEnd();
        int paddingBottom = this.f4500a.getPaddingBottom();
        int i5 = this.f4504e;
        int i6 = this.f4505f;
        this.f4505f = i4;
        this.f4504e = i3;
        if (!this.f4514o) {
            g();
        }
        this.f4500a.setPaddingRelative(paddingStart, (paddingTop + i3) - i5, paddingEnd, (paddingBottom + i4) - i6);
    }

    public final void g() {
        MaterialButton materialButton = this.f4500a;
        f fVar = new f(this.f4501b);
        fVar.n(this.f4500a.getContext());
        fVar.setTintList(this.f4509j);
        PorterDuff.Mode mode = this.f4508i;
        if (mode != null) {
            fVar.setTintMode(mode);
        }
        fVar.s(this.f4507h, this.f4510k);
        f fVar2 = new f(this.f4501b);
        fVar2.setTint(0);
        fVar2.r(this.f4507h, this.f4513n ? u0.a.d(this.f4500a, R.attr.colorSurface) : 0);
        f fVar3 = new f(this.f4501b);
        this.f4512m = fVar3;
        fVar3.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(e2.a.b(this.f4511l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{fVar2, fVar}), this.f4502c, this.f4504e, this.f4503d, this.f4505f), this.f4512m);
        this.f4517r = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        f fVarB = b();
        if (fVarB != null) {
            fVarB.o(this.f4518s);
        }
    }

    public final void h() {
        f fVarB = b();
        f fVarD = d();
        if (fVarB != null) {
            fVarB.s(this.f4507h, this.f4510k);
            if (fVarD != null) {
                fVarD.r(this.f4507h, this.f4513n ? u0.a.d(this.f4500a, R.attr.colorSurface) : 0);
            }
        }
    }
}

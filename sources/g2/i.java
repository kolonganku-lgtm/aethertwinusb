package g2;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import java.util.Objects;
import z1.q;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f3865m = new g(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u.d f3866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u.d f3867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u.d f3868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u.d f3869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f3870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f3871f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f3872g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f3873h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f3874i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f3875j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f3876k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f3877l;

    public i(b bVar, a aVar) {
        this.f3866a = bVar.f3878a;
        this.f3867b = bVar.f3879b;
        this.f3868c = bVar.f3880c;
        this.f3869d = bVar.f3881d;
        this.f3870e = bVar.f3882e;
        this.f3871f = bVar.f3883f;
        this.f3872g = bVar.f3884g;
        this.f3873h = bVar.f3885h;
        this.f3874i = bVar.f3886i;
        this.f3875j = bVar.f3887j;
        this.f3876k = bVar.f3888k;
        this.f3877l = bVar.f3889l;
    }

    public static b a(Context context, int i3, int i4, c cVar) {
        if (i4 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i3);
            i3 = i4;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, h1.a.E);
        try {
            int i5 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i6 = typedArrayObtainStyledAttributes.getInt(3, i5);
            int i7 = typedArrayObtainStyledAttributes.getInt(4, i5);
            int i8 = typedArrayObtainStyledAttributes.getInt(2, i5);
            int i9 = typedArrayObtainStyledAttributes.getInt(1, i5);
            c cVarC = c(typedArrayObtainStyledAttributes, 5, cVar);
            c cVarC2 = c(typedArrayObtainStyledAttributes, 8, cVarC);
            c cVarC3 = c(typedArrayObtainStyledAttributes, 9, cVarC);
            c cVarC4 = c(typedArrayObtainStyledAttributes, 7, cVarC);
            c cVarC5 = c(typedArrayObtainStyledAttributes, 6, cVarC);
            b bVar = new b();
            u.d dVarC = q.c(i6);
            bVar.f3878a = dVarC;
            b.b(dVarC);
            bVar.f3882e = cVarC2;
            u.d dVarC2 = q.c(i7);
            bVar.f3879b = dVarC2;
            b.b(dVarC2);
            bVar.f3883f = cVarC3;
            u.d dVarC3 = q.c(i8);
            bVar.f3880c = dVarC3;
            b.b(dVarC3);
            bVar.f3884g = cVarC4;
            u.d dVarC4 = q.c(i9);
            bVar.f3881d = dVarC4;
            b.b(dVarC4);
            bVar.f3885h = cVarC5;
            return bVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static b b(Context context, AttributeSet attributeSet, int i3, int i4, c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h1.a.f3952w, i3, i4);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, cVar);
    }

    public static c c(TypedArray typedArray, int i3, c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i3);
        if (typedValuePeekValue == null) {
            return cVar;
        }
        int i4 = typedValuePeekValue.type;
        if (i4 == 5) {
            return new g2.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        return i4 == 6 ? new g(typedValuePeekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public boolean d(RectF rectF) {
        boolean z3 = this.f3877l.getClass().equals(e.class) && this.f3875j.getClass().equals(e.class) && this.f3874i.getClass().equals(e.class) && this.f3876k.getClass().equals(e.class);
        float fA = this.f3870e.a(rectF);
        return z3 && ((this.f3871f.a(rectF) > fA ? 1 : (this.f3871f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f3873h.a(rectF) > fA ? 1 : (this.f3873h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f3872g.a(rectF) > fA ? 1 : (this.f3872g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f3867b instanceof h) && (this.f3866a instanceof h) && (this.f3868c instanceof h) && (this.f3869d instanceof h));
    }

    public i e(float f4) {
        b bVar = new b(this);
        bVar.c(f4);
        return bVar.a();
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public u.d f3878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public u.d f3879b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public u.d f3880c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public u.d f3881d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f3882e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c f3883f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public c f3884g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public c f3885h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public e f3886i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public e f3887j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public e f3888k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public e f3889l;

        public b() {
            this.f3878a = new h();
            this.f3879b = new h();
            this.f3880c = new h();
            this.f3881d = new h();
            this.f3882e = new g2.a(0.0f);
            this.f3883f = new g2.a(0.0f);
            this.f3884g = new g2.a(0.0f);
            this.f3885h = new g2.a(0.0f);
            this.f3886i = q.d();
            this.f3887j = q.d();
            this.f3888k = q.d();
            this.f3889l = q.d();
        }

        public static float b(u.d dVar) {
            if (dVar instanceof h) {
                Objects.requireNonNull((h) dVar);
                return -1.0f;
            }
            if (dVar instanceof d) {
                Objects.requireNonNull((d) dVar);
            }
            return -1.0f;
        }

        public i a() {
            return new i(this, null);
        }

        public b c(float f4) {
            this.f3882e = new g2.a(f4);
            this.f3883f = new g2.a(f4);
            this.f3884g = new g2.a(f4);
            this.f3885h = new g2.a(f4);
            return this;
        }

        public b d(float f4) {
            this.f3885h = new g2.a(f4);
            return this;
        }

        public b e(float f4) {
            this.f3884g = new g2.a(f4);
            return this;
        }

        public b f(float f4) {
            this.f3882e = new g2.a(f4);
            return this;
        }

        public b g(float f4) {
            this.f3883f = new g2.a(f4);
            return this;
        }

        public b(i iVar) {
            this.f3878a = new h();
            this.f3879b = new h();
            this.f3880c = new h();
            this.f3881d = new h();
            this.f3882e = new g2.a(0.0f);
            this.f3883f = new g2.a(0.0f);
            this.f3884g = new g2.a(0.0f);
            this.f3885h = new g2.a(0.0f);
            this.f3886i = q.d();
            this.f3887j = q.d();
            this.f3888k = q.d();
            this.f3889l = q.d();
            this.f3878a = iVar.f3866a;
            this.f3879b = iVar.f3867b;
            this.f3880c = iVar.f3868c;
            this.f3881d = iVar.f3869d;
            this.f3882e = iVar.f3870e;
            this.f3883f = iVar.f3871f;
            this.f3884g = iVar.f3872g;
            this.f3885h = iVar.f3873h;
            this.f3886i = iVar.f3874i;
            this.f3887j = iVar.f3875j;
            this.f3888k = iVar.f3876k;
            this.f3889l = iVar.f3877l;
        }
    }

    public i() {
        this.f3866a = new h();
        this.f3867b = new h();
        this.f3868c = new h();
        this.f3869d = new h();
        this.f3870e = new g2.a(0.0f);
        this.f3871f = new g2.a(0.0f);
        this.f3872g = new g2.a(0.0f);
        this.f3873h = new g2.a(0.0f);
        this.f3874i = q.d();
        this.f3875j = q.d();
        this.f3876k = q.d();
        this.f3877l = q.d();
    }
}

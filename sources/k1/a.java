package k1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import d2.c;
import g2.f;
import i0.o;
import i0.r;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;
import z1.n;
import z1.p;

/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable implements n.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakReference<Context> f4217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f4218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f4219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f4220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f4221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f4222i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f4223j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0060a f4224k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f4225l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4226m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4227n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f4228o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f4229p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f4230q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public WeakReference<View> f4231r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public WeakReference<FrameLayout> f4232s;

    public a(Context context) {
        d2.f fVar;
        Context context2;
        WeakReference<Context> weakReference = new WeakReference<>(context);
        this.f4217d = weakReference;
        p.c(context, p.f5414b, "Theme.MaterialComponents");
        Resources resources = context.getResources();
        this.f4220g = new Rect();
        this.f4218e = new f();
        this.f4221h = resources.getDimensionPixelSize(R.dimen.mtrl_badge_radius);
        this.f4223j = resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding);
        this.f4222i = resources.getDimensionPixelSize(R.dimen.mtrl_badge_with_text_radius);
        n nVar = new n(this);
        this.f4219f = nVar;
        nVar.f5406a.setTextAlign(Paint.Align.CENTER);
        this.f4224k = new C0060a(context);
        Context context3 = weakReference.get();
        if (context3 == null || nVar.f5411f == (fVar = new d2.f(context3, R.style.TextAppearance_MaterialComponents_Badge)) || (context2 = weakReference.get()) == null) {
            return;
        }
        nVar.b(fVar, context2);
        g();
    }

    @Override // z1.n.b
    public void a() {
        invalidateSelf();
    }

    public final String b() {
        if (d() <= this.f4227n) {
            return NumberFormat.getInstance().format(d());
        }
        Context context = this.f4217d.get();
        return context == null ? "" : context.getString(R.string.mtrl_exceed_max_badge_number_suffix, Integer.valueOf(this.f4227n), "+");
    }

    public FrameLayout c() {
        WeakReference<FrameLayout> weakReference = this.f4232s;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int d() {
        if (e()) {
            return this.f4224k.f4236g;
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || this.f4224k.f4235f == 0 || !isVisible()) {
            return;
        }
        this.f4218e.draw(canvas);
        if (e()) {
            Rect rect = new Rect();
            String strB = b();
            this.f4219f.f5406a.getTextBounds(strB, 0, strB.length(), rect);
            canvas.drawText(strB, this.f4225l, this.f4226m + (rect.height() / 2), this.f4219f.f5406a);
        }
    }

    public boolean e() {
        return this.f4224k.f4236g != -1;
    }

    public void f(View view, FrameLayout frameLayout) {
        this.f4231r = new WeakReference<>(view);
        this.f4232s = new WeakReference<>(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        g();
        invalidateSelf();
    }

    public final void g() {
        Context context = this.f4217d.get();
        WeakReference<View> weakReference = this.f4231r;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.f4220g);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<FrameLayout> weakReference2 = this.f4232s;
        FrameLayout frameLayout = weakReference2 != null ? weakReference2.get() : null;
        if (frameLayout != null) {
            if (frameLayout == null) {
                frameLayout = (ViewGroup) view.getParent();
            }
            frameLayout.offsetDescendantRectToMyCoords(view, rect2);
        }
        C0060a c0060a = this.f4224k;
        int i3 = c0060a.f4244o + c0060a.f4246q;
        int i4 = c0060a.f4241l;
        if (i4 == 8388691 || i4 == 8388693) {
            this.f4226m = rect2.bottom - i3;
        } else {
            this.f4226m = rect2.top + i3;
        }
        if (d() <= 9) {
            float f4 = !e() ? this.f4221h : this.f4222i;
            this.f4228o = f4;
            this.f4230q = f4;
            this.f4229p = f4;
        } else {
            float f5 = this.f4222i;
            this.f4228o = f5;
            this.f4230q = f5;
            this.f4229p = (this.f4219f.a(b()) / 2.0f) + this.f4223j;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(e() ? R.dimen.mtrl_badge_text_horizontal_edge_offset : R.dimen.mtrl_badge_horizontal_edge_offset);
        C0060a c0060a2 = this.f4224k;
        int i5 = c0060a2.f4243n + c0060a2.f4245p;
        int i6 = c0060a2.f4241l;
        if (i6 == 8388659 || i6 == 8388691) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            this.f4225l = view.getLayoutDirection() == 0 ? (rect2.left - this.f4229p) + dimensionPixelSize + i5 : ((rect2.right + this.f4229p) - dimensionPixelSize) - i5;
        } else {
            WeakHashMap<View, r> weakHashMap2 = o.f4062a;
            this.f4225l = view.getLayoutDirection() == 0 ? ((rect2.right + this.f4229p) - dimensionPixelSize) - i5 : (rect2.left - this.f4229p) + dimensionPixelSize + i5;
        }
        Rect rect3 = this.f4220g;
        float f6 = this.f4225l;
        float f7 = this.f4226m;
        float f8 = this.f4229p;
        float f9 = this.f4230q;
        rect3.set((int) (f6 - f8), (int) (f7 - f9), (int) (f6 + f8), (int) (f7 + f9));
        f fVar = this.f4218e;
        fVar.f3819d.f3842a = fVar.f3819d.f3842a.e(this.f4228o);
        fVar.invalidateSelf();
        if (rect.equals(this.f4220g)) {
            return;
        }
        this.f4218e.setBounds(this.f4220g);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f4224k.f4235f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f4220g.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f4220g.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, z1.n.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        this.f4224k.f4235f = i3;
        this.f4219f.f5406a.setAlpha(i3);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    /* JADX INFO: renamed from: k1.a$a, reason: collision with other inner class name */
    public static final class C0060a implements Parcelable {
        public static final Parcelable.Creator<C0060a> CREATOR = new C0061a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4233d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4234e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f4235f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f4236g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f4237h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public CharSequence f4238i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f4239j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f4240k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f4241l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f4242m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f4243n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f4244o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f4245p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f4246q;

        /* JADX INFO: renamed from: k1.a$a$a, reason: collision with other inner class name */
        public static class C0061a implements Parcelable.Creator<C0060a> {
            @Override // android.os.Parcelable.Creator
            public C0060a createFromParcel(Parcel parcel) {
                return new C0060a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public C0060a[] newArray(int i3) {
                return new C0060a[i3];
            }
        }

        public C0060a(Context context) {
            this.f4235f = 255;
            this.f4236g = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.TextAppearance_MaterialComponents_Badge, h1.a.H);
            typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList colorStateListA = c.a(context, typedArrayObtainStyledAttributes, 3);
            c.a(context, typedArrayObtainStyledAttributes, 4);
            c.a(context, typedArrayObtainStyledAttributes, 5);
            typedArrayObtainStyledAttributes.getInt(2, 0);
            typedArrayObtainStyledAttributes.getInt(1, 1);
            int i3 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
            typedArrayObtainStyledAttributes.getResourceId(i3, 0);
            typedArrayObtainStyledAttributes.getString(i3);
            typedArrayObtainStyledAttributes.getBoolean(14, false);
            c.a(context, typedArrayObtainStyledAttributes, 6);
            typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(R.style.TextAppearance_MaterialComponents_Badge, h1.a.f3953x);
            typedArrayObtainStyledAttributes2.hasValue(0);
            typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes2.recycle();
            this.f4234e = colorStateListA.getDefaultColor();
            this.f4238i = context.getString(R.string.mtrl_badge_numberless_content_description);
            this.f4239j = R.plurals.mtrl_badge_content_description;
            this.f4240k = R.string.mtrl_exceed_max_badge_number_content_description;
            this.f4242m = true;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.f4233d);
            parcel.writeInt(this.f4234e);
            parcel.writeInt(this.f4235f);
            parcel.writeInt(this.f4236g);
            parcel.writeInt(this.f4237h);
            parcel.writeString(this.f4238i.toString());
            parcel.writeInt(this.f4239j);
            parcel.writeInt(this.f4241l);
            parcel.writeInt(this.f4243n);
            parcel.writeInt(this.f4244o);
            parcel.writeInt(this.f4245p);
            parcel.writeInt(this.f4246q);
            parcel.writeInt(this.f4242m ? 1 : 0);
        }

        public C0060a(Parcel parcel) {
            this.f4235f = 255;
            this.f4236g = -1;
            this.f4233d = parcel.readInt();
            this.f4234e = parcel.readInt();
            this.f4235f = parcel.readInt();
            this.f4236g = parcel.readInt();
            this.f4237h = parcel.readInt();
            this.f4238i = parcel.readString();
            this.f4239j = parcel.readInt();
            this.f4241l = parcel.readInt();
            this.f4243n = parcel.readInt();
            this.f4244o = parcel.readInt();
            this.f4245p = parcel.readInt();
            this.f4246q = parcel.readInt();
            this.f4242m = parcel.readInt() != 0;
        }
    }
}

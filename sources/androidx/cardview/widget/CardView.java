package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import n.b;
import n.c;
import n.d;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f882k = {R.attr.colorBackground};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c f883l = new n.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f889i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f890j;

    public class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Drawable f891a;

        public a() {
        }

        public boolean a() {
            return CardView.this.getPreventCornerOverlap();
        }

        public void b(int i3, int i4, int i5, int i6) {
            CardView.this.f889i.set(i3, i4, i5, i6);
            CardView cardView = CardView.this;
            Rect rect = cardView.f888h;
            CardView.super.setPadding(i3 + rect.left, i4 + rect.top, i5 + rect.right, i6 + rect.bottom);
        }
    }

    public CardView(Context context, AttributeSet attributeSet) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, xyz.aethersx2.custom.R.attr.cardViewStyle);
        Rect rect = new Rect();
        this.f888h = rect;
        this.f889i = new Rect();
        a aVar = new a();
        this.f890j = aVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.a.f4345a, xyz.aethersx2.custom.R.attr.cardViewStyle, xyz.aethersx2.custom.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f882k);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(xyz.aethersx2.custom.R.color.cardview_light_background) : getResources().getColor(xyz.aethersx2.custom.R.color.cardview_dark_background));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.f884d = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.f885e = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f886f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f887g = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        n.a aVar2 = (n.a) f883l;
        d dVar = new d(colorStateListValueOf, dimension);
        aVar.f891a = dVar;
        setBackgroundDrawable(dVar);
        setClipToOutline(true);
        setElevation(dimension2);
        aVar2.d(aVar, dimension3);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((n.a) f883l).a(this.f890j).f4388h;
    }

    public float getCardElevation() {
        return CardView.this.getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f888h.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f888h.left;
    }

    public int getContentPaddingRight() {
        return this.f888h.right;
    }

    public int getContentPaddingTop() {
        return this.f888h.top;
    }

    public float getMaxCardElevation() {
        return ((n.a) f883l).b(this.f890j);
    }

    public boolean getPreventCornerOverlap() {
        return this.f885e;
    }

    public float getRadius() {
        return ((n.a) f883l).c(this.f890j);
    }

    public boolean getUseCompatPadding() {
        return this.f884d;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
    }

    public void setCardBackgroundColor(int i3) {
        c cVar = f883l;
        b bVar = this.f890j;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i3);
        d dVarA = ((n.a) cVar).a(bVar);
        dVarA.b(colorStateListValueOf);
        dVarA.invalidateSelf();
    }

    public void setCardElevation(float f4) {
        CardView.this.setElevation(f4);
    }

    public void setMaxCardElevation(float f4) {
        ((n.a) f883l).d(this.f890j, f4);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i3) {
        this.f887g = i3;
        super.setMinimumHeight(i3);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i3) {
        this.f886f = i3;
        super.setMinimumWidth(i3);
    }

    @Override // android.view.View
    public void setPadding(int i3, int i4, int i5, int i6) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i3, int i4, int i5, int i6) {
    }

    public void setPreventCornerOverlap(boolean z3) {
        if (z3 != this.f885e) {
            this.f885e = z3;
            c cVar = f883l;
            b bVar = this.f890j;
            n.a aVar = (n.a) cVar;
            aVar.d(bVar, aVar.a(bVar).f4385e);
        }
    }

    public void setRadius(float f4) {
        d dVarA = ((n.a) f883l).a(this.f890j);
        if (f4 == dVarA.f4381a) {
            return;
        }
        dVarA.f4381a = f4;
        dVarA.c(null);
        dVarA.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z3) {
        if (this.f884d != z3) {
            this.f884d = z3;
            c cVar = f883l;
            b bVar = this.f890j;
            n.a aVar = (n.a) cVar;
            aVar.d(bVar, aVar.a(bVar).f4385e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        d dVarA = ((n.a) f883l).a(this.f890j);
        dVarA.b(colorStateList);
        dVarA.invalidateSelf();
    }
}

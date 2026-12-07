package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.Objects;
import u.e;

/* JADX INFO: loaded from: classes.dex */
public class c extends ViewGroup {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f1075d;

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public b getConstraintSet() {
        if (this.f1075d == null) {
            this.f1075d = new b();
        }
        b bVar = this.f1075d;
        Objects.requireNonNull(bVar);
        int childCount = getChildCount();
        bVar.f978c.clear();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            a aVar = (a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (bVar.f977b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!bVar.f978c.containsKey(Integer.valueOf(id))) {
                bVar.f978c.put(Integer.valueOf(id), new b.a());
            }
            b.a aVar2 = bVar.f978c.get(Integer.valueOf(id));
            if (aVar2 != null) {
                if (childAt instanceof androidx.constraintlayout.widget.a) {
                    androidx.constraintlayout.widget.a aVar3 = (androidx.constraintlayout.widget.a) childAt;
                    aVar2.c(id, aVar);
                    if (aVar3 instanceof Barrier) {
                        b.C0012b c0012b = aVar2.f982d;
                        c0012b.f1014h0 = 1;
                        Barrier barrier = (Barrier) aVar3;
                        c0012b.f1010f0 = barrier.getType();
                        aVar2.f982d.f1016i0 = barrier.getReferencedIds();
                        aVar2.f982d.f1012g0 = barrier.getMargin();
                    }
                }
                aVar2.c(id, aVar);
            }
        }
        return this.f1075d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.a(layoutParams);
    }

    public static class a extends ConstraintLayout.a {
        public float A0;
        public float B0;
        public float C0;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public float f1076q0;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        public boolean f1077r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        public float f1078s0;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        public float f1079t0;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        public float f1080u0;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        public float f1081v0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public float f1082w0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        public float f1083x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        public float f1084y0;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        public float f1085z0;

        public a(int i3, int i4) {
            super(i3, i4);
            this.f1076q0 = 1.0f;
            this.f1077r0 = false;
            this.f1078s0 = 0.0f;
            this.f1079t0 = 0.0f;
            this.f1080u0 = 0.0f;
            this.f1081v0 = 0.0f;
            this.f1082w0 = 1.0f;
            this.f1083x0 = 1.0f;
            this.f1084y0 = 0.0f;
            this.f1085z0 = 0.0f;
            this.A0 = 0.0f;
            this.B0 = 0.0f;
            this.C0 = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1076q0 = 1.0f;
            this.f1077r0 = false;
            this.f1078s0 = 0.0f;
            this.f1079t0 = 0.0f;
            this.f1080u0 = 0.0f;
            this.f1081v0 = 0.0f;
            this.f1082w0 = 1.0f;
            this.f1083x0 = 1.0f;
            this.f1084y0 = 0.0f;
            this.f1085z0 = 0.0f;
            this.A0 = 0.0f;
            this.B0 = 0.0f;
            this.C0 = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.f4883d);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 15) {
                    this.f1076q0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1076q0);
                } else if (index == 28) {
                    this.f1078s0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1078s0);
                    this.f1077r0 = true;
                } else if (index == 23) {
                    this.f1080u0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1080u0);
                } else if (index == 24) {
                    this.f1081v0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1081v0);
                } else if (index == 22) {
                    this.f1079t0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1079t0);
                } else if (index == 20) {
                    this.f1082w0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1082w0);
                } else if (index == 21) {
                    this.f1083x0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1083x0);
                } else if (index == 16) {
                    this.f1084y0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1084y0);
                } else if (index == 17) {
                    this.f1085z0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1085z0);
                } else if (index == 18) {
                    this.A0 = typedArrayObtainStyledAttributes.getFloat(index, this.A0);
                } else if (index == 19) {
                    this.B0 = typedArrayObtainStyledAttributes.getFloat(index, this.B0);
                } else if (index == 27) {
                    this.C0 = typedArrayObtainStyledAttributes.getFloat(index, this.C0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}

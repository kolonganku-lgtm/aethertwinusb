package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import i0.o;
import i0.r;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.c<View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3255a;

    public class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ View f3256d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f3257e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ x1.a f3258f;

        public a(View view, int i3, x1.a aVar) {
            this.f3256d = view;
            this.f3257e = i3;
            this.f3258f = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f3256d.getViewTreeObserver().removeOnPreDrawListener(this);
            ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
            if (expandableBehavior.f3255a == this.f3257e) {
                x1.a aVar = this.f3258f;
                expandableBehavior.t((View) aVar, this.f3256d, aVar.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f3255a = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        x1.a aVar = (x1.a) view2;
        if (!s(aVar.a())) {
            return false;
        }
        this.f3255a = aVar.a() ? 1 : 2;
        return t((View) aVar, view, aVar.a(), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, View view, int i3) {
        x1.a aVar;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        if (!view.isLaidOut()) {
            List<View> listE = coordinatorLayout.e(view);
            int size = listE.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    aVar = null;
                    break;
                }
                View view2 = listE.get(i4);
                if (b(coordinatorLayout, view, view2)) {
                    aVar = (x1.a) view2;
                    break;
                }
                i4++;
            }
            if (aVar != null && s(aVar.a())) {
                int i5 = aVar.a() ? 1 : 2;
                this.f3255a = i5;
                view.getViewTreeObserver().addOnPreDrawListener(new a(view, i5, aVar));
            }
        }
        return false;
    }

    public final boolean s(boolean z3) {
        if (!z3) {
            return this.f3255a == 1;
        }
        int i3 = this.f3255a;
        return i3 == 0 || i3 == 2;
    }

    public abstract boolean t(View view, View view2, boolean z3, boolean z4);

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3255a = 0;
    }
}

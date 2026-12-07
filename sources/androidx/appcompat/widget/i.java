package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CompoundButton f679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f680b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f681c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f682d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f683e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f684f;

    public i(CompoundButton compoundButton) {
        this.f679a = compoundButton;
    }

    public void a() {
        Drawable buttonDrawable = this.f679a.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.f682d || this.f683e) {
                Drawable drawableMutate = buttonDrawable.mutate();
                if (this.f682d) {
                    drawableMutate.setTintList(this.f680b);
                }
                if (this.f683e) {
                    drawableMutate.setTintMode(this.f681c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f679a.getDrawableState());
                }
                this.f679a.setButtonDrawable(drawableMutate);
            }
        }
    }

    public void b(AttributeSet attributeSet, int i3) {
        int iL;
        int iL2;
        Context context = this.f679a.getContext();
        int[] iArr = d.b.f3293l;
        b1 b1VarQ = b1.q(context, attributeSet, iArr, i3, 0);
        CompoundButton compoundButton = this.f679a;
        i0.o.o(compoundButton, compoundButton.getContext(), iArr, attributeSet, b1VarQ.f594b, i3, 0);
        boolean z3 = true;
        try {
            if (!b1VarQ.o(1) || (iL2 = b1VarQ.l(1, 0)) == 0) {
                z3 = false;
            } else {
                try {
                    CompoundButton compoundButton2 = this.f679a;
                    compoundButton2.setButtonDrawable(f.a.a(compoundButton2.getContext(), iL2));
                } catch (Resources.NotFoundException unused) {
                    z3 = false;
                }
            }
            if (!z3 && b1VarQ.o(0) && (iL = b1VarQ.l(0, 0)) != 0) {
                CompoundButton compoundButton3 = this.f679a;
                compoundButton3.setButtonDrawable(f.a.a(compoundButton3.getContext(), iL));
            }
            if (b1VarQ.o(2)) {
                this.f679a.setButtonTintList(b1VarQ.c(2));
            }
            if (b1VarQ.o(3)) {
                this.f679a.setButtonTintMode(f0.c(b1VarQ.j(3, -1), null));
            }
        } finally {
            b1VarQ.f594b.recycle();
        }
    }
}

package i0;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class q extends o.b<Boolean> {
    public q(int i3, Class cls, int i4) {
        super(i3, cls, i4);
    }

    @Override // i0.o.b
    public Boolean b(View view) {
        return Boolean.valueOf(view.isAccessibilityHeading());
    }

    @Override // i0.o.b
    public void c(View view, Boolean bool) {
        view.setAccessibilityHeading(bool.booleanValue());
    }

    @Override // i0.o.b
    public boolean f(Boolean bool, Boolean bool2) {
        return !a(bool, bool2);
    }
}

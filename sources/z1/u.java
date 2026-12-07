package z1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AppCompatCustomView"})
public class u extends ImageButton {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5421d;

    public u(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f5421d = getVisibility();
    }

    public final void b(int i3, boolean z3) {
        super.setVisibility(i3);
        if (z3) {
            this.f5421d = i3;
        }
    }

    public final int getUserSetVisibility() {
        return this.f5421d;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        this.f5421d = i3;
    }

    public u(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f5421d = getVisibility();
    }
}

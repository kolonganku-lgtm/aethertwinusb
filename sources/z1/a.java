package z1;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes.dex */
public class a extends i0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckableImageButton f5322d;

    public a(CheckableImageButton checkableImageButton) {
        this.f5322d = checkableImageButton;
    }

    @Override // i0.a
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f4033a.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setChecked(this.f5322d.isChecked());
    }

    @Override // i0.a
    public void d(View view, j0.b bVar) {
        this.f4033a.onInitializeAccessibilityNodeInfo(view, bVar.f4163a);
        bVar.f4163a.setCheckable(this.f5322d.f3019g);
        bVar.f4163a.setChecked(this.f5322d.isChecked());
    }
}

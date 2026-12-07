package k2;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextInputLayout f4256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f4257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CheckableImageButton f4258c;

    public k(TextInputLayout textInputLayout) {
        this.f4256a = textInputLayout;
        this.f4257b = textInputLayout.getContext();
        this.f4258c = textInputLayout.getEndIconView();
    }

    public abstract void a();

    public boolean b(int i3) {
        return true;
    }

    public void c(boolean z3) {
    }
}

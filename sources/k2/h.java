package k2;

import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;

/* JADX INFO: loaded from: classes.dex */
public class h implements View.OnTouchListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AutoCompleteTextView f4252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.b f4253e;

    public h(com.google.android.material.textfield.b bVar, AutoCompleteTextView autoCompleteTextView) {
        this.f4253e = bVar;
        this.f4252d = autoCompleteTextView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (this.f4253e.i()) {
                this.f4253e.f3192i = false;
            }
            com.google.android.material.textfield.b.g(this.f4253e, this.f4252d);
        }
        return false;
    }
}

package j0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f4161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4162f;

    public a(int i3, b bVar, int i4) {
        this.f4160d = i3;
        this.f4161e = bVar;
        this.f4162f = i4;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f4160d);
        b bVar = this.f4161e;
        bVar.f4163a.performAction(this.f4162f, bundle);
    }
}

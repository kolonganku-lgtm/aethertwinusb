package d2;

import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public class e extends k.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextPaint f3324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k.c f3325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f3326c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, TextPaint textPaint, k.c cVar) {
        super(2);
        this.f3326c = fVar;
        this.f3324a = textPaint;
        this.f3325b = cVar;
    }

    @Override // k.c
    public void c(int i3) {
        this.f3325b.c(i3);
    }

    @Override // k.c
    public void d(Typeface typeface, boolean z3) {
        this.f3326c.g(this.f3324a, typeface);
        this.f3325b.d(typeface, z3);
    }
}

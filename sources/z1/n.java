package z1;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f5408c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WeakReference<b> f5410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d2.f f5411f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f5406a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k.c f5407b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5409d = true;

    public class a extends k.c {
        public a() {
            super(2);
        }

        @Override // k.c
        public void c(int i3) {
            n nVar = n.this;
            nVar.f5409d = true;
            b bVar = nVar.f5410e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // k.c
        public void d(Typeface typeface, boolean z3) {
            if (z3) {
                return;
            }
            n nVar = n.this;
            nVar.f5409d = true;
            b bVar = nVar.f5410e.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public n(b bVar) {
        this.f5410e = new WeakReference<>(null);
        this.f5410e = new WeakReference<>(bVar);
    }

    public float a(String str) {
        if (!this.f5409d) {
            return this.f5408c;
        }
        float fMeasureText = str == null ? 0.0f : this.f5406a.measureText((CharSequence) str, 0, str.length());
        this.f5408c = fMeasureText;
        this.f5409d = false;
        return fMeasureText;
    }

    public void b(d2.f fVar, Context context) {
        if (this.f5411f != fVar) {
            this.f5411f = fVar;
            if (fVar != null) {
                fVar.f(context, this.f5406a, this.f5407b);
                b bVar = this.f5410e.get();
                if (bVar != null) {
                    this.f5406a.drawableState = bVar.getState();
                }
                fVar.e(context, this.f5406a, this.f5407b);
                this.f5409d = true;
            }
            b bVar2 = this.f5410e.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }
}

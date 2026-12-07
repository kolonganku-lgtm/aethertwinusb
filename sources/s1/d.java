package s1;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import z1.q;

/* JADX INFO: loaded from: classes.dex */
public interface d {

    public static class b implements TypeEvaluator<e> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final TypeEvaluator<e> f4820b = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f4821a = new e(null);

        @Override // android.animation.TypeEvaluator
        public e evaluate(float f4, e eVar, e eVar2) {
            e eVar3 = eVar;
            e eVar4 = eVar2;
            e eVar5 = this.f4821a;
            float fM = q.m(eVar3.f4824a, eVar4.f4824a, f4);
            float fM2 = q.m(eVar3.f4825b, eVar4.f4825b, f4);
            float fM3 = q.m(eVar3.f4826c, eVar4.f4826c, f4);
            eVar5.f4824a = fM;
            eVar5.f4825b = fM2;
            eVar5.f4826c = fM3;
            return this.f4821a;
        }
    }

    public static class c extends Property<d, e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Property<d, e> f4822a = new c("circularReveal");

        public c(String str) {
            super(e.class, str);
        }

        @Override // android.util.Property
        public e get(d dVar) {
            return dVar.getRevealInfo();
        }

        @Override // android.util.Property
        public void set(d dVar, e eVar) {
            dVar.setRevealInfo(eVar);
        }
    }

    /* JADX INFO: renamed from: s1.d$d, reason: collision with other inner class name */
    public static class C0078d extends Property<d, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Property<d, Integer> f4823a = new C0078d("circularRevealScrimColor");

        public C0078d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        public Integer get(d dVar) {
            return Integer.valueOf(dVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        public void set(d dVar, Integer num) {
            dVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f4824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f4825b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f4826c;

        public e() {
        }

        public e(a aVar) {
        }

        public e(float f4, float f5, float f6) {
            this.f4824a = f4;
            this.f4825b = f5;
            this.f4826c = f6;
        }
    }

    void a();

    void b();

    int getCircularRevealScrimColor();

    e getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i3);

    void setRevealInfo(e eVar);
}

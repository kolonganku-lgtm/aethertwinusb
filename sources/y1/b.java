package y1;

import android.animation.FloatEvaluator;
import android.animation.TypeEvaluator;

/* JADX INFO: loaded from: classes.dex */
public class b implements TypeEvaluator<Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FloatEvaluator f5260a = new FloatEvaluator();

    public b(com.google.android.material.floatingactionbutton.d dVar) {
    }

    @Override // android.animation.TypeEvaluator
    public Float evaluate(float f4, Float f5, Float f6) {
        float fFloatValue = this.f5260a.evaluate(f4, (Number) f5, (Number) f6).floatValue();
        if (fFloatValue < 0.1f) {
            fFloatValue = 0.0f;
        }
        return Float.valueOf(fFloatValue);
    }
}

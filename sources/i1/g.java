package i1;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o.h<String, h> f4120a = new o.h<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o.h<String, PropertyValuesHolder[]> f4121b = new o.h<>();

    public static g a(Context context, TypedArray typedArray, int i3) {
        int resourceId;
        if (!typedArray.hasValue(i3) || (resourceId = typedArray.getResourceId(i3, 0)) == 0) {
            return null;
        }
        return b(context, resourceId);
    }

    public static g b(Context context, int i3) {
        try {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i3);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                return c(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
            }
            if (animatorLoadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return c(arrayList);
        } catch (Exception e4) {
            StringBuilder sbA = android.support.v4.media.b.a("Can't load animation resource ID #0x");
            sbA.append(Integer.toHexString(i3));
            Log.w("MotionSpec", sbA.toString(), e4);
            return null;
        }
    }

    public static g c(List<Animator> list) {
        g gVar = new g();
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Animator animator = list.get(i3);
            if (!(animator instanceof ObjectAnimator)) {
                throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
            }
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            gVar.f4121b.put(objectAnimator.getPropertyName(), objectAnimator.getValues());
            String propertyName = objectAnimator.getPropertyName();
            long startDelay = objectAnimator.getStartDelay();
            long duration = objectAnimator.getDuration();
            TimeInterpolator interpolator = objectAnimator.getInterpolator();
            if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
                interpolator = a.f4109b;
            } else if (interpolator instanceof AccelerateInterpolator) {
                interpolator = a.f4110c;
            } else if (interpolator instanceof DecelerateInterpolator) {
                interpolator = a.f4111d;
            }
            h hVar = new h(startDelay, duration, interpolator);
            hVar.f4125d = objectAnimator.getRepeatCount();
            hVar.f4126e = objectAnimator.getRepeatMode();
            gVar.f4120a.put(propertyName, hVar);
        }
        return gVar;
    }

    public h d(String str) {
        if (this.f4120a.getOrDefault(str, null) != null) {
            return this.f4120a.getOrDefault(str, null);
        }
        throw new IllegalArgumentException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            return this.f4120a.equals(((g) obj).f4120a);
        }
        return false;
    }

    public int hashCode() {
        return this.f4120a.hashCode();
    }

    public String toString() {
        return '\n' + g.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f4120a + "}\n";
    }
}

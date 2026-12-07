package i1;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f4122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TimeInterpolator f4124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4126e;

    public h(long j3, long j4) {
        this.f4122a = 0L;
        this.f4123b = 300L;
        this.f4124c = null;
        this.f4125d = 0;
        this.f4126e = 1;
        this.f4122a = j3;
        this.f4123b = j4;
    }

    public void a(Animator animator) {
        animator.setStartDelay(this.f4122a);
        animator.setDuration(this.f4123b);
        animator.setInterpolator(b());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.f4125d);
            valueAnimator.setRepeatMode(this.f4126e);
        }
    }

    public TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.f4124c;
        return timeInterpolator != null ? timeInterpolator : a.f4109b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f4122a == hVar.f4122a && this.f4123b == hVar.f4123b && this.f4125d == hVar.f4125d && this.f4126e == hVar.f4126e) {
            return b().getClass().equals(hVar.b().getClass());
        }
        return false;
    }

    public int hashCode() {
        long j3 = this.f4122a;
        long j4 = this.f4123b;
        return ((((b().getClass().hashCode() + (((((int) (j3 ^ (j3 >>> 32))) * 31) + ((int) ((j4 >>> 32) ^ j4))) * 31)) * 31) + this.f4125d) * 31) + this.f4126e;
    }

    public String toString() {
        return '\n' + h.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + this.f4122a + " duration: " + this.f4123b + " interpolator: " + b().getClass() + " repeatCount: " + this.f4125d + " repeatMode: " + this.f4126e + "}\n";
    }

    public h(long j3, long j4, TimeInterpolator timeInterpolator) {
        this.f4122a = 0L;
        this.f4123b = 300L;
        this.f4124c = null;
        this.f4125d = 0;
        this.f4126e = 1;
        this.f4122a = j3;
        this.f4123b = j4;
        this.f4124c = timeInterpolator;
    }
}

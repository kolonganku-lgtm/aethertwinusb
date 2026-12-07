package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class u {
    public static a a(Context context, n nVar, boolean z3, boolean z4) {
        int iN;
        int i3;
        n.b bVar = nVar.K;
        boolean z5 = false;
        int i4 = bVar == null ? 0 : bVar.f1435h;
        if (z4) {
            iN = z3 ? nVar.w() : nVar.x();
        } else {
            iN = z3 ? nVar.n() : nVar.q();
        }
        nVar.i0(0, 0, 0, 0);
        ViewGroup viewGroup = nVar.G;
        if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
            nVar.G.setTag(R.id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = nVar.G;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        if (iN == 0 && i4 != 0) {
            if (i4 == 4097) {
                i3 = z3 ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
            } else if (i4 == 4099) {
                i3 = z3 ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit;
            } else if (i4 != 8194) {
                i3 = -1;
            } else {
                i3 = z3 ? R.animator.fragment_close_enter : R.animator.fragment_close_exit;
            }
            iN = i3;
        }
        if (iN != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iN));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iN);
                    if (animationLoadAnimation != null) {
                        return new a(animationLoadAnimation);
                    }
                    z5 = true;
                } catch (Resources.NotFoundException e4) {
                    throw e4;
                } catch (RuntimeException unused) {
                }
            }
            if (!z5) {
                try {
                    Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iN);
                    if (animatorLoadAnimator != null) {
                        return new a(animatorLoadAnimator);
                    }
                } catch (RuntimeException e5) {
                    if (zEquals) {
                        throw e5;
                    }
                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iN);
                    if (animationLoadAnimation2 != null) {
                        return new a(animationLoadAnimation2);
                    }
                }
            }
        }
        return null;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animation f1520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Animator f1521b;

        public a(Animation animation) {
            this.f1520a = animation;
            this.f1521b = null;
        }

        public a(Animator animator) {
            this.f1520a = null;
            this.f1521b = animator;
        }
    }

    public static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ViewGroup f1522d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final View f1523e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f1524f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f1525g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f1526h;

        public b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f1526h = true;
            this.f1522d = viewGroup;
            this.f1523e = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j3, Transformation transformation) {
            this.f1526h = true;
            if (this.f1524f) {
                return !this.f1525g;
            }
            if (!super.getTransformation(j3, transformation)) {
                this.f1524f = true;
                i0.n.a(this.f1522d, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1524f || !this.f1526h) {
                this.f1522d.endViewTransition(this.f1523e);
                this.f1525g = true;
            } else {
                this.f1526h = false;
                this.f1522d.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j3, Transformation transformation, float f4) {
            this.f1526h = true;
            if (this.f1524f) {
                return !this.f1525g;
            }
            if (!super.getTransformation(j3, transformation, f4)) {
                this.f1524f = true;
                i0.n.a(this.f1522d, this);
            }
            return true;
        }
    }
}

package k2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import i0.r;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextInputLayout f4260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayout f4261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FrameLayout f4263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Animator f4264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f4265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f4268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4269k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextView f4270l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f4271m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4272n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ColorStateList f4273o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f4274p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4275q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TextView f4276r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4277s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ColorStateList f4278t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Typeface f4279u;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f4280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ TextView f4281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f4282c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ TextView f4283d;

        public a(int i3, TextView textView, int i4, TextView textView2) {
            this.f4280a = i3;
            this.f4281b = textView;
            this.f4282c = i4;
            this.f4283d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TextView textView;
            l lVar = l.this;
            lVar.f4266h = this.f4280a;
            lVar.f4264f = null;
            TextView textView2 = this.f4281b;
            if (textView2 != null) {
                textView2.setVisibility(4);
                if (this.f4282c == 1 && (textView = l.this.f4270l) != null) {
                    textView.setText((CharSequence) null);
                }
            }
            TextView textView3 = this.f4283d;
            if (textView3 != null) {
                textView3.setTranslationY(0.0f);
                this.f4283d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f4283d;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    public l(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f4259a = context;
        this.f4260b = textInputLayout;
        this.f4265g = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
    }

    public void a(TextView textView, int i3) {
        if (this.f4261c == null && this.f4263e == null) {
            LinearLayout linearLayout = new LinearLayout(this.f4259a);
            this.f4261c = linearLayout;
            linearLayout.setOrientation(0);
            this.f4260b.addView(this.f4261c, -1, -2);
            this.f4263e = new FrameLayout(this.f4259a);
            this.f4261c.addView(this.f4263e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f4260b.getEditText() != null) {
                b();
            }
        }
        if (i3 == 0 || i3 == 1) {
            this.f4263e.setVisibility(0);
            this.f4263e.addView(textView);
        } else {
            this.f4261c.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f4261c.setVisibility(0);
        this.f4262d++;
    }

    public void b() {
        if ((this.f4261c == null || this.f4260b.getEditText() == null) ? false : true) {
            EditText editText = this.f4260b.getEditText();
            boolean zE = d2.c.e(this.f4259a);
            LinearLayout linearLayout = this.f4261c;
            WeakHashMap<View, r> weakHashMap = i0.o.f4062a;
            linearLayout.setPaddingRelative(h(zE, R.dimen.material_helper_text_font_1_3_padding_horizontal, editText.getPaddingStart()), h(zE, R.dimen.material_helper_text_font_1_3_padding_top, this.f4259a.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top)), h(zE, R.dimen.material_helper_text_font_1_3_padding_horizontal, editText.getPaddingEnd()), 0);
        }
    }

    public void c() {
        Animator animator = this.f4264f;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final void d(List<Animator> list, boolean z3, TextView textView, int i3, int i4, int i5) {
        if (textView == null || !z3) {
            return;
        }
        if (i3 == i5 || i3 == i4) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, i5 == i3 ? 1.0f : 0.0f);
            objectAnimatorOfFloat.setDuration(167L);
            objectAnimatorOfFloat.setInterpolator(i1.a.f4108a);
            list.add(objectAnimatorOfFloat);
            if (i5 == i3) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f4265g, 0.0f);
                objectAnimatorOfFloat2.setDuration(217L);
                objectAnimatorOfFloat2.setInterpolator(i1.a.f4111d);
                list.add(objectAnimatorOfFloat2);
            }
        }
    }

    public boolean e() {
        return (this.f4267i != 1 || this.f4270l == null || TextUtils.isEmpty(this.f4268j)) ? false : true;
    }

    public final TextView f(int i3) {
        if (i3 == 1) {
            return this.f4270l;
        }
        if (i3 != 2) {
            return null;
        }
        return this.f4276r;
    }

    public int g() {
        TextView textView = this.f4270l;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public final int h(boolean z3, int i3, int i4) {
        return z3 ? this.f4259a.getResources().getDimensionPixelSize(i3) : i4;
    }

    public void i() {
        this.f4268j = null;
        c();
        if (this.f4266h == 1) {
            if (!this.f4275q || TextUtils.isEmpty(this.f4274p)) {
                this.f4267i = 0;
            } else {
                this.f4267i = 2;
            }
        }
        l(this.f4266h, this.f4267i, k(this.f4270l, null));
    }

    public void j(TextView textView, int i3) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f4261c;
        if (linearLayout == null) {
            return;
        }
        if (!(i3 == 0 || i3 == 1) || (frameLayout = this.f4263e) == null) {
            linearLayout.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i4 = this.f4262d - 1;
        this.f4262d = i4;
        LinearLayout linearLayout2 = this.f4261c;
        if (i4 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean k(TextView textView, CharSequence charSequence) {
        TextInputLayout textInputLayout = this.f4260b;
        WeakHashMap<View, r> weakHashMap = i0.o.f4062a;
        return textInputLayout.isLaidOut() && this.f4260b.isEnabled() && !(this.f4267i == this.f4266h && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }

    public final void l(int i3, int i4, boolean z3) {
        TextView textViewF;
        TextView textViewF2;
        if (i3 == i4) {
            return;
        }
        if (z3) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f4264f = animatorSet;
            ArrayList arrayList = new ArrayList();
            d(arrayList, this.f4275q, this.f4276r, 2, i3, i4);
            d(arrayList, this.f4269k, this.f4270l, 1, i3, i4);
            u0.a.f(animatorSet, arrayList);
            animatorSet.addListener(new a(i4, f(i3), i3, f(i4)));
            animatorSet.start();
        } else if (i3 != i4) {
            if (i4 != 0 && (textViewF2 = f(i4)) != null) {
                textViewF2.setVisibility(0);
                textViewF2.setAlpha(1.0f);
            }
            if (i3 != 0 && (textViewF = f(i3)) != null) {
                textViewF.setVisibility(4);
                if (i3 == 1) {
                    textViewF.setText((CharSequence) null);
                }
            }
            this.f4266h = i4;
        }
        this.f4260b.w();
        this.f4260b.y(z3, false);
        this.f4260b.F();
    }
}

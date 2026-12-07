package com.google.android.material.tabs;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import i0.o;
import i0.r;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;
import z1.p;
import z1.q;
import z1.t;

/* JADX INFO: loaded from: classes.dex */
@e1.b.a
public class TabLayout extends HorizontalScrollView {
    public static final p.e<f> R = new h0.c(16);
    public int A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public int F;
    public boolean G;
    public com.google.android.material.tabs.a H;
    public c I;
    public final ArrayList<c> J;
    public c K;
    public ValueAnimator L;
    public e1.b M;
    public g N;
    public b O;
    public boolean P;
    public final p.e Q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<f> f3042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f3043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f3044f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3045g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3046h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3047i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3048j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3049k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f3050l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ColorStateList f3051m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ColorStateList f3052n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f3053o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3054p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public PorterDuff.Mode f3055q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f3056r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f3057s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f3058t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3059u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f3060v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f3061w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f3062x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f3063y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f3064z;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    public class b implements e1.b.c {
        public b() {
        }

        @Override // e1.b.c
        public void a(e1.b bVar, e1.a aVar, e1.a aVar2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.M == bVar) {
                tabLayout.i();
            }
        }
    }

    @Deprecated
    public interface c<T extends f> {
        void a(T t3);

        void b(T t3);

        void c(T t3);
    }

    public interface d extends c<f> {
    }

    public class e extends LinearLayout {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ValueAnimator f3067d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3068e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f3069f;

        public class a implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f3071a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f3072b;

            public a(View view, View view2) {
                this.f3071a = view;
                this.f3072b = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                e.this.c(this.f3071a, this.f3072b, valueAnimator.getAnimatedFraction());
            }
        }

        public class b extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f3074a;

            public b(int i3) {
                this.f3074a = i3;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                e.this.f3068e = this.f3074a;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                e.this.f3068e = this.f3074a;
            }
        }

        public e(Context context) {
            super(context);
            this.f3068e = -1;
            setWillNotDraw(false);
        }

        public final void a() {
            View childAt = getChildAt(this.f3068e);
            TabLayout tabLayout = TabLayout.this;
            com.google.android.material.tabs.a aVar = tabLayout.H;
            Drawable drawable = tabLayout.f3053o;
            Objects.requireNonNull(aVar);
            RectF rectFA = com.google.android.material.tabs.a.a(tabLayout, childAt);
            drawable.setBounds((int) rectFA.left, drawable.getBounds().top, (int) rectFA.right, drawable.getBounds().bottom);
        }

        public void b(int i3) {
            Rect bounds = TabLayout.this.f3053o.getBounds();
            TabLayout.this.f3053o.setBounds(bounds.left, 0, bounds.right, i3);
            requestLayout();
        }

        public final void c(View view, View view2, float f4) {
            if (view != null && view.getWidth() > 0) {
                TabLayout tabLayout = TabLayout.this;
                tabLayout.H.b(tabLayout, view, view2, f4, tabLayout.f3053o);
            } else {
                Drawable drawable = TabLayout.this.f3053o;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.f3053o.getBounds().bottom);
            }
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            postInvalidateOnAnimation();
        }

        public final void d(boolean z3, int i3, int i4) {
            View childAt = getChildAt(this.f3068e);
            View childAt2 = getChildAt(i3);
            if (childAt2 == null) {
                a();
                return;
            }
            a aVar = new a(childAt, childAt2);
            if (!z3) {
                this.f3067d.removeAllUpdateListeners();
                this.f3067d.addUpdateListener(aVar);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f3067d = valueAnimator;
            valueAnimator.setInterpolator(i1.a.f4109b);
            valueAnimator.setDuration(i4);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(aVar);
            valueAnimator.addListener(new b(i3));
            valueAnimator.start();
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            int iHeight = TabLayout.this.f3053o.getBounds().height();
            if (iHeight < 0) {
                iHeight = TabLayout.this.f3053o.getIntrinsicHeight();
            }
            int i3 = TabLayout.this.B;
            int height = 0;
            if (i3 == 0) {
                height = getHeight() - iHeight;
                iHeight = getHeight();
            } else if (i3 == 1) {
                height = (getHeight() - iHeight) / 2;
                iHeight = (getHeight() + iHeight) / 2;
            } else if (i3 != 2) {
                iHeight = i3 != 3 ? 0 : getHeight();
            }
            if (TabLayout.this.f3053o.getBounds().width() > 0) {
                Rect bounds = TabLayout.this.f3053o.getBounds();
                TabLayout.this.f3053o.setBounds(bounds.left, height, bounds.right, iHeight);
                TabLayout tabLayout = TabLayout.this;
                Drawable drawable = tabLayout.f3053o;
                int i4 = tabLayout.f3054p;
                if (i4 != 0) {
                    drawable.setTint(i4);
                }
                drawable.draw(canvas);
            }
            super.draw(canvas);
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
            super.onLayout(z3, i3, i4, i5, i6);
            ValueAnimator valueAnimator = this.f3067d;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a();
            } else {
                d(false, this.f3068e, -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i3, int i4) {
            super.onMeasure(i3, i4);
            if (View.MeasureSpec.getMode(i3) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            boolean z3 = true;
            if (tabLayout.f3064z == 1 || tabLayout.C == 2) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i5 = 0; i5 < childCount; i5++) {
                    View childAt = getChildAt(i5);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (((int) t.a(getContext(), 16)) * 2)) {
                    boolean z4 = false;
                    for (int i6 = 0; i6 < childCount; i6++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i6).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                            layoutParams.width = iMax;
                            layoutParams.weight = 0.0f;
                            z4 = true;
                        }
                    }
                    z3 = z4;
                } else {
                    TabLayout tabLayout2 = TabLayout.this;
                    tabLayout2.f3064z = 0;
                    tabLayout2.o(false);
                }
                if (z3) {
                    super.onMeasure(i3, i4);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i3) {
            super.onRtlPropertiesChanged(i3);
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Drawable f3076a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public CharSequence f3077b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f3078c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public View f3080e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public TabLayout f3081f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public h f3082g;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3079d = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f3083h = -1;

        public f a(int i3) {
            TabLayout tabLayout = this.f3081f;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            b(tabLayout.getResources().getText(i3));
            return this;
        }

        public f b(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f3078c) && !TextUtils.isEmpty(charSequence)) {
                this.f3082g.setContentDescription(charSequence);
            }
            this.f3077b = charSequence;
            c();
            return this;
        }

        public void c() {
            h hVar = this.f3082g;
            if (hVar != null) {
                hVar.f();
            }
        }
    }

    public static class g implements e1.b.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<TabLayout> f3084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3085b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3086c;

        public g(TabLayout tabLayout) {
            this.f3084a = new WeakReference<>(tabLayout);
        }

        @Override // e1.b.d
        public void a(int i3) {
            this.f3085b = this.f3086c;
            this.f3086c = i3;
        }
    }

    public final class h extends LinearLayout {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final /* synthetic */ int f3087o = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public f f3088d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public TextView f3089e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ImageView f3090f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public View f3091g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public k1.a f3092h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public View f3093i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public TextView f3094j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public ImageView f3095k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Drawable f3096l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f3097m;

        public h(Context context) {
            super(context);
            this.f3097m = 2;
            g(context);
            int i3 = TabLayout.this.f3045g;
            int i4 = TabLayout.this.f3046h;
            int i5 = TabLayout.this.f3047i;
            int i6 = TabLayout.this.f3048j;
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            setPaddingRelative(i3, i4, i5, i6);
            setGravity(17);
            setOrientation(!TabLayout.this.D ? 1 : 0);
            setClickable(true);
            setPointerIcon(PointerIcon.getSystemIcon(getContext(), 1002));
        }

        private k1.a getBadge() {
            return this.f3092h;
        }

        private k1.a getOrCreateBadge() {
            if (this.f3092h == null) {
                Context context = getContext();
                k1.a aVar = new k1.a(context);
                int[] iArr = h1.a.f3932c;
                p.a(context, null, R.attr.badgeStyle, R.style.Widget_MaterialComponents_Badge);
                p.b(context, null, iArr, R.attr.badgeStyle, R.style.Widget_MaterialComponents_Badge, new int[0]);
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, iArr, R.attr.badgeStyle, R.style.Widget_MaterialComponents_Badge);
                int i3 = typedArrayObtainStyledAttributes.getInt(4, 4);
                k1.a.C0060a c0060a = aVar.f4224k;
                if (c0060a.f4237h != i3) {
                    c0060a.f4237h = i3;
                    aVar.f4227n = ((int) Math.pow(10.0d, ((double) i3) - 1.0d)) - 1;
                    aVar.f4219f.f5409d = true;
                    aVar.g();
                    aVar.invalidateSelf();
                }
                if (typedArrayObtainStyledAttributes.hasValue(5)) {
                    int iMax = Math.max(0, typedArrayObtainStyledAttributes.getInt(5, 0));
                    k1.a.C0060a c0060a2 = aVar.f4224k;
                    if (c0060a2.f4236g != iMax) {
                        c0060a2.f4236g = iMax;
                        aVar.f4219f.f5409d = true;
                        aVar.g();
                        aVar.invalidateSelf();
                    }
                }
                int defaultColor = d2.c.a(context, typedArrayObtainStyledAttributes, 0).getDefaultColor();
                aVar.f4224k.f4233d = defaultColor;
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(defaultColor);
                g2.f fVar = aVar.f4218e;
                if (fVar.f3819d.f3845d != colorStateListValueOf) {
                    fVar.p(colorStateListValueOf);
                    aVar.invalidateSelf();
                }
                if (typedArrayObtainStyledAttributes.hasValue(2)) {
                    int defaultColor2 = d2.c.a(context, typedArrayObtainStyledAttributes, 2).getDefaultColor();
                    aVar.f4224k.f4234e = defaultColor2;
                    if (aVar.f4219f.f5406a.getColor() != defaultColor2) {
                        aVar.f4219f.f5406a.setColor(defaultColor2);
                        aVar.invalidateSelf();
                    }
                }
                int i4 = typedArrayObtainStyledAttributes.getInt(1, 8388661);
                k1.a.C0060a c0060a3 = aVar.f4224k;
                if (c0060a3.f4241l != i4) {
                    c0060a3.f4241l = i4;
                    WeakReference<View> weakReference = aVar.f4231r;
                    if (weakReference != null && weakReference.get() != null) {
                        View view = aVar.f4231r.get();
                        WeakReference<FrameLayout> weakReference2 = aVar.f4232s;
                        aVar.f(view, weakReference2 != null ? weakReference2.get() : null);
                    }
                }
                aVar.f4224k.f4243n = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0);
                aVar.g();
                aVar.f4224k.f4244o = typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, 0);
                aVar.g();
                typedArrayObtainStyledAttributes.recycle();
                this.f3092h = aVar;
            }
            d();
            k1.a aVar2 = this.f3092h;
            if (aVar2 != null) {
                return aVar2;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        public final boolean a() {
            return this.f3092h != null;
        }

        public final void b(View view) {
            if (a() && view != null) {
                setClipChildren(false);
                setClipToPadding(false);
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    viewGroup.setClipChildren(false);
                    viewGroup.setClipToPadding(false);
                }
                k1.a aVar = this.f3092h;
                Rect rect = new Rect();
                view.getDrawingRect(rect);
                aVar.setBounds(rect);
                aVar.f(view, null);
                if (aVar.c() != null) {
                    aVar.c().setForeground(aVar);
                } else {
                    view.getOverlay().add(aVar);
                }
                this.f3091g = view;
            }
        }

        public final void c() {
            if (a()) {
                setClipChildren(true);
                setClipToPadding(true);
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    viewGroup.setClipChildren(true);
                    viewGroup.setClipToPadding(true);
                }
                View view = this.f3091g;
                if (view != null) {
                    k1.a aVar = this.f3092h;
                    if (aVar != null) {
                        if (aVar.c() != null) {
                            aVar.c().setForeground(null);
                        } else {
                            view.getOverlay().remove(aVar);
                        }
                    }
                    this.f3091g = null;
                }
            }
        }

        public final void d() {
            f fVar;
            f fVar2;
            if (a()) {
                if (this.f3093i != null) {
                    c();
                    return;
                }
                ImageView imageView = this.f3090f;
                if (imageView != null && (fVar2 = this.f3088d) != null && fVar2.f3076a != null) {
                    if (this.f3091g == imageView) {
                        e(imageView);
                        return;
                    } else {
                        c();
                        b(this.f3090f);
                        return;
                    }
                }
                if (this.f3089e == null || (fVar = this.f3088d) == null) {
                    c();
                    return;
                }
                Objects.requireNonNull(fVar);
                View view = this.f3091g;
                TextView textView = this.f3089e;
                if (view == textView) {
                    e(textView);
                } else {
                    c();
                    b(this.f3089e);
                }
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f3096l;
            boolean state = false;
            if (drawable != null && drawable.isStateful()) {
                state = false | this.f3096l.setState(drawableState);
            }
            if (state) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        public final void e(View view) {
            if (a() && view == this.f3091g) {
                k1.a aVar = this.f3092h;
                Rect rect = new Rect();
                view.getDrawingRect(rect);
                aVar.setBounds(rect);
                aVar.f(view, null);
            }
        }

        public final void f() {
            Drawable drawable;
            f fVar = this.f3088d;
            Drawable drawableMutate = null;
            View view = fVar != null ? fVar.f3080e : null;
            if (view != null) {
                ViewParent parent = view.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(view);
                    }
                    addView(view);
                }
                this.f3093i = view;
                TextView textView = this.f3089e;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f3090f;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f3090f.setImageDrawable(null);
                }
                TextView textView2 = (TextView) view.findViewById(android.R.id.text1);
                this.f3094j = textView2;
                if (textView2 != null) {
                    this.f3097m = textView2.getMaxLines();
                }
                this.f3095k = (ImageView) view.findViewById(android.R.id.icon);
            } else {
                View view2 = this.f3093i;
                if (view2 != null) {
                    removeView(view2);
                    this.f3093i = null;
                }
                this.f3094j = null;
                this.f3095k = null;
            }
            boolean z3 = false;
            if (this.f3093i == null) {
                if (this.f3090f == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_icon, (ViewGroup) this, false);
                    this.f3090f = imageView2;
                    addView(imageView2, 0);
                }
                if (fVar != null && (drawable = fVar.f3076a) != null) {
                    drawableMutate = drawable.mutate();
                }
                if (drawableMutate != null) {
                    drawableMutate.setTintList(TabLayout.this.f3051m);
                    PorterDuff.Mode mode = TabLayout.this.f3055q;
                    if (mode != null) {
                        drawableMutate.setTintMode(mode);
                    }
                }
                if (this.f3089e == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_text, (ViewGroup) this, false);
                    this.f3089e = textView3;
                    addView(textView3);
                    this.f3097m = this.f3089e.getMaxLines();
                }
                this.f3089e.setTextAppearance(TabLayout.this.f3049k);
                ColorStateList colorStateList = TabLayout.this.f3050l;
                if (colorStateList != null) {
                    this.f3089e.setTextColor(colorStateList);
                }
                h(this.f3089e, this.f3090f);
                d();
                ImageView imageView3 = this.f3090f;
                if (imageView3 != null) {
                    imageView3.addOnLayoutChangeListener(new com.google.android.material.tabs.b(this, imageView3));
                }
                TextView textView4 = this.f3089e;
                if (textView4 != null) {
                    textView4.addOnLayoutChangeListener(new com.google.android.material.tabs.b(this, textView4));
                }
            } else {
                TextView textView5 = this.f3094j;
                if (textView5 != null || this.f3095k != null) {
                    h(textView5, this.f3095k);
                }
            }
            if (fVar != null && !TextUtils.isEmpty(fVar.f3078c)) {
                setContentDescription(fVar.f3078c);
            }
            if (fVar != null) {
                TabLayout tabLayout = fVar.f3081f;
                if (tabLayout == null) {
                    throw new IllegalArgumentException("Tab not attached to a TabLayout");
                }
                if (tabLayout.getSelectedTabPosition() == fVar.f3079d) {
                    z3 = true;
                }
            }
            setSelected(z3);
        }

        public final void g(Context context) {
            GradientDrawable gradientDrawable;
            int i3 = TabLayout.this.f3058t;
            if (i3 != 0) {
                Drawable drawableA = f.a.a(context, i3);
                this.f3096l = drawableA;
                if (drawableA != null && drawableA.isStateful()) {
                    this.f3096l.setState(getDrawableState());
                }
            } else {
                this.f3096l = null;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(0);
            Drawable rippleDrawable = gradientDrawable2;
            if (TabLayout.this.f3052n != null) {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(1.0E-5f);
                gradientDrawable3.setColor(-1);
                ColorStateList colorStateList = TabLayout.this.f3052n;
                ColorStateList colorStateList2 = new ColorStateList(new int[][]{e2.a.f3540c, StateSet.NOTHING}, new int[]{e2.a.a(colorStateList, e2.a.f3539b), e2.a.a(colorStateList, e2.a.f3538a)});
                boolean z3 = TabLayout.this.G;
                if (z3) {
                    gradientDrawable = gradientDrawable2;
                    gradientDrawable = null;
                }
                rippleDrawable = new RippleDrawable(colorStateList2, gradientDrawable, z3 ? null : gradientDrawable3);
            }
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            setBackground(rippleDrawable);
            TabLayout.this.invalidate();
        }

        public int getContentHeight() {
            View[] viewArr = {this.f3089e, this.f3090f, this.f3093i};
            int iMax = 0;
            int iMin = 0;
            boolean z3 = false;
            for (int i3 = 0; i3 < 3; i3++) {
                View view = viewArr[i3];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z3 ? Math.min(iMin, view.getTop()) : view.getTop();
                    iMax = z3 ? Math.max(iMax, view.getBottom()) : view.getBottom();
                    z3 = true;
                }
            }
            return iMax - iMin;
        }

        public int getContentWidth() {
            View[] viewArr = {this.f3089e, this.f3090f, this.f3093i};
            int iMax = 0;
            int iMin = 0;
            boolean z3 = false;
            for (int i3 = 0; i3 < 3; i3++) {
                View view = viewArr[i3];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z3 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z3 ? Math.max(iMax, view.getRight()) : view.getRight();
                    z3 = true;
                }
            }
            return iMax - iMin;
        }

        public f getTab() {
            return this.f3088d;
        }

        public final void h(TextView textView, ImageView imageView) {
            Drawable drawable;
            f fVar = this.f3088d;
            Drawable drawableMutate = (fVar == null || (drawable = fVar.f3076a) == null) ? null : drawable.mutate();
            f fVar2 = this.f3088d;
            CharSequence charSequence = fVar2 != null ? fVar2.f3077b : null;
            if (imageView != null) {
                if (drawableMutate != null) {
                    imageView.setImageDrawable(drawableMutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean z3 = !TextUtils.isEmpty(charSequence);
            if (textView != null) {
                if (z3) {
                    textView.setText(charSequence);
                    Objects.requireNonNull(this.f3088d);
                    textView.setVisibility(0);
                    setVisibility(0);
                } else {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                }
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iA = (z3 && imageView.getVisibility() == 0) ? (int) t.a(getContext(), 8) : 0;
                if (TabLayout.this.D) {
                    if (iA != marginLayoutParams.getMarginEnd()) {
                        marginLayoutParams.setMarginEnd(iA);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iA != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iA;
                    marginLayoutParams.setMarginEnd(0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            f fVar3 = this.f3088d;
            CharSequence charSequence2 = fVar3 != null ? fVar3.f3078c : null;
            if (!z3) {
                charSequence = charSequence2;
            }
            setTooltipText(charSequence);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            Context context;
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            k1.a aVar = this.f3092h;
            if (aVar != null && aVar.isVisible()) {
                CharSequence contentDescription = getContentDescription();
                StringBuilder sb = new StringBuilder();
                sb.append((Object) contentDescription);
                sb.append(", ");
                k1.a aVar2 = this.f3092h;
                Object quantityString = null;
                if (aVar2.isVisible()) {
                    if (!aVar2.e()) {
                        quantityString = aVar2.f4224k.f4238i;
                    } else if (aVar2.f4224k.f4239j > 0 && (context = aVar2.f4217d.get()) != null) {
                        int iD = aVar2.d();
                        int i3 = aVar2.f4227n;
                        quantityString = iD <= i3 ? context.getResources().getQuantityString(aVar2.f4224k.f4239j, aVar2.d(), Integer.valueOf(aVar2.d())) : context.getString(aVar2.f4224k.f4240k, Integer.valueOf(i3));
                    }
                }
                sb.append(quantityString);
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) j0.b.c.a(0, 1, this.f3088d.f3079d, 1, false, isSelected()).f4181a);
            if (isSelected()) {
                accessibilityNodeInfo.setClickable(false);
                accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) j0.b.a.f4168g.f4176a);
            }
            accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(R.string.item_view_role_description));
        }

        /* JADX WARN: Code duplicated, block: B:31:0x0095  */
        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i3, int i4) {
            int size = View.MeasureSpec.getSize(i3);
            int mode = View.MeasureSpec.getMode(i3);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i3 = View.MeasureSpec.makeMeasureSpec(TabLayout.this.f3059u, Integer.MIN_VALUE);
            }
            super.onMeasure(i3, i4);
            if (this.f3089e != null) {
                float f4 = TabLayout.this.f3056r;
                int i5 = this.f3097m;
                ImageView imageView = this.f3090f;
                boolean z3 = true;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f3089e;
                    if (textView != null && textView.getLineCount() > 1) {
                        f4 = TabLayout.this.f3057s;
                    }
                } else {
                    i5 = 1;
                }
                float textSize = this.f3089e.getTextSize();
                int lineCount = this.f3089e.getLineCount();
                int maxLines = this.f3089e.getMaxLines();
                if (f4 != textSize || (maxLines >= 0 && i5 != maxLines)) {
                    if (TabLayout.this.C == 1 && f4 > textSize && lineCount == 1) {
                        Layout layout = this.f3089e.getLayout();
                        if (layout != null) {
                            if ((f4 / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                                z3 = false;
                            }
                        } else {
                            z3 = false;
                        }
                    }
                    if (z3) {
                        this.f3089e.setTextSize(0, f4);
                        this.f3089e.setMaxLines(i5);
                        super.onMeasure(i3, i4);
                    }
                }
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.f3088d == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            f fVar = this.f3088d;
            TabLayout tabLayout = fVar.f3081f;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.j(fVar, true);
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z3) {
            if (isSelected() != z3) {
            }
            super.setSelected(z3);
            TextView textView = this.f3089e;
            if (textView != null) {
                textView.setSelected(z3);
            }
            ImageView imageView = this.f3090f;
            if (imageView != null) {
                imageView.setSelected(z3);
            }
            View view = this.f3093i;
            if (view != null) {
                view.setSelected(z3);
            }
        }

        public void setTab(f fVar) {
            if (fVar != this.f3088d) {
                this.f3088d = fVar;
                f();
            }
        }
    }

    public static class i implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e1.b f3099a;

        public i(e1.b bVar) {
            this.f3099a = bVar;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(f fVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(f fVar) {
            this.f3099a.setCurrentItem(fVar.f3079d);
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(f fVar) {
        }
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        super(l2.a.a(context, attributeSet, R.attr.tabStyle, R.style.Widget_Design_TabLayout), attributeSet, R.attr.tabStyle);
        this.f3042d = new ArrayList<>();
        this.f3053o = new GradientDrawable();
        this.f3054p = 0;
        this.f3059u = Integer.MAX_VALUE;
        this.J = new ArrayList<>();
        this.Q = new p.e(12, 1);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        e eVar = new e(context2);
        this.f3044f = eVar;
        super.addView(eVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayD = p.d(context2, attributeSet, h1.a.G, R.attr.tabStyle, R.style.Widget_Design_TabLayout, 23);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            g2.f fVar = new g2.f();
            fVar.p(ColorStateList.valueOf(colorDrawable.getColor()));
            fVar.f3819d.f3843b = new w1.a(context2);
            fVar.w();
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            fVar.o(getElevation());
            setBackground(fVar);
        }
        setSelectedTabIndicator(d2.c.d(context2, typedArrayD, 5));
        setSelectedTabIndicatorColor(typedArrayD.getColor(8, 0));
        eVar.b(typedArrayD.getDimensionPixelSize(11, -1));
        setSelectedTabIndicatorGravity(typedArrayD.getInt(10, 0));
        setTabIndicatorFullWidth(typedArrayD.getBoolean(9, true));
        setTabIndicatorAnimationMode(typedArrayD.getInt(7, 0));
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(16, 0);
        this.f3048j = dimensionPixelSize;
        this.f3047i = dimensionPixelSize;
        this.f3046h = dimensionPixelSize;
        this.f3045g = dimensionPixelSize;
        this.f3045g = typedArrayD.getDimensionPixelSize(19, dimensionPixelSize);
        this.f3046h = typedArrayD.getDimensionPixelSize(20, this.f3046h);
        this.f3047i = typedArrayD.getDimensionPixelSize(18, this.f3047i);
        this.f3048j = typedArrayD.getDimensionPixelSize(17, this.f3048j);
        int resourceId = typedArrayD.getResourceId(23, R.style.TextAppearance_Design_Tab);
        this.f3049k = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, d.b.f3304w);
        try {
            this.f3056r = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.f3050l = d2.c.a(context2, typedArrayObtainStyledAttributes, 3);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayD.hasValue(24)) {
                this.f3050l = d2.c.a(context2, typedArrayD, 24);
            }
            if (typedArrayD.hasValue(22)) {
                this.f3050l = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{typedArrayD.getColor(22, 0), this.f3050l.getDefaultColor()});
            }
            this.f3051m = d2.c.a(context2, typedArrayD, 3);
            this.f3055q = t.c(typedArrayD.getInt(4, -1), null);
            this.f3052n = d2.c.a(context2, typedArrayD, 21);
            this.A = typedArrayD.getInt(6, 300);
            this.f3060v = typedArrayD.getDimensionPixelSize(14, -1);
            this.f3061w = typedArrayD.getDimensionPixelSize(13, -1);
            this.f3058t = typedArrayD.getResourceId(0, 0);
            this.f3063y = typedArrayD.getDimensionPixelSize(1, 0);
            this.C = typedArrayD.getInt(15, 1);
            this.f3064z = typedArrayD.getInt(2, 0);
            this.D = typedArrayD.getBoolean(12, false);
            this.G = typedArrayD.getBoolean(25, false);
            typedArrayD.recycle();
            Resources resources = getResources();
            this.f3057s = resources.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
            this.f3062x = resources.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
            d();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    private int getDefaultHeight() {
        int size = this.f3042d.size();
        boolean z3 = false;
        for (int i3 = 0; i3 < size; i3++) {
            f fVar = this.f3042d.get(i3);
            if (fVar != null && fVar.f3076a != null && !TextUtils.isEmpty(fVar.f3077b)) {
                z3 = true;
                break;
            }
        }
        return (!z3 || this.D) ? 48 : 72;
    }

    private int getTabMinWidth() {
        int i3 = this.f3060v;
        if (i3 != -1) {
            return i3;
        }
        int i4 = this.C;
        if (i4 == 0 || i4 == 2) {
            return this.f3062x;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f3044f.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i3) {
        int childCount = this.f3044f.getChildCount();
        if (i3 < childCount) {
            int i4 = 0;
            while (i4 < childCount) {
                View childAt = this.f3044f.getChildAt(i4);
                boolean z3 = true;
                childAt.setSelected(i4 == i3);
                if (i4 != i3) {
                    z3 = false;
                }
                childAt.setActivated(z3);
                i4++;
            }
        }
    }

    public void a(f fVar, boolean z3) {
        int size = this.f3042d.size();
        if (fVar.f3081f != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        fVar.f3079d = size;
        this.f3042d.add(size, fVar);
        int size2 = this.f3042d.size();
        while (true) {
            size++;
            if (size >= size2) {
                break;
            } else {
                this.f3042d.get(size).f3079d = size;
            }
        }
        h hVar = fVar.f3082g;
        hVar.setSelected(false);
        hVar.setActivated(false);
        e eVar = this.f3044f;
        int i3 = fVar.f3079d;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        n(layoutParams);
        eVar.addView(hVar, i3, layoutParams);
        if (z3) {
            TabLayout tabLayout = fVar.f3081f;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.j(fVar, true);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        b(view);
    }

    public final void b(View view) {
        if (!(view instanceof j2.b)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        j2.b bVar = (j2.b) view;
        f fVarH = h();
        Objects.requireNonNull(bVar);
        if (!TextUtils.isEmpty(bVar.getContentDescription())) {
            fVarH.f3078c = bVar.getContentDescription();
            fVarH.c();
        }
        a(fVarH, this.f3042d.isEmpty());
    }

    public final void c(int i3) {
        boolean z3;
        if (i3 == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            if (isLaidOut()) {
                e eVar = this.f3044f;
                int childCount = eVar.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= childCount) {
                        z3 = false;
                        break;
                    } else {
                        if (eVar.getChildAt(i4).getWidth() <= 0) {
                            z3 = true;
                            break;
                        }
                        i4++;
                    }
                }
                if (!z3) {
                    int scrollX = getScrollX();
                    int iE = e(i3, 0.0f);
                    if (scrollX != iE) {
                        f();
                        this.L.setIntValues(scrollX, iE);
                        this.L.start();
                    }
                    e eVar2 = this.f3044f;
                    int i5 = this.A;
                    ValueAnimator valueAnimator = eVar2.f3067d;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        eVar2.f3067d.cancel();
                    }
                    eVar2.d(true, i3, i5);
                    return;
                }
            }
        }
        k(i3, 0.0f, true, true);
    }

    public final void d() {
        int i3 = this.C;
        int iMax = (i3 == 0 || i3 == 2) ? Math.max(0, this.f3063y - this.f3045g) : 0;
        e eVar = this.f3044f;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        eVar.setPaddingRelative(iMax, 0, 0, 0);
        int i4 = this.C;
        if (i4 == 0) {
            int i5 = this.f3064z;
            if (i5 == 0) {
                Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
            } else if (i5 == 1) {
                this.f3044f.setGravity(1);
            } else if (i5 == 2) {
            }
            this.f3044f.setGravity(8388611);
        } else if (i4 == 1 || i4 == 2) {
            if (this.f3064z == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            this.f3044f.setGravity(1);
        }
        o(true);
    }

    public final int e(int i3, float f4) {
        int i4 = this.C;
        if (i4 != 0 && i4 != 2) {
            return 0;
        }
        View childAt = this.f3044f.getChildAt(i3);
        int i5 = i3 + 1;
        View childAt2 = i5 < this.f3044f.getChildCount() ? this.f3044f.getChildAt(i5) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i6 = (int) ((width + width2) * 0.5f * f4);
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        return getLayoutDirection() == 0 ? left + i6 : left - i6;
    }

    public final void f() {
        if (this.L == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.L = valueAnimator;
            valueAnimator.setInterpolator(i1.a.f4109b);
            this.L.setDuration(this.A);
            this.L.addUpdateListener(new a());
        }
    }

    public f g(int i3) {
        if (i3 < 0 || i3 >= getTabCount()) {
            return null;
        }
        return this.f3042d.get(i3);
    }

    public int getSelectedTabPosition() {
        f fVar = this.f3043e;
        if (fVar != null) {
            return fVar.f3079d;
        }
        return -1;
    }

    public int getTabCount() {
        return this.f3042d.size();
    }

    public int getTabGravity() {
        return this.f3064z;
    }

    public ColorStateList getTabIconTint() {
        return this.f3051m;
    }

    public int getTabIndicatorAnimationMode() {
        return this.F;
    }

    public int getTabIndicatorGravity() {
        return this.B;
    }

    public int getTabMaxWidth() {
        return this.f3059u;
    }

    public int getTabMode() {
        return this.C;
    }

    public ColorStateList getTabRippleColor() {
        return this.f3052n;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f3053o;
    }

    public ColorStateList getTabTextColors() {
        return this.f3050l;
    }

    public f h() {
        f fVar = (f) R.a();
        if (fVar == null) {
            fVar = new f();
        }
        fVar.f3081f = this;
        p.e eVar = this.Q;
        h hVar = eVar != null ? (h) eVar.a() : null;
        if (hVar == null) {
            hVar = new h(getContext());
        }
        hVar.setTab(fVar);
        hVar.setFocusable(true);
        hVar.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(fVar.f3078c)) {
            hVar.setContentDescription(fVar.f3077b);
        } else {
            hVar.setContentDescription(fVar.f3078c);
        }
        fVar.f3082g = hVar;
        int i3 = fVar.f3083h;
        if (i3 != -1) {
            hVar.setId(i3);
        }
        return fVar;
    }

    public void i() {
        int childCount = this.f3044f.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            h hVar = (h) this.f3044f.getChildAt(childCount);
            this.f3044f.removeViewAt(childCount);
            if (hVar != null) {
                hVar.setTab(null);
                hVar.setSelected(false);
                this.Q.c(hVar);
            }
            requestLayout();
        }
        Iterator<f> it = this.f3042d.iterator();
        while (it.hasNext()) {
            f next = it.next();
            it.remove();
            next.f3081f = null;
            next.f3082g = null;
            next.f3076a = null;
            next.f3083h = -1;
            next.f3077b = null;
            next.f3078c = null;
            next.f3079d = -1;
            next.f3080e = null;
            R.c(next);
        }
        this.f3043e = null;
    }

    public void j(f fVar, boolean z3) {
        f fVar2 = this.f3043e;
        if (fVar2 == fVar) {
            if (fVar2 != null) {
                for (int size = this.J.size() - 1; size >= 0; size--) {
                    this.J.get(size).c(fVar);
                }
                c(fVar.f3079d);
                return;
            }
            return;
        }
        int i3 = fVar != null ? fVar.f3079d : -1;
        if (z3) {
            if ((fVar2 == null || fVar2.f3079d == -1) && i3 != -1) {
                k(i3, 0.0f, true, true);
            } else {
                c(i3);
            }
            if (i3 != -1) {
                setSelectedTabView(i3);
            }
        }
        this.f3043e = fVar;
        if (fVar2 != null) {
            for (int size2 = this.J.size() - 1; size2 >= 0; size2--) {
                this.J.get(size2).a(fVar2);
            }
        }
        if (fVar != null) {
            for (int size3 = this.J.size() - 1; size3 >= 0; size3--) {
                this.J.get(size3).b(fVar);
            }
        }
    }

    public void k(int i3, float f4, boolean z3, boolean z4) {
        int iRound = Math.round(i3 + f4);
        if (iRound < 0 || iRound >= this.f3044f.getChildCount()) {
            return;
        }
        if (z4) {
            e eVar = this.f3044f;
            ValueAnimator valueAnimator = eVar.f3067d;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                eVar.f3067d.cancel();
            }
            eVar.f3068e = i3;
            eVar.f3069f = f4;
            eVar.c(eVar.getChildAt(i3), eVar.getChildAt(eVar.f3068e + 1), eVar.f3069f);
        }
        ValueAnimator valueAnimator2 = this.L;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.L.cancel();
        }
        scrollTo(e(i3, f4), 0);
        if (z3) {
            setSelectedTabView(iRound);
        }
    }

    public final void l(e1.b bVar, boolean z3, boolean z4) {
        List<e1.b.c> list;
        List<e1.b.d> list2;
        e1.b bVar2 = this.M;
        if (bVar2 != null) {
            g gVar = this.N;
            if (gVar != null && (list2 = bVar2.f3529u) != null) {
                list2.remove(gVar);
            }
            b bVar3 = this.O;
            if (bVar3 != null && (list = this.M.f3531w) != null) {
                list.remove(bVar3);
            }
        }
        c cVar = this.K;
        if (cVar != null) {
            this.J.remove(cVar);
            this.K = null;
        }
        if (bVar != null) {
            this.M = bVar;
            if (this.N == null) {
                this.N = new g(this);
            }
            g gVar2 = this.N;
            gVar2.f3086c = 0;
            gVar2.f3085b = 0;
            if (bVar.f3529u == null) {
                bVar.f3529u = new ArrayList();
            }
            bVar.f3529u.add(gVar2);
            i iVar = new i(bVar);
            this.K = iVar;
            if (!this.J.contains(iVar)) {
                this.J.add(iVar);
            }
            bVar.getAdapter();
            if (this.O == null) {
                this.O = new b();
            }
            b bVar4 = this.O;
            Objects.requireNonNull(bVar4);
            if (bVar.f3531w == null) {
                bVar.f3531w = new ArrayList();
            }
            bVar.f3531w.add(bVar4);
            k(bVar.getCurrentItem(), 0.0f, true, true);
        } else {
            this.M = null;
            i();
        }
        this.P = z4;
    }

    public final void m() {
        int size = this.f3042d.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f3042d.get(i3).c();
        }
    }

    public final void n(LinearLayout.LayoutParams layoutParams) {
        if (this.C == 1 && this.f3064z == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
    }

    public void o(boolean z3) {
        for (int i3 = 0; i3 < this.f3044f.getChildCount(); i3++) {
            View childAt = this.f3044f.getChildAt(i3);
            childAt.setMinimumWidth(getTabMinWidth());
            n((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z3) {
                childAt.requestLayout();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof g2.f) {
            q.q(this, (g2.f) background);
        }
        if (this.M == null) {
            ViewParent parent = getParent();
            if (parent instanceof e1.b) {
                l((e1.b) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.P) {
            setupWithViewPager(null);
            this.P = false;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        h hVar;
        Drawable drawable;
        for (int i3 = 0; i3 < this.f3044f.getChildCount(); i3++) {
            View childAt = this.f3044f.getChildAt(i3);
            if ((childAt instanceof h) && (drawable = (hVar = (h) childAt).f3096l) != null) {
                drawable.setBounds(hVar.getLeft(), hVar.getTop(), hVar.getRight(), hVar.getBottom());
                hVar.f3096l.draw(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) j0.b.C0057b.a(1, getTabCount(), false, 1).f4180a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0080  */
    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        int iRound = Math.round(t.a(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i4);
        boolean z3 = false;
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i4 = View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + iRound, 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i4) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i3);
        if (View.MeasureSpec.getMode(i3) != 0) {
            int iA = this.f3061w;
            if (iA <= 0) {
                iA = (int) (size - t.a(getContext(), 56));
            }
            this.f3059u = iA;
        }
        super.onMeasure(i3, i4);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i5 = this.C;
            if (i5 == 0) {
                if (childAt.getMeasuredWidth() < getMeasuredWidth()) {
                    z3 = true;
                }
            } else if (i5 != 1) {
                if (i5 == 2) {
                    if (childAt.getMeasuredWidth() < getMeasuredWidth()) {
                        z3 = true;
                    }
                }
            } else if (childAt.getMeasuredWidth() != getMeasuredWidth()) {
                z3 = true;
            }
            if (z3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), HorizontalScrollView.getChildMeasureSpec(i4, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f4) {
        super.setElevation(f4);
        q.p(this, f4);
    }

    public void setInlineLabel(boolean z3) {
        if (this.D != z3) {
            this.D = z3;
            for (int i3 = 0; i3 < this.f3044f.getChildCount(); i3++) {
                View childAt = this.f3044f.getChildAt(i3);
                if (childAt instanceof h) {
                    h hVar = (h) childAt;
                    hVar.setOrientation(!TabLayout.this.D ? 1 : 0);
                    TextView textView = hVar.f3094j;
                    if (textView == null && hVar.f3095k == null) {
                        hVar.h(hVar.f3089e, hVar.f3090f);
                    } else {
                        hVar.h(textView, hVar.f3095k);
                    }
                }
            }
            d();
        }
    }

    public void setInlineLabelResource(int i3) {
        setInlineLabel(getResources().getBoolean(i3));
    }

    @Deprecated
    public void setOnTabSelectedListener(d dVar) {
        setOnTabSelectedListener((c) dVar);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        f();
        this.L.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (this.f3053o != drawable) {
            if (drawable == null) {
                drawable = new GradientDrawable();
            }
            this.f3053o = drawable;
        }
    }

    public void setSelectedTabIndicatorColor(int i3) {
        this.f3054p = i3;
    }

    public void setSelectedTabIndicatorGravity(int i3) {
        if (this.B != i3) {
            this.B = i3;
            e eVar = this.f3044f;
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            eVar.postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i3) {
        this.f3044f.b(i3);
    }

    public void setTabGravity(int i3) {
        if (this.f3064z != i3) {
            this.f3064z = i3;
            d();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f3051m != colorStateList) {
            this.f3051m = colorStateList;
            m();
        }
    }

    public void setTabIconTintResource(int i3) {
        Context context = getContext();
        ThreadLocal<TypedValue> threadLocal = f.a.f3719a;
        setTabIconTint(context.getColorStateList(i3));
    }

    public void setTabIndicatorAnimationMode(int i3) {
        this.F = i3;
        if (i3 == 0) {
            this.H = new com.google.android.material.tabs.a();
        } else {
            if (i3 == 1) {
                this.H = new j2.a();
                return;
            }
            throw new IllegalArgumentException(i3 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z3) {
        this.E = z3;
        e eVar = this.f3044f;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        eVar.postInvalidateOnAnimation();
    }

    public void setTabMode(int i3) {
        if (i3 != this.C) {
            this.C = i3;
            d();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f3052n != colorStateList) {
            this.f3052n = colorStateList;
            for (int i3 = 0; i3 < this.f3044f.getChildCount(); i3++) {
                View childAt = this.f3044f.getChildAt(i3);
                if (childAt instanceof h) {
                    Context context = getContext();
                    int i4 = h.f3087o;
                    ((h) childAt).g(context);
                }
            }
        }
    }

    public void setTabRippleColorResource(int i3) {
        Context context = getContext();
        ThreadLocal<TypedValue> threadLocal = f.a.f3719a;
        setTabRippleColor(context.getColorStateList(i3));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f3050l != colorStateList) {
            this.f3050l = colorStateList;
            m();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(e1.a aVar) {
        i();
    }

    public void setUnboundedRipple(boolean z3) {
        if (this.G != z3) {
            this.G = z3;
            for (int i3 = 0; i3 < this.f3044f.getChildCount(); i3++) {
                View childAt = this.f3044f.getChildAt(i3);
                if (childAt instanceof h) {
                    Context context = getContext();
                    int i4 = h.f3087o;
                    ((h) childAt).g(context);
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i3) {
        setUnboundedRipple(getResources().getBoolean(i3));
    }

    public void setupWithViewPager(e1.b bVar) {
        l(bVar, true, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i3) {
        b(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(c cVar) {
        c cVar2 = this.I;
        if (cVar2 != null) {
            this.J.remove(cVar2);
        }
        this.I = cVar;
        if (cVar == null || this.J.contains(cVar)) {
            return;
        }
        this.J.add(cVar);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b(view);
    }

    public void setSelectedTabIndicator(int i3) {
        if (i3 != 0) {
            setSelectedTabIndicator(f.a.a(getContext(), i3));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        b(view);
    }
}

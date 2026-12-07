package androidx.preference;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.l;
import androidx.fragment.app.n;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;
import x0.g;
import x0.h;
import x0.i;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends n implements PreferenceManager.c, PreferenceManager.a, PreferenceManager.b, DialogPreference.a {
    public PreferenceManager Y;
    public RecyclerView Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f1814a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f1815b0;
    public final c X = new c();

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f1816c0 = R.layout.preference_list_fragment;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Handler f1817d0 = new a();

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final Runnable f1818e0 = new RunnableC0022b();

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            b bVar;
            PreferenceScreen preferenceScreenR0;
            if (message.what == 1 && (preferenceScreenR0 = (bVar = b.this).r0()) != null) {
                bVar.Z.setAdapter(new androidx.preference.c(preferenceScreenR0));
                preferenceScreenR0.r();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.preference.b$b, reason: collision with other inner class name */
    public class RunnableC0022b implements Runnable {
        public RunnableC0022b() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = b.this.Z;
            recyclerView.focusableViewAvailable(recyclerView);
        }
    }

    public class c extends RecyclerView.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Drawable f1821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1822b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1823c = true;

        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void d(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            if (g(view, recyclerView)) {
                rect.bottom = this.f1822b;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void f(Canvas canvas, RecyclerView recyclerView, RecyclerView.y yVar) {
            if (this.f1821a == null) {
                return;
            }
            int childCount = recyclerView.getChildCount();
            int width = recyclerView.getWidth();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = recyclerView.getChildAt(i3);
                if (g(childAt, recyclerView)) {
                    int height = childAt.getHeight() + ((int) childAt.getY());
                    this.f1821a.setBounds(0, height, width, this.f1822b + height);
                    this.f1821a.draw(canvas);
                }
            }
        }

        public final boolean g(View view, RecyclerView recyclerView) {
            RecyclerView.b0 b0VarJ = recyclerView.J(view);
            boolean z3 = false;
            if (!((b0VarJ instanceof h) && ((h) b0VarJ).f4952y)) {
                return false;
            }
            boolean z4 = this.f1823c;
            int iIndexOfChild = recyclerView.indexOfChild(view);
            if (iIndexOfChild >= recyclerView.getChildCount() - 1) {
                return z4;
            }
            RecyclerView.b0 b0VarJ2 = recyclerView.J(recyclerView.getChildAt(iIndexOfChild + 1));
            if ((b0VarJ2 instanceof h) && ((h) b0VarJ2).f4951x) {
                z3 = true;
            }
            return z3;
        }
    }

    public interface d {
        boolean a(b bVar, Preference preference);
    }

    public interface e {
        boolean a(b bVar, Preference preference);
    }

    public interface f {
        boolean a(b bVar, PreferenceScreen preferenceScreen);
    }

    @Override // androidx.fragment.app.n
    public void N(Bundle bundle) {
        super.N(bundle);
        TypedValue typedValue = new TypedValue();
        j().getTheme().resolveAttribute(R.attr.preferenceTheme, typedValue, true);
        int i3 = typedValue.resourceId;
        if (i3 == 0) {
            i3 = R.style.PreferenceThemeOverlay;
        }
        j().getTheme().applyStyle(i3, false);
        PreferenceManager preferenceManager = new PreferenceManager(m());
        this.Y = preferenceManager;
        preferenceManager.setOnNavigateToScreenListener(this);
        Bundle bundle2 = this.f1409i;
        s0(bundle, bundle2 != null ? bundle2.getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT") : null);
    }

    @Override // androidx.fragment.app.n
    public View O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView;
        TypedArray typedArrayObtainStyledAttributes = m().obtainStyledAttributes(null, i.f4960h, R.attr.preferenceFragmentCompatStyle, 0);
        this.f1816c0 = typedArrayObtainStyledAttributes.getResourceId(0, this.f1816c0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(3, true);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(m());
        View viewInflate = layoutInflaterCloneInContext.inflate(this.f1816c0, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(android.R.id.list_container);
        if (!(viewFindViewById instanceof ViewGroup)) {
            throw new IllegalStateException("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
        }
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
        if (!m().getPackageManager().hasSystemFeature("android.hardware.type.automotive") || (recyclerView = (RecyclerView) viewGroup2.findViewById(R.id.recycler_view)) == null) {
            recyclerView = (RecyclerView) layoutInflaterCloneInContext.inflate(R.layout.preference_recyclerview, viewGroup2, false);
            recyclerView.setLayoutManager(new LinearLayoutManager(m()));
            recyclerView.setAccessibilityDelegateCompat(new g(recyclerView));
        }
        this.Z = recyclerView;
        recyclerView.g(this.X);
        c cVar = this.X;
        Objects.requireNonNull(cVar);
        if (drawable != null) {
            cVar.f1822b = drawable.getIntrinsicHeight();
        } else {
            cVar.f1822b = 0;
        }
        cVar.f1821a = drawable;
        b.this.Z.P();
        if (dimensionPixelSize != -1) {
            c cVar2 = this.X;
            cVar2.f1822b = dimensionPixelSize;
            b.this.Z.P();
        }
        this.X.f1823c = z3;
        if (this.Z.getParent() == null) {
            viewGroup2.addView(this.Z);
        }
        this.f1817d0.post(this.f1818e0);
        return viewInflate;
    }

    @Override // androidx.fragment.app.n
    public void P() {
        this.f1817d0.removeCallbacks(this.f1818e0);
        this.f1817d0.removeMessages(1);
        if (this.f1814a0) {
            this.Z.setAdapter(null);
            PreferenceScreen preferenceScreenR0 = r0();
            if (preferenceScreenR0 != null) {
                preferenceScreenR0.w();
            }
        }
        this.Z = null;
        this.F = true;
    }

    @Override // androidx.fragment.app.n
    public void U(Bundle bundle) {
        PreferenceScreen preferenceScreenR0 = r0();
        if (preferenceScreenR0 != null) {
            Bundle bundle2 = new Bundle();
            preferenceScreenR0.c(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    @Override // androidx.fragment.app.n
    public void V() {
        this.F = true;
        this.Y.setOnPreferenceTreeClickListener(this);
        this.Y.setOnDisplayPreferenceDialogListener(this);
    }

    @Override // androidx.fragment.app.n
    public void W() {
        this.F = true;
        this.Y.setOnPreferenceTreeClickListener(null);
        this.Y.setOnDisplayPreferenceDialogListener(null);
    }

    @Override // androidx.fragment.app.n
    public void X(View view, Bundle bundle) {
        PreferenceScreen preferenceScreenR0;
        Bundle bundle2;
        PreferenceScreen preferenceScreenR1;
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (preferenceScreenR1 = r0()) != null) {
            preferenceScreenR1.b(bundle2);
        }
        if (this.f1814a0 && (preferenceScreenR0 = r0()) != null) {
            this.Z.setAdapter(new androidx.preference.c(preferenceScreenR0));
            preferenceScreenR0.r();
        }
        this.f1815b0 = true;
    }

    @Override // androidx.preference.PreferenceManager.a
    public void b(Preference preference) {
        l dVar;
        if (!(j() instanceof d ? ((d) j()).a(this, preference) : false) && u().I("androidx.preference.PreferenceFragment.DIALOG") == null) {
            if (preference instanceof EditTextPreference) {
                String str = preference.f1779o;
                dVar = new x0.a();
                Bundle bundle = new Bundle(1);
                bundle.putString("key", str);
                dVar.k0(bundle);
            } else if (preference instanceof ListPreference) {
                String str2 = preference.f1779o;
                dVar = new x0.c();
                Bundle bundle2 = new Bundle(1);
                bundle2.putString("key", str2);
                dVar.k0(bundle2);
            } else {
                if (!(preference instanceof MultiSelectListPreference)) {
                    StringBuilder sbA = android.support.v4.media.b.a("Cannot display dialog for an unknown Preference type: ");
                    sbA.append(preference.getClass().getSimpleName());
                    sbA.append(". Make sure to implement onPreferenceDisplayDialog() to handle displaying a custom dialog for this Preference.");
                    throw new IllegalArgumentException(sbA.toString());
                }
                String str3 = preference.f1779o;
                dVar = new x0.d();
                Bundle bundle3 = new Bundle(1);
                bundle3.putString("key", str3);
                dVar.k0(bundle3);
            }
            dVar.p0(this, 0);
            dVar.u0(u(), "androidx.preference.PreferenceFragment.DIALOG");
        }
    }

    @Override // androidx.preference.DialogPreference.a
    public <T extends Preference> T g(CharSequence charSequence) {
        PreferenceManager preferenceManager = this.Y;
        if (preferenceManager == null) {
            return null;
        }
        return (T) preferenceManager.findPreference(charSequence);
    }

    public PreferenceScreen r0() {
        return this.Y.getPreferenceScreen();
    }

    public abstract void s0(Bundle bundle, String str);

    public void t0(PreferenceScreen preferenceScreen) {
        if (!this.Y.setPreferences(preferenceScreen) || preferenceScreen == null) {
            return;
        }
        this.f1814a0 = true;
        if (!this.f1815b0 || this.f1817d0.hasMessages(1)) {
            return;
        }
        this.f1817d0.obtainMessage(1).sendToTarget();
    }

    public void u0(int i3, String str) {
        Preference preference;
        Preference preferenceS;
        PreferenceManager preferenceManager = this.Y;
        if (preferenceManager == null) {
            throw new RuntimeException("This should be called after super.onCreate.");
        }
        PreferenceScreen preferenceScreenInflateFromResource = preferenceManager.inflateFromResource(m(), i3, null);
        if (str != null) {
            preferenceS = preferenceScreenInflateFromResource.S(str);
            if (!(preferenceS instanceof PreferenceScreen)) {
                preference = preferenceScreenInflateFromResource;
                preference = preferenceS;
                throw new IllegalArgumentException(b0.c.a("Preference object with key ", str, " is not a PreferenceScreen"));
            }
        }
        preference = preferenceScreenInflateFromResource;
        preference = preferenceS;
        preference = preferenceScreenInflateFromResource;
        t0((PreferenceScreen) preference);
    }
}

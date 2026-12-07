package i0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakHashMap<View, r> f4062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f4063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f4064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f4065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f4066e;

    public class a implements m {
        @Override // i0.m
        public i0.c a(i0.c cVar) {
            return cVar;
        }
    }

    public static class c {

        public class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public v f4071a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f4072b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ k f4073c;

            public a(View view, k kVar) {
                this.f4072b = view;
                this.f4073c = kVar;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                v vVarJ = v.j(windowInsets, view);
                int i3 = Build.VERSION.SDK_INT;
                if (i3 < 30) {
                    c.a(windowInsets, this.f4072b);
                    if (vVarJ.equals(this.f4071a)) {
                        return this.f4073c.a(view, vVarJ).h();
                    }
                }
                this.f4071a = vVarJ;
                v vVarA = this.f4073c.a(view, vVarJ);
                if (i3 >= 30) {
                    return vVarA.h();
                }
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                view.requestApplyInsets();
                return vVarA.h();
            }
        }

        public static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        public static v b(View view, v vVar, Rect rect) {
            WindowInsets windowInsetsH = vVar.h();
            if (windowInsetsH != null) {
                return v.j(view.computeSystemWindowInsets(windowInsetsH, rect), view);
            }
            rect.setEmpty();
            return vVar;
        }

        public static void c(View view, k kVar) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(R.id.tag_on_apply_window_listener, kVar);
            }
            if (kVar == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, kVar));
            }
        }
    }

    public static class d {
        public static v a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            v vVarJ = v.j(rootWindowInsets, null);
            vVarJ.f4083a.n(vVarJ);
            vVarJ.f4083a.d(view.getRootView());
            return vVarJ;
        }
    }

    public static class e {
        public static void a(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i3, int i4) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i3, i4);
        }
    }

    public interface f {
        boolean a(View view, KeyEvent keyEvent);
    }

    public static class g {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ArrayList<WeakReference<View>> f4074d = new ArrayList<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakHashMap<View, Boolean> f4075a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public SparseArray<WeakReference<View>> f4076b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public WeakReference<KeyEvent> f4077c = null;

        public final View a(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f4075a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewA = a(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewA != null) {
                            return viewA;
                        }
                    }
                }
                if (b(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        public final boolean b(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((f) arrayList.get(size)).a(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }
    }

    static {
        new AtomicInteger(1);
        f4062a = null;
        f4064c = false;
        f4065d = new int[]{R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        f4066e = new a();
        new WeakHashMap();
    }

    public static void a(View view, j0.b.a aVar) {
        i0.a aVarE = e(view);
        if (aVarE == null) {
            aVarE = new i0.a();
        }
        p(view, aVarE);
        m(aVar.a(), view);
        h(view).add(aVar);
        i(view, 0);
    }

    public static r b(View view) {
        if (f4062a == null) {
            f4062a = new WeakHashMap<>();
        }
        r rVar = f4062a.get(view);
        if (rVar != null) {
            return rVar;
        }
        r rVar2 = new r(view);
        f4062a.put(view, rVar2);
        return rVar2;
    }

    public static v c(View view, v vVar) {
        WindowInsets windowInsetsH = vVar.h();
        if (windowInsetsH != null) {
            WindowInsets windowInsetsDispatchApplyWindowInsets = view.dispatchApplyWindowInsets(windowInsetsH);
            if (!windowInsetsDispatchApplyWindowInsets.equals(windowInsetsH)) {
                return v.j(windowInsetsDispatchApplyWindowInsets, view);
            }
        }
        return vVar;
    }

    public static boolean d(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList<WeakReference<View>> arrayList = g.f4074d;
        g gVar = (g) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (gVar == null) {
            gVar = new g();
            view.setTag(R.id.tag_unhandled_key_event_manager, gVar);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap<View, Boolean> weakHashMap = gVar.f4075a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList2 = g.f4074d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    if (gVar.f4075a == null) {
                        gVar.f4075a = new WeakHashMap<>();
                    }
                    int size = arrayList2.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        ArrayList<WeakReference<View>> arrayList3 = g.f4074d;
                        View view2 = arrayList3.get(size).get();
                        if (view2 == null) {
                            arrayList3.remove(size);
                        } else {
                            gVar.f4075a.put(view2, Boolean.TRUE);
                            for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                gVar.f4075a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                }
            }
        }
        View viewA = gVar.a(view, keyEvent);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                if (gVar.f4076b == null) {
                    gVar.f4076b = new SparseArray<>();
                }
                gVar.f4076b.put(keyCode, new WeakReference<>(viewA));
            }
        }
        return viewA != null;
    }

    public static i0.a e(View view) {
        View.AccessibilityDelegate accessibilityDelegateF = f(view);
        if (accessibilityDelegateF == null) {
            return null;
        }
        return accessibilityDelegateF instanceof i0.a.C0054a ? ((i0.a.C0054a) accessibilityDelegateF).f4035a : new i0.a(accessibilityDelegateF);
    }

    public static View.AccessibilityDelegate f(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return view.getAccessibilityDelegate();
        }
        if (f4064c) {
            return null;
        }
        if (f4063b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f4063b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f4064c = true;
                return null;
            }
        }
        try {
            Object obj = f4063b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f4064c = true;
            return null;
        }
    }

    public static CharSequence g(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = view.getAccessibilityPaneTitle();
        } else {
            tag = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    public static List<j0.b.a> h(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static void i(View view, int i3) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z3 = g(view) != null && view.getVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z3) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z3 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i3);
                if (z3) {
                    accessibilityEventObtain.getText().add(g(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                    for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                        if (((View) parent).getImportantForAccessibility() == 4) {
                            view.setImportantForAccessibility(2);
                            break;
                        }
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i3 == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i3);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(g(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i3);
                } catch (AbstractMethodError e4) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e4);
                }
            }
        }
    }

    public static v j(View view, v vVar) {
        WindowInsets windowInsetsH = vVar.h();
        if (windowInsetsH != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsH);
            if (!windowInsetsOnApplyWindowInsets.equals(windowInsetsH)) {
                return v.j(windowInsetsOnApplyWindowInsets, view);
            }
        }
        return vVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static i0.c k(View view, i0.c cVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + cVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        l lVar = (l) view.getTag(R.id.tag_on_receive_content_listener);
        if (lVar == null) {
            return (view instanceof m ? (m) view : f4066e).a(cVar);
        }
        i0.c cVarA = lVar.a(view, cVar);
        if (cVarA == null) {
            return null;
        }
        return (view instanceof m ? (m) view : f4066e).a(cVarA);
    }

    public static void l(View view, int i3) {
        m(i3, view);
        i(view, 0);
    }

    public static void m(int i3, View view) {
        List<j0.b.a> listH = h(view);
        for (int i4 = 0; i4 < listH.size(); i4++) {
            if (listH.get(i4).a() == i3) {
                listH.remove(i4);
                return;
            }
        }
    }

    public static void n(View view, j0.b.a aVar, CharSequence charSequence, j0.d dVar) {
        if (dVar != null) {
            a(view, new j0.b.a(null, aVar.f4177b, null, dVar, aVar.f4178c));
        } else {
            m(aVar.a(), view);
            i(view, 0);
        }
    }

    public static void o(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 29) {
            e.a(view, context, iArr, attributeSet, typedArray, i3, i4);
        }
    }

    public static void p(View view, i0.a aVar) {
        if (aVar == null && (f(view) instanceof i0.a.C0054a)) {
            aVar = new i0.a();
        }
        view.setAccessibilityDelegate(aVar == null ? null : aVar.f4034b);
    }

    public static abstract class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<T> f4068b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4069c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4070d;

        public b(int i3, Class<T> cls, int i4) {
            this.f4067a = i3;
            this.f4068b = cls;
            this.f4070d = 0;
            this.f4069c = i4;
        }

        public boolean a(Boolean bool, Boolean bool2) {
            return (bool == null ? false : bool.booleanValue()) == (bool2 == null ? false : bool2.booleanValue());
        }

        public abstract T b(View view);

        public abstract void c(View view, T t3);

        public T d(View view) {
            if (Build.VERSION.SDK_INT >= this.f4069c) {
                return b(view);
            }
            T t3 = (T) view.getTag(this.f4067a);
            if (this.f4068b.isInstance(t3)) {
                return t3;
            }
            return null;
        }

        public void e(View view, T t3) {
            if (Build.VERSION.SDK_INT >= this.f4069c) {
                c(view, t3);
                return;
            }
            if (f(d(view), t3)) {
                i0.a aVarE = o.e(view);
                if (aVarE == null) {
                    aVarE = new i0.a();
                }
                o.p(view, aVarE);
                view.setTag(this.f4067a, t3);
                o.i(view, this.f4070d);
            }
        }

        public abstract boolean f(T t3, T t4);

        public b(int i3, Class<T> cls, int i4, int i5) {
            this.f4067a = i3;
            this.f4068b = cls;
            this.f4070d = i4;
            this.f4069c = i5;
        }
    }
}

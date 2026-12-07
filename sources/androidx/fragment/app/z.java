package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class z implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b0 f1567d;

    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ h0 f1568d;

        public a(h0 h0Var) {
            this.f1568d = h0Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            h0 h0Var = this.f1568d;
            n nVar = h0Var.f1341c;
            h0Var.k();
            x0.f((ViewGroup) nVar.H.getParent(), z.this.f1567d).e();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public z(b0 b0Var) {
        this.f1567d = b0Var;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        h0 h0VarH;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f1567d);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s0.a.f4817a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        String string = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue != null) {
            ClassLoader classLoader = context.getClassLoader();
            o.h<ClassLoader, o.h<String, Class<?>>> hVar = x.f1535a;
            try {
                zIsAssignableFrom = n.class.isAssignableFrom(x.b(classLoader, attributeValue));
            } catch (ClassNotFoundException unused) {
                zIsAssignableFrom = false;
            }
            if (zIsAssignableFrom) {
                int id = view != null ? view.getId() : 0;
                if (id == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                n nVarH = resourceId != -1 ? this.f1567d.H(resourceId) : null;
                if (nVarH == null && string != null) {
                    nVarH = this.f1567d.I(string);
                }
                if (nVarH == null && id != -1) {
                    nVarH = this.f1567d.H(id);
                }
                if (nVarH == null) {
                    nVarH = this.f1567d.K().a(context.getClassLoader(), attributeValue);
                    nVarH.f1416p = true;
                    nVarH.f1425y = resourceId != 0 ? resourceId : id;
                    nVarH.f1426z = id;
                    nVarH.A = string;
                    nVarH.f1417q = true;
                    b0 b0Var = this.f1567d;
                    nVarH.f1421u = b0Var;
                    y<?> yVar = b0Var.f1256q;
                    nVarH.f1422v = yVar;
                    nVarH.S(yVar.f1564e, attributeSet, nVarH.f1405e);
                    h0VarH = this.f1567d.a(nVarH);
                    if (b0.N(2)) {
                        Log.v("FragmentManager", "Fragment " + nVarH + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                } else {
                    if (nVarH.f1417q) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                    }
                    nVarH.f1417q = true;
                    b0 b0Var2 = this.f1567d;
                    nVarH.f1421u = b0Var2;
                    y<?> yVar2 = b0Var2.f1256q;
                    nVarH.f1422v = yVar2;
                    nVarH.S(yVar2.f1564e, attributeSet, nVarH.f1405e);
                    h0VarH = this.f1567d.h(nVarH);
                    if (b0.N(2)) {
                        Log.v("FragmentManager", "Retained Fragment " + nVarH + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                }
                nVarH.G = (ViewGroup) view;
                h0VarH.k();
                h0VarH.j();
                View view2 = nVarH.H;
                if (view2 == null) {
                    throw new IllegalStateException(b0.c.a("Fragment ", attributeValue, " did not create a view."));
                }
                if (resourceId != 0) {
                    view2.setId(resourceId);
                }
                if (nVarH.H.getTag() == null) {
                    nVarH.H.setTag(string);
                }
                nVarH.H.addOnAttachStateChangeListener(new a(h0VarH));
                return nVarH.H;
            }
        }
        return null;
    }
}

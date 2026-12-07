package e;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.a0;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?>[] f3439b = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f3440c = {R.attr.onClick};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f3441d = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o.h<String, Constructor<? extends View>> f3442e = new o.h<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f3443a = new Object[2];

    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final View f3444d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f3445e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Method f3446f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Context f3447g;

        public a(View view, String str) {
            this.f3444d = view;
            this.f3445e = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String string;
            Method method;
            if (this.f3446f != null) {
                break;
            }
            Context context = this.f3444d.getContext();
            while (true) {
                if (context == null) {
                    int id = this.f3444d.getId();
                    if (id == -1) {
                        string = "";
                    } else {
                        StringBuilder sbA = android.support.v4.media.b.a(" with id '");
                        sbA.append(this.f3444d.getContext().getResources().getResourceEntryName(id));
                        sbA.append("'");
                        string = sbA.toString();
                    }
                    StringBuilder sbA2 = android.support.v4.media.b.a("Could not find method ");
                    sbA2.append(this.f3445e);
                    sbA2.append("(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                    sbA2.append(this.f3444d.getClass());
                    sbA2.append(string);
                    throw new IllegalStateException(sbA2.toString());
                }
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f3445e, View.class)) != null) {
                        this.f3446f = method;
                        this.f3447g = context;
                        break;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            try {
                this.f3446f.invoke(this.f3447g, view);
            } catch (IllegalAccessException e4) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e4);
            } catch (InvocationTargetException e5) {
                throw new IllegalStateException("Could not execute method for android:onClick", e5);
            }
        }
    }

    public androidx.appcompat.widget.d a(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.d(context, attributeSet);
    }

    public androidx.appcompat.widget.f b(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.f(context, attributeSet);
    }

    public androidx.appcompat.widget.g c(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.g(context, attributeSet);
    }

    public androidx.appcompat.widget.r d(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.r(context, attributeSet, xyz.aethersx2.custom.R.attr.radioButtonStyle);
    }

    public a0 e(Context context, AttributeSet attributeSet) {
        return new a0(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) {
        String str3;
        o.h<String, Constructor<? extends View>> hVar = f3442e;
        Constructor<? extends View> orDefault = hVar.getOrDefault(str, null);
        if (orDefault == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            orDefault = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f3439b);
            hVar.put(str, orDefault);
        }
        orDefault.setAccessible(true);
        return orDefault.newInstance(this.f3443a);
    }

    public final void g(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }
}

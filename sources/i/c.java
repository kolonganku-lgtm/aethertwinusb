package i;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class c extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Resources.Theme f3971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f3972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Configuration f3973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Resources f3974e;

    public c() {
        super(null);
    }

    public void a(Configuration configuration) {
        if (this.f3974e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f3973d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f3973d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        if (this.f3971b == null) {
            this.f3971b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f3971b.setTo(theme);
            }
        }
        this.f3971b.applyStyle(this.f3970a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f3974e == null) {
            Configuration configuration = this.f3973d;
            if (configuration == null) {
                this.f3974e = super.getResources();
            } else {
                this.f3974e = createConfigurationContext(configuration).getResources();
            }
        }
        return this.f3974e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f3972c == null) {
            this.f3972c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f3972c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f3971b;
        if (theme != null) {
            return theme;
        }
        if (this.f3970a == 0) {
            this.f3970a = R.style.Theme_AppCompat_Light;
        }
        b();
        return this.f3971b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i3) {
        if (this.f3970a != i3) {
            this.f3970a = i3;
            b();
        }
    }

    public c(Context context, int i3) {
        super(context);
        this.f3970a = i3;
    }
}

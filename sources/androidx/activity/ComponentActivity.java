package androidx.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.g;
import androidx.lifecycle.h;
import androidx.lifecycle.n;
import androidx.lifecycle.s;
import androidx.lifecycle.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class ComponentActivity extends y.d implements t, androidx.savedstate.c, f, androidx.activity.result.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b.a f79e = new b.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f80f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.savedstate.b f81g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s f82h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final OnBackPressedDispatcher f83i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.activity.result.e f84j;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ComponentActivity.super.onBackPressed();
            } catch (IllegalStateException e4) {
                if (!TextUtils.equals(e4.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e4;
                }
            }
        }
    }

    public class b extends androidx.activity.result.e {
        public b() {
        }
    }

    public class c implements androidx.savedstate.a.b {
        public c() {
        }

        @Override // androidx.savedstate.a.b
        @SuppressLint({"SyntheticAccessor"})
        public Bundle a() {
            Bundle bundle = new Bundle();
            androidx.activity.result.e eVar = ComponentActivity.this.f84j;
            Objects.requireNonNull(eVar);
            bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(eVar.f118c.values()));
            bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(eVar.f118c.keySet()));
            bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(eVar.f120e));
            bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) eVar.f123h.clone());
            bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", eVar.f116a);
            return bundle;
        }
    }

    public class d implements b.b {
        public d() {
        }

        @Override // b.b
        @SuppressLint({"SyntheticAccessor"})
        public void a(Context context) {
            Bundle bundleA = ComponentActivity.this.f81g.f2252b.a("android:support:activity-result");
            if (bundleA != null) {
                androidx.activity.result.e eVar = ComponentActivity.this.f84j;
                Objects.requireNonNull(eVar);
                ArrayList<Integer> integerArrayList = bundleA.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                ArrayList<String> stringArrayList = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                if (stringArrayList == null || integerArrayList == null) {
                    return;
                }
                eVar.f120e = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                eVar.f116a = (Random) bundleA.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
                eVar.f123h.putAll(bundleA.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
                for (int i3 = 0; i3 < stringArrayList.size(); i3++) {
                    String str = stringArrayList.get(i3);
                    if (eVar.f118c.containsKey(str)) {
                        Integer numRemove = eVar.f118c.remove(str);
                        if (!eVar.f123h.containsKey(str)) {
                            eVar.f117b.remove(numRemove);
                        }
                    }
                    int iIntValue = integerArrayList.get(i3).intValue();
                    String str2 = stringArrayList.get(i3);
                    eVar.f117b.put(Integer.valueOf(iIntValue), str2);
                    eVar.f118c.put(str2, Integer.valueOf(iIntValue));
                }
            }
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public s f92a;
    }

    public ComponentActivity() {
        h hVar = new h(this);
        this.f80f = hVar;
        androidx.savedstate.b bVar = new androidx.savedstate.b(this);
        this.f81g = bVar;
        this.f83i = new OnBackPressedDispatcher(new a());
        new AtomicInteger();
        this.f84j = new b();
        hVar.a(new androidx.lifecycle.e() { // from class: androidx.activity.ComponentActivity.3
            @Override // androidx.lifecycle.e
            public void g(g gVar, androidx.lifecycle.d.b bVar2) {
                if (bVar2 == androidx.lifecycle.d.b.ON_STOP) {
                    Window window = ComponentActivity.this.getWindow();
                    View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                    if (viewPeekDecorView != null) {
                        viewPeekDecorView.cancelPendingInputEvents();
                    }
                }
            }
        });
        hVar.a(new androidx.lifecycle.e() { // from class: androidx.activity.ComponentActivity.4
            @Override // androidx.lifecycle.e
            public void g(g gVar, androidx.lifecycle.d.b bVar2) {
                if (bVar2 == androidx.lifecycle.d.b.ON_DESTROY) {
                    ComponentActivity.this.f79e.f2370b = null;
                    if (ComponentActivity.this.isChangingConfigurations()) {
                        return;
                    }
                    ComponentActivity.this.f().a();
                }
            }
        });
        hVar.a(new androidx.lifecycle.e() { // from class: androidx.activity.ComponentActivity.5
            @Override // androidx.lifecycle.e
            public void g(g gVar, androidx.lifecycle.d.b bVar2) {
                ComponentActivity.this.m();
                h hVar2 = ComponentActivity.this.f80f;
                hVar2.d("removeObserver");
                hVar2.f1611a.e(this);
            }
        });
        bVar.f2252b.b("android:support:activity-result", new c());
        l(new d());
    }

    @Override // androidx.lifecycle.g
    public androidx.lifecycle.d a() {
        return this.f80f;
    }

    @Override // android.app.Activity
    public void addContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        n();
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.activity.f
    public final OnBackPressedDispatcher d() {
        return this.f83i;
    }

    @Override // androidx.savedstate.c
    public final androidx.savedstate.a e() {
        return this.f81g.f2252b;
    }

    @Override // androidx.lifecycle.t
    public s f() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        m();
        return this.f82h;
    }

    @Override // androidx.activity.result.f
    public final androidx.activity.result.e h() {
        return this.f84j;
    }

    public final void l(b.b bVar) {
        b.a aVar = this.f79e;
        if (aVar.f2370b != null) {
            bVar.a(aVar.f2370b);
        }
        aVar.f2369a.add(bVar);
    }

    public void m() {
        if (this.f82h == null) {
            e eVar = (e) getLastNonConfigurationInstance();
            if (eVar != null) {
                this.f82h = eVar.f92a;
            }
            if (this.f82h == null) {
                this.f82h = new s();
            }
        }
    }

    public final void n() {
        getWindow().getDecorView().setTag(R.id.view_tree_lifecycle_owner, this);
        getWindow().getDecorView().setTag(R.id.view_tree_view_model_store_owner, this);
        getWindow().getDecorView().setTag(R.id.view_tree_saved_state_registry_owner, this);
    }

    @Override // android.app.Activity
    @Deprecated
    public void onActivityResult(int i3, int i4, Intent intent) {
        if (this.f84j.a(i3, i4, intent)) {
            return;
        }
        super.onActivityResult(i3, i4, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.f83i.b();
    }

    @Override // y.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f81g.a(bundle);
        b.a aVar = this.f79e;
        aVar.f2370b = this;
        Iterator<b.b> it = aVar.f2369a.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
        super.onCreate(bundle);
        n.c(this);
    }

    @Override // android.app.Activity
    @Deprecated
    public void onRequestPermissionsResult(int i3, String[] strArr, int[] iArr) {
        if (this.f84j.a(i3, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i3, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        e eVar;
        s sVar = this.f82h;
        if (sVar == null && (eVar = (e) getLastNonConfigurationInstance()) != null) {
            sVar = eVar.f92a;
        }
        if (sVar == null) {
            return null;
        }
        e eVar2 = new e();
        eVar2.f92a = sVar;
        return eVar2;
    }

    @Override // y.d, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        h hVar = this.f80f;
        if (hVar instanceof h) {
            androidx.lifecycle.d.c cVar = androidx.lifecycle.d.c.CREATED;
            hVar.d("setCurrentState");
            hVar.g(cVar);
        }
        super.onSaveInstanceState(bundle);
        this.f81g.b(bundle);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (a1.a.a()) {
                Trace.beginSection("reportFullyDrawn() for " + getComponentName());
            }
            super.reportFullyDrawn();
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i3) {
        n();
        super.setContentView(i3);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i3) {
        super.startActivityForResult(intent, i3);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i3, Intent intent, int i4, int i5, int i6) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i3, intent, i4, i5, i6);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i3, Bundle bundle) {
        super.startActivityForResult(intent, i3, bundle);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i3, Intent intent, int i4, int i5, int i6, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i3, intent, i4, i5, i6, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        n();
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        n();
        super.setContentView(view, layoutParams);
    }
}

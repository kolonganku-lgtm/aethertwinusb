package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.lifecycle.d;
import androidx.lifecycle.e;
import androidx.lifecycle.g;
import androidx.lifecycle.h;
import i.f;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
final class Recreator implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f2243a;

    public static final class a implements androidx.savedstate.a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set<String> f2244a = new HashSet();

        public a(androidx.savedstate.a aVar) {
            aVar.b("androidx.savedstate.Restarter", this);
        }

        @Override // androidx.savedstate.a.b
        public Bundle a() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.f2244a));
            return bundle;
        }
    }

    public Recreator(c cVar) {
        this.f2243a = cVar;
    }

    @Override // androidx.lifecycle.e
    public void g(g gVar, d.b bVar) {
        if (bVar != d.b.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        h hVar = (h) gVar.a();
        hVar.d("removeObserver");
        hVar.f1611a.e(this);
        Bundle bundleA = this.f2243a.e().a("androidx.savedstate.Restarter");
        if (bundleA == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        for (String str : stringArrayList) {
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str, false, Recreator.class.getClassLoader()).asSubclass(androidx.savedstate.a.InterfaceC0025a.class);
                try {
                    Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    try {
                        ((androidx.savedstate.a.InterfaceC0025a) declaredConstructor.newInstance(new Object[0])).a(this.f2243a);
                    } catch (Exception e4) {
                        throw new RuntimeException(f.a("Failed to instantiate ", str), e4);
                    }
                } catch (NoSuchMethodException e5) {
                    StringBuilder sbA = android.support.v4.media.b.a("Class");
                    sbA.append(clsAsSubclass.getSimpleName());
                    sbA.append(" must have default constructor in order to be automatically recreated");
                    throw new IllegalStateException(sbA.toString(), e5);
                }
            } catch (ClassNotFoundException e6) {
                throw new RuntimeException(b0.c.a("Class ", str, " wasn't found"), e6);
            }
        }
    }
}

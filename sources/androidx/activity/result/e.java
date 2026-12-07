package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Random f116a = new Random();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Integer, String> f117b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, Integer> f118c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, c> f119d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<String> f120e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Map<String, b<?>> f121f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map<String, Object> f122g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bundle f123h = new Bundle();

    /* JADX INFO: Add missing generic type declarations: [I] */
    public class a<I> extends androidx.activity.result.c<I> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f125b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ c.a f126c;

        public a(String str, int i3, c.a aVar) {
            this.f124a = str;
            this.f125b = i3;
            this.f126c = aVar;
        }

        @Override // androidx.activity.result.c
        public void a() {
            e.this.c(this.f124a);
        }
    }

    public static class b<O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.activity.result.b<O> f128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c.a<?, O> f129b;

        public b(androidx.activity.result.b<O> bVar, c.a<?, O> aVar) {
            this.f128a = bVar;
            this.f129b = aVar;
        }
    }

    public static class c {
    }

    public final boolean a(int i3, int i4, Intent intent) {
        androidx.activity.result.b<?> bVar;
        String str = this.f117b.get(Integer.valueOf(i3));
        if (str == null) {
            return false;
        }
        this.f120e.remove(str);
        b<?> bVar2 = this.f121f.get(str);
        if (bVar2 != null && (bVar = bVar2.f128a) != null) {
            bVar.a(bVar2.f129b.c(i4, intent));
            return true;
        }
        this.f122g.remove(str);
        this.f123h.putParcelable(str, new androidx.activity.result.a(i4, intent));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <I, O> androidx.activity.result.c<I> b(String str, c.a<I, O> aVar, androidx.activity.result.b<O> bVar) {
        int iIntValue;
        Integer num = this.f118c.get(str);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            int iNextInt = this.f116a.nextInt(2147418112);
            while (true) {
                iIntValue = iNextInt + 65536;
                if (!this.f117b.containsKey(Integer.valueOf(iIntValue))) {
                    break;
                }
                iNextInt = this.f116a.nextInt(2147418112);
            }
            this.f117b.put(Integer.valueOf(iIntValue), str);
            this.f118c.put(str, Integer.valueOf(iIntValue));
        }
        this.f121f.put(str, new b<>(bVar, aVar));
        if (this.f122g.containsKey(str)) {
            Object obj = this.f122g.get(str);
            this.f122g.remove(str);
            bVar.a(obj);
        }
        androidx.activity.result.a aVar2 = (androidx.activity.result.a) this.f123h.getParcelable(str);
        if (aVar2 != null) {
            this.f123h.remove(str);
            bVar.a(aVar.c(aVar2.f114d, aVar2.f115e));
        }
        return new a(str, iIntValue, aVar);
    }

    public final void c(String str) {
        Integer numRemove;
        if (!this.f120e.contains(str) && (numRemove = this.f118c.remove(str)) != null) {
            this.f117b.remove(numRemove);
        }
        this.f121f.remove(str);
        if (this.f122g.containsKey(str)) {
            StringBuilder sbA = d.a("Dropping pending result for request ", str, ": ");
            sbA.append(this.f122g.get(str));
            Log.w("ActivityResultRegistry", sbA.toString());
            this.f122g.remove(str);
        }
        if (this.f123h.containsKey(str)) {
            StringBuilder sbA2 = d.a("Dropping pending result for request ", str, ": ");
            sbA2.append(this.f123h.getParcelable(str));
            Log.w("ActivityResultRegistry", sbA2.toString());
            this.f123h.remove(str);
        }
        if (this.f119d.get(str) != null) {
            throw null;
        }
    }
}

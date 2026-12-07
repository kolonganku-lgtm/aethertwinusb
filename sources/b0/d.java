package b0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import f0.m;
import f0.o;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f2376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o.f<String, Typeface> f2377b;

    public static class a extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a0.b.a f2378a;

        public a(a0.b.a aVar) {
            this.f2378a = aVar;
        }
    }

    static {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            f2376a = new h();
        } else if (i3 >= 28) {
            f2376a = new g();
        } else {
            f2376a = new f();
        }
        f2377b = new o.f<>(16);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    public static Typeface a(Context context, a0.a.InterfaceC0003a interfaceC0003a, Resources resources, int i3, int i4, a0.b.a aVar, Handler handler, boolean z3) {
        Typeface typefaceA;
        Typeface typefaceCreate;
        if (interfaceC0003a instanceof a0.a.d) {
            a0.a.d dVar = (a0.a.d) interfaceC0003a;
            String str = dVar.f14d;
            typefaceA = null;
            boolean z4 = false;
            if (str == null || str.isEmpty()) {
                typefaceCreate = null;
            } else {
                typefaceCreate = Typeface.create(str, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                    typefaceCreate = null;
                }
            }
            if (typefaceCreate != null) {
                if (aVar != null) {
                    aVar.b(typefaceCreate, handler);
                }
                return typefaceCreate;
            }
            if (!z3 ? aVar == null : dVar.f13c == 0) {
                z4 = true;
            }
            int i5 = z3 ? dVar.f12b : -1;
            Handler handlerC = a0.b.a.c(handler);
            a aVar2 = new a(aVar);
            f0.e eVar = dVar.f11a;
            f0.c cVar = new f0.c(aVar2, handlerC);
            if (z4) {
                o.f<String, Typeface> fVar = f0.j.f3744a;
                String str2 = eVar.f3733e + "-" + i4;
                Typeface typefaceA2 = f0.j.f3744a.a(str2);
                if (typefaceA2 != null) {
                    handlerC.post(new f0.a(cVar, aVar2, typefaceA2));
                    typefaceA = typefaceA2;
                } else if (i5 == -1) {
                    f0.j.a aVarA = f0.j.a(str2, context, eVar, i4);
                    cVar.a(aVarA);
                    typefaceA = aVarA.f3748a;
                } else {
                    try {
                        try {
                            try {
                                f0.j.a aVar3 = (f0.j.a) f0.j.f3745b.submit(new f0.f(str2, context, eVar, i4)).get(i5, TimeUnit.MILLISECONDS);
                                cVar.a(aVar3);
                                typefaceA = aVar3.f3748a;
                            } catch (ExecutionException e4) {
                                throw new RuntimeException(e4);
                            }
                        } catch (InterruptedException e5) {
                            throw e5;
                        } catch (TimeoutException unused) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (InterruptedException unused2) {
                        cVar.f3727b.post(new f0.b(cVar, cVar.f3726a, -3));
                    }
                }
            } else {
                o.f<String, Typeface> fVar2 = f0.j.f3744a;
                String str3 = eVar.f3733e + "-" + i4;
                Typeface typefaceA3 = f0.j.f3744a.a(str3);
                if (typefaceA3 != null) {
                    handlerC.post(new f0.a(cVar, aVar2, typefaceA3));
                    typefaceA = typefaceA3;
                } else {
                    f0.g gVar = new f0.g(cVar);
                    synchronized (f0.j.f3746c) {
                        o.h<String, ArrayList<h0.a<f0.j.a>>> hVar = f0.j.f3747d;
                        ArrayList<h0.a<f0.j.a>> orDefault = hVar.getOrDefault(str3, null);
                        if (orDefault != null) {
                            orDefault.add(gVar);
                        } else {
                            ArrayList<h0.a<f0.j.a>> arrayList = new ArrayList<>();
                            arrayList.add(gVar);
                            hVar.put(str3, arrayList);
                            ((ThreadPoolExecutor) f0.j.f3745b).execute(new o(Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler(), new f0.h(str3, context, eVar, i4), new f0.i(str3)));
                        }
                    }
                }
            }
        } else {
            typefaceA = f2376a.a(context, (a0.a.b) interfaceC0003a, resources, i4);
            if (aVar != null) {
                if (typefaceA != null) {
                    aVar.b(typefaceA, handler);
                } else {
                    aVar.a(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            f2377b.b(c(resources, i3, i4), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface b(Context context, Resources resources, int i3, String str, int i4) {
        Typeface typefaceC = f2376a.c(context, resources, i3, str, i4);
        if (typefaceC != null) {
            f2377b.b(c(resources, i3, i4), typefaceC);
        }
        return typefaceC;
    }

    public static String c(Resources resources, int i3, int i4) {
        return resources.getResourcePackageName(i3) + "-" + i3 + "-" + i4;
    }
}

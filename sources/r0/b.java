package r0;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import java.util.ArrayList;
import java.util.Objects;
import r0.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<T extends b<T>> implements r0.a.b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k f4715l = new c("scaleX");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final k f4716m = new d("scaleY");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final k f4717n = new e("rotation");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final k f4718o = new f("rotationX");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final k f4719p = new g("rotationY");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final k f4720q = new a("alpha");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f4724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r0.c f4725e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4729i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4721a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4722b = Float.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4723c = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4726f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4727g = -3.4028235E38f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4728h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<i> f4730j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<j> f4731k = new ArrayList<>();

    public static class a extends k {
        public a(String str) {
            super(str, null);
        }

        @Override // r0.c
        public float a(View view) {
            return view.getAlpha();
        }

        @Override // r0.c
        public void b(View view, float f4) {
            view.setAlpha(f4);
        }
    }

    /* JADX INFO: renamed from: r0.b$b, reason: collision with other inner class name */
    public static class C0076b extends k {
    }

    public static class c extends k {
        public c(String str) {
            super(str, null);
        }

        @Override // r0.c
        public float a(View view) {
            return view.getScaleX();
        }

        @Override // r0.c
        public void b(View view, float f4) {
            view.setScaleX(f4);
        }
    }

    public static class d extends k {
        public d(String str) {
            super(str, null);
        }

        @Override // r0.c
        public float a(View view) {
            return view.getScaleY();
        }

        @Override // r0.c
        public void b(View view, float f4) {
            view.setScaleY(f4);
        }
    }

    public static class e extends k {
        public e(String str) {
            super(str, null);
        }

        @Override // r0.c
        public float a(View view) {
            return view.getRotation();
        }

        @Override // r0.c
        public void b(View view, float f4) {
            view.setRotation(f4);
        }
    }

    public static class f extends k {
        public f(String str) {
            super(str, null);
        }

        @Override // r0.c
        public float a(View view) {
            return view.getRotationX();
        }

        @Override // r0.c
        public void b(View view, float f4) {
            view.setRotationX(f4);
        }
    }

    public static class g extends k {
        public g(String str) {
            super(str, null);
        }

        @Override // r0.c
        public float a(View view) {
            return view.getRotationY();
        }

        @Override // r0.c
        public void b(View view, float f4) {
            view.setRotationY(f4);
        }
    }

    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f4732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f4733b;
    }

    public interface i {
        void a(b bVar, boolean z3, float f4, float f5);
    }

    public interface j {
        void a(b bVar, float f4, float f5);
    }

    public static abstract class k extends r0.c<View> {
        public k(String str, C0076b c0076b) {
            super(str);
        }
    }

    public <K> b(K k3, r0.c<K> cVar) {
        this.f4724d = k3;
        this.f4725e = cVar;
        if (cVar == f4717n || cVar == f4718o || cVar == f4719p) {
            this.f4729i = 0.1f;
            return;
        }
        if (cVar == f4720q) {
            this.f4729i = 0.00390625f;
        } else if (cVar == f4715l || cVar == f4716m) {
            this.f4729i = 0.00390625f;
        } else {
            this.f4729i = 1.0f;
        }
    }

    public static <T> void d(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    @Override // r0.a.b
    public boolean a(long j3) {
        long j4 = this.f4728h;
        if (j4 == 0) {
            this.f4728h = j3;
            e(this.f4722b);
            return false;
        }
        long j5 = j3 - j4;
        this.f4728h = j3;
        r0.d dVar = (r0.d) this;
        boolean z3 = true;
        if (dVar.f4735s != Float.MAX_VALUE) {
            r0.e eVar = dVar.f4734r;
            double d4 = eVar.f4744i;
            long j6 = j5 / 2;
            h hVarB = eVar.b(dVar.f4722b, dVar.f4721a, j6);
            r0.e eVar2 = dVar.f4734r;
            eVar2.f4744i = dVar.f4735s;
            dVar.f4735s = Float.MAX_VALUE;
            h hVarB2 = eVar2.b(hVarB.f4732a, hVarB.f4733b, j6);
            dVar.f4722b = hVarB2.f4732a;
            dVar.f4721a = hVarB2.f4733b;
        } else {
            h hVarB3 = dVar.f4734r.b(dVar.f4722b, dVar.f4721a, j5);
            dVar.f4722b = hVarB3.f4732a;
            dVar.f4721a = hVarB3.f4733b;
        }
        float fMax = Math.max(dVar.f4722b, dVar.f4727g);
        dVar.f4722b = fMax;
        float fMin = Math.min(fMax, Float.MAX_VALUE);
        dVar.f4722b = fMin;
        float f4 = dVar.f4721a;
        r0.e eVar3 = dVar.f4734r;
        Objects.requireNonNull(eVar3);
        if (((double) Math.abs(f4)) < eVar3.f4740e && ((double) Math.abs(fMin - ((float) eVar3.f4744i))) < eVar3.f4739d) {
            dVar.f4722b = (float) dVar.f4734r.f4744i;
            dVar.f4721a = 0.0f;
        } else {
            z3 = false;
        }
        float fMin2 = Math.min(this.f4722b, Float.MAX_VALUE);
        this.f4722b = fMin2;
        float fMax2 = Math.max(fMin2, this.f4727g);
        this.f4722b = fMax2;
        e(fMax2);
        if (z3) {
            c(false);
        }
        return z3;
    }

    public void b() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        }
        if (this.f4726f) {
            c(true);
        }
    }

    public final void c(boolean z3) {
        this.f4726f = false;
        r0.a aVarA = r0.a.a();
        aVarA.f4704a.remove(this);
        int iIndexOf = aVarA.f4705b.indexOf(this);
        if (iIndexOf >= 0) {
            aVarA.f4705b.set(iIndexOf, null);
            aVarA.f4709f = true;
        }
        this.f4728h = 0L;
        this.f4723c = false;
        for (int i3 = 0; i3 < this.f4730j.size(); i3++) {
            if (this.f4730j.get(i3) != null) {
                this.f4730j.get(i3).a(this, z3, this.f4722b, this.f4721a);
            }
        }
        d(this.f4730j);
    }

    public void e(float f4) {
        this.f4725e.b(this.f4724d, f4);
        for (int i3 = 0; i3 < this.f4731k.size(); i3++) {
            if (this.f4731k.get(i3) != null) {
                this.f4731k.get(i3).a(this, this.f4722b, this.f4721a);
            }
        }
        d(this.f4731k);
    }
}

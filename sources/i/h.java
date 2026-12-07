package i;

import android.view.View;
import android.view.animation.Interpolator;
import i0.r;
import i0.s;
import i0.t;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Interpolator f4024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f4025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4026e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4023b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f4027f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<r> f4022a = new ArrayList<>();

    public class a extends t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4028a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4029b = 0;

        public a() {
        }

        @Override // i0.s
        public void a(View view) {
            int i3 = this.f4029b + 1;
            this.f4029b = i3;
            if (i3 == h.this.f4022a.size()) {
                s sVar = h.this.f4025d;
                if (sVar != null) {
                    sVar.a(null);
                }
                this.f4029b = 0;
                this.f4028a = false;
                h.this.f4026e = false;
            }
        }

        @Override // i0.t, i0.s
        public void b(View view) {
            if (this.f4028a) {
                return;
            }
            this.f4028a = true;
            s sVar = h.this.f4025d;
            if (sVar != null) {
                sVar.b(null);
            }
        }
    }

    public void a() {
        if (this.f4026e) {
            Iterator<r> it = this.f4022a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.f4026e = false;
        }
    }

    public void b() {
        View view;
        if (this.f4026e) {
            return;
        }
        for (r rVar : this.f4022a) {
            long j3 = this.f4023b;
            if (j3 >= 0) {
                rVar.c(j3);
            }
            Interpolator interpolator = this.f4024c;
            if (interpolator != null && (view = rVar.f4078a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f4025d != null) {
                rVar.d(this.f4027f);
            }
            View view2 = rVar.f4078a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f4026e = true;
    }
}

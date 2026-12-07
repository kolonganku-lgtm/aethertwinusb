package xyz.aethersx2.android;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class g implements View.OnTouchListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f5177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f5178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f5179i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f5181k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Handler f5174d = new Handler();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f5180j = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = g.this;
            gVar.f5174d.postDelayed(this, gVar.f5176f);
            g gVar2 = g.this;
            gVar2.f5178h.a(gVar2.f5181k);
        }
    }

    public interface b {
        void a(View view);
    }

    public interface c {
        void c(View view);
    }

    public interface d {
        void b(View view);
    }

    public g(int i3, int i4, c cVar, b bVar, d dVar) {
        if (i3 < 0 || i4 < 0) {
            throw new IllegalArgumentException("negative interval");
        }
        this.f5175e = i3;
        this.f5176f = i4;
        this.f5177g = cVar;
        this.f5178h = bVar;
        this.f5179i = dVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f5174d.removeCallbacks(this.f5180j);
            this.f5174d.postDelayed(this.f5180j, this.f5175e);
            this.f5181k = view;
            view.setPressed(true);
            this.f5177g.c(view);
            return true;
        }
        if (action != 1 && action != 3) {
            return false;
        }
        if (this.f5181k != null) {
            this.f5174d.removeCallbacks(this.f5180j);
            this.f5181k.setPressed(false);
            this.f5179i.b(this.f5181k);
            this.f5181k = null;
        }
        return true;
    }
}

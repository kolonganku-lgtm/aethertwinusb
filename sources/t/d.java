package t;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import i0.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class d extends ConstraintLayout implements i {
    public static final /* synthetic */ int R = 0;
    public float A;
    public float B;
    public long C;
    public float D;
    public c E;
    public t.b F;
    public boolean G;
    public ArrayList<t.c> H;
    public ArrayList<t.c> I;
    public CopyOnWriteArrayList<c> J;
    public int K;
    public float L;
    public boolean M;
    public b N;
    public boolean O;
    public EnumC0079d P;
    public boolean Q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f4834v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4835w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4836x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4837y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f4838z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.N.a();
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f4840a = Float.NaN;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f4841b = Float.NaN;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4842c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4843d = -1;

        public b() {
        }

        public void a() {
            int iA;
            EnumC0079d enumC0079d = EnumC0079d.SETUP;
            int i3 = this.f4842c;
            if (i3 != -1 || this.f4843d != -1) {
                if (i3 == -1) {
                    d.this.x(this.f4843d);
                } else {
                    int i4 = this.f4843d;
                    if (i4 == -1) {
                        d dVar = d.this;
                        dVar.setState(enumC0079d);
                        dVar.f4836x = i3;
                        dVar.f4835w = -1;
                        dVar.f4837y = -1;
                        u.b bVar = dVar.f907n;
                        if (bVar != null) {
                            float f4 = -1;
                            int i5 = bVar.f4866b;
                            if (i5 == i3) {
                                u.b.a aVarValueAt = i3 == -1 ? bVar.f4868d.valueAt(0) : bVar.f4868d.get(i5);
                                int i6 = bVar.f4867c;
                                if ((i6 == -1 || !aVarValueAt.f4871b.get(i6).a(f4, f4)) && bVar.f4867c != (iA = aVarValueAt.a(f4, f4))) {
                                    androidx.constraintlayout.widget.b bVar2 = iA == -1 ? null : aVarValueAt.f4871b.get(iA).f4879f;
                                    if (iA != -1) {
                                        int i7 = aVarValueAt.f4871b.get(iA).f4878e;
                                    }
                                    if (bVar2 != null) {
                                        bVar.f4867c = iA;
                                        bVar2.a(bVar.f4865a);
                                    }
                                }
                            } else {
                                bVar.f4866b = i3;
                                u.b.a aVar = bVar.f4868d.get(i3);
                                int iA2 = aVar.a(f4, f4);
                                androidx.constraintlayout.widget.b bVar3 = iA2 == -1 ? aVar.f4873d : aVar.f4871b.get(iA2).f4879f;
                                if (iA2 != -1) {
                                    int i8 = aVar.f4871b.get(iA2).f4878e;
                                }
                                if (bVar3 == null) {
                                    Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i3 + ", dim =" + f4 + ", " + f4);
                                } else {
                                    bVar.f4867c = iA2;
                                    bVar3.a(bVar.f4865a);
                                }
                            }
                        }
                    } else {
                        d.this.w(i3, i4);
                    }
                }
                d.this.setState(enumC0079d);
            }
            if (Float.isNaN(this.f4841b)) {
                if (Float.isNaN(this.f4840a)) {
                    return;
                }
                d.this.setProgress(this.f4840a);
            } else {
                d.this.v(this.f4840a, this.f4841b);
                this.f4840a = Float.NaN;
                this.f4841b = Float.NaN;
                this.f4842c = -1;
                this.f4843d = -1;
            }
        }
    }

    public interface c {
        void a(d dVar, int i3, int i4);

        void b(d dVar, int i3, int i4, float f4);
    }

    /* JADX INFO: renamed from: t.d$d, reason: collision with other inner class name */
    public enum EnumC0079d {
        /* JADX INFO: Fake field, exist only in values array */
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        s(false);
        super.dispatchDraw(canvas);
    }

    @Override // i0.h
    public void g(View view, View view2, int i3, int i4) {
        getNanoTime();
    }

    public int[] getConstraintSetIds() {
        return null;
    }

    public int getCurrentState() {
        return this.f4836x;
    }

    public ArrayList<e.a> getDefinedTransitions() {
        return null;
    }

    public t.b getDesignTool() {
        if (this.F == null) {
            this.F = new t.b(this);
        }
        return this.F;
    }

    public int getEndState() {
        return this.f4837y;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.B;
    }

    public e getScene() {
        return null;
    }

    public int getStartState() {
        return this.f4835w;
    }

    public float getTargetPosition() {
        return this.D;
    }

    public Bundle getTransitionState() {
        if (this.N == null) {
            this.N = new b();
        }
        b bVar = this.N;
        d dVar = d.this;
        bVar.f4843d = dVar.f4837y;
        bVar.f4842c = dVar.f4835w;
        bVar.f4841b = dVar.getVelocity();
        bVar.f4840a = d.this.getProgress();
        b bVar2 = this.N;
        Objects.requireNonNull(bVar2);
        Bundle bundle = new Bundle();
        bundle.putFloat("motion.progress", bVar2.f4840a);
        bundle.putFloat("motion.velocity", bVar2.f4841b);
        bundle.putInt("motion.StartState", bVar2.f4842c);
        bundle.putInt("motion.EndState", bVar2.f4843d);
        return bundle;
    }

    public long getTransitionTimeMs() {
        return (long) (this.f4838z * 1000.0f);
    }

    public float getVelocity() {
        return this.f4834v;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void i(int i3) {
        this.f907n = null;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    @Override // i0.i
    public void k(View view, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
        if (i3 == 0 && i4 == 0) {
            return;
        }
        iArr[0] = iArr[0] + i5;
        iArr[1] = iArr[1] + i6;
    }

    @Override // i0.h
    public void l(View view, int i3, int i4, int i5, int i6, int i7) {
    }

    @Override // i0.h
    public void m(View view, int i3) {
    }

    @Override // i0.h
    public void n(View view, int i3, int i4, int[] iArr, int i5) {
    }

    @Override // i0.h
    public boolean o(View view, View view2, int i3, int i4) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            display.getRotation();
        }
        b bVar = this.N;
        if (bVar != null) {
            if (this.O) {
                post(new a());
            } else {
                bVar.a();
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        this.M = true;
        try {
            super.onLayout(z3, i3, i4, i5, i6);
        } finally {
            this.M = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f4, float f5, boolean z3) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f4, float f5) {
        return false;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i3) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof t.c) {
            t.c cVar = (t.c) view;
            if (this.J == null) {
                this.J = new CopyOnWriteArrayList<>();
            }
            this.J.add(cVar);
            if (cVar.f4830l) {
                if (this.H == null) {
                    this.H = new ArrayList<>();
                }
                this.H.add(cVar);
            }
            if (cVar.f4831m) {
                if (this.I == null) {
                    this.I = new ArrayList<>();
                }
                this.I.add(cVar);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<t.c> arrayList = this.H;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<t.c> arrayList2 = this.I;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        int i3 = this.f4836x;
        super.requestLayout();
    }

    public void s(boolean z3) {
        boolean z4;
        int i3;
        EnumC0079d enumC0079d = EnumC0079d.FINISHED;
        if (this.C == -1) {
            this.C = getNanoTime();
        }
        float f4 = this.B;
        if (f4 > 0.0f && f4 < 1.0f) {
            this.f4836x = -1;
        }
        boolean z5 = false;
        if (this.G) {
            float fSignum = Math.signum(this.D - f4);
            long nanoTime = getNanoTime();
            float f5 = (((nanoTime - this.C) * fSignum) * 1.0E-9f) / this.f4838z;
            float f6 = this.B + f5;
            if ((fSignum > 0.0f && f6 >= this.D) || (fSignum <= 0.0f && f6 <= this.D)) {
                f6 = this.D;
            }
            this.B = f6;
            this.A = f6;
            this.C = nanoTime;
            this.f4834v = f5;
            if (Math.abs(f5) > 1.0E-5f) {
                setState(EnumC0079d.MOVING);
            }
            if ((fSignum > 0.0f && f6 >= this.D) || (fSignum <= 0.0f && f6 <= this.D)) {
                f6 = this.D;
            }
            if (f6 >= 1.0f || f6 <= 0.0f) {
                setState(enumC0079d);
            }
            int childCount = getChildCount();
            this.G = false;
            getNanoTime();
            if (childCount > 0) {
                getChildAt(0);
                throw null;
            }
            boolean z6 = (fSignum > 0.0f && f6 >= this.D) || (fSignum <= 0.0f && f6 <= this.D);
            if (!this.G && z6) {
                setState(enumC0079d);
            }
            boolean z7 = (!z6) | this.G;
            this.G = z7;
            if (f6 <= 0.0f && (i3 = this.f4835w) != -1 && this.f4836x != i3) {
                this.f4836x = i3;
                throw null;
            }
            if (f6 >= 1.0d) {
                int i4 = this.f4836x;
                int i5 = this.f4837y;
                if (i4 != i5) {
                    this.f4836x = i5;
                    throw null;
                }
            }
            if (z7) {
                invalidate();
            } else if ((fSignum > 0.0f && f6 == 1.0f) || (fSignum < 0.0f && f6 == 0.0f)) {
                setState(enumC0079d);
            }
            boolean z8 = this.G;
        }
        float f7 = this.B;
        if (f7 < 1.0f) {
            if (f7 <= 0.0f) {
                int i6 = this.f4836x;
                int i7 = this.f4835w;
                z4 = i6 != i7;
                this.f4836x = i7;
            }
            this.Q |= z5;
            if (z5 && !this.M) {
                requestLayout();
            }
            this.A = this.B;
        }
        int i8 = this.f4836x;
        int i9 = this.f4837y;
        z4 = i8 != i9;
        this.f4836x = i9;
        z5 = z4;
        this.Q |= z5;
        if (z5) {
            requestLayout();
        }
        this.A = this.B;
    }

    public void setDebugMode(int i3) {
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z3) {
        this.O = z3;
    }

    public void setInteractionEnabled(boolean z3) {
    }

    public void setInterpolatedProgress(float f4) {
        setProgress(f4);
    }

    public void setOnHide(float f4) {
        ArrayList<t.c> arrayList = this.I;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.I.get(i3).setProgress(f4);
            }
        }
    }

    public void setOnShow(float f4) {
        ArrayList<t.c> arrayList = this.H;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.H.get(i3).setProgress(f4);
            }
        }
    }

    public void setProgress(float f4) {
        EnumC0079d enumC0079d = EnumC0079d.FINISHED;
        EnumC0079d enumC0079d2 = EnumC0079d.MOVING;
        if (f4 < 0.0f || f4 > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!super.isAttachedToWindow()) {
            if (this.N == null) {
                this.N = new b();
            }
            this.N.f4840a = f4;
            return;
        }
        if (f4 <= 0.0f) {
            if (this.B == 1.0f && this.f4836x == this.f4837y) {
                setState(enumC0079d2);
            }
            this.f4836x = this.f4835w;
            if (this.B == 0.0f) {
                setState(enumC0079d);
                return;
            }
            return;
        }
        if (f4 < 1.0f) {
            this.f4836x = -1;
            setState(enumC0079d2);
            return;
        }
        if (this.B == 0.0f && this.f4836x == this.f4835w) {
            setState(enumC0079d2);
        }
        this.f4836x = this.f4837y;
        if (this.B == 1.0f) {
            setState(enumC0079d);
        }
    }

    public void setScene(e eVar) {
        h();
        throw null;
    }

    public void setStartState(int i3) {
        if (super.isAttachedToWindow()) {
            this.f4836x = i3;
            return;
        }
        if (this.N == null) {
            this.N = new b();
        }
        b bVar = this.N;
        bVar.f4842c = i3;
        bVar.f4843d = i3;
    }

    public void setState(EnumC0079d enumC0079d) {
        EnumC0079d enumC0079d2 = EnumC0079d.FINISHED;
        if (enumC0079d == enumC0079d2 && this.f4836x == -1) {
            return;
        }
        EnumC0079d enumC0079d3 = this.P;
        this.P = enumC0079d;
        EnumC0079d enumC0079d4 = EnumC0079d.MOVING;
        if (enumC0079d3 == enumC0079d4 && enumC0079d == enumC0079d4) {
            t();
        }
        int iOrdinal = enumC0079d3.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 && enumC0079d == enumC0079d2) {
                u();
                return;
            }
            return;
        }
        if (enumC0079d == enumC0079d4) {
            t();
        }
        if (enumC0079d == enumC0079d2) {
            u();
        }
    }

    public void setTransition(int i3) {
    }

    public void setTransition(e.a aVar) {
        throw null;
    }

    public void setTransitionDuration(int i3) {
        Log.e("MotionLayout", "MotionScene not defined");
    }

    public void setTransitionListener(c cVar) {
        this.E = cVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.N == null) {
            this.N = new b();
        }
        b bVar = this.N;
        Objects.requireNonNull(bVar);
        bVar.f4840a = bundle.getFloat("motion.progress");
        bVar.f4841b = bundle.getFloat("motion.velocity");
        bVar.f4842c = bundle.getInt("motion.StartState");
        bVar.f4843d = bundle.getInt("motion.EndState");
        if (super.isAttachedToWindow()) {
            this.N.a();
        }
    }

    public final void t() {
        CopyOnWriteArrayList<c> copyOnWriteArrayList;
        if ((this.E == null && ((copyOnWriteArrayList = this.J) == null || copyOnWriteArrayList.isEmpty())) || this.L == this.A) {
            return;
        }
        if (this.K != -1) {
            c cVar = this.E;
            if (cVar != null) {
                cVar.a(this, this.f4835w, this.f4837y);
            }
            CopyOnWriteArrayList<c> copyOnWriteArrayList2 = this.J;
            if (copyOnWriteArrayList2 != null) {
                Iterator<c> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    it.next().a(this, this.f4835w, this.f4837y);
                }
            }
        }
        this.K = -1;
        float f4 = this.A;
        this.L = f4;
        c cVar2 = this.E;
        if (cVar2 != null) {
            cVar2.b(this, this.f4835w, this.f4837y, f4);
        }
        CopyOnWriteArrayList<c> copyOnWriteArrayList3 = this.J;
        if (copyOnWriteArrayList3 != null) {
            Iterator<c> it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                it2.next().b(this, this.f4835w, this.f4837y, this.A);
            }
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return t.a.a(context, this.f4835w) + "->" + t.a.a(context, this.f4837y) + " (pos:" + this.B + " Dpos/Dt:" + this.f4834v;
    }

    public void u() {
        CopyOnWriteArrayList<c> copyOnWriteArrayList;
        if (!(this.E == null && ((copyOnWriteArrayList = this.J) == null || copyOnWriteArrayList.isEmpty())) && this.K == -1) {
            this.K = this.f4836x;
            throw null;
        }
        if (this.E != null) {
            throw null;
        }
        CopyOnWriteArrayList<c> copyOnWriteArrayList2 = this.J;
        if (copyOnWriteArrayList2 != null && !copyOnWriteArrayList2.isEmpty()) {
            throw null;
        }
    }

    public void v(float f4, float f5) {
        if (super.isAttachedToWindow()) {
            setProgress(f4);
            setState(EnumC0079d.MOVING);
            this.f4834v = f5;
        } else {
            if (this.N == null) {
                this.N = new b();
            }
            b bVar = this.N;
            bVar.f4840a = f4;
            bVar.f4841b = f5;
        }
    }

    public void w(int i3, int i4) {
        if (super.isAttachedToWindow()) {
            return;
        }
        if (this.N == null) {
            this.N = new b();
        }
        b bVar = this.N;
        bVar.f4842c = i3;
        bVar.f4843d = i4;
    }

    public void x(int i3) {
        if (!super.isAttachedToWindow()) {
            if (this.N == null) {
                this.N = new b();
            }
            this.N.f4843d = i3;
            return;
        }
        int i4 = this.f4836x;
        if (i4 == i3 || this.f4835w == i3 || this.f4837y == i3) {
            return;
        }
        this.f4837y = i3;
        if (i4 != -1) {
            w(i4, i3);
            this.B = 0.0f;
            return;
        }
        this.D = 1.0f;
        this.A = 0.0f;
        this.B = 0.0f;
        this.C = getNanoTime();
        getNanoTime();
        throw null;
    }
}

package xyz.aethersx2.android;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.appcompat.app.AlertController;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.preference.PreferenceManager;
import e3.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import xyz.aethersx2.android.TouchscreenControllerAxisView;
import xyz.aethersx2.android.TouchscreenControllerButtonView;
import xyz.aethersx2.android.TouchscreenControllerDPadView;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class j extends FrameLayout {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f5201w = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String[] f5204f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f5205g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f5206h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList<TouchscreenControllerButtonView> f5207i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<TouchscreenControllerAxisView> f5208j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TouchscreenControllerDPadView f5209k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5210l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f5211m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5212n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f5213o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f5214p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f5215q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f5216r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f5217s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ConstraintLayout f5218t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5219u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f5220v;

    public j(Context context) {
        super(context);
        this.f5207i = new ArrayList<>();
        this.f5208j = new ArrayList<>();
        this.f5209k = null;
        this.f5212n = 1;
        this.f5213o = null;
        this.f5214p = null;
        this.f5215q = 0.0f;
        this.f5216r = 0.0f;
        this.f5217s = 0.0f;
        this.f5218t = null;
        this.f5219u = 100;
        this.f5220v = new HashMap();
        setFocusable(false);
        setFocusableInTouchMode(false);
    }

    private String getOrientationString() {
        return getContext().getResources().getConfiguration().orientation != 1 ? "Landscape" : "Portrait";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOpacity(int i3) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(getContext()).edit();
        editorEdit.putInt("TouchscreenController/Opacity", i3);
        editorEdit.commit();
        r();
    }

    public androidx.appcompat.app.d.a b(Context context) {
        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(context);
        CharSequence[] charSequenceArr = new CharSequence[this.f5208j.size() + this.f5207i.size() + (this.f5209k != null ? 1 : 0)];
        boolean[] zArr = new boolean[this.f5208j.size() + this.f5207i.size() + (this.f5209k != null ? 1 : 0)];
        int i3 = 0;
        for (TouchscreenControllerButtonView touchscreenControllerButtonView : this.f5207i) {
            charSequenceArr[i3] = touchscreenControllerButtonView.getConfigName();
            zArr[i3] = touchscreenControllerButtonView.getVisibility() == 0;
            i3++;
        }
        for (TouchscreenControllerAxisView touchscreenControllerAxisView : this.f5208j) {
            charSequenceArr[i3] = touchscreenControllerAxisView.getConfigName();
            zArr[i3] = touchscreenControllerAxisView.getVisibility() == 0;
            i3++;
        }
        TouchscreenControllerDPadView touchscreenControllerDPadView = this.f5209k;
        if (touchscreenControllerDPadView != null) {
            charSequenceArr[i3] = touchscreenControllerDPadView.getConfigName();
            zArr[i3] = this.f5209k.getVisibility() == 0;
        }
        aVar.h(R.string.dialog_touchscreen_controller_buttons);
        DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener = new DialogInterface.OnMultiChoiceClickListener() { // from class: e3.h1
            @Override // android.content.DialogInterface.OnMultiChoiceClickListener
            public final void onClick(DialogInterface dialogInterface, int i4, boolean z3) {
                xyz.aethersx2.android.j jVar = this.f3616a;
                if (i4 < jVar.f5207i.size()) {
                    TouchscreenControllerButtonView touchscreenControllerButtonView2 = jVar.f5207i.get(i4);
                    touchscreenControllerButtonView2.setVisibility(z3 ? 0 : 4);
                    jVar.o(touchscreenControllerButtonView2.getConfigName(), z3);
                } else if (i4 - jVar.f5207i.size() < jVar.f5208j.size()) {
                    TouchscreenControllerAxisView touchscreenControllerAxisView2 = jVar.f5208j.get(i4 - jVar.f5207i.size());
                    touchscreenControllerAxisView2.setVisibility(z3 ? 0 : 4);
                    jVar.o(touchscreenControllerAxisView2.getConfigName(), z3);
                } else {
                    TouchscreenControllerDPadView touchscreenControllerDPadView2 = jVar.f5209k;
                    if (touchscreenControllerDPadView2 != null) {
                        touchscreenControllerDPadView2.setVisibility(z3 ? 0 : 4);
                        jVar.o(jVar.f5209k.getConfigName(), z3);
                    }
                }
            }
        };
        AlertController.b bVar = aVar.f196a;
        bVar.f178p = charSequenceArr;
        bVar.f186x = onMultiChoiceClickListener;
        bVar.f182t = zArr;
        bVar.f183u = true;
        aVar.c(R.string.dialog_done, e3.d.f3585w);
        return aVar;
    }

    public void c() {
        ConstraintLayout constraintLayout = this.f5218t;
        if (constraintLayout != null) {
            View view = this.f5206h;
            if (view != null) {
                ((ViewGroup) view).removeView(constraintLayout);
            }
            this.f5218t = null;
        }
        this.f5212n = 1;
        this.f5213o = null;
        this.f5214p = null;
        this.f5215q = 0.0f;
        this.f5216r = 0.0f;
        if (NativeLibrary.isVMPaused()) {
            NativeLibrary.pauseVM(false);
        }
    }

    public final String d(String str) {
        return String.format("TouchscreenController/%s/%s%sScale", this.f5205g, str, this.f5211m);
    }

    public final String e(String str) {
        return String.format("TouchscreenController/%s/%s%sVisible", this.f5205g, str, this.f5211m);
    }

    public final String f(String str) {
        return String.format("TouchscreenController/%s/%s%sXTranslation", this.f5205g, str, this.f5211m);
    }

    public final String g(String str) {
        return String.format("TouchscreenController/%s/%s%sYTranslation", this.f5205g, str, this.f5211m);
    }

    public final int h(String str) {
        if (this.f5204f == null) {
            return -1;
        }
        int i3 = 0;
        while (true) {
            String[] strArr = this.f5204f;
            if (i3 >= strArr.length) {
                return -1;
            }
            if (strArr[i3].equals(str)) {
                return i3;
            }
            i3++;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void i(int i3, String str, String str2, boolean z3, boolean z4) {
        this.f5202d = i3;
        this.f5203e = str;
        this.f5204f = NativeLibrary.getPadBindNames(str);
        this.f5205g = str2;
        this.f5210l = z3;
        this.f5211m = getOrientationString();
        if (this.f5212n != 1) {
            c();
        }
        this.f5207i.clear();
        this.f5208j.clear();
        removeAllViews();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        byte b4 = -1;
        switch (str2.hashCode()) {
            case -1457235950:
                if (str2.equals("analog_sticks")) {
                    b4 = 2;
                }
                break;
            case -47007615:
                if (str2.equals("analog_stick")) {
                    b4 = 1;
                }
                break;
            case 3387192:
                if (str2.equals("none")) {
                    b4 = 3;
                }
                break;
            case 1660481048:
                if (str2.equals("digital")) {
                    b4 = 0;
                }
                break;
        }
        if (b4 == 0) {
            this.f5206h = layoutInflaterFrom.inflate(R.layout.layout_touchscreen_controller_digital, (ViewGroup) this, true);
        } else if (b4 == 1) {
            this.f5206h = layoutInflaterFrom.inflate(R.layout.layout_touchscreen_controller_analog_stick, (ViewGroup) this, true);
        } else if (b4 != 2) {
            this.f5206h = null;
        } else {
            this.f5206h = layoutInflaterFrom.inflate(R.layout.layout_touchscreen_controller_analog_sticks, (ViewGroup) this, true);
        }
        View view = this.f5206h;
        if (view == null) {
            return;
        }
        view.setOnTouchListener(new View.OnTouchListener() { // from class: e3.i1
            /* JADX WARN: Code restructure failed: missing block: B:47:0x01d2, code lost:
            
                if (r0 != 6) goto L52;
             */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
                /*
                    Method dump skipped, instruction units count: 573
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: e3.i1.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
        PreferenceManager.getDefaultSharedPreferences(getContext());
        TouchscreenControllerDPadView touchscreenControllerDPadView = (TouchscreenControllerDPadView) this.f5206h.findViewById(R.id.controller_dpad);
        if (touchscreenControllerDPadView != null) {
            touchscreenControllerDPadView.setConfigName("DPad");
            touchscreenControllerDPadView.setDefaultVisibility(true);
            touchscreenControllerDPadView.setHapticFeedback(this.f5210l);
            this.f5209k = touchscreenControllerDPadView;
            int iH = h("Left");
            int iH2 = h("Right");
            int iH3 = h("Up");
            int iH4 = h("Down");
            Log.i("TouchscreenController", String.format("%s(DPad) -> %d,%d,%d,%d", "", Integer.valueOf(iH), Integer.valueOf(iH2), Integer.valueOf(iH3), Integer.valueOf(iH4)));
            if (iH >= 0 || iH2 >= 0 || iH3 >= 0 || iH4 >= 0) {
                touchscreenControllerDPadView.f5117n = this.f5202d;
                int[] iArr = touchscreenControllerDPadView.f5108e;
                iArr[3] = iH;
                iArr[1] = iH2;
                iArr[0] = iH3;
                iArr[2] = iH4;
            }
        }
        l(this.f5206h, R.id.controller_button_l1, "L1Button", "L1", true, z4);
        l(this.f5206h, R.id.controller_button_l2, "L2Button", "L2", true, z4);
        l(this.f5206h, R.id.controller_button_select, "SelectButton", "Select", true, z4);
        l(this.f5206h, R.id.controller_button_start, "StartButton", "Start", true, z4);
        l(this.f5206h, R.id.controller_button_triangle, "TriangleButton", "Triangle", true, z4);
        l(this.f5206h, R.id.controller_button_circle, "CircleButton", "Circle", true, z4);
        l(this.f5206h, R.id.controller_button_cross, "CrossButton", "Cross", true, z4);
        l(this.f5206h, R.id.controller_button_square, "SquareButton", "Square", true, z4);
        l(this.f5206h, R.id.controller_button_r1, "R1Button", "R1", true, z4);
        l(this.f5206h, R.id.controller_button_r2, "R2Button", "R2", true, z4);
        l(this.f5206h, R.id.controller_button_l3, "L3Button", "L3", false, z4);
        l(this.f5206h, R.id.controller_button_r3, "R3Button", "R3", false, z4);
        if (!k(this.f5206h, R.id.controller_axis_left, "LeftAxis", "L", true, true)) {
            k(this.f5206h, R.id.controller_axis_left, "LeftAxis", "", false, true);
        }
        k(this.f5206h, R.id.controller_axis_right, "RightAxis", "R", true, true);
        m(this.f5206h, R.id.controller_button_toggle_speed_limit, "ToggleFastForward", TouchscreenControllerButtonView.a.TOGGLE_SPEED_LIMIT, false);
        m(this.f5206h, R.id.controller_button_toggle_turbo, "ToggleTurbo", TouchscreenControllerButtonView.a.TOGGLE_TURBO, false);
        m(this.f5206h, R.id.controller_button_toggle_slowmo, "ToggleSlowmo", TouchscreenControllerButtonView.a.TOGGLE_SLOWMO, false);
        m(this.f5206h, R.id.controller_button_analog, "AnalogToggle", TouchscreenControllerButtonView.a.ANALOG_TOGGLE, true);
        m(this.f5206h, R.id.controller_button_pause, "OpenPauseMenu", TouchscreenControllerButtonView.a.OPEN_PAUSE_MENU, true);
        m(this.f5206h, R.id.controller_button_quick_load, "QuickLoad", TouchscreenControllerButtonView.a.QUICK_LOAD, false);
        m(this.f5206h, R.id.controller_button_quick_save, "QuickSave", TouchscreenControllerButtonView.a.QUICK_SAVE, false);
        n();
        r();
        requestLayout();
    }

    public final boolean j(int i3) {
        Iterator<TouchscreenControllerAxisView> it = this.f5208j.iterator();
        while (it.hasNext()) {
            if (it.next().getPointerId() == i3) {
                return true;
            }
        }
        TouchscreenControllerDPadView touchscreenControllerDPadView = this.f5209k;
        return touchscreenControllerDPadView != null && touchscreenControllerDPadView.getPointerId() == i3;
    }

    public final boolean k(View view, int i3, String str, String str2, boolean z3, boolean z4) {
        TouchscreenControllerAxisView touchscreenControllerAxisView = (TouchscreenControllerAxisView) view.findViewById(i3);
        if (touchscreenControllerAxisView == null) {
            return false;
        }
        touchscreenControllerAxisView.setConfigName(str);
        touchscreenControllerAxisView.setDefaultVisibility(z4);
        this.f5208j.add(touchscreenControllerAxisView);
        int iH = h(str2 + "Left");
        int iH2 = h(str2 + "Right");
        int iH3 = h(str2 + "Up");
        int iH4 = h(str2 + "Down");
        Log.i("TouchscreenController", String.format("%s(ButtonAxis) -> %d,%d,%d,%d", str2, Integer.valueOf(iH), Integer.valueOf(iH2), Integer.valueOf(iH3), Integer.valueOf(iH4)));
        if (iH < 0 && iH2 < 0 && iH3 < 0 && iH4 < 0) {
            return false;
        }
        touchscreenControllerAxisView.f5080n = this.f5202d;
        touchscreenControllerAxisView.f5081o = iH;
        touchscreenControllerAxisView.f5082p = iH2;
        touchscreenControllerAxisView.f5083q = iH3;
        touchscreenControllerAxisView.f5084r = iH4;
        touchscreenControllerAxisView.f5085s = z3;
        return true;
    }

    public final void l(View view, int i3, String str, String str2, boolean z3, boolean z4) {
        TouchscreenControllerButtonView touchscreenControllerButtonView = (TouchscreenControllerButtonView) view.findViewById(i3);
        if (touchscreenControllerButtonView == null) {
            return;
        }
        touchscreenControllerButtonView.setConfigName(str);
        touchscreenControllerButtonView.setDefaultVisibility(z3);
        touchscreenControllerButtonView.setIsGlidable(z4);
        this.f5207i.add(touchscreenControllerButtonView);
        int iH = h(str2);
        Log.i("TouchscreenController", String.format("%s -> %d", str2, Integer.valueOf(iH)));
        if (iH < 0) {
            Log.e("TouchscreenController", String.format("Unknown button name '%s' for '%s'", str2, this.f5203e));
            return;
        }
        touchscreenControllerButtonView.f5091h = this.f5202d;
        touchscreenControllerButtonView.f5092i = iH;
        touchscreenControllerButtonView.setHapticFeedback(this.f5210l);
    }

    public final void m(View view, int i3, String str, TouchscreenControllerButtonView.a aVar, boolean z3) {
        TouchscreenControllerButtonView touchscreenControllerButtonView = (TouchscreenControllerButtonView) view.findViewById(i3);
        if (touchscreenControllerButtonView == null) {
            return;
        }
        touchscreenControllerButtonView.setConfigName(str);
        touchscreenControllerButtonView.setDefaultVisibility(z3);
        touchscreenControllerButtonView.setHotkey(aVar);
        touchscreenControllerButtonView.setIsGlidable(false);
        this.f5207i.add(touchscreenControllerButtonView);
    }

    public final void n() {
        int i3;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(getContext());
        Iterator<TouchscreenControllerButtonView> it = this.f5207i.iterator();
        while (true) {
            i3 = 0;
            if (!it.hasNext()) {
                break;
            }
            TouchscreenControllerButtonView next = it.next();
            try {
                next.setTranslationX(defaultSharedPreferences.getFloat(f(next.getConfigName()), 0.0f));
                next.setTranslationY(defaultSharedPreferences.getFloat(g(next.getConfigName()), 0.0f));
                next.setScaleX(defaultSharedPreferences.getFloat(d(next.getConfigName()), 1.0f));
                next.setScaleY(defaultSharedPreferences.getFloat(d(next.getConfigName()), 1.0f));
                if (!defaultSharedPreferences.getBoolean(e(next.getConfigName()), next.getDefaultVisibility())) {
                    i3 = 4;
                }
                next.setVisibility(i3);
            } catch (ClassCastException unused) {
            }
        }
        for (TouchscreenControllerAxisView touchscreenControllerAxisView : this.f5208j) {
            try {
                touchscreenControllerAxisView.setTranslationX(defaultSharedPreferences.getFloat(f(touchscreenControllerAxisView.getConfigName()), 0.0f));
                touchscreenControllerAxisView.setTranslationY(defaultSharedPreferences.getFloat(g(touchscreenControllerAxisView.getConfigName()), 0.0f));
                touchscreenControllerAxisView.setScaleX(defaultSharedPreferences.getFloat(d(touchscreenControllerAxisView.getConfigName()), 1.0f));
                touchscreenControllerAxisView.setScaleY(defaultSharedPreferences.getFloat(d(touchscreenControllerAxisView.getConfigName()), 1.0f));
                touchscreenControllerAxisView.setVisibility(defaultSharedPreferences.getBoolean(e(touchscreenControllerAxisView.getConfigName()), touchscreenControllerAxisView.getDefaultVisibility()) ? 0 : 4);
            } catch (ClassCastException unused2) {
            }
        }
        TouchscreenControllerDPadView touchscreenControllerDPadView = this.f5209k;
        if (touchscreenControllerDPadView != null) {
            try {
                touchscreenControllerDPadView.setTranslationX(defaultSharedPreferences.getFloat(f(touchscreenControllerDPadView.getConfigName()), 0.0f));
                TouchscreenControllerDPadView touchscreenControllerDPadView2 = this.f5209k;
                touchscreenControllerDPadView2.setTranslationY(defaultSharedPreferences.getFloat(g(touchscreenControllerDPadView2.getConfigName()), 0.0f));
                TouchscreenControllerDPadView touchscreenControllerDPadView3 = this.f5209k;
                touchscreenControllerDPadView3.setScaleX(defaultSharedPreferences.getFloat(d(touchscreenControllerDPadView3.getConfigName()), 1.0f));
                TouchscreenControllerDPadView touchscreenControllerDPadView4 = this.f5209k;
                touchscreenControllerDPadView4.setScaleY(defaultSharedPreferences.getFloat(d(touchscreenControllerDPadView4.getConfigName()), 1.0f));
                boolean z3 = defaultSharedPreferences.getBoolean(e(this.f5209k.getConfigName()), this.f5209k.getDefaultVisibility());
                TouchscreenControllerDPadView touchscreenControllerDPadView5 = this.f5209k;
                if (!z3) {
                    i3 = 4;
                }
                touchscreenControllerDPadView5.setVisibility(i3);
            } catch (ClassCastException unused3) {
            }
        }
    }

    public final void o(String str, boolean z3) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(getContext()).edit();
        editorEdit.putBoolean(e(str), z3);
        editorEdit.commit();
    }

    public final float p(float f4) {
        float fApplyDimension = TypedValue.applyDimension(1, 20.0f, getResources().getDisplayMetrics());
        return Math.round(f4 / fApplyDimension) * fApplyDimension;
    }

    public void q(int i3) {
        if (this.f5218t == null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) LayoutInflater.from(getContext()).inflate(R.layout.layout_touchscreen_controller_edit, (ViewGroup) this, false);
            this.f5218t = constraintLayout;
            ((Button) constraintLayout.findViewById(R.id.options)).setOnClickListener(new n(this));
            addView(this.f5218t);
        }
        this.f5212n = i3;
    }

    public final void r() {
        int i3 = PreferenceManager.getDefaultSharedPreferences(getContext()).getInt("TouchscreenController/Opacity", 75);
        this.f5219u = i3;
        float f4 = i3 / 100.0f;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        } else if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        setAlpha(f4);
    }

    public void s() {
        String orientationString = getOrientationString();
        String str = this.f5211m;
        if (str == null || !str.equals(orientationString)) {
            Log.i("TouchscreenController", "New orientation: " + orientationString);
            this.f5211m = orientationString;
            n();
            requestLayout();
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0223  */
    /* JADX WARN: Code duplicated, block: B:116:0x0232  */
    /* JADX WARN: Code duplicated, block: B:118:0x024c  */
    /* JADX WARN: Code duplicated, block: B:126:0x025b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0267  */
    public final boolean t(MotionEvent motionEvent) {
        Object obj;
        TouchscreenControllerDPadView touchscreenControllerDPadView;
        boolean z3;
        Object obj2;
        boolean z4;
        int i3 = 0;
        if (!NativeLibrary.hasEmulationThread()) {
            return false;
        }
        Rect rect = new Rect();
        int actionMasked = motionEvent.getActionMasked();
        int pointerCount = motionEvent.getPointerCount();
        int actionIndex = actionMasked == 6 ? motionEvent.getActionIndex() : -1;
        Iterator<TouchscreenControllerButtonView> it = this.f5207i.iterator();
        while (true) {
            obj = null;
            boolean z5 = true;
            if (!it.hasNext()) {
                break;
            }
            TouchscreenControllerButtonView next = it.next();
            if (next.getVisibility() == 0) {
                next.getHitRect(rect);
                int i4 = 0;
                while (true) {
                    if (i4 >= pointerCount) {
                        z5 = false;
                        break;
                    }
                    if (i4 != actionIndex && rect.contains((int) motionEvent.getX(i4), (int) motionEvent.getY(i4))) {
                        int pointerId = motionEvent.getPointerId(i4);
                        if (!j(pointerId)) {
                            next.setPressed(true);
                            if (!this.f5220v.containsKey(Integer.valueOf(pointerId)) && !this.f5220v.containsValue(next)) {
                                if (!next.getIsGlidable()) {
                                    this.f5220v.put(Integer.valueOf(pointerId), null);
                                    break;
                                }
                                this.f5220v.put(Integer.valueOf(pointerId), next);
                                break;
                            }
                            break;
                            break;
                        }
                    }
                    i4++;
                }
                if (!z5 && !this.f5220v.containsValue(next)) {
                    next.setPressed(z5);
                }
            }
        }
        for (TouchscreenControllerAxisView touchscreenControllerAxisView : this.f5208j) {
            if (touchscreenControllerAxisView.getVisibility() == 0) {
                touchscreenControllerAxisView.getHitRect(rect);
                int i5 = i3;
                while (true) {
                    if (i5 < pointerCount) {
                        if (i5 != actionIndex) {
                            int pointerId2 = motionEvent.getPointerId(i5);
                            int x3 = (int) motionEvent.getX(i5);
                            int y3 = (int) motionEvent.getY(i5);
                            if ((touchscreenControllerAxisView.getPointerId() == pointerId2 || !j(pointerId2)) && ((rect.contains(x3, y3) && !touchscreenControllerAxisView.f5072f) || (touchscreenControllerAxisView.f5072f && touchscreenControllerAxisView.getPointerId() == pointerId2))) {
                                float f4 = x3 - rect.left;
                                float f5 = y3 - rect.top;
                                float scaleX = (f4 / touchscreenControllerAxisView.getScaleX()) - (touchscreenControllerAxisView.getWidth() / 2);
                                float scaleY = (f5 / touchscreenControllerAxisView.getScaleY()) - (touchscreenControllerAxisView.getHeight() / 2);
                                float fMax = Math.max(Math.abs(scaleX), Math.abs(scaleY));
                                float fAtan2 = (float) Math.atan2(scaleY, scaleX);
                                float fMin = Math.min(((touchscreenControllerAxisView.getWidth() - touchscreenControllerAxisView.getPaddingLeft()) - touchscreenControllerAxisView.getPaddingRight()) / 2, ((touchscreenControllerAxisView.getHeight() - touchscreenControllerAxisView.getPaddingTop()) - touchscreenControllerAxisView.getPaddingBottom()) / 2);
                                float f6 = 1.0f;
                                float fMin2 = Math.min(fMax / fMin, 1.0f);
                                double d4 = fAtan2;
                                float fCos = ((float) Math.cos(d4)) * fMin2;
                                float fSin = ((float) Math.sin(d4)) * fMin2;
                                touchscreenControllerAxisView.f5076j = (int) (fCos * fMin);
                                touchscreenControllerAxisView.f5077k = (int) (fMin * fSin);
                                boolean z6 = (pointerId2 == touchscreenControllerAxisView.f5073g && touchscreenControllerAxisView.f5072f && fCos == touchscreenControllerAxisView.f5074h && fSin == touchscreenControllerAxisView.f5075i) ? false : true;
                                touchscreenControllerAxisView.f5073g = pointerId2;
                                touchscreenControllerAxisView.f5072f = true;
                                float f7 = fCos * 1.2f;
                                touchscreenControllerAxisView.f5074h = f7;
                                if (f7 < -1.0f) {
                                    f7 = -1.0f;
                                } else if (f7 > 1.0f) {
                                    f7 = 1.0f;
                                }
                                touchscreenControllerAxisView.f5074h = f7;
                                float f8 = fSin * 1.2f;
                                touchscreenControllerAxisView.f5075i = f8;
                                if (f8 < -1.0f) {
                                    f6 = -1.0f;
                                } else if (f8 <= 1.0f) {
                                    f6 = f8;
                                }
                                touchscreenControllerAxisView.f5075i = f6;
                                if (z6) {
                                    touchscreenControllerAxisView.invalidate();
                                    touchscreenControllerAxisView.b();
                                }
                                obj2 = null;
                                this.f5220v.put(Integer.valueOf(pointerId2), null);
                                z4 = true;
                            }
                        }
                        i5++;
                        obj = obj;
                        actionIndex = actionIndex;
                    } else {
                        obj2 = obj;
                        z4 = false;
                    }
                    if (!z4) {
                        touchscreenControllerAxisView.a();
                    }
                    obj = obj2;
                    actionIndex = actionIndex;
                    i3 = 0;
                }
            }
        }
        int i6 = actionIndex;
        TouchscreenControllerDPadView touchscreenControllerDPadView2 = this.f5209k;
        if (touchscreenControllerDPadView2 == null || touchscreenControllerDPadView2.getVisibility() != 0) {
            return true;
        }
        this.f5209k.getHitRect(rect);
        boolean z7 = false;
        int i7 = 0;
        while (i7 < pointerCount) {
            int i8 = i6;
            if (i7 != i8) {
                int pointerId3 = motionEvent.getPointerId(i7);
                int x4 = (int) motionEvent.getX(i7);
                int y4 = (int) motionEvent.getY(i7);
                if (!rect.contains(x4, y4) || this.f5209k.f5110g) {
                    TouchscreenControllerDPadView touchscreenControllerDPadView3 = this.f5209k;
                    if (touchscreenControllerDPadView3.f5110g && touchscreenControllerDPadView3.getPointerId() == pointerId3) {
                        if (this.f5209k.getPointerId() != pointerId3 || !j(pointerId3)) {
                            touchscreenControllerDPadView = this.f5209k;
                            int i9 = x4 - rect.left;
                            int i10 = y4 - rect.top;
                            int scaleX2 = (int) (i9 / touchscreenControllerDPadView.getScaleX());
                            int scaleY2 = (int) (i10 / touchscreenControllerDPadView.getScaleY());
                            if (pointerId3 != touchscreenControllerDPadView.f5111h && touchscreenControllerDPadView.f5110g && scaleX2 == touchscreenControllerDPadView.f5112i && scaleY2 == touchscreenControllerDPadView.f5113j) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            touchscreenControllerDPadView.f5111h = pointerId3;
                            touchscreenControllerDPadView.f5112i = scaleX2;
                            touchscreenControllerDPadView.f5113j = scaleY2;
                            touchscreenControllerDPadView.f5110g = true;
                            if (z3) {
                                touchscreenControllerDPadView.c();
                                touchscreenControllerDPadView.invalidate();
                            }
                            z7 = true;
                        }
                    }
                } else if (this.f5209k.getPointerId() != pointerId3) {
                    touchscreenControllerDPadView = this.f5209k;
                    int i11 = x4 - rect.left;
                    int i12 = y4 - rect.top;
                    int scaleX3 = (int) (i11 / touchscreenControllerDPadView.getScaleX());
                    int scaleY3 = (int) (i12 / touchscreenControllerDPadView.getScaleY());
                    if (pointerId3 != touchscreenControllerDPadView.f5111h) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    touchscreenControllerDPadView.f5111h = pointerId3;
                    touchscreenControllerDPadView.f5112i = scaleX3;
                    touchscreenControllerDPadView.f5113j = scaleY3;
                    touchscreenControllerDPadView.f5110g = true;
                    if (z3) {
                        touchscreenControllerDPadView.c();
                        touchscreenControllerDPadView.invalidate();
                    }
                    z7 = true;
                } else {
                    touchscreenControllerDPadView = this.f5209k;
                    int i13 = x4 - rect.left;
                    int i14 = y4 - rect.top;
                    int scaleX4 = (int) (i13 / touchscreenControllerDPadView.getScaleX());
                    int scaleY4 = (int) (i14 / touchscreenControllerDPadView.getScaleY());
                    if (pointerId3 != touchscreenControllerDPadView.f5111h) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    touchscreenControllerDPadView.f5111h = pointerId3;
                    touchscreenControllerDPadView.f5112i = scaleX4;
                    touchscreenControllerDPadView.f5113j = scaleY4;
                    touchscreenControllerDPadView.f5110g = true;
                    if (z3) {
                        touchscreenControllerDPadView.c();
                        touchscreenControllerDPadView.invalidate();
                    }
                    z7 = true;
                }
            }
            i7++;
            i6 = i8;
        }
        if (z7) {
            return true;
        }
        this.f5209k.b();
        return true;
    }
}

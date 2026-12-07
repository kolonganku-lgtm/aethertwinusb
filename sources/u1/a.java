package u1;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Dialog f4894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4897g;

    public a(Dialog dialog, Rect rect) {
        this.f4894d = dialog;
        this.f4895e = rect.left;
        this.f4896f = rect.top;
        this.f4897g = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = viewFindViewById.getLeft() + this.f4895e;
        int width = viewFindViewById.getWidth() + left;
        int top = viewFindViewById.getTop() + this.f4896f;
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i3 = this.f4897g;
            motionEventObtain.setLocation((-i3) - 1, (-i3) - 1);
        }
        view.performClick();
        return this.f4894d.onTouchEvent(motionEventObtain);
    }
}

package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class d extends View {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f1087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1088f;

    public View getContent() {
        return this.f1087e;
    }

    public int getEmptyVisibility() {
        return this.f1088f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((rect.height() / 2.0f) + (iHeight / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i3) {
        View viewFindViewById;
        if (this.f1086d == i3) {
            return;
        }
        View view = this.f1087e;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.a) this.f1087e.getLayoutParams()).f923e0 = false;
            this.f1087e = null;
        }
        this.f1086d = i3;
        if (i3 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i3)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i3) {
        this.f1088f = i3;
    }
}

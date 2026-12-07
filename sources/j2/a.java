package j2;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes.dex */
public class a extends com.google.android.material.tabs.a {
    public static float c(float f4) {
        return (float) (1.0d - Math.cos((((double) f4) * 3.141592653589793d) / 2.0d));
    }

    @Override // com.google.android.material.tabs.a
    public void b(TabLayout tabLayout, View view, View view2, float f4, Drawable drawable) {
        float fSin;
        float fC;
        RectF rectFA = com.google.android.material.tabs.a.a(tabLayout, view);
        RectF rectFA2 = com.google.android.material.tabs.a.a(tabLayout, view2);
        if (rectFA.left < rectFA2.left) {
            fSin = c(f4);
            fC = (float) Math.sin((((double) f4) * 3.141592653589793d) / 2.0d);
        } else {
            fSin = (float) Math.sin((((double) f4) * 3.141592653589793d) / 2.0d);
            fC = c(f4);
        }
        drawable.setBounds(i1.a.b((int) rectFA.left, (int) rectFA2.left, fSin), drawable.getBounds().top, i1.a.b((int) rectFA.right, (int) rectFA2.right, fC), drawable.getBounds().bottom);
    }
}

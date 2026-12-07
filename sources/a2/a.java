package a2;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.view.ViewTreeObserver;
import com.google.android.material.navigation.NavigationView;
import z1.h;

/* JADX INFO: loaded from: classes.dex */
public class a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NavigationView f24d;

    public a(NavigationView navigationView) {
        this.f24d = navigationView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Activity activity;
        NavigationView navigationView = this.f24d;
        navigationView.getLocationOnScreen(navigationView.f3031m);
        NavigationView navigationView2 = this.f24d;
        boolean z3 = navigationView2.f3031m[1] == 0;
        h hVar = navigationView2.f3028j;
        if (hVar.f5377s != z3) {
            hVar.f5377s = z3;
            hVar.o();
        }
        this.f24d.setDrawTopInsetForeground(z3);
        Context context = this.f24d.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            } else {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        if (activity != null) {
            this.f24d.setDrawBottomInsetForeground((activity.findViewById(R.id.content).getHeight() == this.f24d.getHeight()) && (Color.alpha(activity.getWindow().getNavigationBarColor()) != 0));
        }
    }
}

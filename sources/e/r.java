package e;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static r f3467d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocationManager f3469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f3470c = new a();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f3472b;
    }

    public r(Context context, LocationManager locationManager) {
        this.f3468a = context;
        this.f3469b = locationManager;
    }

    public final Location a(String str) {
        try {
            if (this.f3469b.isProviderEnabled(str)) {
                return this.f3469b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e4) {
            Log.d("TwilightManager", "Failed to get last known location", e4);
            return null;
        }
    }
}

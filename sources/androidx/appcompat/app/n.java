package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: compiled from: TwilightManager.java */
/* JADX INFO: loaded from: classes.dex */
class n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static n f942d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocationManager f944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f945c = new a();

    /* JADX INFO: compiled from: TwilightManager.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f948c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f949d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f950e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f951f;

        a() {
        }
    }

    n(Context context, LocationManager locationManager) {
        this.f943a = context;
        this.f944b = locationManager;
    }

    static n a(Context context) {
        if (f942d == null) {
            Context applicationContext = context.getApplicationContext();
            f942d = new n(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f942d;
    }

    @SuppressLint({"MissingPermission"})
    private Location b() {
        Location locationC = androidx.core.content.b.c(this.f943a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location locationC2 = androidx.core.content.b.c(this.f943a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        if (locationC2 == null || locationC == null) {
            return locationC2 != null ? locationC2 : locationC;
        }
        return locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    private Location c(String str) {
        try {
            if (this.f944b.isProviderEnabled(str)) {
                return this.f944b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e2) {
            Log.d("TwilightManager", "Failed to get last known location", e2);
            return null;
        }
    }

    private boolean e() {
        return this.f945c.f951f > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j;
        long j2;
        a aVar = this.f945c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        m mVarB = m.b();
        mVarB.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        long j3 = mVarB.f939a;
        mVarB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z = mVarB.f941c == 1;
        long j4 = mVarB.f940b;
        long j5 = mVarB.f939a;
        boolean z2 = z;
        mVarB.a(86400000 + jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        long j6 = mVarB.f940b;
        if (j4 == -1 || j5 == -1) {
            j = 43200000 + jCurrentTimeMillis;
        } else {
            if (jCurrentTimeMillis > j5) {
                j2 = 0 + j6;
            } else {
                j2 = jCurrentTimeMillis > j4 ? 0 + j5 : 0 + j4;
            }
            j = j2 + 60000;
        }
        aVar.f946a = z2;
        aVar.f947b = j3;
        aVar.f948c = j4;
        aVar.f949d = j5;
        aVar.f950e = j6;
        aVar.f951f = j;
    }

    boolean d() {
        a aVar = this.f945c;
        if (e()) {
            return aVar.f946a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return aVar.f946a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }
}

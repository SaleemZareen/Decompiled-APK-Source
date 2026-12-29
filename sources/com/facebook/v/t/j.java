package com.facebook.v.t;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.internal.r;
import com.facebook.n;
import com.facebook.v.m;
import java.util.Locale;

/* JADX INFO: compiled from: SessionLogger.java */
/* JADX INFO: loaded from: classes.dex */
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4190a = "com.facebook.v.t.j";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long[] f4191b = {300000, 900000, 1800000, 3600000, 21600000, 43200000, 86400000, 172800000, 259200000, 604800000, 1209600000, 1814400000, 2419200000L, 5184000000L, 7776000000L, 10368000000L, 12960000000L, 15552000000L, 31536000000L};

    private static String a(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            String str = "PCKGCHKSUM;" + packageManager.getPackageInfo(context.getPackageName(), 0).versionName;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            String string = sharedPreferences.getString(str, null);
            if (string != null && string.length() == 32) {
                return string;
            }
            String strA = f.a(packageManager.getApplicationInfo(context.getPackageName(), 0).sourceDir);
            sharedPreferences.edit().putString(str, strA).apply();
            return strA;
        } catch (Exception unused) {
            return null;
        }
    }

    private static int b(long j) {
        int i = 0;
        while (true) {
            long[] jArr = f4191b;
            if (i >= jArr.length || jArr[i] >= j) {
                break;
            }
            i++;
        }
        return i;
    }

    public static void c(String str, k kVar, String str2, Context context) {
        String string = kVar != null ? kVar.toString() : "Unclassified";
        Bundle bundle = new Bundle();
        bundle.putString("fb_mobile_launch_source", string);
        bundle.putString("fb_mobile_pckg_fp", a(context));
        bundle.putString("fb_mobile_app_cert_hash", com.facebook.internal.b0.a.a(context));
        m mVar = new m(str, str2, null);
        mVar.f("fb_mobile_activate_app", bundle);
        if (m.c() != com.facebook.v.g.a.EXPLICIT_ONLY) {
            mVar.a();
        }
    }

    private static void d() {
        r.g(n.APP_EVENTS, f4190a, "Clock skew detected");
    }

    public static void e(String str, i iVar, String str2) {
        Long lValueOf = Long.valueOf(iVar.b() - iVar.e().longValue());
        Long l = 0L;
        if (lValueOf.longValue() < 0) {
            d();
            lValueOf = l;
        }
        Long lValueOf2 = Long.valueOf(iVar.f());
        if (lValueOf2.longValue() < 0) {
            d();
        } else {
            l = lValueOf2;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("fb_mobile_app_interruptions", iVar.c());
        bundle.putString("fb_mobile_time_between_sessions", String.format(Locale.ROOT, "session_quanta_%d", Integer.valueOf(b(lValueOf.longValue()))));
        k kVarG = iVar.g();
        bundle.putString("fb_mobile_launch_source", kVarG != null ? kVarG.toString() : "Unclassified");
        bundle.putLong("_logTime", iVar.e().longValue() / 1000);
        m mVar = new m(str, str2, null);
        double dLongValue = l.longValue();
        Double.isNaN(dLongValue);
        mVar.e("fb_mobile_deactivate_app", dLongValue / 1000.0d, bundle);
    }
}

package com.google.firebase.perf.util;

import android.content.Context;
import android.content.pm.PackageManager;
import e.z;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f9498a;

    public static void a(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static boolean b(Context context) {
        Boolean bool = f9498a;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Boolean boolValueOf = Boolean.valueOf(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("firebase_performance_logcat_enabled", false));
            f9498a = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (PackageManager.NameNotFoundException | NullPointerException e2) {
            com.google.firebase.perf.g.a.e().a("No perf logcat meta data found " + e2.getMessage());
            return false;
        }
    }

    public static int c(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    public static String d(String str) {
        z zVarR = z.r(str);
        if (zVarR == null) {
            return str;
        }
        z.a aVarP = zVarR.p();
        aVarP.x(BuildConfig.FLAVOR);
        aVarP.m(BuildConfig.FLAVOR);
        aVarP.r(null);
        aVarP.g(null);
        return aVarP.toString();
    }

    public static String e(String str, int i) {
        int iLastIndexOf;
        if (str.length() <= i) {
            return str;
        }
        if (str.charAt(i) == '/') {
            return str.substring(0, i);
        }
        z zVarR = z.r(str);
        if (zVarR == null) {
            return str.substring(0, i);
        }
        return (zVarR.h().lastIndexOf(47) < 0 || (iLastIndexOf = str.lastIndexOf(47, i + (-1))) < 0) ? str.substring(0, i) : str.substring(0, iLastIndexOf);
    }
}

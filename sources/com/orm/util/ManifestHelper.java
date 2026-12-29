package com.orm.util;

import android.content.Context;
import android.util.Log;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class ManifestHelper {
    public static String a(Context context) {
        String strG = g(context, "DATABASE");
        return strG == null ? "Sugar.db" : strG;
    }

    public static int b(Context context) {
        Integer numF = f(context, "VERSION");
        if (numF == null || numF.intValue() == 0) {
            numF = 1;
        }
        return numF.intValue();
    }

    public static boolean c(Context context) {
        return e(context, "QUERY_LOG").booleanValue();
    }

    public static String d(Context context) {
        String strG = g(context, "DOMAIN_PACKAGE_NAME");
        return strG == null ? BuildConfig.FLAVOR : strG;
    }

    private static Boolean e(Context context, String str) {
        Boolean bool = Boolean.FALSE;
        try {
            return Boolean.valueOf(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean(str));
        } catch (Exception unused) {
            Log.d("sugar", "Couldn't find config value: " + str);
            return bool;
        }
    }

    private static Integer f(Context context, String str) {
        try {
            return Integer.valueOf(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getInt(str));
        } catch (Exception unused) {
            Log.d("sugar", "Couldn't find config value: " + str);
            return null;
        }
    }

    private static String g(Context context, String str) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString(str);
        } catch (Exception unused) {
            Log.d("sugar", "Couldn't find config value: " + str);
            return null;
        }
    }
}

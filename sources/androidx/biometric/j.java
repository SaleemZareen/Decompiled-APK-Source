package androidx.biometric;

import android.content.Context;
import android.util.Log;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: ErrorUtils.java */
/* JADX INFO: loaded from: classes.dex */
class j {
    static String a(Context context, int i) {
        if (context == null) {
            return BuildConfig.FLAVOR;
        }
        if (i == 1) {
            return context.getString(t.f1314d);
        }
        if (i != 7) {
            switch (i) {
                case 9:
                    break;
                case 10:
                    return context.getString(t.h);
                case 11:
                    return context.getString(t.g);
                case 12:
                    return context.getString(t.f1315e);
                default:
                    Log.e("BiometricUtils", "Unknown error code: " + i);
                    return context.getString(t.f1312b);
            }
        }
        return context.getString(t.f1316f);
    }

    static boolean b(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return true;
            case 6:
            default:
                return false;
        }
    }

    static boolean c(int i) {
        return i == 7 || i == 9;
    }
}

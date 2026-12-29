package com.google.android.gms.common.l;

import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class b {
    public static String a(PowerManager.WakeLock wakeLock, String str) {
        String strValueOf = String.valueOf((((long) Process.myPid()) << 32) | ((long) System.identityHashCode(wakeLock)));
        if (true == TextUtils.isEmpty(str)) {
            str = BuildConfig.FLAVOR;
        }
        return String.valueOf(strValueOf).concat(String.valueOf(str));
    }
}

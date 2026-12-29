package com.google.android.gms.common.util;

import android.content.Context;
import android.util.Log;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    @ResultIgnorabilityUnspecified
    public static boolean a(Context context, Throwable th) {
        try {
            com.google.android.gms.common.internal.p.k(context);
            com.google.android.gms.common.internal.p.k(th);
            return false;
        } catch (Exception e2) {
            Log.e("CrashUtils", "Error adding exception to DropBox!", e2);
            return false;
        }
    }
}

package com.google.android.gms.common.m;

import android.content.Context;
import com.google.android.gms.common.util.m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f5098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f5099b;

    public static synchronized boolean a(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f5098a;
        if (context2 != null && (bool = f5099b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f5099b = null;
        if (m.h()) {
            f5099b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f5099b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f5099b = Boolean.FALSE;
            }
        }
        f5098a = applicationContext;
        return f5099b.booleanValue();
    }
}

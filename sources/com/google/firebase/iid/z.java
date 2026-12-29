package com.google.firebase.iid;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f9168a = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f9169b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static b.d.a.c.f.a f9170c;

    private static void a(Context context) {
        if (f9170c == null) {
            b.d.a.c.f.a aVar = new b.d.a.c.f.a(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            f9170c = aVar;
            aVar.c(true);
        }
    }

    public static void b(Intent intent) {
        synchronized (f9169b) {
            if (f9170c != null && c(intent)) {
                d(intent, false);
                f9170c.b();
            }
        }
    }

    static boolean c(Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    private static void d(Intent intent, boolean z) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z);
    }

    public static ComponentName e(Context context, Intent intent) {
        synchronized (f9169b) {
            a(context);
            boolean zC = c(intent);
            d(intent, true);
            ComponentName componentNameStartService = context.startService(intent);
            if (componentNameStartService == null) {
                return null;
            }
            if (!zC) {
                f9170c.a(f9168a);
            }
            return componentNameStartService;
        }
    }
}

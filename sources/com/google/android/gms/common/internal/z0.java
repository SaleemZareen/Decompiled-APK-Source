package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f5083a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f5084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f5085c;

    public static int a(Context context) {
        b(context);
        return f5085c;
    }

    private static void b(Context context) {
        synchronized (f5083a) {
            if (f5084b) {
                return;
            }
            f5084b = true;
            try {
                Bundle bundle = com.google.android.gms.common.m.c.a(context).c(context.getPackageName(), 128).metaData;
                if (bundle == null) {
                    return;
                }
                bundle.getString("com.google.app.id");
                f5085c = bundle.getInt("com.google.android.gms.version");
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("MetadataValueReader", "This should never happen.", e2);
            }
        }
    }
}

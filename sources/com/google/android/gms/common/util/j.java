package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.android.apps.common.proguard.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f5107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f5108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f5109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Boolean f5110d;

    public static boolean a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f5110d == null) {
            boolean z = false;
            if (m.h() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z = true;
            }
            f5110d = Boolean.valueOf(z);
        }
        return f5110d.booleanValue();
    }

    public static boolean b() {
        int i = com.google.android.gms.common.f.f4977a;
        return "user".equals(Build.TYPE);
    }

    @SideEffectFree
    @TargetApi(20)
    public static boolean c(Context context) {
        return g(context.getPackageManager());
    }

    @TargetApi(26)
    public static boolean d(Context context) {
        if (c(context) && !m.g()) {
            return true;
        }
        if (e(context)) {
            return !m.h() || m.k();
        }
        return false;
    }

    @TargetApi(21)
    public static boolean e(Context context) {
        if (f5108b == null) {
            boolean z = false;
            if (m.f() && context.getPackageManager().hasSystemFeature("cn.google")) {
                z = true;
            }
            f5108b = Boolean.valueOf(z);
        }
        return f5108b.booleanValue();
    }

    public static boolean f(Context context) {
        if (f5109c == null) {
            boolean z = true;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                z = false;
            }
            f5109c = Boolean.valueOf(z);
        }
        return f5109c.booleanValue();
    }

    @SideEffectFree
    @TargetApi(20)
    public static boolean g(PackageManager packageManager) {
        if (f5107a == null) {
            boolean z = false;
            if (m.e() && packageManager.hasSystemFeature("android.hardware.type.watch")) {
                z = true;
            }
            f5107a = Boolean.valueOf(z);
        }
        return f5107a.booleanValue();
    }
}

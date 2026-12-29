package com.google.android.gms.internal.clearcut;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.UserManager;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile UserManager f5382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f5383b = !b();

    private b() {
    }

    public static boolean a(Context context) {
        return b() && !c(context);
    }

    private static boolean b() {
        return Build.VERSION.SDK_INT >= 24;
    }

    @TargetApi(24)
    private static boolean c(Context context) {
        boolean zIsUserUnlocked = f5383b;
        if (!zIsUserUnlocked) {
            UserManager userManager = f5382a;
            if (userManager == null) {
                synchronized (b.class) {
                    userManager = f5382a;
                    if (userManager == null) {
                        UserManager userManager2 = (UserManager) context.getSystemService(UserManager.class);
                        f5382a = userManager2;
                        if (userManager2 == null) {
                            f5383b = true;
                            return true;
                        }
                        userManager = userManager2;
                    }
                }
            }
            zIsUserUnlocked = userManager.isUserUnlocked();
            f5383b = zIsUserUnlocked;
            if (zIsUserUnlocked) {
                f5382a = null;
            }
        }
        return zIsUserUnlocked;
    }
}

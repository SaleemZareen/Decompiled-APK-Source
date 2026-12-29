package com.google.firebase.crashlytics.d.g;

import android.content.Context;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: InstallerPackageNameProvider.java */
/* JADX INFO: loaded from: classes.dex */
class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f8222a;

    x() {
    }

    private static String b(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName == null ? BuildConfig.FLAVOR : installerPackageName;
    }

    synchronized String a(Context context) {
        if (this.f8222a == null) {
            this.f8222a = b(context);
        }
        return BuildConfig.FLAVOR.equals(this.f8222a) ? null : this.f8222a;
    }
}

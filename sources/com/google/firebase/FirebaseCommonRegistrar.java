package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseCommonRegistrar implements com.google.firebase.components.i {
    static /* synthetic */ String a(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : BuildConfig.FLAVOR;
    }

    static /* synthetic */ String b(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return (applicationInfo == null || Build.VERSION.SDK_INT < 24) ? BuildConfig.FLAVOR : String.valueOf(applicationInfo.minSdkVersion);
    }

    static /* synthetic */ String c(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 16 && context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
            return "tv";
        }
        if (i >= 20 && context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return "watch";
        }
        if (i < 23 || !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return (i < 26 || !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) ? BuildConfig.FLAVOR : "embedded";
        }
        return "auto";
    }

    static /* synthetic */ String d(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? e(installerPackageName) : BuildConfig.FLAVOR;
    }

    private static String e(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.i
    public List<com.google.firebase.components.d<?>> getComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.google.firebase.q.c.b());
        arrayList.add(com.google.firebase.n.d.b());
        arrayList.add(com.google.firebase.q.h.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(com.google.firebase.q.h.a("fire-core", "19.5.0"));
        arrayList.add(com.google.firebase.q.h.a("device-name", e(Build.PRODUCT)));
        arrayList.add(com.google.firebase.q.h.a("device-model", e(Build.DEVICE)));
        arrayList.add(com.google.firebase.q.h.a("device-brand", e(Build.BRAND)));
        arrayList.add(com.google.firebase.q.h.b("android-target-sdk", d.b()));
        arrayList.add(com.google.firebase.q.h.b("android-min-sdk", e.b()));
        arrayList.add(com.google.firebase.q.h.b("android-platform", f.b()));
        arrayList.add(com.google.firebase.q.h.b("android-installer", g.b()));
        String strA = com.google.firebase.q.e.a();
        if (strA != null) {
            arrayList.add(com.google.firebase.q.h.a("kotlin", strA));
        }
        return arrayList;
    }
}

package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f9144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f9145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9147e = 0;

    public r(Context context) {
        this.f9143a = context;
    }

    public static String c(com.google.firebase.c cVar) {
        String strE = cVar.m().e();
        if (strE != null) {
            return strE;
        }
        String strC = cVar.m().c();
        if (!strC.startsWith("1:")) {
            return strC;
        }
        String[] strArrSplit = strC.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private PackageInfo f(String str) {
        try {
            return this.f9143a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e2) {
            String strValueOf = String.valueOf(e2);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 23);
            sb.append("Failed to find package ");
            sb.append(strValueOf);
            Log.w("FirebaseInstanceId", sb.toString());
            return null;
        }
    }

    private synchronized void h() {
        PackageInfo packageInfoF = f(this.f9143a.getPackageName());
        if (packageInfoF != null) {
            this.f9144b = Integer.toString(packageInfoF.versionCode);
            this.f9145c = packageInfoF.versionName;
        }
    }

    public synchronized String a() {
        if (this.f9144b == null) {
            h();
        }
        return this.f9144b;
    }

    public synchronized String b() {
        if (this.f9145c == null) {
            h();
        }
        return this.f9145c;
    }

    public synchronized int d() {
        PackageInfo packageInfoF;
        if (this.f9146d == 0 && (packageInfoF = f("com.google.android.gms")) != null) {
            this.f9146d = packageInfoF.versionCode;
        }
        return this.f9146d;
    }

    public synchronized int e() {
        int i = this.f9147e;
        if (i != 0) {
            return i;
        }
        PackageManager packageManager = this.f9143a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("FirebaseInstanceId", "Google Play services missing or without correct permission.");
            return 0;
        }
        int i2 = 1;
        if (!com.google.android.gms.common.util.m.h()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.f9147e = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.f9147e = 2;
            return 2;
        }
        Log.w("FirebaseInstanceId", "Failed to resolve IID implementation package, falling back");
        if (com.google.android.gms.common.util.m.h()) {
            this.f9147e = 2;
            i2 = 2;
        } else {
            this.f9147e = 1;
        }
        return i2;
    }

    public boolean g() {
        return e() != 0;
    }
}

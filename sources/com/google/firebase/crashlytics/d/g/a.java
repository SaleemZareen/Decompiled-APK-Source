package com.google.firebase.crashlytics.d.g;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: AppData.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f8128f;
    public final com.google.firebase.crashlytics.d.o.b g;

    public a(String str, String str2, String str3, String str4, String str5, String str6, com.google.firebase.crashlytics.d.o.b bVar) {
        this.f8123a = str;
        this.f8124b = str2;
        this.f8125c = str3;
        this.f8126d = str4;
        this.f8127e = str5;
        this.f8128f = str6;
        this.g = bVar;
    }

    public static a a(Context context, v vVar, String str, String str2, com.google.firebase.crashlytics.d.o.b bVar) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String strE = vVar.e();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String string = Integer.toString(packageInfo.versionCode);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new a(str, str2, strE, packageName, string, str3, bVar);
    }
}

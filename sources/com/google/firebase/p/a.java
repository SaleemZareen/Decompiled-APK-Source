package com.google.firebase.p;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import com.google.firebase.m.c;

/* JADX INFO: compiled from: DataCollectionConfigStorage.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f9335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f9336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9337d;

    public a(Context context, String str, c cVar) {
        Context contextA = a(context);
        this.f9334a = contextA;
        this.f9335b = contextA.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f9336c = cVar;
        this.f9337d = c();
    }

    private static Context a(Context context) {
        return Build.VERSION.SDK_INT < 24 ? context : androidx.core.content.a.b(context);
    }

    private boolean c() {
        return this.f9335b.contains("firebase_data_collection_default_enabled") ? this.f9335b.getBoolean("firebase_data_collection_default_enabled", true) : d();
    }

    private boolean d() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = this.f9334a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f9334a.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    public synchronized boolean b() {
        return this.f9337d;
    }
}

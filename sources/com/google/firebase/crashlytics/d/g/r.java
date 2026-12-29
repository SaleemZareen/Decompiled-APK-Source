package com.google.firebase.crashlytics.d.g;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;

/* JADX INFO: compiled from: DataCollectionArbiter.java */
/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f8203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.c f8204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f8205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.google.android.gms.tasks.k<Void> f8206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f8207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f8208f;
    private final com.google.android.gms.tasks.k<Void> g;

    public r(com.google.firebase.c cVar) {
        Object obj = new Object();
        this.f8205c = obj;
        this.f8206d = new com.google.android.gms.tasks.k<>();
        this.f8207e = false;
        this.g = new com.google.android.gms.tasks.k<>();
        Context contextI = cVar.i();
        this.f8204b = cVar;
        this.f8203a = g.s(contextI);
        Boolean boolB = b();
        this.f8208f = boolB == null ? a(contextI) : boolB;
        synchronized (obj) {
            if (d()) {
                this.f8206d.e(null);
            }
        }
    }

    private Boolean a(Context context) {
        Boolean boolF = f(context);
        if (boolF == null) {
            this.f8207e = false;
            return null;
        }
        this.f8207e = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolF));
    }

    private Boolean b() {
        if (!this.f8203a.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.f8207e = false;
        return Boolean.valueOf(this.f8203a.getBoolean("firebase_crashlytics_collection_enabled", true));
    }

    private void e(boolean z) {
        String str;
        String str2 = z ? "ENABLED" : "DISABLED";
        if (this.f8208f == null) {
            str = "global Firebase setting";
        } else {
            str = this.f8207e ? "firebase_crashlytics_collection_enabled manifest flag" : "API";
        }
        com.google.firebase.crashlytics.d.b.f().b(String.format("Crashlytics automatic data collection %s by %s.", str2, str));
    }

    private static Boolean f(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e2) {
            com.google.firebase.crashlytics.d.b.f().c("Unable to get PackageManager. Falling through", e2);
            return null;
        }
    }

    public void c(boolean z) {
        if (!z) {
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        this.g.e(null);
    }

    public synchronized boolean d() {
        boolean zBooleanValue;
        Boolean bool = this.f8208f;
        zBooleanValue = bool != null ? bool.booleanValue() : this.f8204b.s();
        e(zBooleanValue);
        return zBooleanValue;
    }

    public com.google.android.gms.tasks.j<Void> g() {
        com.google.android.gms.tasks.j<Void> jVarA;
        synchronized (this.f8205c) {
            jVarA = this.f8206d.a();
        }
        return jVarA;
    }

    public com.google.android.gms.tasks.j<Void> h() {
        return h0.d(this.g.a(), g());
    }
}

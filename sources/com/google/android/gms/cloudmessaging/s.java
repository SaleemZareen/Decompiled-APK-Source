package com.google.android.gms.cloudmessaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@16.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4740c = 0;

    public s(Context context) {
        this.f4738a = context;
    }

    private final PackageInfo b(String str) {
        try {
            return com.google.android.gms.common.m.c.a(this.f4738a).e(str, 0);
        } catch (PackageManager.NameNotFoundException e2) {
            String strValueOf = String.valueOf(e2);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 23);
            sb.append("Failed to find package ");
            sb.append(strValueOf);
            Log.w("Metadata", sb.toString());
            return null;
        }
    }

    public final synchronized int a() {
        int i = this.f4740c;
        if (i != 0) {
            return i;
        }
        PackageManager packageManager = this.f4738a.getPackageManager();
        if (com.google.android.gms.common.m.c.a(this.f4738a).b("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("Metadata", "Google Play services missing or without correct permission.");
            return 0;
        }
        if (!com.google.android.gms.common.util.m.h()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.f4740c = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.f4740c = 2;
            return 2;
        }
        Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
        if (com.google.android.gms.common.util.m.h()) {
            this.f4740c = 2;
        } else {
            this.f4740c = 1;
        }
        return this.f4740c;
    }

    public final synchronized int c() {
        PackageInfo packageInfoB;
        if (this.f4739b == 0 && (packageInfoB = b("com.google.android.gms")) != null) {
            this.f4739b = packageInfoB.versionCode;
        }
        return this.f4739b;
    }
}

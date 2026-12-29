package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class f4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e4 f6848a;

    public f4(e4 e4Var) {
        com.google.android.gms.common.internal.p.k(e4Var);
        this.f6848a = e4Var;
    }

    public static boolean a(Context context) {
        ActivityInfo receiverInfo;
        com.google.android.gms.common.internal.p.k(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public final void b(Context context, Intent intent) {
        o4 o4VarH = o4.h(context, null, null);
        k3 k3VarA = o4VarH.a();
        if (intent == null) {
            k3VarA.r().a("Receiver called with null intent");
            return;
        }
        o4VarH.e();
        String action = intent.getAction();
        k3VarA.w().b("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                k3VarA.r().a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            k3VarA.w().a("Starting wakeful intent.");
            this.f6848a.a(context, className);
        }
    }
}

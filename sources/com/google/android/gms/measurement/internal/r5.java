package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzy;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class r5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f7041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f7042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f7043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f7044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Boolean f7045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f7046f;
    zzy g;
    boolean h;
    final Long i;
    String j;

    public r5(Context context, zzy zzyVar, Long l) {
        this.h = true;
        com.google.android.gms.common.internal.p.k(context);
        Context applicationContext = context.getApplicationContext();
        com.google.android.gms.common.internal.p.k(applicationContext);
        this.f7041a = applicationContext;
        this.i = l;
        if (zzyVar != null) {
            this.g = zzyVar;
            this.f7042b = zzyVar.k;
            this.f7043c = zzyVar.j;
            this.f7044d = zzyVar.i;
            this.h = zzyVar.h;
            this.f7046f = zzyVar.g;
            this.j = zzyVar.m;
            Bundle bundle = zzyVar.l;
            if (bundle != null) {
                this.f7045e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}

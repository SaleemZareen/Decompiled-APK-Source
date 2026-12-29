package com.google.android.gms.location;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.RecentlyNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @RecentlyNonNull
    public static final com.google.android.gms.common.api.a<com.google.android.gms.common.api.a.d.c> f6699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.g<com.google.android.gms.internal.location.o> f6700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.AbstractC0175a<com.google.android.gms.internal.location.o, com.google.android.gms.common.api.a.d.c> f6701c;

    static {
        com.google.android.gms.common.api.a.g<com.google.android.gms.internal.location.o> gVar = new com.google.android.gms.common.api.a.g<>();
        f6700b = gVar;
        x xVar = new x();
        f6701c = xVar;
        f6699a = new com.google.android.gms.common.api.a<>("LocationServices.API", xVar, gVar);
    }

    @RecentlyNonNull
    public static a a(@RecentlyNonNull Activity activity) {
        return new a(activity);
    }

    @RecentlyNonNull
    public static a b(@RecentlyNonNull Context context) {
        return new a(context);
    }
}

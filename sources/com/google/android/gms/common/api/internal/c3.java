package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConnectionResult f4819b;

    c3(ConnectionResult connectionResult, int i) {
        com.google.android.gms.common.internal.p.k(connectionResult);
        this.f4819b = connectionResult;
        this.f4818a = i;
    }

    final int a() {
        return this.f4818a;
    }

    final ConnectionResult b() {
        return this.f4819b;
    }
}

package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class z2 implements com.google.android.gms.common.api.d.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4965f;
    public final com.google.android.gms.common.api.d g;
    public final com.google.android.gms.common.api.d.c h;
    final /* synthetic */ a3 i;

    public z2(a3 a3Var, int i, com.google.android.gms.common.api.d dVar, com.google.android.gms.common.api.d.c cVar) {
        this.i = a3Var;
        this.f4965f = i;
        this.g = dVar;
        this.h = cVar;
    }

    @Override // com.google.android.gms.common.api.internal.m
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        String strValueOf = String.valueOf(connectionResult);
        String.valueOf(strValueOf).length();
        Log.d("AutoManageHelper", "beginFailureResolution for ".concat(String.valueOf(strValueOf)));
        this.i.s(connectionResult, this.f4965f);
    }
}

package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class i0 extends z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ConnectionResult f4846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ k0 f4847c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i0(k0 k0Var, y0 y0Var, ConnectionResult connectionResult) {
        super(y0Var);
        this.f4847c = k0Var;
        this.f4846b = connectionResult;
    }

    @Override // com.google.android.gms.common.api.internal.z0
    public final void a() {
        this.f4847c.h.l(this.f4846b);
    }
}

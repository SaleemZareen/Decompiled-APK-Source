package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class j0 extends z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.common.internal.c.InterfaceC0178c f4856b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j0(k0 k0Var, y0 y0Var, com.google.android.gms.common.internal.c.InterfaceC0178c interfaceC0178c) {
        super(y0Var);
        this.f4856b = interfaceC0178c;
    }

    @Override // com.google.android.gms.common.api.internal.z0
    public final void a() {
        this.f4856b.a(new ConnectionResult(16, null));
    }
}

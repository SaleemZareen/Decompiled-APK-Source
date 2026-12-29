package com.google.android.gms.common.internal.v;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.m;
import com.google.android.gms.common.internal.f;
import com.google.android.gms.common.internal.u;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends f<a> {
    private final u G;

    public e(Context context, Looper looper, com.google.android.gms.common.internal.d dVar, u uVar, com.google.android.gms.common.api.internal.f fVar, m mVar) {
        super(context, looper, 270, dVar, fVar, mVar);
        this.G = uVar;
    }

    @Override // com.google.android.gms.common.internal.c
    public final Feature[] B() {
        return b.d.a.c.d.d.d.f2457b;
    }

    @Override // com.google.android.gms.common.internal.c
    protected final Bundle G() {
        return this.G.b();
    }

    @Override // com.google.android.gms.common.internal.c
    protected final String K() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.c
    protected final String L() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.c
    protected final boolean O() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.c, com.google.android.gms.common.api.a.f
    public final int k() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.c
    protected final /* synthetic */ IInterface y(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new a(iBinder);
    }
}

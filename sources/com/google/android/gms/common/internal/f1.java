package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class f1 extends u0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f5026f;
    private final int g;

    public f1(c cVar, int i) {
        this.f5026f = cVar;
        this.g = i;
    }

    @Override // com.google.android.gms.common.internal.k
    public final void D1(int i, IBinder iBinder, zzk zzkVar) {
        c cVar = this.f5026f;
        p.l(cVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        p.k(zzkVar);
        c.i0(cVar, zzkVar);
        u2(i, iBinder, zzkVar.f5089f);
    }

    @Override // com.google.android.gms.common.internal.k
    public final void V0(int i, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }

    @Override // com.google.android.gms.common.internal.k
    public final void u2(int i, IBinder iBinder, Bundle bundle) {
        p.l(this.f5026f, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f5026f.T(i, iBinder, bundle, this.g);
        this.f5026f = null;
    }
}

package com.google.android.gms.internal.location;

import android.content.Context;
import android.location.Location;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.location.a0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends w {
    private final n I;

    public o(Context context, Looper looper, com.google.android.gms.common.api.d.b bVar, com.google.android.gms.common.api.d.c cVar, String str, com.google.android.gms.common.internal.d dVar) {
        super(context, looper, bVar, cVar, str, dVar);
        this.I = new n(context, this.H);
    }

    @Override // com.google.android.gms.common.internal.c
    public final boolean Y() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.c, com.google.android.gms.common.api.a.f
    public final void s() {
        synchronized (this.I) {
            if (a()) {
                try {
                    this.I.f();
                    this.I.g();
                } catch (Exception e2) {
                    Log.e("LocationClientImpl", "Client disconnected before listeners could be cleaned up", e2);
                }
                super.s();
            } else {
                super.s();
            }
            throw th;
        }
    }

    public final void t0(zzba zzbaVar, com.google.android.gms.common.api.internal.j<com.google.android.gms.location.b> jVar, e eVar) throws RemoteException {
        synchronized (this.I) {
            this.I.c(zzbaVar, jVar, eVar);
        }
    }

    public final void u0(com.google.android.gms.common.api.internal.j.a<com.google.android.gms.location.b> aVar, e eVar) throws RemoteException {
        this.I.d(aVar, eVar);
    }

    public final Location v0(String str) throws RemoteException {
        return com.google.android.gms.common.util.b.c(n(), a0.f6690c) ? this.I.a(str) : this.I.b();
    }
}

package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class h1 extends r0 {
    public final IBinder g;
    final /* synthetic */ c h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(c cVar, int i, IBinder iBinder, Bundle bundle) {
        super(cVar, i, bundle);
        this.h = cVar;
        this.g = iBinder;
    }

    @Override // com.google.android.gms.common.internal.r0
    protected final void f(ConnectionResult connectionResult) {
        if (this.h.u != null) {
            this.h.u.onConnectionFailed(connectionResult);
        }
        this.h.R(connectionResult);
    }

    @Override // com.google.android.gms.common.internal.r0
    protected final boolean g() {
        try {
            IBinder iBinder = this.g;
            p.k(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            if (!this.h.K().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + this.h.K() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface iInterfaceY = this.h.y(this.g);
            if (iInterfaceY == null || !(c.m0(this.h, 2, 4, iInterfaceY) || c.m0(this.h, 3, 4, iInterfaceY))) {
                return false;
            }
            this.h.y = null;
            Bundle bundleD = this.h.D();
            c cVar = this.h;
            if (cVar.t == null) {
                return true;
            }
            cVar.t.onConnected(bundleD);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}

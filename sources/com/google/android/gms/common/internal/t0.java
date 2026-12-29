package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class t0 extends b.d.a.c.d.f.a implements k {
    t0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // com.google.android.gms.common.internal.k
    public final void u2(int i, IBinder iBinder, Bundle bundle) throws RemoteException {
        Parcel parcelA2 = A2();
        parcelA2.writeInt(i);
        parcelA2.writeStrongBinder(iBinder);
        b.d.a.c.d.f.c.c(parcelA2, bundle);
        y2(1, parcelA2);
    }
}

package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class v1 extends b.d.a.c.d.f.a implements s0 {
    v1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // com.google.android.gms.common.internal.s0
    public final int zzc() throws RemoteException {
        Parcel parcelD2 = d2(2, A2());
        int i = parcelD2.readInt();
        parcelD2.recycle();
        return i;
    }

    @Override // com.google.android.gms.common.internal.s0
    public final com.google.android.gms.dynamic.b zzd() throws RemoteException {
        Parcel parcelD2 = d2(1, A2());
        com.google.android.gms.dynamic.b bVarY2 = com.google.android.gms.dynamic.b.a.y2(parcelD2.readStrongBinder());
        parcelD2.recycle();
        return bVarY2;
    }
}

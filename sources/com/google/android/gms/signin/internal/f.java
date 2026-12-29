package com.google.android.gms.signin.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends b.d.a.c.d.d.a implements IInterface {
    f(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void A2(int i) throws RemoteException {
        Parcel parcelD2 = d2();
        parcelD2.writeInt(i);
        y2(7, parcelD2);
    }

    public final void B2(com.google.android.gms.common.internal.i iVar, int i, boolean z) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.d.c.d(parcelD2, iVar);
        parcelD2.writeInt(i);
        b.d.a.c.d.d.c.b(parcelD2, z);
        y2(9, parcelD2);
    }

    public final void C2(zai zaiVar, e eVar) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.d.c.c(parcelD2, zaiVar);
        b.d.a.c.d.d.c.d(parcelD2, eVar);
        y2(12, parcelD2);
    }
}

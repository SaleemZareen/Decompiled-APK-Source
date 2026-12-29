package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends b.d.a.c.d.f.a implements IInterface {
    o(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final com.google.android.gms.dynamic.b B2(com.google.android.gms.dynamic.b bVar, String str, int i, com.google.android.gms.dynamic.b bVar2) throws RemoteException {
        Parcel parcelA2 = A2();
        b.d.a.c.d.f.c.d(parcelA2, bVar);
        parcelA2.writeString(str);
        parcelA2.writeInt(i);
        b.d.a.c.d.f.c.d(parcelA2, bVar2);
        Parcel parcelD2 = d2(2, parcelA2);
        com.google.android.gms.dynamic.b bVarY2 = com.google.android.gms.dynamic.b.a.y2(parcelD2.readStrongBinder());
        parcelD2.recycle();
        return bVarY2;
    }

    public final com.google.android.gms.dynamic.b C2(com.google.android.gms.dynamic.b bVar, String str, int i, com.google.android.gms.dynamic.b bVar2) throws RemoteException {
        Parcel parcelA2 = A2();
        b.d.a.c.d.f.c.d(parcelA2, bVar);
        parcelA2.writeString(str);
        parcelA2.writeInt(i);
        b.d.a.c.d.f.c.d(parcelA2, bVar2);
        Parcel parcelD2 = d2(3, parcelA2);
        com.google.android.gms.dynamic.b bVarY2 = com.google.android.gms.dynamic.b.a.y2(parcelD2.readStrongBinder());
        parcelD2.recycle();
        return bVarY2;
    }
}

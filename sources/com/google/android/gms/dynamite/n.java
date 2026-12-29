package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends b.d.a.c.d.f.a implements IInterface {
    n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int B2(com.google.android.gms.dynamic.b bVar, String str, boolean z) throws RemoteException {
        Parcel parcelA2 = A2();
        b.d.a.c.d.f.c.d(parcelA2, bVar);
        parcelA2.writeString(str);
        parcelA2.writeInt(z ? 1 : 0);
        Parcel parcelD2 = d2(3, parcelA2);
        int i = parcelD2.readInt();
        parcelD2.recycle();
        return i;
    }

    public final int C2(com.google.android.gms.dynamic.b bVar, String str, boolean z) throws RemoteException {
        Parcel parcelA2 = A2();
        b.d.a.c.d.f.c.d(parcelA2, bVar);
        parcelA2.writeString(str);
        parcelA2.writeInt(z ? 1 : 0);
        Parcel parcelD2 = d2(5, parcelA2);
        int i = parcelD2.readInt();
        parcelD2.recycle();
        return i;
    }

    public final com.google.android.gms.dynamic.b D2(com.google.android.gms.dynamic.b bVar, String str, int i) throws RemoteException {
        Parcel parcelA2 = A2();
        b.d.a.c.d.f.c.d(parcelA2, bVar);
        parcelA2.writeString(str);
        parcelA2.writeInt(i);
        Parcel parcelD2 = d2(2, parcelA2);
        com.google.android.gms.dynamic.b bVarY2 = com.google.android.gms.dynamic.b.a.y2(parcelD2.readStrongBinder());
        parcelD2.recycle();
        return bVarY2;
    }

    public final com.google.android.gms.dynamic.b E2(com.google.android.gms.dynamic.b bVar, String str, int i, com.google.android.gms.dynamic.b bVar2) throws RemoteException {
        Parcel parcelA2 = A2();
        b.d.a.c.d.f.c.d(parcelA2, bVar);
        parcelA2.writeString(str);
        parcelA2.writeInt(i);
        b.d.a.c.d.f.c.d(parcelA2, bVar2);
        Parcel parcelD2 = d2(8, parcelA2);
        com.google.android.gms.dynamic.b bVarY2 = com.google.android.gms.dynamic.b.a.y2(parcelD2.readStrongBinder());
        parcelD2.recycle();
        return bVarY2;
    }

    public final com.google.android.gms.dynamic.b F2(com.google.android.gms.dynamic.b bVar, String str, int i) throws RemoteException {
        Parcel parcelA2 = A2();
        b.d.a.c.d.f.c.d(parcelA2, bVar);
        parcelA2.writeString(str);
        parcelA2.writeInt(i);
        Parcel parcelD2 = d2(4, parcelA2);
        com.google.android.gms.dynamic.b bVarY2 = com.google.android.gms.dynamic.b.a.y2(parcelD2.readStrongBinder());
        parcelD2.recycle();
        return bVarY2;
    }

    public final com.google.android.gms.dynamic.b G2(com.google.android.gms.dynamic.b bVar, String str, boolean z, long j) throws RemoteException {
        Parcel parcelA2 = A2();
        b.d.a.c.d.f.c.d(parcelA2, bVar);
        parcelA2.writeString(str);
        parcelA2.writeInt(z ? 1 : 0);
        parcelA2.writeLong(j);
        Parcel parcelD2 = d2(7, parcelA2);
        com.google.android.gms.dynamic.b bVarY2 = com.google.android.gms.dynamic.b.a.y2(parcelD2.readStrongBinder());
        parcelD2.recycle();
        return bVarY2;
    }

    public final int zze() throws RemoteException {
        Parcel parcelD2 = d2(6, A2());
        int i = parcelD2.readInt();
        parcelD2.recycle();
        return i;
    }
}

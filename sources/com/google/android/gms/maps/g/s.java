package com.google.android.gms.maps.g;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class s extends b.d.a.c.d.j.a implements d {
    s(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IMapViewDelegate");
    }

    @Override // com.google.android.gms.maps.g.d
    public final com.google.android.gms.dynamic.b J0() throws RemoteException {
        Parcel parcelY2 = y2(8, d2());
        com.google.android.gms.dynamic.b bVarY2 = com.google.android.gms.dynamic.b.a.y2(parcelY2.readStrongBinder());
        parcelY2.recycle();
        return bVarY2;
    }

    @Override // com.google.android.gms.maps.g.d
    public final void d() throws RemoteException {
        z2(12, d2());
    }

    @Override // com.google.android.gms.maps.g.d
    public final void f() throws RemoteException {
        z2(13, d2());
    }

    @Override // com.google.android.gms.maps.g.d
    public final void h() throws RemoteException {
        z2(3, d2());
    }

    @Override // com.google.android.gms.maps.g.d
    public final void i() throws RemoteException {
        z2(5, d2());
    }

    @Override // com.google.android.gms.maps.g.d
    public final void k() throws RemoteException {
        z2(4, d2());
    }

    @Override // com.google.android.gms.maps.g.d
    public final void l(Bundle bundle) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.j.c.c(parcelD2, bundle);
        Parcel parcelY2 = y2(7, parcelD2);
        if (parcelY2.readInt() != 0) {
            bundle.readFromParcel(parcelY2);
        }
        parcelY2.recycle();
    }

    @Override // com.google.android.gms.maps.g.d
    public final void m(Bundle bundle) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.j.c.c(parcelD2, bundle);
        z2(2, parcelD2);
    }

    @Override // com.google.android.gms.maps.g.d
    public final void onLowMemory() throws RemoteException {
        z2(6, d2());
    }

    @Override // com.google.android.gms.maps.g.d
    public final void t(h hVar) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.j.c.b(parcelD2, hVar);
        z2(9, parcelD2);
    }
}

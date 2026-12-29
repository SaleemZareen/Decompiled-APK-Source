package com.google.android.gms.maps.g;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.GoogleMapOptions;

/* JADX INFO: loaded from: classes.dex */
public final class r extends b.d.a.c.d.j.a implements c {
    r(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IMapFragmentDelegate");
    }

    @Override // com.google.android.gms.maps.g.c
    public final void a1(com.google.android.gms.dynamic.b bVar, GoogleMapOptions googleMapOptions, Bundle bundle) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.j.c.b(parcelD2, bVar);
        b.d.a.c.d.j.c.c(parcelD2, googleMapOptions);
        b.d.a.c.d.j.c.c(parcelD2, bundle);
        z2(2, parcelD2);
    }

    @Override // com.google.android.gms.maps.g.c
    public final void d() throws RemoteException {
        z2(15, d2());
    }

    @Override // com.google.android.gms.maps.g.c
    public final void f() throws RemoteException {
        z2(16, d2());
    }

    @Override // com.google.android.gms.maps.g.c
    public final void h() throws RemoteException {
        z2(5, d2());
    }

    @Override // com.google.android.gms.maps.g.c
    public final void i() throws RemoteException {
        z2(8, d2());
    }

    @Override // com.google.android.gms.maps.g.c
    public final void k() throws RemoteException {
        z2(6, d2());
    }

    @Override // com.google.android.gms.maps.g.c
    public final void l(Bundle bundle) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.j.c.c(parcelD2, bundle);
        Parcel parcelY2 = y2(10, parcelD2);
        if (parcelY2.readInt() != 0) {
            bundle.readFromParcel(parcelY2);
        }
        parcelY2.recycle();
    }

    @Override // com.google.android.gms.maps.g.c
    public final void m(Bundle bundle) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.j.c.c(parcelD2, bundle);
        z2(3, parcelD2);
    }

    @Override // com.google.android.gms.maps.g.c
    public final void onLowMemory() throws RemoteException {
        z2(9, d2());
    }

    @Override // com.google.android.gms.maps.g.c
    public final com.google.android.gms.dynamic.b r1(com.google.android.gms.dynamic.b bVar, com.google.android.gms.dynamic.b bVar2, Bundle bundle) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.j.c.b(parcelD2, bVar);
        b.d.a.c.d.j.c.b(parcelD2, bVar2);
        b.d.a.c.d.j.c.c(parcelD2, bundle);
        Parcel parcelY2 = y2(4, parcelD2);
        com.google.android.gms.dynamic.b bVarY2 = com.google.android.gms.dynamic.b.a.y2(parcelY2.readStrongBinder());
        parcelY2.recycle();
        return bVarY2;
    }

    @Override // com.google.android.gms.maps.g.c
    public final void t(h hVar) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.j.c.b(parcelD2, hVar);
        z2(12, parcelD2);
    }

    @Override // com.google.android.gms.maps.g.c
    public final void w() throws RemoteException {
        z2(7, d2());
    }
}

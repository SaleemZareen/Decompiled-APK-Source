package com.google.android.gms.maps.g;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.GoogleMapOptions;

/* JADX INFO: loaded from: classes.dex */
public final class p extends b.d.a.c.d.j.a implements o {
    p(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.ICreator");
    }

    @Override // com.google.android.gms.maps.g.o
    public final c F1(com.google.android.gms.dynamic.b bVar) throws RemoteException {
        c rVar;
        Parcel parcelD2 = d2();
        b.d.a.c.d.j.c.b(parcelD2, bVar);
        Parcel parcelY2 = y2(2, parcelD2);
        IBinder strongBinder = parcelY2.readStrongBinder();
        if (strongBinder == null) {
            rVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapFragmentDelegate");
            rVar = iInterfaceQueryLocalInterface instanceof c ? (c) iInterfaceQueryLocalInterface : new r(strongBinder);
        }
        parcelY2.recycle();
        return rVar;
    }

    @Override // com.google.android.gms.maps.g.o
    public final d W0(com.google.android.gms.dynamic.b bVar, GoogleMapOptions googleMapOptions) throws RemoteException {
        d sVar;
        Parcel parcelD2 = d2();
        b.d.a.c.d.j.c.b(parcelD2, bVar);
        b.d.a.c.d.j.c.c(parcelD2, googleMapOptions);
        Parcel parcelY2 = y2(3, parcelD2);
        IBinder strongBinder = parcelY2.readStrongBinder();
        if (strongBinder == null) {
            sVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            sVar = iInterfaceQueryLocalInterface instanceof d ? (d) iInterfaceQueryLocalInterface : new s(strongBinder);
        }
        parcelY2.recycle();
        return sVar;
    }

    @Override // com.google.android.gms.maps.g.o
    public final void b1(com.google.android.gms.dynamic.b bVar, int i) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.j.c.b(parcelD2, bVar);
        parcelD2.writeInt(i);
        z2(6, parcelD2);
    }

    @Override // com.google.android.gms.maps.g.o
    public final a zze() throws RemoteException {
        a lVar;
        Parcel parcelY2 = y2(4, d2());
        IBinder strongBinder = parcelY2.readStrongBinder();
        if (strongBinder == null) {
            lVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            lVar = iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new l(strongBinder);
        }
        parcelY2.recycle();
        return lVar;
    }

    @Override // com.google.android.gms.maps.g.o
    public final b.d.a.c.d.j.d zzf() throws RemoteException {
        Parcel parcelY2 = y2(5, d2());
        b.d.a.c.d.j.d dVarY2 = b.d.a.c.d.j.e.y2(parcelY2.readStrongBinder());
        parcelY2.recycle();
        return dVarY2;
    }
}

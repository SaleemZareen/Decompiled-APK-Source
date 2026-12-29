package com.google.android.gms.maps.g;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public final class l extends b.d.a.c.d.j.a implements a {
    l(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
    }

    @Override // com.google.android.gms.maps.g.a
    public final com.google.android.gms.dynamic.b M0(LatLng latLng) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.j.c.c(parcelD2, latLng);
        Parcel parcelY2 = y2(8, parcelD2);
        com.google.android.gms.dynamic.b bVarY2 = com.google.android.gms.dynamic.b.a.y2(parcelY2.readStrongBinder());
        parcelY2.recycle();
        return bVarY2;
    }

    @Override // com.google.android.gms.maps.g.a
    public final com.google.android.gms.dynamic.b y1(LatLng latLng, float f2) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.j.c.c(parcelD2, latLng);
        parcelD2.writeFloat(f2);
        Parcel parcelY2 = y2(9, parcelD2);
        com.google.android.gms.dynamic.b bVarY2 = com.google.android.gms.dynamic.b.a.y2(parcelY2.readStrongBinder());
        parcelY2.recycle();
        return bVarY2;
    }
}

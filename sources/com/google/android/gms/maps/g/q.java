package com.google.android.gms.maps.g;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.MarkerOptions;

/* JADX INFO: loaded from: classes.dex */
public final class q extends b.d.a.c.d.j.a implements b {
    q(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IGoogleMapDelegate");
    }

    @Override // com.google.android.gms.maps.g.b
    public final void P1(f fVar) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.j.c.b(parcelD2, fVar);
        z2(29, parcelD2);
    }

    @Override // com.google.android.gms.maps.g.b
    public final void T0(com.google.android.gms.dynamic.b bVar) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.j.c.b(parcelD2, bVar);
        z2(5, parcelD2);
    }

    @Override // com.google.android.gms.maps.g.b
    public final b.d.a.c.d.j.g b2(MarkerOptions markerOptions) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.j.c.c(parcelD2, markerOptions);
        Parcel parcelY2 = y2(11, parcelD2);
        b.d.a.c.d.j.g gVarY2 = b.d.a.c.d.j.h.y2(parcelY2.readStrongBinder());
        parcelY2.recycle();
        return gVarY2;
    }

    @Override // com.google.android.gms.maps.g.b
    public final void clear() throws RemoteException {
        z2(14, d2());
    }

    @Override // com.google.android.gms.maps.g.b
    public final void m2(j jVar) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.j.c.b(parcelD2, jVar);
        z2(31, parcelD2);
    }
}

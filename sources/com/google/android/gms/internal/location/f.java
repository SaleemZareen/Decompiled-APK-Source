package com.google.android.gms.internal.location;

import android.location.Location;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends a implements g {
    f(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // com.google.android.gms.internal.location.g
    public final void a0(zzbc zzbcVar) throws RemoteException {
        Parcel parcelD2 = d2();
        u.c(parcelD2, zzbcVar);
        z2(59, parcelD2);
    }

    @Override // com.google.android.gms.internal.location.g
    public final void e2(zzl zzlVar) throws RemoteException {
        Parcel parcelD2 = d2();
        u.c(parcelD2, zzlVar);
        z2(75, parcelD2);
    }

    @Override // com.google.android.gms.internal.location.g
    public final Location g() throws RemoteException {
        Parcel parcelY2 = y2(7, d2());
        Location location = (Location) u.b(parcelY2, Location.CREATOR);
        parcelY2.recycle();
        return location;
    }

    @Override // com.google.android.gms.internal.location.g
    public final void p2(boolean z) throws RemoteException {
        Parcel parcelD2 = d2();
        u.a(parcelD2, z);
        z2(12, parcelD2);
    }

    @Override // com.google.android.gms.internal.location.g
    public final Location v(String str) throws RemoteException {
        Parcel parcelD2 = d2();
        parcelD2.writeString(str);
        Parcel parcelY2 = y2(80, parcelD2);
        Location location = (Location) u.b(parcelY2, Location.CREATOR);
        parcelY2.recycle();
        return location;
    }
}

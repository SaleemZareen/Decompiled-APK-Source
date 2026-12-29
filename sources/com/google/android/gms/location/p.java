package com.google.android.gms.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p extends com.google.android.gms.internal.location.p implements q {
    public p() {
        super("com.google.android.gms.location.ILocationCallback");
    }

    public static q y2(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        return iInterfaceQueryLocalInterface instanceof q ? (q) iInterfaceQueryLocalInterface : new o(iBinder);
    }

    @Override // com.google.android.gms.internal.location.p
    protected final boolean d2(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            f0((LocationResult) com.google.android.gms.internal.location.u.b(parcel, LocationResult.CREATOR));
        } else {
            if (i != 2) {
                return false;
            }
            Y0((LocationAvailability) com.google.android.gms.internal.location.u.b(parcel, LocationAvailability.CREATOR));
        }
        return true;
    }
}

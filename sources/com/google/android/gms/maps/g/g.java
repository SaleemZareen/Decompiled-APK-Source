package com.google.android.gms.maps.g;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends b.d.a.c.d.j.b implements f {
    public g() {
        super("com.google.android.gms.maps.internal.IOnMapLongClickListener");
    }

    @Override // b.d.a.c.d.j.b
    protected final boolean d2(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        x((LatLng) b.d.a.c.d.j.c.a(parcel, LatLng.CREATOR));
        parcel2.writeNoException();
        return true;
    }
}

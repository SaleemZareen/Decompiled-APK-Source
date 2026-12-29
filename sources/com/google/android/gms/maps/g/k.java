package com.google.android.gms.maps.g;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends b.d.a.c.d.j.b implements j {
    public k() {
        super("com.google.android.gms.maps.internal.IOnMarkerDragListener");
    }

    @Override // b.d.a.c.d.j.b
    protected final boolean d2(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            v0(b.d.a.c.d.j.h.y2(parcel.readStrongBinder()));
        } else if (i == 2) {
            h1(b.d.a.c.d.j.h.y2(parcel.readStrongBinder()));
        } else {
            if (i != 3) {
                return false;
            }
            c1(b.d.a.c.d.j.h.y2(parcel.readStrongBinder()));
        }
        parcel2.writeNoException();
        return true;
    }
}

package com.google.android.gms.internal.clearcut;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final IBinder f5376f;
    private final String g;

    protected a(IBinder iBinder, String str) {
        this.f5376f = iBinder;
        this.g = str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f5376f;
    }

    protected final Parcel d2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.g);
        return parcelObtain;
    }

    protected final void y2(int i, Parcel parcel) throws RemoteException {
        try {
            this.f5376f.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}

package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class pc extends a implements rc {
    pc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.rc
    public final void s0(String str, String str2, Bundle bundle, long j) throws RemoteException {
        Parcel parcelD2 = d2();
        parcelD2.writeString(str);
        parcelD2.writeString(str2);
        p0.d(parcelD2, bundle);
        parcelD2.writeLong(j);
        y2(1, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.rc
    public final int zze() throws RemoteException {
        Parcel parcelZ2 = z2(2, d2());
        int i = parcelZ2.readInt();
        parcelZ2.recycle();
        return i;
    }
}

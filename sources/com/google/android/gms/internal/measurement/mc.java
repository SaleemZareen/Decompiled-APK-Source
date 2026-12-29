package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class mc extends a implements oc {
    mc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.oc
    public final void p0(Bundle bundle) throws RemoteException {
        Parcel parcelD2 = d2();
        p0.d(parcelD2, bundle);
        y2(1, parcelD2);
    }
}

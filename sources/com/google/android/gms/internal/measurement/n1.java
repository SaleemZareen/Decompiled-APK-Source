package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class n1 extends a implements n3 {
    n1(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.n3
    public final Bundle x1(Bundle bundle) throws RemoteException {
        Parcel parcelD2 = d2();
        p0.d(parcelD2, bundle);
        Parcel parcelZ2 = z2(1, parcelD2);
        Bundle bundle2 = (Bundle) p0.c(parcelZ2, Bundle.CREATOR);
        parcelZ2.recycle();
        return bundle2;
    }
}

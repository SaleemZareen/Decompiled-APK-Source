package com.google.android.gms.common.internal.v;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.TelemetryData;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends b.d.a.c.d.d.a implements IInterface {
    a(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    public final void A2(TelemetryData telemetryData) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.d.c.c(parcelD2, telemetryData);
        z2(1, parcelD2);
    }
}

package com.google.android.gms.location;

import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public interface q extends IInterface {
    void Y0(LocationAvailability locationAvailability) throws RemoteException;

    void f0(LocationResult locationResult) throws RemoteException;
}

package com.google.android.gms.internal.location;

import android.location.Location;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public interface g extends IInterface {
    void a0(zzbc zzbcVar) throws RemoteException;

    void e2(zzl zzlVar) throws RemoteException;

    @Deprecated
    Location g() throws RemoteException;

    void p2(boolean z) throws RemoteException;

    Location v(String str) throws RemoteException;
}

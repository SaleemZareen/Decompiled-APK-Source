package com.google.android.gms.internal.clearcut;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.clearcut.zzc;
import com.google.android.gms.clearcut.zze;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes.dex */
public interface n5 extends IInterface {
    void M(Status status, zze[] zzeVarArr) throws RemoteException;

    void T1(Status status) throws RemoteException;

    void V(Status status, long j) throws RemoteException;

    void V1(Status status, zzc zzcVar) throws RemoteException;

    void W(Status status, zzc zzcVar) throws RemoteException;

    void a2(Status status, long j) throws RemoteException;

    void j(Status status) throws RemoteException;

    void n0(DataHolder dataHolder) throws RemoteException;

    void q(Status status) throws RemoteException;
}

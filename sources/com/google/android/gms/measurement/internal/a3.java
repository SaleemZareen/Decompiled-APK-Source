package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public interface a3 extends IInterface {
    List<zzkg> A1(String str, String str2, boolean z, zzp zzpVar) throws RemoteException;

    List<zzaa> C(String str, String str2, zzp zzpVar) throws RemoteException;

    List<zzaa> E1(String str, String str2, String str3) throws RemoteException;

    void L(zzp zzpVar) throws RemoteException;

    void R1(zzp zzpVar) throws RemoteException;

    void T(zzp zzpVar) throws RemoteException;

    void Y1(zzas zzasVar, zzp zzpVar) throws RemoteException;

    String g0(zzp zzpVar) throws RemoteException;

    void h0(zzkg zzkgVar, zzp zzpVar) throws RemoteException;

    List<zzkg> h2(String str, String str2, String str3, boolean z) throws RemoteException;

    void i1(zzp zzpVar) throws RemoteException;

    void i2(Bundle bundle, zzp zzpVar) throws RemoteException;

    void j2(zzaa zzaaVar) throws RemoteException;

    void l1(zzaa zzaaVar, zzp zzpVar) throws RemoteException;

    void m1(long j, String str, String str2, String str3) throws RemoteException;

    void o2(zzas zzasVar, String str, String str2) throws RemoteException;

    List<zzkg> u1(zzp zzpVar, boolean z) throws RemoteException;

    byte[] w2(zzas zzasVar, String str) throws RemoteException;
}

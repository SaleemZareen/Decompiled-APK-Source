package com.google.android.gms.maps.g;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.maps.GoogleMapOptions;

/* JADX INFO: loaded from: classes.dex */
public interface c extends IInterface {
    void a1(com.google.android.gms.dynamic.b bVar, GoogleMapOptions googleMapOptions, Bundle bundle) throws RemoteException;

    void d() throws RemoteException;

    void f() throws RemoteException;

    void h() throws RemoteException;

    void i() throws RemoteException;

    void k() throws RemoteException;

    void l(Bundle bundle) throws RemoteException;

    void m(Bundle bundle) throws RemoteException;

    void onLowMemory() throws RemoteException;

    com.google.android.gms.dynamic.b r1(com.google.android.gms.dynamic.b bVar, com.google.android.gms.dynamic.b bVar2, Bundle bundle) throws RemoteException;

    void t(h hVar) throws RemoteException;

    void w() throws RemoteException;
}

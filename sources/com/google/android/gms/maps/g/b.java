package com.google.android.gms.maps.g;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.maps.model.MarkerOptions;

/* JADX INFO: loaded from: classes.dex */
public interface b extends IInterface {
    void P1(f fVar) throws RemoteException;

    void T0(com.google.android.gms.dynamic.b bVar) throws RemoteException;

    b.d.a.c.d.j.g b2(MarkerOptions markerOptions) throws RemoteException;

    void clear() throws RemoteException;

    void m2(j jVar) throws RemoteException;
}

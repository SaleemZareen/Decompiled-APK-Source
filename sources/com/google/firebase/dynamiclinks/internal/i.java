package com.google.firebase.dynamiclinks.internal;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public interface i extends IInterface {
    void e1(Status status, DynamicLinkData dynamicLinkData) throws RemoteException;

    void j1(Status status, zzo zzoVar) throws RemoteException;
}

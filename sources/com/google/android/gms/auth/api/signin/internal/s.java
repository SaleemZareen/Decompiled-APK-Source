package com.google.android.gms.auth.api.signin.internal;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.6.0 */
/* JADX INFO: loaded from: classes.dex */
public interface s extends IInterface {
    void O(Status status) throws RemoteException;

    void g2(Status status) throws RemoteException;

    void q2(GoogleSignInAccount googleSignInAccount, Status status) throws RemoteException;
}

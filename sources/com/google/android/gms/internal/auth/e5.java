package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public final class e5 extends a implements IInterface {
    e5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.account.data.IGoogleAuthService");
    }

    public final void A2(d5 d5Var, Account account, String str, Bundle bundle) throws RemoteException {
        Parcel parcelD2 = d2();
        h.d(parcelD2, d5Var);
        h.c(parcelD2, account);
        parcelD2.writeString(str);
        h.c(parcelD2, bundle);
        z2(1, parcelD2);
    }
}

package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 extends a implements g2 {
    i0(IBinder iBinder) {
        super(iBinder, "com.google.android.auth.IAuthManagerService");
    }

    @Override // com.google.android.gms.internal.auth.g2
    public final Bundle k0(Account account, String str, Bundle bundle) throws RemoteException {
        Parcel parcelD2 = d2();
        h.c(parcelD2, account);
        parcelD2.writeString(str);
        h.c(parcelD2, bundle);
        Parcel parcelY2 = y2(5, parcelD2);
        Bundle bundle2 = (Bundle) h.a(parcelY2, Bundle.CREATOR);
        parcelY2.recycle();
        return bundle2;
    }
}

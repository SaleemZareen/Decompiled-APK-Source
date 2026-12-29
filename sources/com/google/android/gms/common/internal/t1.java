package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class t1 extends b.d.a.c.d.f.a implements i {
    t1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // com.google.android.gms.common.internal.i
    public final Account zzb() throws RemoteException {
        Parcel parcelD2 = d2(2, A2());
        Account account = (Account) b.d.a.c.d.f.c.a(parcelD2, Account.CREATOR);
        parcelD2.recycle();
        return account;
    }
}

package com.google.firebase.dynamiclinks.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class m extends b.d.a.c.d.g.b implements k {
    m(IBinder iBinder) {
        super(iBinder, "com.google.firebase.dynamiclinks.internal.IDynamicLinksService");
    }

    @Override // com.google.firebase.dynamiclinks.internal.k
    public final void e0(i iVar, String str) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.g.c.b(parcelD2, iVar);
        parcelD2.writeString(str);
        y2(1, parcelD2);
    }
}

package com.google.firebase.dynamiclinks.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends b.d.a.c.d.g.a implements i {
    public l() {
        super("com.google.firebase.dynamiclinks.internal.IDynamicLinksCallbacks");
    }

    @Override // b.d.a.c.d.g.a
    protected final boolean d2(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            e1((Status) b.d.a.c.d.g.c.a(parcel, Status.CREATOR), (DynamicLinkData) b.d.a.c.d.g.c.a(parcel, DynamicLinkData.CREATOR));
            return true;
        }
        if (i != 2) {
            return false;
        }
        j1((Status) b.d.a.c.d.g.c.a(parcel, Status.CREATOR), (zzo) b.d.a.c.d.g.c.a(parcel, zzo.CREATOR));
        throw null;
    }
}

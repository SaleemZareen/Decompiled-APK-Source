package com.google.android.gms.internal.clearcut;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.clearcut.zze;

/* JADX INFO: loaded from: classes.dex */
public final class q5 extends a implements p5 {
    q5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.clearcut.internal.IClearcutLoggerService");
    }

    @Override // com.google.android.gms.internal.clearcut.p5
    public final void E0(n5 n5Var, zze zzeVar) throws RemoteException {
        Parcel parcelD2 = d2();
        x0.b(parcelD2, n5Var);
        x0.c(parcelD2, zzeVar);
        y2(1, parcelD2);
    }
}

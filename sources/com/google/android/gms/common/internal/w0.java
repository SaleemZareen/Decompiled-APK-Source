package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.zzo;
import com.google.android.gms.common.zzq;
import com.google.android.gms.common.zzs;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class w0 extends b.d.a.c.d.f.a implements y0 {
    w0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // com.google.android.gms.common.internal.y0
    public final zzq E(zzo zzoVar) throws RemoteException {
        Parcel parcelA2 = A2();
        b.d.a.c.d.f.c.c(parcelA2, zzoVar);
        Parcel parcelD2 = d2(8, parcelA2);
        zzq zzqVar = (zzq) b.d.a.c.d.f.c.a(parcelD2, zzq.CREATOR);
        parcelD2.recycle();
        return zzqVar;
    }

    @Override // com.google.android.gms.common.internal.y0
    public final zzq O1(zzo zzoVar) throws RemoteException {
        Parcel parcelA2 = A2();
        b.d.a.c.d.f.c.c(parcelA2, zzoVar);
        Parcel parcelD2 = d2(6, parcelA2);
        zzq zzqVar = (zzq) b.d.a.c.d.f.c.a(parcelD2, zzq.CREATOR);
        parcelD2.recycle();
        return zzqVar;
    }

    @Override // com.google.android.gms.common.internal.y0
    public final boolean a() throws RemoteException {
        Parcel parcelD2 = d2(7, A2());
        boolean zE = b.d.a.c.d.f.c.e(parcelD2);
        parcelD2.recycle();
        return zE;
    }

    @Override // com.google.android.gms.common.internal.y0
    public final boolean m0(zzs zzsVar, com.google.android.gms.dynamic.b bVar) throws RemoteException {
        Parcel parcelA2 = A2();
        b.d.a.c.d.f.c.c(parcelA2, zzsVar);
        b.d.a.c.d.f.c.d(parcelA2, bVar);
        Parcel parcelD2 = d2(5, parcelA2);
        boolean zE = b.d.a.c.d.f.c.e(parcelD2);
        parcelD2.recycle();
        return zE;
    }
}

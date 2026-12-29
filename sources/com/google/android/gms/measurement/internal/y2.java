package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class y2 extends com.google.android.gms.internal.measurement.a implements a3 {
    y2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.measurement.internal.a3
    public final List<zzkg> A1(String str, String str2, boolean z, zzp zzpVar) throws RemoteException {
        Parcel parcelD2 = d2();
        parcelD2.writeString(str);
        parcelD2.writeString(str2);
        com.google.android.gms.internal.measurement.p0.b(parcelD2, z);
        com.google.android.gms.internal.measurement.p0.d(parcelD2, zzpVar);
        Parcel parcelZ2 = z2(14, parcelD2);
        ArrayList arrayListCreateTypedArrayList = parcelZ2.createTypedArrayList(zzkg.CREATOR);
        parcelZ2.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.a3
    public final List<zzaa> C(String str, String str2, zzp zzpVar) throws RemoteException {
        Parcel parcelD2 = d2();
        parcelD2.writeString(str);
        parcelD2.writeString(str2);
        com.google.android.gms.internal.measurement.p0.d(parcelD2, zzpVar);
        Parcel parcelZ2 = z2(16, parcelD2);
        ArrayList arrayListCreateTypedArrayList = parcelZ2.createTypedArrayList(zzaa.CREATOR);
        parcelZ2.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.a3
    public final List<zzaa> E1(String str, String str2, String str3) throws RemoteException {
        Parcel parcelD2 = d2();
        parcelD2.writeString(null);
        parcelD2.writeString(str2);
        parcelD2.writeString(str3);
        Parcel parcelZ2 = z2(17, parcelD2);
        ArrayList arrayListCreateTypedArrayList = parcelZ2.createTypedArrayList(zzaa.CREATOR);
        parcelZ2.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.a3
    public final void L(zzp zzpVar) throws RemoteException {
        Parcel parcelD2 = d2();
        com.google.android.gms.internal.measurement.p0.d(parcelD2, zzpVar);
        y2(20, parcelD2);
    }

    @Override // com.google.android.gms.measurement.internal.a3
    public final void R1(zzp zzpVar) throws RemoteException {
        Parcel parcelD2 = d2();
        com.google.android.gms.internal.measurement.p0.d(parcelD2, zzpVar);
        y2(18, parcelD2);
    }

    @Override // com.google.android.gms.measurement.internal.a3
    public final void T(zzp zzpVar) throws RemoteException {
        Parcel parcelD2 = d2();
        com.google.android.gms.internal.measurement.p0.d(parcelD2, zzpVar);
        y2(6, parcelD2);
    }

    @Override // com.google.android.gms.measurement.internal.a3
    public final void Y1(zzas zzasVar, zzp zzpVar) throws RemoteException {
        Parcel parcelD2 = d2();
        com.google.android.gms.internal.measurement.p0.d(parcelD2, zzasVar);
        com.google.android.gms.internal.measurement.p0.d(parcelD2, zzpVar);
        y2(1, parcelD2);
    }

    @Override // com.google.android.gms.measurement.internal.a3
    public final String g0(zzp zzpVar) throws RemoteException {
        Parcel parcelD2 = d2();
        com.google.android.gms.internal.measurement.p0.d(parcelD2, zzpVar);
        Parcel parcelZ2 = z2(11, parcelD2);
        String string = parcelZ2.readString();
        parcelZ2.recycle();
        return string;
    }

    @Override // com.google.android.gms.measurement.internal.a3
    public final void h0(zzkg zzkgVar, zzp zzpVar) throws RemoteException {
        Parcel parcelD2 = d2();
        com.google.android.gms.internal.measurement.p0.d(parcelD2, zzkgVar);
        com.google.android.gms.internal.measurement.p0.d(parcelD2, zzpVar);
        y2(2, parcelD2);
    }

    @Override // com.google.android.gms.measurement.internal.a3
    public final List<zzkg> h2(String str, String str2, String str3, boolean z) throws RemoteException {
        Parcel parcelD2 = d2();
        parcelD2.writeString(null);
        parcelD2.writeString(str2);
        parcelD2.writeString(str3);
        com.google.android.gms.internal.measurement.p0.b(parcelD2, z);
        Parcel parcelZ2 = z2(15, parcelD2);
        ArrayList arrayListCreateTypedArrayList = parcelZ2.createTypedArrayList(zzkg.CREATOR);
        parcelZ2.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.a3
    public final void i1(zzp zzpVar) throws RemoteException {
        Parcel parcelD2 = d2();
        com.google.android.gms.internal.measurement.p0.d(parcelD2, zzpVar);
        y2(4, parcelD2);
    }

    @Override // com.google.android.gms.measurement.internal.a3
    public final void i2(Bundle bundle, zzp zzpVar) throws RemoteException {
        Parcel parcelD2 = d2();
        com.google.android.gms.internal.measurement.p0.d(parcelD2, bundle);
        com.google.android.gms.internal.measurement.p0.d(parcelD2, zzpVar);
        y2(19, parcelD2);
    }

    @Override // com.google.android.gms.measurement.internal.a3
    public final void l1(zzaa zzaaVar, zzp zzpVar) throws RemoteException {
        Parcel parcelD2 = d2();
        com.google.android.gms.internal.measurement.p0.d(parcelD2, zzaaVar);
        com.google.android.gms.internal.measurement.p0.d(parcelD2, zzpVar);
        y2(12, parcelD2);
    }

    @Override // com.google.android.gms.measurement.internal.a3
    public final void m1(long j, String str, String str2, String str3) throws RemoteException {
        Parcel parcelD2 = d2();
        parcelD2.writeLong(j);
        parcelD2.writeString(str);
        parcelD2.writeString(str2);
        parcelD2.writeString(str3);
        y2(10, parcelD2);
    }

    @Override // com.google.android.gms.measurement.internal.a3
    public final byte[] w2(zzas zzasVar, String str) throws RemoteException {
        Parcel parcelD2 = d2();
        com.google.android.gms.internal.measurement.p0.d(parcelD2, zzasVar);
        parcelD2.writeString(str);
        Parcel parcelZ2 = z2(9, parcelD2);
        byte[] bArrCreateByteArray = parcelZ2.createByteArray();
        parcelZ2.recycle();
        return bArrCreateByteArray;
    }
}

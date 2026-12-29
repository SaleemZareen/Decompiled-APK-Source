package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class nb extends a implements lc {
    nb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void beginAdUnitExposure(String str, long j) throws RemoteException {
        Parcel parcelD2 = d2();
        parcelD2.writeString(str);
        parcelD2.writeLong(j);
        y2(23, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelD2 = d2();
        parcelD2.writeString(str);
        parcelD2.writeString(str2);
        p0.d(parcelD2, bundle);
        y2(9, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void endAdUnitExposure(String str, long j) throws RemoteException {
        Parcel parcelD2 = d2();
        parcelD2.writeString(str);
        parcelD2.writeLong(j);
        y2(24, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void generateEventId(oc ocVar) throws RemoteException {
        Parcel parcelD2 = d2();
        p0.e(parcelD2, ocVar);
        y2(22, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void getCachedAppInstanceId(oc ocVar) throws RemoteException {
        Parcel parcelD2 = d2();
        p0.e(parcelD2, ocVar);
        y2(19, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void getConditionalUserProperties(String str, String str2, oc ocVar) throws RemoteException {
        Parcel parcelD2 = d2();
        parcelD2.writeString(str);
        parcelD2.writeString(str2);
        p0.e(parcelD2, ocVar);
        y2(10, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void getCurrentScreenClass(oc ocVar) throws RemoteException {
        Parcel parcelD2 = d2();
        p0.e(parcelD2, ocVar);
        y2(17, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void getCurrentScreenName(oc ocVar) throws RemoteException {
        Parcel parcelD2 = d2();
        p0.e(parcelD2, ocVar);
        y2(16, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void getGmpAppId(oc ocVar) throws RemoteException {
        Parcel parcelD2 = d2();
        p0.e(parcelD2, ocVar);
        y2(21, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void getMaxUserProperties(String str, oc ocVar) throws RemoteException {
        Parcel parcelD2 = d2();
        parcelD2.writeString(str);
        p0.e(parcelD2, ocVar);
        y2(6, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void getUserProperties(String str, String str2, boolean z, oc ocVar) throws RemoteException {
        Parcel parcelD2 = d2();
        parcelD2.writeString(str);
        parcelD2.writeString(str2);
        p0.b(parcelD2, z);
        p0.e(parcelD2, ocVar);
        y2(5, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void initialize(com.google.android.gms.dynamic.b bVar, zzy zzyVar, long j) throws RemoteException {
        Parcel parcelD2 = d2();
        p0.e(parcelD2, bVar);
        p0.d(parcelD2, zzyVar);
        parcelD2.writeLong(j);
        y2(1, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        Parcel parcelD2 = d2();
        parcelD2.writeString(str);
        parcelD2.writeString(str2);
        p0.d(parcelD2, bundle);
        p0.b(parcelD2, z);
        p0.b(parcelD2, z2);
        parcelD2.writeLong(j);
        y2(2, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void logHealthData(int i, String str, com.google.android.gms.dynamic.b bVar, com.google.android.gms.dynamic.b bVar2, com.google.android.gms.dynamic.b bVar3) throws RemoteException {
        Parcel parcelD2 = d2();
        parcelD2.writeInt(5);
        parcelD2.writeString(str);
        p0.e(parcelD2, bVar);
        p0.e(parcelD2, bVar2);
        p0.e(parcelD2, bVar3);
        y2(33, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void onActivityCreated(com.google.android.gms.dynamic.b bVar, Bundle bundle, long j) throws RemoteException {
        Parcel parcelD2 = d2();
        p0.e(parcelD2, bVar);
        p0.d(parcelD2, bundle);
        parcelD2.writeLong(j);
        y2(27, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void onActivityDestroyed(com.google.android.gms.dynamic.b bVar, long j) throws RemoteException {
        Parcel parcelD2 = d2();
        p0.e(parcelD2, bVar);
        parcelD2.writeLong(j);
        y2(28, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void onActivityPaused(com.google.android.gms.dynamic.b bVar, long j) throws RemoteException {
        Parcel parcelD2 = d2();
        p0.e(parcelD2, bVar);
        parcelD2.writeLong(j);
        y2(29, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void onActivityResumed(com.google.android.gms.dynamic.b bVar, long j) throws RemoteException {
        Parcel parcelD2 = d2();
        p0.e(parcelD2, bVar);
        parcelD2.writeLong(j);
        y2(30, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void onActivitySaveInstanceState(com.google.android.gms.dynamic.b bVar, oc ocVar, long j) throws RemoteException {
        Parcel parcelD2 = d2();
        p0.e(parcelD2, bVar);
        p0.e(parcelD2, ocVar);
        parcelD2.writeLong(j);
        y2(31, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void onActivityStarted(com.google.android.gms.dynamic.b bVar, long j) throws RemoteException {
        Parcel parcelD2 = d2();
        p0.e(parcelD2, bVar);
        parcelD2.writeLong(j);
        y2(25, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void onActivityStopped(com.google.android.gms.dynamic.b bVar, long j) throws RemoteException {
        Parcel parcelD2 = d2();
        p0.e(parcelD2, bVar);
        parcelD2.writeLong(j);
        y2(26, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void registerOnMeasurementEventListener(rc rcVar) throws RemoteException {
        Parcel parcelD2 = d2();
        p0.e(parcelD2, rcVar);
        y2(35, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        Parcel parcelD2 = d2();
        p0.d(parcelD2, bundle);
        parcelD2.writeLong(j);
        y2(8, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void setCurrentScreen(com.google.android.gms.dynamic.b bVar, String str, String str2, long j) throws RemoteException {
        Parcel parcelD2 = d2();
        p0.e(parcelD2, bVar);
        parcelD2.writeString(str);
        parcelD2.writeString(str2);
        parcelD2.writeLong(j);
        y2(15, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void setDataCollectionEnabled(boolean z) throws RemoteException {
        Parcel parcelD2 = d2();
        p0.b(parcelD2, z);
        y2(39, parcelD2);
    }

    @Override // com.google.android.gms.internal.measurement.lc
    public final void setUserProperty(String str, String str2, com.google.android.gms.dynamic.b bVar, boolean z, long j) throws RemoteException {
        Parcel parcelD2 = d2();
        parcelD2.writeString(str);
        parcelD2.writeString(str2);
        p0.e(parcelD2, bVar);
        p0.b(parcelD2, z);
        parcelD2.writeLong(j);
        y2(4, parcelD2);
    }
}

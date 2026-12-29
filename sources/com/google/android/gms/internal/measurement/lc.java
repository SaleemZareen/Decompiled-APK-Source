package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public interface lc extends IInterface {
    void beginAdUnitExposure(String str, long j) throws RemoteException;

    void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException;

    void clearMeasurementEnabled(long j) throws RemoteException;

    void endAdUnitExposure(String str, long j) throws RemoteException;

    void generateEventId(oc ocVar) throws RemoteException;

    void getAppInstanceId(oc ocVar) throws RemoteException;

    void getCachedAppInstanceId(oc ocVar) throws RemoteException;

    void getConditionalUserProperties(String str, String str2, oc ocVar) throws RemoteException;

    void getCurrentScreenClass(oc ocVar) throws RemoteException;

    void getCurrentScreenName(oc ocVar) throws RemoteException;

    void getGmpAppId(oc ocVar) throws RemoteException;

    void getMaxUserProperties(String str, oc ocVar) throws RemoteException;

    void getTestFlag(oc ocVar, int i) throws RemoteException;

    void getUserProperties(String str, String str2, boolean z, oc ocVar) throws RemoteException;

    void initForTests(Map map) throws RemoteException;

    void initialize(com.google.android.gms.dynamic.b bVar, zzy zzyVar, long j) throws RemoteException;

    void isDataCollectionEnabled(oc ocVar) throws RemoteException;

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException;

    void logEventAndBundle(String str, String str2, Bundle bundle, oc ocVar, long j) throws RemoteException;

    void logHealthData(int i, String str, com.google.android.gms.dynamic.b bVar, com.google.android.gms.dynamic.b bVar2, com.google.android.gms.dynamic.b bVar3) throws RemoteException;

    void onActivityCreated(com.google.android.gms.dynamic.b bVar, Bundle bundle, long j) throws RemoteException;

    void onActivityDestroyed(com.google.android.gms.dynamic.b bVar, long j) throws RemoteException;

    void onActivityPaused(com.google.android.gms.dynamic.b bVar, long j) throws RemoteException;

    void onActivityResumed(com.google.android.gms.dynamic.b bVar, long j) throws RemoteException;

    void onActivitySaveInstanceState(com.google.android.gms.dynamic.b bVar, oc ocVar, long j) throws RemoteException;

    void onActivityStarted(com.google.android.gms.dynamic.b bVar, long j) throws RemoteException;

    void onActivityStopped(com.google.android.gms.dynamic.b bVar, long j) throws RemoteException;

    void performAction(Bundle bundle, oc ocVar, long j) throws RemoteException;

    void registerOnMeasurementEventListener(rc rcVar) throws RemoteException;

    void resetAnalyticsData(long j) throws RemoteException;

    void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException;

    void setConsent(Bundle bundle, long j) throws RemoteException;

    void setConsentThirdParty(Bundle bundle, long j) throws RemoteException;

    void setCurrentScreen(com.google.android.gms.dynamic.b bVar, String str, String str2, long j) throws RemoteException;

    void setDataCollectionEnabled(boolean z) throws RemoteException;

    void setDefaultEventParameters(Bundle bundle) throws RemoteException;

    void setEventInterceptor(rc rcVar) throws RemoteException;

    void setInstanceIdProvider(tc tcVar) throws RemoteException;

    void setMeasurementEnabled(boolean z, long j) throws RemoteException;

    void setMinimumSessionDuration(long j) throws RemoteException;

    void setSessionTimeoutDuration(long j) throws RemoteException;

    void setUserId(String str, long j) throws RemoteException;

    void setUserProperty(String str, String str2, com.google.android.gms.dynamic.b bVar, boolean z, long j) throws RemoteException;

    void unregisterOnMeasurementEventListener(rc rcVar) throws RemoteException;
}

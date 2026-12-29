package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kc extends s implements lc {
    public kc() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static lc asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof lc ? (lc) iInterfaceQueryLocalInterface : new nb(iBinder);
    }

    @Override // com.google.android.gms.internal.measurement.s
    protected final boolean d2(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        oc mcVar;
        oc mcVar2 = null;
        oc mcVar3 = null;
        oc mcVar4 = null;
        rc pcVar = null;
        rc pcVar2 = null;
        rc pcVar3 = null;
        oc mcVar5 = null;
        oc mcVar6 = null;
        oc mcVar7 = null;
        oc mcVar8 = null;
        oc mcVar9 = null;
        oc mcVar10 = null;
        tc scVar = null;
        oc mcVar11 = null;
        oc mcVar12 = null;
        oc mcVar13 = null;
        oc mcVar14 = null;
        switch (i) {
            case 1:
                initialize(com.google.android.gms.dynamic.b.a.y2(parcel.readStrongBinder()), (zzy) p0.c(parcel, zzy.CREATOR), parcel.readLong());
                break;
            case 2:
                logEvent(parcel.readString(), parcel.readString(), (Bundle) p0.c(parcel, Bundle.CREATOR), p0.a(parcel), p0.a(parcel), parcel.readLong());
                break;
            case 3:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) p0.c(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    mcVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mcVar = iInterfaceQueryLocalInterface instanceof oc ? (oc) iInterfaceQueryLocalInterface : new mc(strongBinder);
                }
                logEventAndBundle(string, string2, bundle, mcVar, parcel.readLong());
                break;
            case 4:
                setUserProperty(parcel.readString(), parcel.readString(), com.google.android.gms.dynamic.b.a.y2(parcel.readStrongBinder()), p0.a(parcel), parcel.readLong());
                break;
            case 5:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                boolean zA = p0.a(parcel);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mcVar2 = iInterfaceQueryLocalInterface2 instanceof oc ? (oc) iInterfaceQueryLocalInterface2 : new mc(strongBinder2);
                }
                getUserProperties(string3, string4, zA, mcVar2);
                break;
            case 6:
                String string5 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mcVar14 = iInterfaceQueryLocalInterface3 instanceof oc ? (oc) iInterfaceQueryLocalInterface3 : new mc(strongBinder3);
                }
                getMaxUserProperties(string5, mcVar14);
                break;
            case 7:
                setUserId(parcel.readString(), parcel.readLong());
                break;
            case 8:
                setConditionalUserProperty((Bundle) p0.c(parcel, Bundle.CREATOR), parcel.readLong());
                break;
            case 9:
                clearConditionalUserProperty(parcel.readString(), parcel.readString(), (Bundle) p0.c(parcel, Bundle.CREATOR));
                break;
            case 10:
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mcVar13 = iInterfaceQueryLocalInterface4 instanceof oc ? (oc) iInterfaceQueryLocalInterface4 : new mc(strongBinder4);
                }
                getConditionalUserProperties(string6, string7, mcVar13);
                break;
            case 11:
                setMeasurementEnabled(p0.a(parcel), parcel.readLong());
                break;
            case 12:
                resetAnalyticsData(parcel.readLong());
                break;
            case 13:
                setMinimumSessionDuration(parcel.readLong());
                break;
            case 14:
                setSessionTimeoutDuration(parcel.readLong());
                break;
            case 15:
                setCurrentScreen(com.google.android.gms.dynamic.b.a.y2(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readLong());
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mcVar12 = iInterfaceQueryLocalInterface5 instanceof oc ? (oc) iInterfaceQueryLocalInterface5 : new mc(strongBinder5);
                }
                getCurrentScreenName(mcVar12);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mcVar11 = iInterfaceQueryLocalInterface6 instanceof oc ? (oc) iInterfaceQueryLocalInterface6 : new mc(strongBinder6);
                }
                getCurrentScreenClass(mcVar11);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    scVar = iInterfaceQueryLocalInterface7 instanceof tc ? (tc) iInterfaceQueryLocalInterface7 : new sc(strongBinder7);
                }
                setInstanceIdProvider(scVar);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mcVar10 = iInterfaceQueryLocalInterface8 instanceof oc ? (oc) iInterfaceQueryLocalInterface8 : new mc(strongBinder8);
                }
                getCachedAppInstanceId(mcVar10);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mcVar9 = iInterfaceQueryLocalInterface9 instanceof oc ? (oc) iInterfaceQueryLocalInterface9 : new mc(strongBinder9);
                }
                getAppInstanceId(mcVar9);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mcVar8 = iInterfaceQueryLocalInterface10 instanceof oc ? (oc) iInterfaceQueryLocalInterface10 : new mc(strongBinder10);
                }
                getGmpAppId(mcVar8);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mcVar7 = iInterfaceQueryLocalInterface11 instanceof oc ? (oc) iInterfaceQueryLocalInterface11 : new mc(strongBinder11);
                }
                generateEventId(mcVar7);
                break;
            case 23:
                beginAdUnitExposure(parcel.readString(), parcel.readLong());
                break;
            case 24:
                endAdUnitExposure(parcel.readString(), parcel.readLong());
                break;
            case 25:
                onActivityStarted(com.google.android.gms.dynamic.b.a.y2(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 26:
                onActivityStopped(com.google.android.gms.dynamic.b.a.y2(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 27:
                onActivityCreated(com.google.android.gms.dynamic.b.a.y2(parcel.readStrongBinder()), (Bundle) p0.c(parcel, Bundle.CREATOR), parcel.readLong());
                break;
            case 28:
                onActivityDestroyed(com.google.android.gms.dynamic.b.a.y2(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 29:
                onActivityPaused(com.google.android.gms.dynamic.b.a.y2(parcel.readStrongBinder()), parcel.readLong());
                break;
            case R.styleable.AppCompatTheme_actionOverflowButtonStyle /* 30 */:
                onActivityResumed(com.google.android.gms.dynamic.b.a.y2(parcel.readStrongBinder()), parcel.readLong());
                break;
            case R.styleable.AppCompatTheme_actionOverflowMenuStyle /* 31 */:
                com.google.android.gms.dynamic.b bVarY2 = com.google.android.gms.dynamic.b.a.y2(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mcVar6 = iInterfaceQueryLocalInterface12 instanceof oc ? (oc) iInterfaceQueryLocalInterface12 : new mc(strongBinder12);
                }
                onActivitySaveInstanceState(bVarY2, mcVar6, parcel.readLong());
                break;
            case R.styleable.AppCompatTheme_activityChooserViewStyle /* 32 */:
                Bundle bundle2 = (Bundle) p0.c(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mcVar5 = iInterfaceQueryLocalInterface13 instanceof oc ? (oc) iInterfaceQueryLocalInterface13 : new mc(strongBinder13);
                }
                performAction(bundle2, mcVar5, parcel.readLong());
                break;
            case R.styleable.AppCompatTheme_alertDialogButtonGroupStyle /* 33 */:
                logHealthData(parcel.readInt(), parcel.readString(), com.google.android.gms.dynamic.b.a.y2(parcel.readStrongBinder()), com.google.android.gms.dynamic.b.a.y2(parcel.readStrongBinder()), com.google.android.gms.dynamic.b.a.y2(parcel.readStrongBinder()));
                break;
            case R.styleable.AppCompatTheme_alertDialogCenterButtons /* 34 */:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    pcVar3 = iInterfaceQueryLocalInterface14 instanceof rc ? (rc) iInterfaceQueryLocalInterface14 : new pc(strongBinder14);
                }
                setEventInterceptor(pcVar3);
                break;
            case R.styleable.AppCompatTheme_alertDialogStyle /* 35 */:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    pcVar2 = iInterfaceQueryLocalInterface15 instanceof rc ? (rc) iInterfaceQueryLocalInterface15 : new pc(strongBinder15);
                }
                registerOnMeasurementEventListener(pcVar2);
                break;
            case R.styleable.AppCompatTheme_alertDialogTheme /* 36 */:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    pcVar = iInterfaceQueryLocalInterface16 instanceof rc ? (rc) iInterfaceQueryLocalInterface16 : new pc(strongBinder16);
                }
                unregisterOnMeasurementEventListener(pcVar);
                break;
            case R.styleable.AppCompatTheme_autoCompleteTextViewStyle /* 37 */:
                initForTests(p0.f(parcel));
                break;
            case R.styleable.AppCompatTheme_borderlessButtonStyle /* 38 */:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mcVar4 = iInterfaceQueryLocalInterface17 instanceof oc ? (oc) iInterfaceQueryLocalInterface17 : new mc(strongBinder17);
                }
                getTestFlag(mcVar4, parcel.readInt());
                break;
            case R.styleable.AppCompatTheme_buttonBarButtonStyle /* 39 */:
                setDataCollectionEnabled(p0.a(parcel));
                break;
            case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 40 */:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mcVar3 = iInterfaceQueryLocalInterface18 instanceof oc ? (oc) iInterfaceQueryLocalInterface18 : new mc(strongBinder18);
                }
                isDataCollectionEnabled(mcVar3);
                break;
            case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 41 */:
            default:
                return false;
            case R.styleable.AppCompatTheme_buttonBarPositiveButtonStyle /* 42 */:
                setDefaultEventParameters((Bundle) p0.c(parcel, Bundle.CREATOR));
                break;
            case R.styleable.AppCompatTheme_buttonBarStyle /* 43 */:
                clearMeasurementEnabled(parcel.readLong());
                break;
            case R.styleable.AppCompatTheme_buttonStyle /* 44 */:
                setConsent((Bundle) p0.c(parcel, Bundle.CREATOR), parcel.readLong());
                break;
            case R.styleable.AppCompatTheme_buttonStyleSmall /* 45 */:
                setConsentThirdParty((Bundle) p0.c(parcel, Bundle.CREATOR), parcel.readLong());
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}

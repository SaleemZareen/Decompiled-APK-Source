package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z2 extends com.google.android.gms.internal.measurement.s implements a3 {
    public z2() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.s
    protected final boolean d2(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                Y1((zzas) com.google.android.gms.internal.measurement.p0.c(parcel, zzas.CREATOR), (zzp) com.google.android.gms.internal.measurement.p0.c(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                return true;
            case 2:
                h0((zzkg) com.google.android.gms.internal.measurement.p0.c(parcel, zzkg.CREATOR), (zzp) com.google.android.gms.internal.measurement.p0.c(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            default:
                return false;
            case 4:
                i1((zzp) com.google.android.gms.internal.measurement.p0.c(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                return true;
            case 5:
                o2((zzas) com.google.android.gms.internal.measurement.p0.c(parcel, zzas.CREATOR), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 6:
                T((zzp) com.google.android.gms.internal.measurement.p0.c(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                return true;
            case 7:
                List<zzkg> listU1 = u1((zzp) com.google.android.gms.internal.measurement.p0.c(parcel, zzp.CREATOR), com.google.android.gms.internal.measurement.p0.a(parcel));
                parcel2.writeNoException();
                parcel2.writeTypedList(listU1);
                return true;
            case 9:
                byte[] bArrW2 = w2((zzas) com.google.android.gms.internal.measurement.p0.c(parcel, zzas.CREATOR), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrW2);
                return true;
            case 10:
                m1(parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 11:
                String strG0 = g0((zzp) com.google.android.gms.internal.measurement.p0.c(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                parcel2.writeString(strG0);
                return true;
            case 12:
                l1((zzaa) com.google.android.gms.internal.measurement.p0.c(parcel, zzaa.CREATOR), (zzp) com.google.android.gms.internal.measurement.p0.c(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                return true;
            case 13:
                j2((zzaa) com.google.android.gms.internal.measurement.p0.c(parcel, zzaa.CREATOR));
                parcel2.writeNoException();
                return true;
            case 14:
                List<zzkg> listA1 = A1(parcel.readString(), parcel.readString(), com.google.android.gms.internal.measurement.p0.a(parcel), (zzp) com.google.android.gms.internal.measurement.p0.c(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(listA1);
                return true;
            case 15:
                List<zzkg> listH2 = h2(parcel.readString(), parcel.readString(), parcel.readString(), com.google.android.gms.internal.measurement.p0.a(parcel));
                parcel2.writeNoException();
                parcel2.writeTypedList(listH2);
                return true;
            case 16:
                List<zzaa> listC = C(parcel.readString(), parcel.readString(), (zzp) com.google.android.gms.internal.measurement.p0.c(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(listC);
                return true;
            case 17:
                List<zzaa> listE1 = E1(parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeTypedList(listE1);
                return true;
            case 18:
                R1((zzp) com.google.android.gms.internal.measurement.p0.c(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                return true;
            case 19:
                i2((Bundle) com.google.android.gms.internal.measurement.p0.c(parcel, Bundle.CREATOR), (zzp) com.google.android.gms.internal.measurement.p0.c(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                return true;
            case 20:
                L((zzp) com.google.android.gms.internal.measurement.p0.c(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                return true;
        }
    }
}

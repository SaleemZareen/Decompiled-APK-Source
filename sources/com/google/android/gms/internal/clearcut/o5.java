package com.google.android.gms.internal.clearcut;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.clearcut.zzc;
import com.google.android.gms.clearcut.zze;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes.dex */
public abstract class o5 extends y implements n5 {
    public o5() {
        super("com.google.android.gms.clearcut.internal.IClearcutLoggerCallbacks");
    }

    @Override // com.google.android.gms.internal.clearcut.y
    protected final boolean d2(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                q((Status) x0.a(parcel, Status.CREATOR));
                return true;
            case 2:
                j((Status) x0.a(parcel, Status.CREATOR));
                throw null;
            case 3:
                V((Status) x0.a(parcel, Status.CREATOR), parcel.readLong());
                throw null;
            case 4:
                T1((Status) x0.a(parcel, Status.CREATOR));
                throw null;
            case 5:
                a2((Status) x0.a(parcel, Status.CREATOR), parcel.readLong());
                throw null;
            case 6:
                M((Status) x0.a(parcel, Status.CREATOR), (zze[]) parcel.createTypedArray(zze.CREATOR));
                throw null;
            case 7:
                n0((DataHolder) x0.a(parcel, DataHolder.CREATOR));
                throw null;
            case 8:
                W((Status) x0.a(parcel, Status.CREATOR), (zzc) x0.a(parcel, zzc.CREATOR));
                throw null;
            case 9:
                V1((Status) x0.a(parcel, Status.CREATOR), (zzc) x0.a(parcel, zzc.CREATOR));
                throw null;
            default:
                return false;
        }
    }
}

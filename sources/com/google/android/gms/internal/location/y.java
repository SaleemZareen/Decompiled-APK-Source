package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class y implements Parcelable.Creator<zzl> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzl createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        zzj zzjVar = null;
        IBinder iBinderU = null;
        IBinder iBinderU2 = null;
        int iV = 1;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                iV = SafeParcelReader.v(parcel, iT);
            } else if (iL == 2) {
                zzjVar = (zzj) SafeParcelReader.e(parcel, iT, zzj.CREATOR);
            } else if (iL == 3) {
                iBinderU = SafeParcelReader.u(parcel, iT);
            } else if (iL != 4) {
                SafeParcelReader.A(parcel, iT);
            } else {
                iBinderU2 = SafeParcelReader.u(parcel, iT);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzl(iV, zzjVar, iBinderU, iBinderU2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzl[] newArray(int i) {
        return new zzl[i];
    }
}

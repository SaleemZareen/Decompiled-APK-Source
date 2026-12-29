package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class u implements Parcelable.Creator<LocationAvailability> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationAvailability createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        long jX = 0;
        zzbo[] zzboVarArr = null;
        int iV = com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
        int iV2 = 1;
        int iV3 = 1;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                iV2 = SafeParcelReader.v(parcel, iT);
            } else if (iL == 2) {
                iV3 = SafeParcelReader.v(parcel, iT);
            } else if (iL == 3) {
                jX = SafeParcelReader.x(parcel, iT);
            } else if (iL == 4) {
                iV = SafeParcelReader.v(parcel, iT);
            } else if (iL != 5) {
                SafeParcelReader.A(parcel, iT);
            } else {
                zzboVarArr = (zzbo[]) SafeParcelReader.i(parcel, iT, zzbo.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new LocationAvailability(iV, iV2, iV3, jX, zzboVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationAvailability[] newArray(int i) {
        return new LocationAvailability[i];
    }
}

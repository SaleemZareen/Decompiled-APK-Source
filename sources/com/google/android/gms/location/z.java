package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class z implements Parcelable.Creator<zzs> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzs createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        long jX = 50;
        long jX2 = Long.MAX_VALUE;
        boolean zM = true;
        float fR = 0.0f;
        int iV = Integer.MAX_VALUE;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                zM = SafeParcelReader.m(parcel, iT);
            } else if (iL == 2) {
                jX = SafeParcelReader.x(parcel, iT);
            } else if (iL == 3) {
                fR = SafeParcelReader.r(parcel, iT);
            } else if (iL == 4) {
                jX2 = SafeParcelReader.x(parcel, iT);
            } else if (iL != 5) {
                SafeParcelReader.A(parcel, iT);
            } else {
                iV = SafeParcelReader.v(parcel, iT);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzs(zM, jX, fR, jX2, iV);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzs[] newArray(int i) {
        return new zzs[i];
    }
}

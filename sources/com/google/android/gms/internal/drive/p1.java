package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.query.internal.FilterHolder;

/* JADX INFO: loaded from: classes.dex */
public final class p1 implements Parcelable.Creator<zzgm> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzgm createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        String strF = null;
        String[] strArrG = null;
        DriveId driveId = null;
        FilterHolder filterHolder = null;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 2) {
                strF = SafeParcelReader.f(parcel, iT);
            } else if (iL == 3) {
                strArrG = SafeParcelReader.g(parcel, iT);
            } else if (iL == 4) {
                driveId = (DriveId) SafeParcelReader.e(parcel, iT, DriveId.CREATOR);
            } else if (iL != 5) {
                SafeParcelReader.A(parcel, iT);
            } else {
                filterHolder = (FilterHolder) SafeParcelReader.e(parcel, iT, FilterHolder.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzgm(strF, strArrG, driveId, filterHolder);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzgm[] newArray(int i) {
        return new zzgm[i];
    }
}

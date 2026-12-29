package com.google.android.gms.drive;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class zzc implements Parcelable.Creator<Contents> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Contents createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        ParcelFileDescriptor parcelFileDescriptor = null;
        DriveId driveId = null;
        String strF = null;
        int iV = 0;
        int iV2 = 0;
        boolean zM = false;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 2) {
                parcelFileDescriptor = (ParcelFileDescriptor) SafeParcelReader.e(parcel, iT, ParcelFileDescriptor.CREATOR);
            } else if (iL == 3) {
                iV = SafeParcelReader.v(parcel, iT);
            } else if (iL == 4) {
                iV2 = SafeParcelReader.v(parcel, iT);
            } else if (iL == 5) {
                driveId = (DriveId) SafeParcelReader.e(parcel, iT, DriveId.CREATOR);
            } else if (iL == 7) {
                zM = SafeParcelReader.m(parcel, iT);
            } else if (iL != 8) {
                SafeParcelReader.A(parcel, iT);
            } else {
                strF = SafeParcelReader.f(parcel, iT);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new Contents(parcelFileDescriptor, iV, iV2, driveId, zM, strF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Contents[] newArray(int i) {
        return new Contents[i];
    }
}

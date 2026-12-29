package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.drive.Contents;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* JADX INFO: loaded from: classes.dex */
public final class g7 implements Parcelable.Creator<zzw> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzw createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        Integer numW = null;
        DriveId driveId = null;
        MetadataBundle metadataBundle = null;
        Contents contents = null;
        String strF = null;
        boolean zM = false;
        int iV = 0;
        int iV2 = 0;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 2:
                    driveId = (DriveId) SafeParcelReader.e(parcel, iT, DriveId.CREATOR);
                    break;
                case 3:
                    metadataBundle = (MetadataBundle) SafeParcelReader.e(parcel, iT, MetadataBundle.CREATOR);
                    break;
                case 4:
                    contents = (Contents) SafeParcelReader.e(parcel, iT, Contents.CREATOR);
                    break;
                case 5:
                    numW = SafeParcelReader.w(parcel, iT);
                    break;
                case 6:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 7:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 8:
                    iV = SafeParcelReader.v(parcel, iT);
                    break;
                case 9:
                    iV2 = SafeParcelReader.v(parcel, iT);
                    break;
                default:
                    SafeParcelReader.A(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzw(driveId, metadataBundle, contents, numW.intValue(), zM, strF, iV, iV2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzw[] newArray(int i) {
        return new zzw[i];
    }
}

package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.zza;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class z0 implements Parcelable.Creator<zzff> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzff createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        DataHolder dataHolder = null;
        ArrayList arrayListJ = null;
        zza zzaVar = null;
        boolean zM = false;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 2) {
                dataHolder = (DataHolder) SafeParcelReader.e(parcel, iT, DataHolder.CREATOR);
            } else if (iL == 3) {
                arrayListJ = SafeParcelReader.j(parcel, iT, DriveId.CREATOR);
            } else if (iL == 4) {
                zzaVar = (zza) SafeParcelReader.e(parcel, iT, zza.CREATOR);
            } else if (iL != 5) {
                SafeParcelReader.A(parcel, iT);
            } else {
                zM = SafeParcelReader.m(parcel, iT);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzff(dataHolder, arrayListJ, zzaVar, zM);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzff[] newArray(int i) {
        return new zzff[i];
    }
}

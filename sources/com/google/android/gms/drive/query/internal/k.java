package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Parcelable.Creator<zzr> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzr createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        zzx zzxVar = null;
        ArrayList arrayListJ = null;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                zzxVar = (zzx) SafeParcelReader.e(parcel, iT, zzx.CREATOR);
            } else if (iL != 2) {
                SafeParcelReader.A(parcel, iT);
            } else {
                arrayListJ = SafeParcelReader.j(parcel, iT, FilterHolder.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzr(zzxVar, (List<FilterHolder>) arrayListJ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzr[] newArray(int i) {
        return new zzr[i];
    }
}

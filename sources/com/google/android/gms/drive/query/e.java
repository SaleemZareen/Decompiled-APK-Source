package com.google.android.gms.drive.query;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.drive.query.internal.zzf;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Parcelable.Creator<SortOrder> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ SortOrder createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        ArrayList arrayListJ = null;
        boolean zM = false;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                arrayListJ = SafeParcelReader.j(parcel, iT, zzf.CREATOR);
            } else if (iL != 2) {
                SafeParcelReader.A(parcel, iT);
            } else {
                zM = SafeParcelReader.m(parcel, iT);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new SortOrder(arrayListJ, zM);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ SortOrder[] newArray(int i) {
        return new SortOrder[i];
    }
}

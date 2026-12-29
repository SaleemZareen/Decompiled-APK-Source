package com.google.android.gms.drive.query;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.drive.DriveSpace;
import com.google.android.gms.drive.query.internal.zzr;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Parcelable.Creator<Query> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Query createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        zzr zzrVar = null;
        String strF = null;
        SortOrder sortOrder = null;
        ArrayList<String> arrayListH = null;
        ArrayList arrayListJ = null;
        boolean zM = false;
        boolean zM2 = false;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    zzrVar = (zzr) SafeParcelReader.e(parcel, iT, zzr.CREATOR);
                    break;
                case 2:
                default:
                    SafeParcelReader.A(parcel, iT);
                    break;
                case 3:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 4:
                    sortOrder = (SortOrder) SafeParcelReader.e(parcel, iT, SortOrder.CREATOR);
                    break;
                case 5:
                    arrayListH = SafeParcelReader.h(parcel, iT);
                    break;
                case 6:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 7:
                    arrayListJ = SafeParcelReader.j(parcel, iT, DriveSpace.CREATOR);
                    break;
                case 8:
                    zM2 = SafeParcelReader.m(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new Query(zzrVar, strF, sortOrder, arrayListH, zM, arrayListJ, zM2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Query[] newArray(int i) {
        return new Query[i];
    }
}

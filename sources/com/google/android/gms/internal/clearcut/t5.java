package com.google.android.gms.internal.clearcut;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class t5 implements Parcelable.Creator<zzr> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzr createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        String strF = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        int iV = 0;
        int iV2 = 0;
        boolean zM = true;
        boolean zM2 = false;
        int iV3 = 0;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 2:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 3:
                    iV = SafeParcelReader.v(parcel, iT);
                    break;
                case 4:
                    iV2 = SafeParcelReader.v(parcel, iT);
                    break;
                case 5:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 6:
                    strF3 = SafeParcelReader.f(parcel, iT);
                    break;
                case 7:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 8:
                    strF4 = SafeParcelReader.f(parcel, iT);
                    break;
                case 9:
                    zM2 = SafeParcelReader.m(parcel, iT);
                    break;
                case 10:
                    iV3 = SafeParcelReader.v(parcel, iT);
                    break;
                default:
                    SafeParcelReader.A(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzr(strF, iV, iV2, strF2, strF3, zM, strF4, zM2, iV3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzr[] newArray(int i) {
        return new zzr[i];
    }
}

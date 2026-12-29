package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.firebase.auth.PhoneMultiFactorInfo;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class qd implements Parcelable.Creator<zznc> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zznc createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        PhoneMultiFactorInfo phoneMultiFactorInfo = null;
        String strF = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        long jX = 0;
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    phoneMultiFactorInfo = (PhoneMultiFactorInfo) SafeParcelReader.e(parcel, iT, PhoneMultiFactorInfo.CREATOR);
                    break;
                case 2:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 3:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 4:
                    jX = SafeParcelReader.x(parcel, iT);
                    break;
                case 5:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 6:
                    zM2 = SafeParcelReader.m(parcel, iT);
                    break;
                case 7:
                    strF3 = SafeParcelReader.f(parcel, iT);
                    break;
                case 8:
                    strF4 = SafeParcelReader.f(parcel, iT);
                    break;
                case 9:
                    zM3 = SafeParcelReader.m(parcel, iT);
                    break;
                default:
                    SafeParcelReader.A(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zznc(phoneMultiFactorInfo, strF, strF2, jX, zM, zM2, strF3, strF4, zM3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zznc[] newArray(int i) {
        return new zznc[i];
    }
}

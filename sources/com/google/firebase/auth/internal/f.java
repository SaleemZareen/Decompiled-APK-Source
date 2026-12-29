package com.google.firebase.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.firebase.auth.PhoneMultiFactorInfo;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Parcelable.Creator<zzag> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzag createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        String strF = null;
        String strF2 = null;
        ArrayList arrayListJ = null;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                strF = SafeParcelReader.f(parcel, iT);
            } else if (iL == 2) {
                strF2 = SafeParcelReader.f(parcel, iT);
            } else if (iL != 3) {
                SafeParcelReader.A(parcel, iT);
            } else {
                arrayListJ = SafeParcelReader.j(parcel, iT, PhoneMultiFactorInfo.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzag(strF, strF2, arrayListJ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzag[] newArray(int i) {
        return new zzag[i];
    }
}

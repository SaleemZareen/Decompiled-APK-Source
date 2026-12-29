package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class kk implements Parcelable.Creator<zzwr> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzwr createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        String strF = null;
        String strF2 = null;
        String strF3 = null;
        zzwk zzwkVar = null;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 2) {
                strF = SafeParcelReader.f(parcel, iT);
            } else if (iL == 3) {
                strF2 = SafeParcelReader.f(parcel, iT);
            } else if (iL == 4) {
                strF3 = SafeParcelReader.f(parcel, iT);
            } else if (iL != 5) {
                SafeParcelReader.A(parcel, iT);
            } else {
                zzwkVar = (zzwk) SafeParcelReader.e(parcel, iT, zzwk.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzwr(strF, strF2, strF3, zzwkVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzwr[] newArray(int i) {
        return new zzwr[i];
    }
}

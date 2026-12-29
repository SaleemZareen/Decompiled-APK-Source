package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class dk implements Parcelable.Creator<zzwg> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzwg createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        String strF = null;
        String strF2 = null;
        Long lY = null;
        String strF3 = null;
        Long lY2 = null;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 2) {
                strF = SafeParcelReader.f(parcel, iT);
            } else if (iL == 3) {
                strF2 = SafeParcelReader.f(parcel, iT);
            } else if (iL == 4) {
                lY = SafeParcelReader.y(parcel, iT);
            } else if (iL == 5) {
                strF3 = SafeParcelReader.f(parcel, iT);
            } else if (iL != 6) {
                SafeParcelReader.A(parcel, iT);
            } else {
                lY2 = SafeParcelReader.y(parcel, iT);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzwg(strF, strF2, lY, strF3, lY2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzwg[] newArray(int i) {
        return new zzwg[i];
    }
}

package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.firebase.auth.PhoneAuthCredential;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class cd implements Parcelable.Creator<zzmc> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzmc createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        String strF = null;
        PhoneAuthCredential phoneAuthCredential = null;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                strF = SafeParcelReader.f(parcel, iT);
            } else if (iL != 2) {
                SafeParcelReader.A(parcel, iT);
            } else {
                phoneAuthCredential = (PhoneAuthCredential) SafeParcelReader.e(parcel, iT, PhoneAuthCredential.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzmc(strF, phoneAuthCredential);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzmc[] newArray(int i) {
        return new zzmc[i];
    }
}

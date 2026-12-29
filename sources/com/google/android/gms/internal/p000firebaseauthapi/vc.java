package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.firebase.auth.PhoneAuthCredential;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class vc implements Parcelable.Creator<zzlq> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzlq createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        PhoneAuthCredential phoneAuthCredential = null;
        String strF = null;
        String strF2 = null;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                phoneAuthCredential = (PhoneAuthCredential) SafeParcelReader.e(parcel, iT, PhoneAuthCredential.CREATOR);
            } else if (iL == 2) {
                strF = SafeParcelReader.f(parcel, iT);
            } else if (iL != 3) {
                SafeParcelReader.A(parcel, iT);
            } else {
                strF2 = SafeParcelReader.f(parcel, iT);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzlq(phoneAuthCredential, strF, strF2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzlq[] newArray(int i) {
        return new zzlq[i];
    }
}

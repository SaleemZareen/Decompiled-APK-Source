package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class q implements Parcelable.Creator<PhoneAuthProvider$ForceResendingToken> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ PhoneAuthProvider$ForceResendingToken createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            SafeParcelReader.l(iT);
            SafeParcelReader.A(parcel, iT);
        }
        SafeParcelReader.k(parcel, iB);
        return new PhoneAuthProvider$ForceResendingToken();
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ PhoneAuthProvider$ForceResendingToken[] newArray(int i) {
        return new PhoneAuthProvider$ForceResendingToken[i];
    }
}

package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.firebase.auth.EmailAuthCredential;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class md implements Parcelable.Creator<zzmw> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzmw createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        EmailAuthCredential emailAuthCredential = null;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            if (SafeParcelReader.l(iT) != 1) {
                SafeParcelReader.A(parcel, iT);
            } else {
                emailAuthCredential = (EmailAuthCredential) SafeParcelReader.e(parcel, iT, EmailAuthCredential.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzmw(emailAuthCredential);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzmw[] newArray(int i) {
        return new zzmw[i];
    }
}

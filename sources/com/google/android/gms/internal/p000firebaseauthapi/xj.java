package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class xj implements Parcelable.Creator<zzvx> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzvx createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        zzwb zzwbVar = null;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            if (SafeParcelReader.l(iT) != 2) {
                SafeParcelReader.A(parcel, iT);
            } else {
                zzwbVar = (zzwb) SafeParcelReader.e(parcel, iT, zzwb.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzvx(zzwbVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzvx[] newArray(int i) {
        return new zzvx[i];
    }
}

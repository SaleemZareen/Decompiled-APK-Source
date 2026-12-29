package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class ik implements Parcelable.Creator<zzwo> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzwo createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        ArrayList arrayListJ = null;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            if (SafeParcelReader.l(iT) != 2) {
                SafeParcelReader.A(parcel, iT);
            } else {
                arrayListJ = SafeParcelReader.j(parcel, iT, zzwm.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzwo(arrayListJ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzwo[] newArray(int i) {
        return new zzwo[i];
    }
}

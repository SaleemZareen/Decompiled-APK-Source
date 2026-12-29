package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class wk implements Parcelable.Creator<zzxe> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzxe createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        int iV = 0;
        ArrayList<String> arrayListH = null;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                iV = SafeParcelReader.v(parcel, iT);
            } else if (iL != 2) {
                SafeParcelReader.A(parcel, iT);
            } else {
                arrayListH = SafeParcelReader.h(parcel, iT);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzxe(iV, arrayListH);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzxe[] newArray(int i) {
        return new zzxe[i];
    }
}

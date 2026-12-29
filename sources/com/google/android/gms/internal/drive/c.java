package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Parcelable.Creator<zzad> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzad createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            SafeParcelReader.l(iT);
            SafeParcelReader.A(parcel, iT);
        }
        SafeParcelReader.k(parcel, iB);
        return new zzad();
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzad[] newArray(int i) {
        return new zzad[i];
    }
}

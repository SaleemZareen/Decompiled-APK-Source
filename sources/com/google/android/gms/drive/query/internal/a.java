package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator<zzz> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzz createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            SafeParcelReader.l(iT);
            SafeParcelReader.A(parcel, iT);
        }
        SafeParcelReader.k(parcel, iB);
        return new zzz();
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzz[] newArray(int i) {
        return new zzz[i];
    }
}

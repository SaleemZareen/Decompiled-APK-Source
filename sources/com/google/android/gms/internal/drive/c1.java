package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.drive.zzh;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c1 implements Parcelable.Creator<zzfl> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzfl createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        long jX = 0;
        long jX2 = 0;
        ArrayList arrayListJ = null;
        int iV = 0;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 2) {
                jX = SafeParcelReader.x(parcel, iT);
            } else if (iL == 3) {
                jX2 = SafeParcelReader.x(parcel, iT);
            } else if (iL == 4) {
                iV = SafeParcelReader.v(parcel, iT);
            } else if (iL != 5) {
                SafeParcelReader.A(parcel, iT);
            } else {
                arrayListJ = SafeParcelReader.j(parcel, iT, zzh.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzfl(jX, jX2, iV, arrayListJ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzfl[] newArray(int i) {
        return new zzfl[i];
    }
}

package com.google.firebase.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.firebase.auth.PhoneMultiFactorInfo;
import com.google.firebase.auth.zze;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Parcelable.Creator<zzae> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzae createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        ArrayList arrayListJ = null;
        zzag zzagVar = null;
        String strF = null;
        zze zzeVar = null;
        zzx zzxVar = null;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                arrayListJ = SafeParcelReader.j(parcel, iT, PhoneMultiFactorInfo.CREATOR);
            } else if (iL == 2) {
                zzagVar = (zzag) SafeParcelReader.e(parcel, iT, zzag.CREATOR);
            } else if (iL == 3) {
                strF = SafeParcelReader.f(parcel, iT);
            } else if (iL == 4) {
                zzeVar = (zze) SafeParcelReader.e(parcel, iT, zze.CREATOR);
            } else if (iL != 5) {
                SafeParcelReader.A(parcel, iT);
            } else {
                zzxVar = (zzx) SafeParcelReader.e(parcel, iT, zzx.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzae(arrayListJ, zzagVar, strF, zzeVar, zzxVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzae[] newArray(int i) {
        return new zzae[i];
    }
}

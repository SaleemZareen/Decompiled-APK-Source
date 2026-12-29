package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.firebase.auth.zze;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class wd implements Parcelable.Creator<zzno> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzno createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        Status status = null;
        zze zzeVar = null;
        String strF = null;
        String strF2 = null;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                status = (Status) SafeParcelReader.e(parcel, iT, Status.CREATOR);
            } else if (iL == 2) {
                zzeVar = (zze) SafeParcelReader.e(parcel, iT, zze.CREATOR);
            } else if (iL == 3) {
                strF = SafeParcelReader.f(parcel, iT);
            } else if (iL != 4) {
                SafeParcelReader.A(parcel, iT);
            } else {
                strF2 = SafeParcelReader.f(parcel, iT);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzno(status, zzeVar, strF, strF2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzno[] newArray(int i) {
        return new zzno[i];
    }
}

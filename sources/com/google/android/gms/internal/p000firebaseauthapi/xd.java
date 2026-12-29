package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.firebase.auth.zze;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class xd implements Parcelable.Creator<zznq> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zznq createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        String strF = null;
        ArrayList arrayListJ = null;
        zze zzeVar = null;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                strF = SafeParcelReader.f(parcel, iT);
            } else if (iL == 2) {
                arrayListJ = SafeParcelReader.j(parcel, iT, zzwk.CREATOR);
            } else if (iL != 3) {
                SafeParcelReader.A(parcel, iT);
            } else {
                zzeVar = (zze) SafeParcelReader.e(parcel, iT, zze.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zznq(strF, arrayListJ, zzeVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zznq[] newArray(int i) {
        return new zznq[i];
    }
}

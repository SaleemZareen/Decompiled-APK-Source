package com.google.firebase.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.p000firebaseauthapi.zzwg;
import com.google.firebase.auth.zze;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class p0 implements Parcelable.Creator<zzx> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzx createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        zzwg zzwgVar = null;
        zzt zztVar = null;
        String strF = null;
        String strF2 = null;
        ArrayList arrayListJ = null;
        ArrayList<String> arrayListH = null;
        String strF3 = null;
        Boolean boolN = null;
        zzz zzzVar = null;
        zze zzeVar = null;
        zzbb zzbbVar = null;
        boolean zM = false;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    zzwgVar = (zzwg) SafeParcelReader.e(parcel, iT, zzwg.CREATOR);
                    break;
                case 2:
                    zztVar = (zzt) SafeParcelReader.e(parcel, iT, zzt.CREATOR);
                    break;
                case 3:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 4:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 5:
                    arrayListJ = SafeParcelReader.j(parcel, iT, zzt.CREATOR);
                    break;
                case 6:
                    arrayListH = SafeParcelReader.h(parcel, iT);
                    break;
                case 7:
                    strF3 = SafeParcelReader.f(parcel, iT);
                    break;
                case 8:
                    boolN = SafeParcelReader.n(parcel, iT);
                    break;
                case 9:
                    zzzVar = (zzz) SafeParcelReader.e(parcel, iT, zzz.CREATOR);
                    break;
                case 10:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 11:
                    zzeVar = (zze) SafeParcelReader.e(parcel, iT, zze.CREATOR);
                    break;
                case 12:
                    zzbbVar = (zzbb) SafeParcelReader.e(parcel, iT, zzbb.CREATOR);
                    break;
                default:
                    SafeParcelReader.A(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzx(zzwgVar, zztVar, strF, strF2, arrayListJ, arrayListH, strF3, boolN, zzzVar, zM, zzeVar, zzbbVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzx[] newArray(int i) {
        return new zzx[i];
    }
}

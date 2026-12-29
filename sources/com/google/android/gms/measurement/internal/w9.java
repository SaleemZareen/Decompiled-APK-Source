package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class w9 implements Parcelable.Creator<zzp> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzp createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        long jX = 0;
        long jX2 = 0;
        long jX3 = 0;
        long jX4 = 0;
        long jX5 = 0;
        String strF = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        String strF5 = null;
        String strF6 = null;
        String strF7 = null;
        Boolean boolN = null;
        ArrayList<String> arrayListH = null;
        String strF8 = null;
        String strF9 = BuildConfig.FLAVOR;
        long jX6 = -2147483648L;
        boolean zM = true;
        boolean zM2 = false;
        int iV = 0;
        boolean zM3 = true;
        boolean zM4 = false;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 2:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 3:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 4:
                    strF3 = SafeParcelReader.f(parcel, iT);
                    break;
                case 5:
                    strF4 = SafeParcelReader.f(parcel, iT);
                    break;
                case 6:
                    jX = SafeParcelReader.x(parcel, iT);
                    break;
                case 7:
                    jX2 = SafeParcelReader.x(parcel, iT);
                    break;
                case 8:
                    strF5 = SafeParcelReader.f(parcel, iT);
                    break;
                case 9:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 10:
                    zM2 = SafeParcelReader.m(parcel, iT);
                    break;
                case 11:
                    jX6 = SafeParcelReader.x(parcel, iT);
                    break;
                case 12:
                    strF6 = SafeParcelReader.f(parcel, iT);
                    break;
                case 13:
                    jX3 = SafeParcelReader.x(parcel, iT);
                    break;
                case 14:
                    jX4 = SafeParcelReader.x(parcel, iT);
                    break;
                case 15:
                    iV = SafeParcelReader.v(parcel, iT);
                    break;
                case 16:
                    zM3 = SafeParcelReader.m(parcel, iT);
                    break;
                case 17:
                case 20:
                default:
                    SafeParcelReader.A(parcel, iT);
                    break;
                case 18:
                    zM4 = SafeParcelReader.m(parcel, iT);
                    break;
                case 19:
                    strF7 = SafeParcelReader.f(parcel, iT);
                    break;
                case 21:
                    boolN = SafeParcelReader.n(parcel, iT);
                    break;
                case 22:
                    jX5 = SafeParcelReader.x(parcel, iT);
                    break;
                case 23:
                    arrayListH = SafeParcelReader.h(parcel, iT);
                    break;
                case 24:
                    strF8 = SafeParcelReader.f(parcel, iT);
                    break;
                case 25:
                    strF9 = SafeParcelReader.f(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzp(strF, strF2, strF3, strF4, jX, jX2, strF5, zM, zM2, jX6, strF6, jX3, jX4, iV, zM3, zM4, strF7, boolN, jX5, arrayListH, strF8, strF9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzp[] newArray(int i) {
        return new zzp[i];
    }
}

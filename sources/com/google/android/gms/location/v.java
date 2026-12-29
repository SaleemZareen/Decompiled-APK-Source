package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class v implements Parcelable.Creator<LocationRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationRequest createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        long jX = 3600000;
        long jX2 = 600000;
        long jX3 = Long.MAX_VALUE;
        long jX4 = 0;
        int iV = R.styleable.AppCompatTheme_textAppearanceListItemSecondary;
        boolean zM = false;
        int iV2 = Integer.MAX_VALUE;
        float fR = 0.0f;
        boolean zM2 = false;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    iV = SafeParcelReader.v(parcel, iT);
                    break;
                case 2:
                    jX = SafeParcelReader.x(parcel, iT);
                    break;
                case 3:
                    jX2 = SafeParcelReader.x(parcel, iT);
                    break;
                case 4:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 5:
                    jX3 = SafeParcelReader.x(parcel, iT);
                    break;
                case 6:
                    iV2 = SafeParcelReader.v(parcel, iT);
                    break;
                case 7:
                    fR = SafeParcelReader.r(parcel, iT);
                    break;
                case 8:
                    jX4 = SafeParcelReader.x(parcel, iT);
                    break;
                case 9:
                    zM2 = SafeParcelReader.m(parcel, iT);
                    break;
                default:
                    SafeParcelReader.A(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new LocationRequest(iV, jX, jX2, zM, jX3, iV2, fR, jX4, zM2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationRequest[] newArray(int i) {
        return new LocationRequest[i];
    }
}

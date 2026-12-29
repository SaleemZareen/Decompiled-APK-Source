package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements Parcelable.Creator<zzbc> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzbc createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        zzba zzbaVar = null;
        IBinder iBinderU = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderU2 = null;
        IBinder iBinderU3 = null;
        int iV = 1;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    iV = SafeParcelReader.v(parcel, iT);
                    break;
                case 2:
                    zzbaVar = (zzba) SafeParcelReader.e(parcel, iT, zzba.CREATOR);
                    break;
                case 3:
                    iBinderU = SafeParcelReader.u(parcel, iT);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) SafeParcelReader.e(parcel, iT, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderU2 = SafeParcelReader.u(parcel, iT);
                    break;
                case 6:
                    iBinderU3 = SafeParcelReader.u(parcel, iT);
                    break;
                default:
                    SafeParcelReader.A(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzbc(iV, zzbaVar, iBinderU, pendingIntent, iBinderU2, iBinderU3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzbc[] newArray(int i) {
        return new zzbc[i];
    }
}

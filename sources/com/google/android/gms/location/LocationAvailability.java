package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class LocationAvailability extends AbstractSafeParcelable implements ReflectedParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new u();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    int f6685f;

    @Deprecated
    int g;
    long h;
    int i;
    zzbo[] j;

    LocationAvailability(int i, int i2, int i3, long j, zzbo[] zzboVarArr) {
        this.i = i;
        this.f6685f = i2;
        this.g = i3;
        this.h = j;
        this.j = zzboVarArr;
    }

    public boolean W1() {
        return this.i < 1000;
    }

    public boolean equals(@RecentlyNonNull Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f6685f == locationAvailability.f6685f && this.g == locationAvailability.g && this.h == locationAvailability.h && this.i == locationAvailability.i && Arrays.equals(this.j, locationAvailability.j)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.n.c(Integer.valueOf(this.i), Integer.valueOf(this.f6685f), Integer.valueOf(this.g), Long.valueOf(this.h), this.j);
    }

    @RecentlyNonNull
    public String toString() {
        boolean zW1 = W1();
        StringBuilder sb = new StringBuilder(48);
        sb.append("LocationAvailability[isLocationAvailable: ");
        sb.append(zW1);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 1, this.f6685f);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 2, this.g);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 3, this.h);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 4, this.i);
        com.google.android.gms.common.internal.safeparcel.a.w(parcel, 5, this.j, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}

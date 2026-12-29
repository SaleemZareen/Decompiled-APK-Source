package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new z();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f6714f;
    long g;
    float h;
    long i;
    int j;

    public zzs() {
        this(true, 50L, 0.0f, Long.MAX_VALUE, Integer.MAX_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzs)) {
            return false;
        }
        zzs zzsVar = (zzs) obj;
        return this.f6714f == zzsVar.f6714f && this.g == zzsVar.g && Float.compare(this.h, zzsVar.h) == 0 && this.i == zzsVar.i && this.j == zzsVar.j;
    }

    public final int hashCode() {
        return com.google.android.gms.common.internal.n.c(Boolean.valueOf(this.f6714f), Long.valueOf(this.g), Float.valueOf(this.h), Long.valueOf(this.i), Integer.valueOf(this.j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DeviceOrientationRequest[mShouldUseMag=");
        sb.append(this.f6714f);
        sb.append(" mMinimumSamplingPeriodMs=");
        sb.append(this.g);
        sb.append(" mSmallestAngleChangeRadians=");
        sb.append(this.h);
        long j = this.i;
        if (j != Long.MAX_VALUE) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            sb.append(" expireIn=");
            sb.append(j - jElapsedRealtime);
            sb.append("ms");
        }
        if (this.j != Integer.MAX_VALUE) {
            sb.append(" num=");
            sb.append(this.j);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 1, this.f6714f);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 2, this.g);
        com.google.android.gms.common.internal.safeparcel.a.k(parcel, 3, this.h);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 4, this.i);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 5, this.j);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    zzs(boolean z, long j, float f2, long j2, int i) {
        this.f6714f = z;
        this.g = j;
        this.h = f2;
        this.i = j2;
        this.j = i;
    }
}

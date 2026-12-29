package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<LocationRequest> CREATOR = new v();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f6686f;
    long g;
    long h;
    boolean i;
    long j;
    int k;
    float l;
    long m;
    boolean n;

    @Deprecated
    public LocationRequest() {
        this.f6686f = R.styleable.AppCompatTheme_textAppearanceListItemSecondary;
        this.g = 3600000L;
        this.h = 600000L;
        this.i = false;
        this.j = Long.MAX_VALUE;
        this.k = Integer.MAX_VALUE;
        this.l = 0.0f;
        this.m = 0L;
        this.n = false;
    }

    @RecentlyNonNull
    public static LocationRequest W1() {
        LocationRequest locationRequest = new LocationRequest();
        locationRequest.d2(true);
        return locationRequest;
    }

    private static void e2(long j) {
        if (j >= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(38);
        sb.append("invalid interval: ");
        sb.append(j);
        throw new IllegalArgumentException(sb.toString());
    }

    public long X1() {
        long j = this.m;
        long j2 = this.g;
        return j < j2 ? j2 : j;
    }

    @RecentlyNonNull
    public LocationRequest Y1(long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = j <= Long.MAX_VALUE - jElapsedRealtime ? j + jElapsedRealtime : Long.MAX_VALUE;
        this.j = j2;
        if (j2 < 0) {
            this.j = 0L;
        }
        return this;
    }

    @RecentlyNonNull
    public LocationRequest Z1(long j) {
        e2(j);
        this.i = true;
        this.h = j;
        return this;
    }

    @RecentlyNonNull
    public LocationRequest a2(long j) {
        e2(j);
        this.g = j;
        if (!this.i) {
            double d2 = j;
            Double.isNaN(d2);
            this.h = (long) (d2 / 6.0d);
        }
        return this;
    }

    @RecentlyNonNull
    public LocationRequest b2(int i) {
        if (i > 0) {
            this.k = i;
            return this;
        }
        StringBuilder sb = new StringBuilder(31);
        sb.append("invalid numUpdates: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    @RecentlyNonNull
    public LocationRequest c2(int i) {
        if (i == 100 || i == 102 || i == 104 || i == 105) {
            this.f6686f = i;
            return this;
        }
        StringBuilder sb = new StringBuilder(28);
        sb.append("invalid quality: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    @RecentlyNonNull
    public LocationRequest d2(boolean z) {
        this.n = z;
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            if (this.f6686f == locationRequest.f6686f && this.g == locationRequest.g && this.h == locationRequest.h && this.i == locationRequest.i && this.j == locationRequest.j && this.k == locationRequest.k && this.l == locationRequest.l && X1() == locationRequest.X1() && this.n == locationRequest.n) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.n.c(Integer.valueOf(this.f6686f), Long.valueOf(this.g), Float.valueOf(this.l), Long.valueOf(this.m));
    }

    @RecentlyNonNull
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        int i = this.f6686f;
        if (i == 100) {
            str = "PRIORITY_HIGH_ACCURACY";
        } else if (i == 102) {
            str = "PRIORITY_BALANCED_POWER_ACCURACY";
        } else if (i != 104) {
            str = i != 105 ? "???" : "PRIORITY_NO_POWER";
        } else {
            str = "PRIORITY_LOW_POWER";
        }
        sb.append(str);
        if (this.f6686f != 105) {
            sb.append(" requested=");
            sb.append(this.g);
            sb.append("ms");
        }
        sb.append(" fastest=");
        sb.append(this.h);
        sb.append("ms");
        if (this.m > this.g) {
            sb.append(" maxWait=");
            sb.append(this.m);
            sb.append("ms");
        }
        if (this.l > 0.0f) {
            sb.append(" smallestDisplacement=");
            sb.append(this.l);
            sb.append("m");
        }
        long j = this.j;
        if (j != Long.MAX_VALUE) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            sb.append(" expireIn=");
            sb.append(j - jElapsedRealtime);
            sb.append("ms");
        }
        if (this.k != Integer.MAX_VALUE) {
            sb.append(" num=");
            sb.append(this.k);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 1, this.f6686f);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 2, this.g);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 3, this.h);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 4, this.i);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 5, this.j);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 6, this.k);
        com.google.android.gms.common.internal.safeparcel.a.k(parcel, 7, this.l);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 8, this.m);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 9, this.n);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    LocationRequest(int i, long j, long j2, boolean z, long j3, int i2, float f2, long j4, boolean z2) {
        this.f6686f = i;
        this.g = j;
        this.h = j2;
        this.i = z;
        this.j = j3;
        this.k = i2;
        this.l = f2;
        this.m = j4;
        this.n = z2;
    }
}

package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzba extends AbstractSafeParcelable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final LocationRequest f6271f;
    final List<ClientIdentity> g;
    final String h;
    final boolean i;
    final boolean j;
    final boolean k;
    final String l;
    final boolean m;
    boolean n;
    String o;
    long p;
    static final List<ClientIdentity> q = Collections.emptyList();
    public static final Parcelable.Creator<zzba> CREATOR = new q();

    zzba(LocationRequest locationRequest, List<ClientIdentity> list, String str, boolean z, boolean z2, boolean z3, String str2, boolean z4, boolean z5, String str3, long j) {
        this.f6271f = locationRequest;
        this.g = list;
        this.h = str;
        this.i = z;
        this.j = z2;
        this.k = z3;
        this.l = str2;
        this.m = z4;
        this.n = z5;
        this.o = str3;
        this.p = j;
    }

    public static zzba W1(String str, LocationRequest locationRequest) {
        return new zzba(locationRequest, q, null, false, false, false, null, false, false, null, Long.MAX_VALUE);
    }

    public final zzba X1(String str) {
        this.o = str;
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzba) {
            zzba zzbaVar = (zzba) obj;
            if (com.google.android.gms.common.internal.n.b(this.f6271f, zzbaVar.f6271f) && com.google.android.gms.common.internal.n.b(this.g, zzbaVar.g) && com.google.android.gms.common.internal.n.b(this.h, zzbaVar.h) && this.i == zzbaVar.i && this.j == zzbaVar.j && this.k == zzbaVar.k && com.google.android.gms.common.internal.n.b(this.l, zzbaVar.l) && this.m == zzbaVar.m && this.n == zzbaVar.n && com.google.android.gms.common.internal.n.b(this.o, zzbaVar.o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6271f.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f6271f);
        if (this.h != null) {
            sb.append(" tag=");
            sb.append(this.h);
        }
        if (this.l != null) {
            sb.append(" moduleId=");
            sb.append(this.l);
        }
        if (this.o != null) {
            sb.append(" contextAttributionTag=");
            sb.append(this.o);
        }
        sb.append(" hideAppOps=");
        sb.append(this.i);
        sb.append(" clients=");
        sb.append(this.g);
        sb.append(" forceCoarseLocation=");
        sb.append(this.j);
        if (this.k) {
            sb.append(" exemptFromBackgroundThrottle");
        }
        if (this.m) {
            sb.append(" locationSettingsIgnored");
        }
        if (this.n) {
            sb.append(" inaccurateLocationsDelayed");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 1, this.f6271f, i, false);
        com.google.android.gms.common.internal.safeparcel.a.x(parcel, 5, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 6, this.h, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 7, this.i);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 8, this.j);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 9, this.k);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 10, this.l, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 11, this.m);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 12, this.n);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 13, this.o, false);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 14, this.p);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}

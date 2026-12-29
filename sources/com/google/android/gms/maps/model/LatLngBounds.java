package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.n;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class LatLngBounds extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LatLng f6749f;
    public final LatLng g;

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        p.l(latLng, "null southwest");
        p.l(latLng2, "null northeast");
        double d2 = latLng2.f6748f;
        double d3 = latLng.f6748f;
        p.c(d2 >= d3, "southern latitude exceeds northern latitude (%s > %s)", Double.valueOf(d3), Double.valueOf(latLng2.f6748f));
        this.f6749f = latLng;
        this.g = latLng2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        return this.f6749f.equals(latLngBounds.f6749f) && this.g.equals(latLngBounds.g);
    }

    public final int hashCode() {
        return n.c(this.f6749f, this.g);
    }

    public final String toString() {
        n.a aVarD = n.d(this);
        aVarD.a("southwest", this.f6749f);
        aVarD.a("northeast", this.g);
        return aVarD.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, this.f6749f, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 3, this.g, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}

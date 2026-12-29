package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.n;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class CameraPosition extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<CameraPosition> CREATOR = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LatLng f6743f;
    public final float g;
    public final float h;
    public final float i;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private LatLng f6744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f6745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f6746c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f6747d;

        public final a a(float f2) {
            this.f6747d = f2;
            return this;
        }

        public final CameraPosition b() {
            return new CameraPosition(this.f6744a, this.f6745b, this.f6746c, this.f6747d);
        }

        public final a c(LatLng latLng) {
            this.f6744a = latLng;
            return this;
        }

        public final a d(float f2) {
            this.f6746c = f2;
            return this;
        }

        public final a e(float f2) {
            this.f6745b = f2;
            return this;
        }
    }

    public CameraPosition(LatLng latLng, float f2, float f3, float f4) {
        p.l(latLng, "null camera target");
        p.c(0.0f <= f3 && f3 <= 90.0f, "Tilt needs to be between 0 and 90 inclusive: %s", Float.valueOf(f3));
        this.f6743f = latLng;
        this.g = f2;
        this.h = f3 + 0.0f;
        this.i = (((double) f4) <= 0.0d ? (f4 % 360.0f) + 360.0f : f4) % 360.0f;
    }

    public static a W1() {
        return new a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        return this.f6743f.equals(cameraPosition.f6743f) && Float.floatToIntBits(this.g) == Float.floatToIntBits(cameraPosition.g) && Float.floatToIntBits(this.h) == Float.floatToIntBits(cameraPosition.h) && Float.floatToIntBits(this.i) == Float.floatToIntBits(cameraPosition.i);
    }

    public final int hashCode() {
        return n.c(this.f6743f, Float.valueOf(this.g), Float.valueOf(this.h), Float.valueOf(this.i));
    }

    public final String toString() {
        n.a aVarD = n.d(this);
        aVarD.a("target", this.f6743f);
        aVarD.a("zoom", Float.valueOf(this.g));
        aVarD.a("tilt", Float.valueOf(this.h));
        aVarD.a("bearing", Float.valueOf(this.i));
        return aVarD.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, this.f6743f, i, false);
        com.google.android.gms.common.internal.safeparcel.a.k(parcel, 3, this.g);
        com.google.android.gms.common.internal.safeparcel.a.k(parcel, 4, this.h);
        com.google.android.gms.common.internal.safeparcel.a.k(parcel, 5, this.i);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}

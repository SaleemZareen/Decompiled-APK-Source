package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class MarkerOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MarkerOptions> CREATOR = new g();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LatLng f6750f;
    private String g;
    private String h;
    private a i;
    private float j;
    private float k;
    private boolean l;
    private boolean m;
    private boolean n;
    private float o;
    private float p;
    private float q;
    private float r;
    private float s;

    public MarkerOptions() {
        this.j = 0.5f;
        this.k = 1.0f;
        this.m = true;
        this.n = false;
        this.o = 0.0f;
        this.p = 0.5f;
        this.q = 0.0f;
        this.r = 1.0f;
    }

    public final MarkerOptions W1(boolean z) {
        this.l = z;
        return this;
    }

    public final float X1() {
        return this.r;
    }

    public final float Y1() {
        return this.j;
    }

    public final float Z1() {
        return this.k;
    }

    public final float a2() {
        return this.p;
    }

    public final float b2() {
        return this.q;
    }

    public final LatLng c2() {
        return this.f6750f;
    }

    public final float d2() {
        return this.o;
    }

    public final String e2() {
        return this.h;
    }

    public final String f2() {
        return this.g;
    }

    public final float g2() {
        return this.s;
    }

    public final MarkerOptions h2(a aVar) {
        this.i = aVar;
        return this;
    }

    public final boolean i2() {
        return this.l;
    }

    public final boolean j2() {
        return this.n;
    }

    public final boolean k2() {
        return this.m;
    }

    public final MarkerOptions l2(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("latlng cannot be null - a position is required.");
        }
        this.f6750f = latLng;
        return this;
    }

    public final MarkerOptions m2(String str) {
        this.g = str;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, c2(), i, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 3, f2(), false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 4, e2(), false);
        a aVar = this.i;
        com.google.android.gms.common.internal.safeparcel.a.m(parcel, 5, aVar == null ? null : aVar.a().asBinder(), false);
        com.google.android.gms.common.internal.safeparcel.a.k(parcel, 6, Y1());
        com.google.android.gms.common.internal.safeparcel.a.k(parcel, 7, Z1());
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 8, i2());
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 9, k2());
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 10, j2());
        com.google.android.gms.common.internal.safeparcel.a.k(parcel, 11, d2());
        com.google.android.gms.common.internal.safeparcel.a.k(parcel, 12, a2());
        com.google.android.gms.common.internal.safeparcel.a.k(parcel, 13, b2());
        com.google.android.gms.common.internal.safeparcel.a.k(parcel, 14, X1());
        com.google.android.gms.common.internal.safeparcel.a.k(parcel, 15, g2());
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    MarkerOptions(LatLng latLng, String str, String str2, IBinder iBinder, float f2, float f3, boolean z, boolean z2, boolean z3, float f4, float f5, float f6, float f7, float f8) {
        this.j = 0.5f;
        this.k = 1.0f;
        this.m = true;
        this.n = false;
        this.o = 0.0f;
        this.p = 0.5f;
        this.q = 0.0f;
        this.r = 1.0f;
        this.f6750f = latLng;
        this.g = str;
        this.h = str2;
        if (iBinder == null) {
            this.i = null;
        } else {
            this.i = new a(com.google.android.gms.dynamic.b.a.y2(iBinder));
        }
        this.j = f2;
        this.k = f3;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = f4;
        this.p = f5;
        this.q = f6;
        this.r = f7;
        this.s = f8;
    }
}

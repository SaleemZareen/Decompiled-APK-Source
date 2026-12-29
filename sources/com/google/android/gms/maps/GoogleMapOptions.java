package com.google.android.gms.maps;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.n;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes.dex */
public final class GoogleMapOptions extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new h();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f6715f;
    private Boolean g;
    private int h;
    private CameraPosition i;
    private Boolean j;
    private Boolean k;
    private Boolean l;
    private Boolean m;
    private Boolean n;
    private Boolean o;
    private Boolean p;
    private Boolean q;
    private Boolean r;
    private Float s;
    private Float t;
    private LatLngBounds u;
    private Boolean v;

    GoogleMapOptions(byte b2, byte b3, int i, CameraPosition cameraPosition, byte b4, byte b5, byte b6, byte b7, byte b8, byte b9, byte b10, byte b11, byte b12, Float f2, Float f3, LatLngBounds latLngBounds, byte b13) {
        this.h = -1;
        this.s = null;
        this.t = null;
        this.u = null;
        this.f6715f = com.google.android.gms.maps.g.e.b(b2);
        this.g = com.google.android.gms.maps.g.e.b(b3);
        this.h = i;
        this.i = cameraPosition;
        this.j = com.google.android.gms.maps.g.e.b(b4);
        this.k = com.google.android.gms.maps.g.e.b(b5);
        this.l = com.google.android.gms.maps.g.e.b(b6);
        this.m = com.google.android.gms.maps.g.e.b(b7);
        this.n = com.google.android.gms.maps.g.e.b(b8);
        this.o = com.google.android.gms.maps.g.e.b(b9);
        this.p = com.google.android.gms.maps.g.e.b(b10);
        this.q = com.google.android.gms.maps.g.e.b(b11);
        this.r = com.google.android.gms.maps.g.e.b(b12);
        this.s = f2;
        this.t = f3;
        this.u = latLngBounds;
        this.v = com.google.android.gms.maps.g.e.b(b13);
    }

    public static GoogleMapOptions Z1(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, f.f6730a);
        GoogleMapOptions googleMapOptions = new GoogleMapOptions();
        int i = f.o;
        if (typedArrayObtainAttributes.hasValue(i)) {
            googleMapOptions.i2(typedArrayObtainAttributes.getInt(i, -1));
        }
        int i2 = f.y;
        if (typedArrayObtainAttributes.hasValue(i2)) {
            googleMapOptions.q2(typedArrayObtainAttributes.getBoolean(i2, false));
        }
        int i3 = f.x;
        if (typedArrayObtainAttributes.hasValue(i3)) {
            googleMapOptions.p2(typedArrayObtainAttributes.getBoolean(i3, false));
        }
        int i4 = f.p;
        if (typedArrayObtainAttributes.hasValue(i4)) {
            googleMapOptions.Y1(typedArrayObtainAttributes.getBoolean(i4, true));
        }
        int i5 = f.r;
        if (typedArrayObtainAttributes.hasValue(i5)) {
            googleMapOptions.l2(typedArrayObtainAttributes.getBoolean(i5, true));
        }
        int i6 = f.t;
        if (typedArrayObtainAttributes.hasValue(i6)) {
            googleMapOptions.n2(typedArrayObtainAttributes.getBoolean(i6, true));
        }
        int i7 = f.s;
        if (typedArrayObtainAttributes.hasValue(i7)) {
            googleMapOptions.m2(typedArrayObtainAttributes.getBoolean(i7, true));
        }
        int i8 = f.u;
        if (typedArrayObtainAttributes.hasValue(i8)) {
            googleMapOptions.o2(typedArrayObtainAttributes.getBoolean(i8, true));
        }
        int i9 = f.w;
        if (typedArrayObtainAttributes.hasValue(i9)) {
            googleMapOptions.s2(typedArrayObtainAttributes.getBoolean(i9, true));
        }
        int i10 = f.v;
        if (typedArrayObtainAttributes.hasValue(i10)) {
            googleMapOptions.r2(typedArrayObtainAttributes.getBoolean(i10, true));
        }
        int i11 = f.n;
        if (typedArrayObtainAttributes.hasValue(i11)) {
            googleMapOptions.g2(typedArrayObtainAttributes.getBoolean(i11, false));
        }
        int i12 = f.q;
        if (typedArrayObtainAttributes.hasValue(i12)) {
            googleMapOptions.h2(typedArrayObtainAttributes.getBoolean(i12, true));
        }
        int i13 = f.f6731b;
        if (typedArrayObtainAttributes.hasValue(i13)) {
            googleMapOptions.W1(typedArrayObtainAttributes.getBoolean(i13, false));
        }
        int i14 = f.f6734e;
        if (typedArrayObtainAttributes.hasValue(i14)) {
            googleMapOptions.k2(typedArrayObtainAttributes.getFloat(i14, Float.NEGATIVE_INFINITY));
        }
        if (typedArrayObtainAttributes.hasValue(i14)) {
            googleMapOptions.j2(typedArrayObtainAttributes.getFloat(f.f6733d, Float.POSITIVE_INFINITY));
        }
        googleMapOptions.f2(t2(context, attributeSet));
        googleMapOptions.X1(u2(context, attributeSet));
        typedArrayObtainAttributes.recycle();
        return googleMapOptions;
    }

    public static LatLngBounds t2(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, f.f6730a);
        int i = f.l;
        Float fValueOf = typedArrayObtainAttributes.hasValue(i) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i, 0.0f)) : null;
        int i2 = f.m;
        Float fValueOf2 = typedArrayObtainAttributes.hasValue(i2) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i2, 0.0f)) : null;
        int i3 = f.j;
        Float fValueOf3 = typedArrayObtainAttributes.hasValue(i3) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i3, 0.0f)) : null;
        int i4 = f.k;
        Float fValueOf4 = typedArrayObtainAttributes.hasValue(i4) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i4, 0.0f)) : null;
        typedArrayObtainAttributes.recycle();
        if (fValueOf == null || fValueOf2 == null || fValueOf3 == null || fValueOf4 == null) {
            return null;
        }
        return new LatLngBounds(new LatLng(fValueOf.floatValue(), fValueOf2.floatValue()), new LatLng(fValueOf3.floatValue(), fValueOf4.floatValue()));
    }

    public static CameraPosition u2(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, f.f6730a);
        int i = f.f6735f;
        float f2 = typedArrayObtainAttributes.hasValue(i) ? typedArrayObtainAttributes.getFloat(i, 0.0f) : 0.0f;
        int i2 = f.g;
        LatLng latLng = new LatLng(f2, typedArrayObtainAttributes.hasValue(i2) ? typedArrayObtainAttributes.getFloat(i2, 0.0f) : 0.0f);
        CameraPosition.a aVarW1 = CameraPosition.W1();
        aVarW1.c(latLng);
        int i3 = f.i;
        if (typedArrayObtainAttributes.hasValue(i3)) {
            aVarW1.e(typedArrayObtainAttributes.getFloat(i3, 0.0f));
        }
        int i4 = f.f6732c;
        if (typedArrayObtainAttributes.hasValue(i4)) {
            aVarW1.a(typedArrayObtainAttributes.getFloat(i4, 0.0f));
        }
        int i5 = f.h;
        if (typedArrayObtainAttributes.hasValue(i5)) {
            aVarW1.d(typedArrayObtainAttributes.getFloat(i5, 0.0f));
        }
        typedArrayObtainAttributes.recycle();
        return aVarW1.b();
    }

    public final GoogleMapOptions W1(boolean z) {
        this.r = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions X1(CameraPosition cameraPosition) {
        this.i = cameraPosition;
        return this;
    }

    public final GoogleMapOptions Y1(boolean z) {
        this.k = Boolean.valueOf(z);
        return this;
    }

    public final CameraPosition a2() {
        return this.i;
    }

    public final LatLngBounds b2() {
        return this.u;
    }

    public final int c2() {
        return this.h;
    }

    public final Float d2() {
        return this.t;
    }

    public final Float e2() {
        return this.s;
    }

    public final GoogleMapOptions f2(LatLngBounds latLngBounds) {
        this.u = latLngBounds;
        return this;
    }

    public final GoogleMapOptions g2(boolean z) {
        this.p = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions h2(boolean z) {
        this.q = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions i2(int i) {
        this.h = i;
        return this;
    }

    public final GoogleMapOptions j2(float f2) {
        this.t = Float.valueOf(f2);
        return this;
    }

    public final GoogleMapOptions k2(float f2) {
        this.s = Float.valueOf(f2);
        return this;
    }

    public final GoogleMapOptions l2(boolean z) {
        this.o = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions m2(boolean z) {
        this.l = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions n2(boolean z) {
        this.v = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions o2(boolean z) {
        this.n = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions p2(boolean z) {
        this.g = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions q2(boolean z) {
        this.f6715f = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions r2(boolean z) {
        this.j = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions s2(boolean z) {
        this.m = Boolean.valueOf(z);
        return this;
    }

    public final String toString() {
        n.a aVarD = n.d(this);
        aVarD.a("MapType", Integer.valueOf(this.h));
        aVarD.a("LiteMode", this.p);
        aVarD.a("Camera", this.i);
        aVarD.a("CompassEnabled", this.k);
        aVarD.a("ZoomControlsEnabled", this.j);
        aVarD.a("ScrollGesturesEnabled", this.l);
        aVarD.a("ZoomGesturesEnabled", this.m);
        aVarD.a("TiltGesturesEnabled", this.n);
        aVarD.a("RotateGesturesEnabled", this.o);
        aVarD.a("ScrollGesturesEnabledDuringRotateOrZoom", this.v);
        aVarD.a("MapToolbarEnabled", this.q);
        aVarD.a("AmbientEnabled", this.r);
        aVarD.a("MinZoomPreference", this.s);
        aVarD.a("MaxZoomPreference", this.t);
        aVarD.a("LatLngBoundsForCameraTarget", this.u);
        aVarD.a("ZOrderOnTop", this.f6715f);
        aVarD.a("UseViewLifecycleInFragment", this.g);
        return aVarD.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.f(parcel, 2, com.google.android.gms.maps.g.e.a(this.f6715f));
        com.google.android.gms.common.internal.safeparcel.a.f(parcel, 3, com.google.android.gms.maps.g.e.a(this.g));
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 4, c2());
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 5, a2(), i, false);
        com.google.android.gms.common.internal.safeparcel.a.f(parcel, 6, com.google.android.gms.maps.g.e.a(this.j));
        com.google.android.gms.common.internal.safeparcel.a.f(parcel, 7, com.google.android.gms.maps.g.e.a(this.k));
        com.google.android.gms.common.internal.safeparcel.a.f(parcel, 8, com.google.android.gms.maps.g.e.a(this.l));
        com.google.android.gms.common.internal.safeparcel.a.f(parcel, 9, com.google.android.gms.maps.g.e.a(this.m));
        com.google.android.gms.common.internal.safeparcel.a.f(parcel, 10, com.google.android.gms.maps.g.e.a(this.n));
        com.google.android.gms.common.internal.safeparcel.a.f(parcel, 11, com.google.android.gms.maps.g.e.a(this.o));
        com.google.android.gms.common.internal.safeparcel.a.f(parcel, 12, com.google.android.gms.maps.g.e.a(this.p));
        com.google.android.gms.common.internal.safeparcel.a.f(parcel, 14, com.google.android.gms.maps.g.e.a(this.q));
        com.google.android.gms.common.internal.safeparcel.a.f(parcel, 15, com.google.android.gms.maps.g.e.a(this.r));
        com.google.android.gms.common.internal.safeparcel.a.l(parcel, 16, e2(), false);
        com.google.android.gms.common.internal.safeparcel.a.l(parcel, 17, d2(), false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 18, b2(), i, false);
        com.google.android.gms.common.internal.safeparcel.a.f(parcel, 19, com.google.android.gms.maps.g.e.a(this.v));
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    public GoogleMapOptions() {
        this.h = -1;
        this.s = null;
        this.t = null;
        this.u = null;
    }
}

package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new j1();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Bundle f5089f;
    Feature[] g;
    int h;
    ConnectionTelemetryConfiguration i;

    public zzk() {
    }

    zzk(Bundle bundle, Feature[] featureArr, int i, ConnectionTelemetryConfiguration connectionTelemetryConfiguration) {
        this.f5089f = bundle;
        this.g = featureArr;
        this.h = i;
        this.i = connectionTelemetryConfiguration;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.e(parcel, 1, this.f5089f, false);
        com.google.android.gms.common.internal.safeparcel.a.w(parcel, 2, this.g, i, false);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 3, this.h);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 4, this.i, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}

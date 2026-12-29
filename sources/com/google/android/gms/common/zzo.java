package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new b0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5126f;
    private final boolean g;
    private final boolean h;
    private final Context i;
    private final boolean j;
    private final boolean k;

    zzo(String str, boolean z, boolean z2, IBinder iBinder, boolean z3, boolean z4) {
        this.f5126f = str;
        this.g = z;
        this.h = z2;
        this.i = (Context) com.google.android.gms.dynamic.d.z2(com.google.android.gms.dynamic.b.a.y2(iBinder));
        this.j = z3;
        this.k = z4;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [android.os.IBinder, com.google.android.gms.dynamic.b] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 1, this.f5126f, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 2, this.g);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 3, this.h);
        com.google.android.gms.common.internal.safeparcel.a.m(parcel, 4, com.google.android.gms.dynamic.d.A2(this.i), false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 5, this.j);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 6, this.k);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}

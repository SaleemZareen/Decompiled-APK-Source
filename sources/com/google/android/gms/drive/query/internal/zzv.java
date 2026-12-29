package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzv extends zza {
    public static final Parcelable.Creator<zzv> CREATOR = new m();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final FilterHolder f5189f;

    zzv(FilterHolder filterHolder) {
        this.f5189f = filterHolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.drive.query.Filter
    public final <T> T h1(g<T> gVar) {
        return (T) gVar.zza(this.f5189f.W1().h1(gVar));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 1, this.f5189f, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}

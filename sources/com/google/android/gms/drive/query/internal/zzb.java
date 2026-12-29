package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* JADX INFO: loaded from: classes.dex */
public final class zzb<T> extends zza {
    public static final b CREATOR = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final zzx f5182f;
    private final MetadataBundle g;
    private final com.google.android.gms.drive.metadata.a<T> h;

    zzb(zzx zzxVar, MetadataBundle metadataBundle) {
        this.f5182f = zzxVar;
        this.g = metadataBundle;
        this.h = (com.google.android.gms.drive.metadata.a<T>) f.a(metadataBundle);
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final <F> F h1(g<F> gVar) {
        zzx zzxVar = this.f5182f;
        com.google.android.gms.drive.metadata.a<T> aVar = this.h;
        return gVar.t(zzxVar, aVar, this.g.X1(aVar));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 1, this.f5182f, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, this.g, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    public zzb(zzx zzxVar, com.google.android.gms.drive.metadata.b<T> bVar, T t) {
        this(zzxVar, MetadataBundle.W1(bVar, t));
    }
}

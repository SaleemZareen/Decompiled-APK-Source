package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* JADX INFO: loaded from: classes.dex */
public final class zzd extends zza {
    public static final Parcelable.Creator<zzd> CREATOR = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MetadataBundle f5183f;
    private final com.google.android.gms.drive.metadata.a<?> g;

    zzd(MetadataBundle metadataBundle) {
        this.f5183f = metadataBundle;
        this.g = f.a(metadataBundle);
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final <T> T h1(g<T> gVar) {
        return gVar.s(this.g);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 1, this.f5183f, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}

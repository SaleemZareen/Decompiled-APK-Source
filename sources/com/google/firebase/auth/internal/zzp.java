package com.google.firebase.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzp implements SafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new l0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f8020f;
    private final String g;
    private final boolean h;

    public zzp(String str, String str2, boolean z) {
        com.google.android.gms.common.internal.p.g(str);
        com.google.android.gms.common.internal.p.g(str2);
        this.f8020f = str;
        this.g = str2;
        u.b(str2);
        this.h = z;
    }

    public zzp(boolean z) {
        this.h = z;
        this.g = null;
        this.f8020f = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 1, this.f8020f, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 3, this.h);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}

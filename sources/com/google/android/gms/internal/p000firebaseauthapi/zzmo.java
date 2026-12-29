package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzmo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzmo> CREATOR = new id();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6229f;

    public zzmo(String str) {
        this.f6229f = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.t(parcel, 1, this.f6229f, false);
        a.b(parcel, iA);
    }

    public final String zza() {
        return this.f6229f;
    }
}

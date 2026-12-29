package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzmk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzmk> CREATOR = new gd();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final zzwt f6227f;

    public zzmk(zzwt zzwtVar) {
        this.f6227f = zzwtVar;
    }

    public final zzwt W1() {
        return this.f6227f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.s(parcel, 1, this.f6227f, i, false);
        a.b(parcel, iA);
    }
}

package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class GoogleSignInOptionsExtensionParcelable extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GoogleSignInOptionsExtensionParcelable> CREATOR = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f4645f;
    private int g;
    private Bundle h;

    GoogleSignInOptionsExtensionParcelable(int i, int i2, Bundle bundle) {
        this.f4645f = i;
        this.g = i2;
        this.h = bundle;
    }

    public int W1() {
        return this.g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 1, this.f4645f);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 2, W1());
        com.google.android.gms.common.internal.safeparcel.a.e(parcel, 3, this.h, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}

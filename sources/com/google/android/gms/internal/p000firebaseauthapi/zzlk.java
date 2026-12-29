package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzlk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzlk> CREATOR = new sc();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6214f;
    private final String g;
    private final String h;

    public zzlk(String str, String str2, String str3) {
        this.f6214f = str;
        this.g = str2;
        this.h = str3;
    }

    public final String W1() {
        return this.g;
    }

    public final String X1() {
        return this.h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.t(parcel, 1, this.f6214f, false);
        a.t(parcel, 2, this.g, false);
        a.t(parcel, 3, this.h, false);
        a.b(parcel, iA);
    }

    public final String zza() {
        return this.f6214f;
    }
}

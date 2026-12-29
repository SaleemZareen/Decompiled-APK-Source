package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.firebase.auth.zze;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzno extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzno> CREATOR = new wd();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Status f6242f;
    private final zze g;
    private final String h;
    private final String i;

    public zzno(Status status, zze zzeVar, String str, String str2) {
        this.f6242f = status;
        this.g = zzeVar;
        this.h = str;
        this.i = str2;
    }

    public final Status W1() {
        return this.f6242f;
    }

    public final zze X1() {
        return this.g;
    }

    public final String Y1() {
        return this.h;
    }

    public final String Z1() {
        return this.i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.s(parcel, 1, this.f6242f, i, false);
        a.s(parcel, 2, this.g, i, false);
        a.t(parcel, 3, this.h, false);
        a.t(parcel, 4, this.i, false);
        a.b(parcel, iA);
    }
}

package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzna extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzna> CREATOR = new pd();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6235f;
    private final String g;
    private final String h;
    private final long i;
    private final boolean j;
    private final boolean k;
    private final String l;
    private final String m;
    private final boolean n;

    public zzna(String str, String str2, String str3, long j, boolean z, boolean z2, String str4, String str5, boolean z3) {
        this.f6235f = str;
        this.g = str2;
        this.h = str3;
        this.i = j;
        this.j = z;
        this.k = z2;
        this.l = str4;
        this.m = str5;
        this.n = z3;
    }

    public final String W1() {
        return this.g;
    }

    public final String X1() {
        return this.h;
    }

    public final long Y1() {
        return this.i;
    }

    public final boolean Z1() {
        return this.j;
    }

    public final String a2() {
        return this.l;
    }

    public final String b2() {
        return this.m;
    }

    public final boolean c2() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.t(parcel, 1, this.f6235f, false);
        a.t(parcel, 2, this.g, false);
        a.t(parcel, 3, this.h, false);
        a.q(parcel, 4, this.i);
        a.c(parcel, 5, this.j);
        a.c(parcel, 6, this.k);
        a.t(parcel, 7, this.l, false);
        a.t(parcel, 8, this.m, false);
        a.c(parcel, 9, this.n);
        a.b(parcel, iA);
    }

    public final String zza() {
        return this.f6235f;
    }
}

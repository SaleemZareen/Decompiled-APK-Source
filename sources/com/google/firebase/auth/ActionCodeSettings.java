package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class ActionCodeSettings extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActionCodeSettings> CREATOR = new o();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f7927f;
    private final String g;
    private final String h;
    private final String i;
    private final boolean j;
    private final String k;
    private final boolean l;
    private String m;
    private int n;
    private String o;

    ActionCodeSettings(String str, String str2, String str3, String str4, boolean z, String str5, boolean z2, String str6, int i, String str7) {
        this.f7927f = str;
        this.g = str2;
        this.h = str3;
        this.i = str4;
        this.j = z;
        this.k = str5;
        this.l = z2;
        this.m = str6;
        this.n = i;
        this.o = str7;
    }

    public boolean W1() {
        return this.l;
    }

    public boolean X1() {
        return this.j;
    }

    public String Y1() {
        return this.k;
    }

    public String Z1() {
        return this.i;
    }

    public String a2() {
        return this.g;
    }

    public String b2() {
        return this.f7927f;
    }

    public final String c2() {
        return this.h;
    }

    public final String d2() {
        return this.m;
    }

    public final int e2() {
        return this.n;
    }

    public final String f2() {
        return this.o;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 1, b2(), false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, a2(), false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 3, this.h, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 4, Z1(), false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 5, X1());
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 6, Y1(), false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 7, W1());
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 8, this.m, false);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 9, this.n);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 10, this.o, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}

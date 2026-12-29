package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class EmailAuthCredential extends AuthCredential {
    public static final Parcelable.Creator<EmailAuthCredential> CREATOR = new s();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f7928f;
    private String g;
    private final String h;
    private String i;
    private boolean j;

    EmailAuthCredential(String str, String str2, String str3, String str4, boolean z) {
        com.google.android.gms.common.internal.p.g(str);
        this.f7928f = str;
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Cannot create an EmailAuthCredential without a password or emailLink.");
        }
        this.g = str2;
        this.h = str3;
        this.i = str4;
        this.j = z;
    }

    @Override // com.google.firebase.auth.AuthCredential
    public String W1() {
        return "password";
    }

    @Override // com.google.firebase.auth.AuthCredential
    public final AuthCredential X1() {
        return new EmailAuthCredential(this.f7928f, this.g, this.h, this.i, this.j);
    }

    public String Y1() {
        return !TextUtils.isEmpty(this.g) ? "password" : "emailLink";
    }

    public final String Z1() {
        return this.f7928f;
    }

    public final String a2() {
        return this.g;
    }

    public final String b2() {
        return this.h;
    }

    public final String c2() {
        return this.i;
    }

    public final boolean d2() {
        return this.j;
    }

    public final EmailAuthCredential e2(FirebaseUser firebaseUser) {
        this.i = firebaseUser.i2();
        this.j = true;
        return this;
    }

    public final boolean f2() {
        return !TextUtils.isEmpty(this.h);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 1, this.f7928f, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 3, this.h, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 4, this.i, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 5, this.j);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}

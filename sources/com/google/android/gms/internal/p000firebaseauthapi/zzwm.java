package com.google.android.gms.internal.p000firebaseauthapi;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzwm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzwm> CREATOR = new hk();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f6250f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;

    public zzwm() {
    }

    public final String W1() {
        return this.g;
    }

    public final Uri X1() {
        if (TextUtils.isEmpty(this.h)) {
            return null;
        }
        return Uri.parse(this.h);
    }

    public final String Y1() {
        return this.i;
    }

    public final String Z1() {
        return this.k;
    }

    public final void a2(String str) {
        this.j = str;
    }

    public final String b2() {
        return this.j;
    }

    public final String c2() {
        return this.l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.t(parcel, 2, this.f6250f, false);
        a.t(parcel, 3, this.g, false);
        a.t(parcel, 4, this.h, false);
        a.t(parcel, 5, this.i, false);
        a.t(parcel, 6, this.j, false);
        a.t(parcel, 7, this.k, false);
        a.t(parcel, 8, this.l, false);
        a.b(parcel, iA);
    }

    public final String zza() {
        return this.f6250f;
    }

    zzwm(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f6250f = str;
        this.g = str2;
        this.h = str3;
        this.i = str4;
        this.j = str5;
        this.k = str6;
        this.l = str7;
    }
}

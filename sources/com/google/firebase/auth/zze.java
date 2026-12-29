package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.p000firebaseauthapi.zzxg;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zze extends OAuthCredential {
    public static final Parcelable.Creator<zze> CREATOR = new r();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f8031f;
    private final String g;
    private final String h;
    private final zzxg i;
    private final String j;
    private final String k;
    private final String l;

    zze(String str, String str2, String str3, zzxg zzxgVar, String str4, String str5, String str6) {
        this.f8031f = str;
        this.g = str2;
        this.h = str3;
        this.i = zzxgVar;
        this.j = str4;
        this.k = str5;
        this.l = str6;
    }

    public static zze Y1(String str, String str2, String str3, String str4, String str5) {
        com.google.android.gms.common.internal.p.h(str, "Must specify a non-empty providerId");
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Must specify an idToken or an accessToken.");
        }
        return new zze(str, str2, str3, null, str4, str5, null);
    }

    public static zze Z1(zzxg zzxgVar) {
        com.google.android.gms.common.internal.p.l(zzxgVar, "Must specify a non-null webSignInCredential");
        return new zze(null, null, null, zzxgVar, null, null, null);
    }

    public static zzxg a2(zze zzeVar, String str) {
        com.google.android.gms.common.internal.p.k(zzeVar);
        zzxg zzxgVar = zzeVar.i;
        return zzxgVar != null ? zzxgVar : new zzxg(zzeVar.g, zzeVar.h, zzeVar.f8031f, null, zzeVar.k, null, str, zzeVar.j, zzeVar.l);
    }

    @Override // com.google.firebase.auth.AuthCredential
    public final String W1() {
        return this.f8031f;
    }

    @Override // com.google.firebase.auth.AuthCredential
    public final AuthCredential X1() {
        return new zze(this.f8031f, this.g, this.h, this.i, this.j, this.k, this.l);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 1, this.f8031f, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 3, this.h, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 4, this.i, i, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 5, this.j, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 6, this.k, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 7, this.l, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}

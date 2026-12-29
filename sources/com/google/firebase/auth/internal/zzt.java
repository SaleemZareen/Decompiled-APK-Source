package com.google.firebase.auth.internal;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.p000firebaseauthapi.zzlb;
import com.google.android.gms.internal.p000firebaseauthapi.zzvz;
import com.google.android.gms.internal.p000firebaseauthapi.zzwm;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzt extends AbstractSafeParcelable implements com.google.firebase.auth.g {
    public static final Parcelable.Creator<zzt> CREATOR = new n0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f8022f;
    private final String g;
    private final String h;
    private String i;
    private final String j;
    private final String k;
    private final boolean l;
    private final String m;

    public zzt(zzvz zzvzVar, String str) {
        com.google.android.gms.common.internal.p.k(zzvzVar);
        com.google.android.gms.common.internal.p.g("firebase");
        String strX1 = zzvzVar.X1();
        com.google.android.gms.common.internal.p.g(strX1);
        this.f8022f = strX1;
        this.g = "firebase";
        this.j = zzvzVar.zza();
        this.h = zzvzVar.Y1();
        Uri uriZ1 = zzvzVar.Z1();
        if (uriZ1 != null) {
            this.i = uriZ1.toString();
        }
        this.l = zzvzVar.W1();
        this.m = null;
        this.k = zzvzVar.a2();
    }

    @Override // com.google.firebase.auth.g
    public final String A1() {
        return this.h;
    }

    @Override // com.google.firebase.auth.g
    public final String I1() {
        return this.g;
    }

    @Override // com.google.firebase.auth.g
    public final String S0() {
        return this.j;
    }

    @Override // com.google.firebase.auth.g
    public final String V() {
        return this.f8022f;
    }

    public final String W1() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("userId", this.f8022f);
            jSONObject.putOpt("providerId", this.g);
            jSONObject.putOpt("displayName", this.h);
            jSONObject.putOpt("photoUrl", this.i);
            jSONObject.putOpt("email", this.j);
            jSONObject.putOpt("phoneNumber", this.k);
            jSONObject.putOpt("isEmailVerified", Boolean.valueOf(this.l));
            jSONObject.putOpt("rawUserInfo", this.m);
            return jSONObject.toString();
        } catch (JSONException e2) {
            Log.d("DefaultAuthUserInfo", "Failed to jsonify this object");
            throw new zzlb(e2);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 1, this.f8022f, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 3, this.h, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 4, this.i, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 5, this.j, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 6, this.k, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 7, this.l);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 8, this.m, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    public final String zza() {
        return this.m;
    }

    public zzt(zzwm zzwmVar) {
        com.google.android.gms.common.internal.p.k(zzwmVar);
        this.f8022f = zzwmVar.zza();
        String strY1 = zzwmVar.Y1();
        com.google.android.gms.common.internal.p.g(strY1);
        this.g = strY1;
        this.h = zzwmVar.W1();
        Uri uriX1 = zzwmVar.X1();
        if (uriX1 != null) {
            this.i = uriX1.toString();
        }
        this.j = zzwmVar.c2();
        this.k = zzwmVar.Z1();
        this.l = false;
        this.m = zzwmVar.b2();
    }

    public zzt(String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7) {
        this.f8022f = str;
        this.g = str2;
        this.j = str3;
        this.k = str4;
        this.h = str5;
        this.i = str6;
        if (!TextUtils.isEmpty(str6)) {
            Uri.parse(this.i);
        }
        this.l = z;
        this.m = str7;
    }
}

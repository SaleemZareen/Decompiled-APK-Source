package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.firebase.auth.internal.i0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzxg extends AbstractSafeParcelable implements bi {
    public static final Parcelable.Creator<zzxg> CREATOR = new xk();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f6255f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;
    private String m;
    private boolean n;
    private boolean o;
    private String p;
    private String q;
    private String r;
    private String s;
    private boolean t;
    private String u;

    public zzxg() {
        this.n = true;
        this.o = true;
    }

    public final zzxg W1(String str) {
        p.g(str);
        this.g = str;
        return this;
    }

    public final zzxg X1(boolean z) {
        this.o = false;
        return this;
    }

    public final zzxg Y1(String str) {
        this.s = str;
        return this;
    }

    public final zzxg Z1(boolean z) {
        this.n = true;
        return this;
    }

    public final zzxg a2(boolean z) {
        this.t = true;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.t(parcel, 2, this.f6255f, false);
        a.t(parcel, 3, this.g, false);
        a.t(parcel, 4, this.h, false);
        a.t(parcel, 5, this.i, false);
        a.t(parcel, 6, this.j, false);
        a.t(parcel, 7, this.k, false);
        a.t(parcel, 8, this.l, false);
        a.t(parcel, 9, this.m, false);
        a.c(parcel, 10, this.n);
        a.c(parcel, 11, this.o);
        a.t(parcel, 12, this.p, false);
        a.t(parcel, 13, this.q, false);
        a.t(parcel, 14, this.r, false);
        a.t(parcel, 15, this.s, false);
        a.c(parcel, 16, this.t);
        a.t(parcel, 17, this.u, false);
        a.b(parcel, iA);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bi
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("autoCreate", this.o);
        jSONObject.put("returnSecureToken", this.n);
        String str = this.g;
        if (str != null) {
            jSONObject.put("idToken", str);
        }
        String str2 = this.l;
        if (str2 != null) {
            jSONObject.put("postBody", str2);
        }
        String str3 = this.s;
        if (str3 != null) {
            jSONObject.put("tenantId", str3);
        }
        String str4 = this.u;
        if (str4 != null) {
            jSONObject.put("pendingToken", str4);
        }
        if (!TextUtils.isEmpty(this.q)) {
            jSONObject.put("sessionId", this.q);
        }
        if (TextUtils.isEmpty(this.r)) {
            String str5 = this.f6255f;
            if (str5 != null) {
                jSONObject.put("requestUri", str5);
            }
        } else {
            jSONObject.put("requestUri", this.r);
        }
        jSONObject.put("returnIdpCredential", this.t);
        return jSONObject.toString();
    }

    public zzxg(i0 i0Var, String str) {
        p.k(i0Var);
        String strA = i0Var.a();
        p.g(strA);
        this.q = strA;
        p.g(str);
        this.r = str;
        String strC = i0Var.c();
        p.g(strC);
        this.j = strC;
        this.n = true;
        this.l = "providerId=" + this.j;
    }

    public zzxg(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.f6255f = "http://localhost";
        this.h = str;
        this.i = str2;
        this.m = str5;
        this.p = str6;
        this.s = str7;
        this.u = str8;
        this.n = true;
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(this.i) && TextUtils.isEmpty(this.p)) {
            throw new IllegalArgumentException("idToken, accessToken and authCode cannot all be null");
        }
        p.g(str3);
        this.j = str3;
        this.k = null;
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(this.h)) {
            sb.append("id_token");
            sb.append("=");
            sb.append(this.h);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(this.i)) {
            sb.append("access_token");
            sb.append("=");
            sb.append(this.i);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(this.k)) {
            sb.append("identifier");
            sb.append("=");
            sb.append(this.k);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(this.m)) {
            sb.append("oauth_token_secret");
            sb.append("=");
            sb.append(this.m);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(this.p)) {
            sb.append("code");
            sb.append("=");
            sb.append(this.p);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(str9)) {
            sb.append("nonce");
            sb.append("=");
            sb.append(str9);
            sb.append("&");
        }
        sb.append("providerId");
        sb.append("=");
        sb.append(this.j);
        this.l = sb.toString();
        this.o = true;
    }

    zzxg(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, boolean z2, String str9, String str10, String str11, String str12, boolean z3, String str13) {
        this.f6255f = str;
        this.g = str2;
        this.h = str3;
        this.i = str4;
        this.j = str5;
        this.k = str6;
        this.l = str7;
        this.m = str8;
        this.n = z;
        this.o = z2;
        this.p = str9;
        this.q = str10;
        this.r = str11;
        this.s = str12;
        this.t = z3;
        this.u = str13;
    }
}

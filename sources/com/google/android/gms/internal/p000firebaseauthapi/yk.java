package com.google.android.gms.internal.p000firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.util.o;
import com.google.firebase.auth.zze;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class yk implements ci<yk> {
    private static final String v = "yk";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f6186f;
    private String g;
    private String h;
    private long i;
    private String j;
    private String k;
    private String l;
    private boolean m;
    private String n;
    private String o;
    private String p;
    private String q;
    private String r;
    private String s;
    private List<zzwk> t;
    private String u;

    public final boolean a() {
        return this.f6186f;
    }

    public final String b() {
        return this.g;
    }

    public final String c() {
        return this.j;
    }

    public final String d() {
        return this.k;
    }

    public final String e() {
        return this.l;
    }

    public final String f() {
        return this.h;
    }

    public final long g() {
        return this.i;
    }

    public final boolean h() {
        return this.m;
    }

    public final String i() {
        return this.q;
    }

    public final boolean j() {
        return this.f6186f || !TextUtils.isEmpty(this.q);
    }

    public final String k() {
        return this.s;
    }

    public final List<zzwk> l() {
        return this.t;
    }

    public final String m() {
        return this.u;
    }

    public final boolean n() {
        return !TextUtils.isEmpty(this.u);
    }

    public final zze o() {
        if (TextUtils.isEmpty(this.n) && TextUtils.isEmpty(this.o)) {
            return null;
        }
        return zze.Y1(this.k, this.o, this.n, this.r, this.p);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.ci
    public final /* bridge */ /* synthetic */ ci zza(String str) throws zzpp {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f6186f = jSONObject.optBoolean("needConfirmation", false);
            jSONObject.optBoolean("needEmail", false);
            this.g = o.a(jSONObject.optString("idToken", null));
            this.h = o.a(jSONObject.optString("refreshToken", null));
            this.i = jSONObject.optLong("expiresIn", 0L);
            o.a(jSONObject.optString("localId", null));
            this.j = o.a(jSONObject.optString("email", null));
            o.a(jSONObject.optString("displayName", null));
            o.a(jSONObject.optString("photoUrl", null));
            this.k = o.a(jSONObject.optString("providerId", null));
            this.l = o.a(jSONObject.optString("rawUserInfo", null));
            this.m = jSONObject.optBoolean("isNewUser", false);
            this.n = jSONObject.optString("oauthAccessToken", null);
            this.o = jSONObject.optString("oauthIdToken", null);
            this.q = o.a(jSONObject.optString("errorMessage", null));
            this.r = o.a(jSONObject.optString("pendingToken", null));
            this.s = o.a(jSONObject.optString("tenantId", null));
            this.t = zzwk.a2(jSONObject.optJSONArray("mfaInfo"));
            this.u = o.a(jSONObject.optString("mfaPendingCredential", null));
            this.p = o.a(jSONObject.optString("oauthTokenSecret", null));
            return this;
        } catch (NullPointerException | JSONException e2) {
            throw hl.b(e2, v, str);
        }
    }
}

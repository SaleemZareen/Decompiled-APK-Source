package com.google.android.gms.internal.p000firebaseauthapi;

import android.text.TextUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class pj implements ci<pj> {
    private static final String l = "pj";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f6041f;
    private String g;
    private boolean h;
    private long i;
    private List<zzwk> j;
    private String k;

    public final String a() {
        return this.f6041f;
    }

    public final String b() {
        return this.g;
    }

    public final boolean c() {
        return this.h;
    }

    public final long d() {
        return this.i;
    }

    public final List<zzwk> e() {
        return this.j;
    }

    public final String f() {
        return this.k;
    }

    public final boolean g() {
        return !TextUtils.isEmpty(this.k);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.ci
    public final /* bridge */ /* synthetic */ ci zza(String str) throws zzpp {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.optString("localId", null);
            jSONObject.optString("email", null);
            this.f6041f = jSONObject.optString("idToken", null);
            this.g = jSONObject.optString("refreshToken", null);
            this.h = jSONObject.optBoolean("isNewUser", false);
            this.i = jSONObject.optLong("expiresIn", 0L);
            this.j = zzwk.a2(jSONObject.optJSONArray("mfaInfo"));
            this.k = jSONObject.optString("mfaPendingCredential", null);
            return this;
        } catch (NullPointerException | JSONException e2) {
            throw hl.b(e2, l, str);
        }
    }
}

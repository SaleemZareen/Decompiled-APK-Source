package com.google.android.gms.internal.p000firebaseauthapi;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class rj implements ci<rj> {
    private static final String h = "rj";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f6068f;
    private String g;

    public final String a() {
        return this.f6068f;
    }

    public final String b() {
        return this.g;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.ci
    public final /* bridge */ /* synthetic */ ci zza(String str) throws zzpp {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f6068f = jSONObject.optString("idToken", null);
            this.g = jSONObject.optString("refreshToken", null);
            return this;
        } catch (NullPointerException | JSONException e2) {
            throw hl.b(e2, h, str);
        }
    }
}

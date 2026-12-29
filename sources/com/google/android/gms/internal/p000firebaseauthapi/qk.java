package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.util.o;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class qk implements ci<qk> {
    private static final String i = "qk";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f6058f;
    private String g;
    private long h;

    public final String a() {
        return this.f6058f;
    }

    public final String b() {
        return this.g;
    }

    public final long c() {
        return this.h;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.ci
    public final /* bridge */ /* synthetic */ ci zza(String str) throws zzpp {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f6058f = o.a(jSONObject.optString("idToken", null));
            o.a(jSONObject.optString("displayName", null));
            o.a(jSONObject.optString("email", null));
            this.g = o.a(jSONObject.optString("refreshToken", null));
            this.h = jSONObject.optLong("expiresIn", 0L);
            return this;
        } catch (NullPointerException | JSONException e2) {
            throw hl.b(e2, i, str);
        }
    }
}

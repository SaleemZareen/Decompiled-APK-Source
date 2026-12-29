package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.util.o;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class el implements ci<el> {
    private static final String l = "el";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f5842f;
    private String g;
    private long h;
    private boolean i;
    private String j;
    private String k;

    public final String a() {
        return this.f5842f;
    }

    public final String b() {
        return this.g;
    }

    public final long c() {
        return this.h;
    }

    public final boolean d() {
        return this.i;
    }

    public final String e() {
        return this.j;
    }

    public final String f() {
        return this.k;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.ci
    public final /* bridge */ /* synthetic */ ci zza(String str) throws zzpp {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f5842f = o.a(jSONObject.optString("idToken", null));
            this.g = o.a(jSONObject.optString("refreshToken", null));
            this.h = jSONObject.optLong("expiresIn", 0L);
            o.a(jSONObject.optString("localId", null));
            this.i = jSONObject.optBoolean("isNewUser", false);
            this.j = o.a(jSONObject.optString("temporaryProof", null));
            this.k = o.a(jSONObject.optString("phoneNumber", null));
            return this;
        } catch (NullPointerException | JSONException e2) {
            throw hl.b(e2, l, str);
        }
    }
}

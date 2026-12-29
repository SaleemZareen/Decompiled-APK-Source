package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.util.o;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class ok implements ci<ok> {
    private static final String k = "ok";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f6026f;
    private zzwo g;
    private String h;
    private String i;
    private long j;

    public final String a() {
        return this.h;
    }

    public final String b() {
        return this.i;
    }

    public final long c() {
        return this.j;
    }

    public final String d() {
        return this.f6026f;
    }

    public final List<zzwm> e() {
        zzwo zzwoVar = this.g;
        if (zzwoVar != null) {
            return zzwoVar.W1();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.ci
    public final /* bridge */ /* synthetic */ ci zza(String str) throws zzpp {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f6026f = o.a(jSONObject.optString("email", null));
            o.a(jSONObject.optString("passwordHash", null));
            jSONObject.optBoolean("emailVerified", false);
            o.a(jSONObject.optString("displayName", null));
            o.a(jSONObject.optString("photoUrl", null));
            this.g = zzwo.Y1(jSONObject.optJSONArray("providerUserInfo"));
            this.h = o.a(jSONObject.optString("idToken", null));
            this.i = o.a(jSONObject.optString("refreshToken", null));
            this.j = jSONObject.optLong("expiresIn", 0L);
            return this;
        } catch (NullPointerException | JSONException e2) {
            throw hl.b(e2, k, str);
        }
    }
}

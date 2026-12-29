package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.util.o;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class gl implements ci<gl> {
    private static final String h = "gl";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f5886f;
    private String g;

    public final String a() {
        return this.f5886f;
    }

    public final String b() {
        return this.g;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.ci
    public final /* bridge */ /* synthetic */ ci zza(String str) throws zzpp {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f5886f = o.a(jSONObject.optString("idToken", null));
            this.g = o.a(jSONObject.optString("refreshToken", null));
            return this;
        } catch (NullPointerException | JSONException e2) {
            throw hl.b(e2, h, str);
        }
    }
}

package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.internal.p;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class vj implements bi {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6115f = uj.REFRESH_TOKEN.toString();
    private final String g;

    public vj(String str) {
        p.g(str);
        this.g = str;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bi
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("grantType", this.f6115f);
        jSONObject.put("refreshToken", this.g);
        return jSONObject.toString();
    }
}

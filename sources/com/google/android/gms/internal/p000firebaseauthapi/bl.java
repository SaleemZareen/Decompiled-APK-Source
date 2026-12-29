package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.internal.p;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class bl implements bi {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5769f;
    private final String g;
    private final String h;

    public bl(String str, String str2, String str3) {
        p.g(str);
        this.f5769f = str;
        p.g(str2);
        this.g = str2;
        this.h = str3;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bi
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("email", this.f5769f);
        jSONObject.put("password", this.g);
        jSONObject.put("returnSecureToken", true);
        String str = this.h;
        if (str != null) {
            jSONObject.put("tenantId", str);
        }
        return jSONObject.toString();
    }
}

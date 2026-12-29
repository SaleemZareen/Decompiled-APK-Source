package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.internal.p;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class pk implements bi {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f6042f;
    private String g;
    private final String h;

    public pk(String str) {
        this.h = str;
    }

    public pk(String str, String str2, String str3, String str4) {
        p.g(str);
        this.f6042f = str;
        p.g(str2);
        this.g = str2;
        this.h = str4;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bi
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.f6042f;
        if (str != null) {
            jSONObject.put("email", str);
        }
        String str2 = this.g;
        if (str2 != null) {
            jSONObject.put("password", str2);
        }
        String str3 = this.h;
        if (str3 != null) {
            jSONObject.put("tenantId", str3);
        }
        return jSONObject.toString();
    }
}

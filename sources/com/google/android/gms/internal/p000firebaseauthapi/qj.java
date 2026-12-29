package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.internal.p;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class qj implements bi {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6057f;
    private String g;
    private final String h;
    private final String i;
    private final String j;

    qj(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        p.g("phone");
        this.f6057f = "phone";
        p.g(str2);
        this.g = str2;
        this.h = str3;
        this.j = str4;
        this.i = str7;
    }

    public static qj a(String str, String str2, String str3, String str4) {
        p.g(str3);
        p.g(str2);
        return new qj("phone", str, str2, str3, null, null, str4);
    }

    public final qj b(String str) {
        this.g = str;
        return this;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bi
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("idToken", this.g);
        this.f6057f.hashCode();
        jSONObject.put("mfaProvider", 1);
        String str = this.i;
        if (str != null) {
            jSONObject.put("displayName", str);
        }
        JSONObject jSONObject2 = new JSONObject();
        String str2 = this.h;
        if (str2 != null) {
            jSONObject2.put("sessionInfo", str2);
        }
        String str3 = this.j;
        if (str3 != null) {
            jSONObject2.put("code", str3);
        }
        jSONObject.put("phoneVerificationInfo", jSONObject2);
        return jSONObject.toString();
    }
}

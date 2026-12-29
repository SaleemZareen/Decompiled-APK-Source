package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.internal.p;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class sj implements bi {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6075f;
    private final String g;
    private final String h;
    private final String i;

    sj(String str, String str2, String str3, String str4, String str5, String str6) {
        p.g("phone");
        this.f6075f = "phone";
        p.g(str2);
        this.g = str2;
        this.h = str3;
        this.i = str4;
    }

    public static sj a(String str, String str2, String str3) {
        p.g(str3);
        p.g(str2);
        return new sj("phone", str, str2, str3, null, null);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bi
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        this.f6075f.hashCode();
        jSONObject.put("mfaProvider", 1);
        jSONObject.put("mfaPendingCredential", this.g);
        JSONObject jSONObject2 = new JSONObject();
        String str = this.h;
        if (str != null) {
            jSONObject2.put("sessionInfo", str);
        }
        String str2 = this.i;
        if (str2 != null) {
            jSONObject2.put("code", str2);
        }
        jSONObject.put("phoneVerificationInfo", jSONObject2);
        return jSONObject.toString();
    }
}

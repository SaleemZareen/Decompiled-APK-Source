package com.google.android.gms.internal.p000firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.internal.p;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class sk implements bi {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6076f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final String k;
    private jj l;

    private sk(String str, String str2, String str3, String str4, String str5, String str6) {
        p.g(str);
        this.f6076f = str;
        p.g("phone");
        this.g = "phone";
        this.h = str3;
        this.i = str4;
        this.j = str5;
        this.k = str6;
    }

    public static sk a(String str, String str2, String str3, String str4, String str5) {
        p.g(str2);
        return new sk(str, "phone", str2, str3, str4, str5);
    }

    public final String b() {
        return this.i;
    }

    public final void c(jj jjVar) {
        this.l = jjVar;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bi
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("idToken", this.f6076f);
        this.g.hashCode();
        jSONObject.put("mfaProvider", 1);
        if (this.h != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("phoneNumber", this.h);
            if (!TextUtils.isEmpty(this.j)) {
                jSONObject2.put("recaptchaToken", this.j);
            }
            if (!TextUtils.isEmpty(this.k)) {
                jSONObject2.put("safetyNetToken", this.k);
            }
            jj jjVar = this.l;
            if (jjVar != null) {
                jSONObject2.put("autoRetrievalInfo", jjVar.a());
            }
            jSONObject.put("phoneEnrollmentInfo", jSONObject2);
        }
        return jSONObject.toString();
    }
}

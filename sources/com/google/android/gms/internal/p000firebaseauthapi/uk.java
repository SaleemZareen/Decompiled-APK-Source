package com.google.android.gms.internal.p000firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.internal.p;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class uk implements bi {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6105f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;
    private jj m;

    private uk(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        p.g("phone");
        this.f6105f = "phone";
        p.g(str2);
        this.g = str2;
        p.g(str3);
        this.h = str3;
        this.j = str4;
        this.i = str5;
        this.k = str6;
        this.l = str7;
    }

    public static uk a(String str, String str2, String str3, String str4, String str5, String str6) {
        p.g(str3);
        return new uk("phone", str, str2, str3, str4, str5, str6);
    }

    public final String b() {
        return this.i;
    }

    public final void c(jj jjVar) {
        this.m = jjVar;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bi
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mfaPendingCredential", this.g);
        jSONObject.put("mfaEnrollmentId", this.h);
        this.f6105f.hashCode();
        jSONObject.put("mfaProvider", 1);
        if (this.j != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("phoneNumber", this.j);
            if (!TextUtils.isEmpty(this.k)) {
                jSONObject2.put("recaptchaToken", this.k);
            }
            if (!TextUtils.isEmpty(this.l)) {
                jSONObject2.put("safetyNetToken", this.l);
            }
            jj jjVar = this.m;
            if (jjVar != null) {
                jSONObject2.put("autoRetrievalInfo", jjVar.a());
            }
            jSONObject.put("phoneSignInInfo", jSONObject2);
        }
        return jSONObject.toString();
    }
}

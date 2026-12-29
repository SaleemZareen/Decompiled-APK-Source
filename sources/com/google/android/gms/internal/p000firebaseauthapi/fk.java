package com.google.android.gms.internal.p000firebaseauthapi;

import android.util.Log;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class fk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f5862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f5863b;

    public static fk c(String str) throws UnsupportedEncodingException {
        try {
            fk fkVar = new fk();
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.optString("iss");
            jSONObject.optString("aud");
            jSONObject.optString("sub");
            fkVar.f5862a = Long.valueOf(jSONObject.optLong("iat"));
            fkVar.f5863b = Long.valueOf(jSONObject.optLong("exp"));
            jSONObject.optBoolean("is_anonymous");
            return fkVar;
        } catch (JSONException e2) {
            if (Log.isLoggable("JwtToken", 3)) {
                String strValueOf = String.valueOf(e2);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 41);
                sb.append("Failed to read JwtToken from JSONObject. ");
                sb.append(strValueOf);
                Log.d("JwtToken", sb.toString());
            }
            String strValueOf2 = String.valueOf(e2);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 41);
            sb2.append("Failed to read JwtToken from JSONObject. ");
            sb2.append(strValueOf2);
            throw new UnsupportedEncodingException(sb2.toString());
        }
    }

    public final Long a() {
        return this.f5862a;
    }

    public final Long b() {
        return this.f5863b;
    }
}

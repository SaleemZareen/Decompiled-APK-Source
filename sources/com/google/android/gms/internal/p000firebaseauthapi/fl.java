package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.internal.p;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class fl implements bi {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5864f;
    private final String g;

    public fl(String str, String str2) {
        p.g(str);
        this.f5864f = str;
        p.g(str2);
        this.g = str2;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bi
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("idToken", this.f5864f);
        jSONObject.put("mfaEnrollmentId", this.g);
        return jSONObject.toString();
    }
}

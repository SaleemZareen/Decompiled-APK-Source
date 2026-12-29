package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.internal.p;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class jj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5926a;

    public jj(String str) {
        p.g(str);
        this.f5926a = str;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appSignatureHash", this.f5926a);
        return jSONObject;
    }
}

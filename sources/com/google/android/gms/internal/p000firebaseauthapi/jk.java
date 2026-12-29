package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.internal.p;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class jk implements bi {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5927f;
    private final String g;
    private final String h;

    public jk(String str, String str2, String str3) {
        p.g(str);
        this.f5927f = str;
        this.g = str2;
        this.h = str3;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bi
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("oobCode", this.f5927f);
        String str = this.g;
        if (str != null) {
            jSONObject.put("newPassword", str);
        }
        String str2 = this.h;
        if (str2 != null) {
            jSONObject.put("tenantId", str2);
        }
        return jSONObject.toString();
    }
}

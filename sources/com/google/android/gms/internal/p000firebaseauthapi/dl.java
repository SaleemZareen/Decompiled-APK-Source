package com.google.android.gms.internal.p000firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.internal.p;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class dl implements bi {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f5813f;
    private String g;
    private String h;
    private String i;
    private String j;
    private boolean k;

    private dl() {
    }

    public static dl a(String str, String str2, boolean z) {
        dl dlVar = new dl();
        p.g(str);
        dlVar.g = str;
        p.g(str2);
        dlVar.h = str2;
        dlVar.k = z;
        return dlVar;
    }

    public static dl b(String str, String str2, boolean z) {
        dl dlVar = new dl();
        p.g(str);
        dlVar.f5813f = str;
        p.g(str2);
        dlVar.i = str2;
        dlVar.k = z;
        return dlVar;
    }

    public final void c(String str) {
        this.j = str;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bi
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(this.i)) {
            jSONObject.put("sessionInfo", this.g);
            jSONObject.put("code", this.h);
        } else {
            jSONObject.put("phoneNumber", this.f5813f);
            jSONObject.put("temporaryProof", this.i);
        }
        String str = this.j;
        if (str != null) {
            jSONObject.put("idToken", str);
        }
        if (!this.k) {
            jSONObject.put("operation", 2);
        }
        return jSONObject.toString();
    }
}

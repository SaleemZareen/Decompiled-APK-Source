package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.j.a;
import com.google.firebase.auth.EmailAuthCredential;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class oj implements bi {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6025f;
    private final String g;
    private final String h;

    static {
        new a(oj.class.getSimpleName(), new String[0]);
    }

    public oj(EmailAuthCredential emailAuthCredential, String str) {
        String strZ1 = emailAuthCredential.Z1();
        p.g(strZ1);
        this.f6025f = strZ1;
        String strB2 = emailAuthCredential.b2();
        p.g(strB2);
        this.g = strB2;
        this.h = str;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bi
    public final String zza() throws JSONException {
        com.google.firebase.auth.a aVarB = com.google.firebase.auth.a.b(this.g);
        String strA = aVarB != null ? aVarB.a() : null;
        String strC = aVarB != null ? aVarB.c() : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("email", this.f6025f);
        if (strA != null) {
            jSONObject.put("oobCode", strA);
        }
        if (strC != null) {
            jSONObject.put("tenantId", strC);
        }
        String str = this.h;
        if (str != null) {
            jSONObject.put("idToken", str);
        }
        return jSONObject.toString();
    }
}

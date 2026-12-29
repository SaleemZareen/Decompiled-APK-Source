package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.util.o;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class mk implements ci<mk> {
    private static final String g = "mk";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f5985f;

    public final String a() {
        return this.f5985f;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.ci
    public final /* bridge */ /* synthetic */ ci zza(String str) throws zzpp {
        try {
            this.f5985f = o.a(new JSONObject(str).optString("sessionInfo", null));
            return this;
        } catch (NullPointerException | JSONException e2) {
            throw hl.b(e2, g, str);
        }
    }
}

package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class ck implements ci<ck> {
    private static final String g = "ck";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<String> f5789f;

    public final List<String> a() {
        return this.f5789f;
    }

    public final ck b(String str) throws zzpp {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f5789f = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("authorizedDomains");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.f5789f.add(jSONArrayOptJSONArray.getString(i));
                }
            }
            return this;
        } catch (JSONException e2) {
            throw hl.b(e2, g, str);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.ci
    public final /* bridge */ /* synthetic */ ci zza(String str) throws zzpp {
        b(str);
        return this;
    }
}

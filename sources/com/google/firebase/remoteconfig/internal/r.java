package com.google.firebase.remoteconfig.internal;

import android.os.Bundle;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: Personalization.java */
/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.analytics.a.a f9593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, String> f9594b = Collections.synchronizedMap(new HashMap());

    public r(com.google.firebase.analytics.a.a aVar) {
        this.f9593a = aVar;
    }

    public void a(String str, f fVar) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectF = fVar.f();
        if (jSONObjectF.length() < 1) {
            return;
        }
        JSONObject jSONObjectD = fVar.d();
        if (jSONObjectD.length() >= 1 && (jSONObjectOptJSONObject = jSONObjectF.optJSONObject(str)) != null) {
            String strOptString = jSONObjectOptJSONObject.optString("choiceId");
            if (strOptString.isEmpty()) {
                return;
            }
            synchronized (this.f9594b) {
                if (strOptString.equals(this.f9594b.get(str))) {
                    return;
                }
                this.f9594b.put(str, strOptString);
                Bundle bundle = new Bundle();
                bundle.putString("arm_key", str);
                bundle.putString("arm_value", jSONObjectD.optString(str));
                bundle.putString("personalization_id", jSONObjectOptJSONObject.optString("personalizationId"));
                bundle.putInt("arm_index", jSONObjectOptJSONObject.optInt("armIndex", -1));
                bundle.putString("group", jSONObjectOptJSONObject.optString("group"));
                this.f9593a.f("fp", "personalization_assignment", bundle);
                Bundle bundle2 = new Bundle();
                bundle2.putString("_fpid", strOptString);
                this.f9593a.f("fp", "_fpc", bundle2);
            }
        }
    }
}

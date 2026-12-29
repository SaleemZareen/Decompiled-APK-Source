package com.google.firebase.crashlytics.d.m;

import com.google.firebase.crashlytics.d.g.q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DefaultSettingsJsonTransform.java */
/* JADX INFO: loaded from: classes.dex */
class b implements g {
    b() {
    }

    private static com.google.firebase.crashlytics.d.m.i.a b(JSONObject jSONObject) throws JSONException {
        return new com.google.firebase.crashlytics.d.m.i.a(jSONObject.getString("status"), jSONObject.getString("url"), jSONObject.getString("reports_url"), jSONObject.getString("ndk_reports_url"), jSONObject.optBoolean("update_required", false));
    }

    private static com.google.firebase.crashlytics.d.m.i.b c(JSONObject jSONObject) {
        return new com.google.firebase.crashlytics.d.m.i.b(jSONObject.optBoolean("collect_reports", true));
    }

    private static com.google.firebase.crashlytics.d.m.i.c d(JSONObject jSONObject) {
        return new com.google.firebase.crashlytics.d.m.i.c(jSONObject.optInt("max_custom_exception_events", 8), 4);
    }

    static com.google.firebase.crashlytics.d.m.i.d e(q qVar) {
        JSONObject jSONObject = new JSONObject();
        return new com.google.firebase.crashlytics.d.m.i.e(f(qVar, 3600L, jSONObject), null, d(jSONObject), c(jSONObject), 0, 3600);
    }

    private static long f(q qVar, long j, JSONObject jSONObject) {
        if (jSONObject.has("expires_at")) {
            return jSONObject.optLong("expires_at");
        }
        return (j * 1000) + qVar.a();
    }

    @Override // com.google.firebase.crashlytics.d.m.g
    public com.google.firebase.crashlytics.d.m.i.e a(q qVar, JSONObject jSONObject) throws JSONException {
        int iOptInt = jSONObject.optInt("settings_version", 0);
        int iOptInt2 = jSONObject.optInt("cache_duration", 3600);
        return new com.google.firebase.crashlytics.d.m.i.e(f(qVar, iOptInt2, jSONObject), b(jSONObject.getJSONObject("app")), d(jSONObject.getJSONObject("session")), c(jSONObject.getJSONObject("features")), iOptInt, iOptInt2);
    }
}

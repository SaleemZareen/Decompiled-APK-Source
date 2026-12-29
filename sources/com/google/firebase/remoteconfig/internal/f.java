package com.google.firebase.remoteconfig.internal;

import java.util.Date;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigContainer.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Date f9542f = new Date(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f9543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONObject f9544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Date f9545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private JSONArray f9546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private JSONObject f9547e;

    /* JADX INFO: compiled from: ConfigContainer.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private JSONObject f9548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Date f9549b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private JSONArray f9550c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private JSONObject f9551d;

        public f a() throws JSONException {
            return new f(this.f9548a, this.f9549b, this.f9550c, this.f9551d);
        }

        public b b(JSONObject jSONObject) {
            try {
                this.f9548a = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public b c(JSONArray jSONArray) {
            try {
                this.f9550c = new JSONArray(jSONArray.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public b d(Date date) {
            this.f9549b = date;
            return this;
        }

        public b e(JSONObject jSONObject) {
            try {
                this.f9551d = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        private b() {
            this.f9548a = new JSONObject();
            this.f9549b = f.f9542f;
            this.f9550c = new JSONArray();
            this.f9551d = new JSONObject();
        }
    }

    static f b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("personalization_metadata_key");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        return new f(jSONObject.getJSONObject("configs_key"), new Date(jSONObject.getLong("fetch_time_key")), jSONObject.getJSONArray("abt_experiments_key"), jSONObjectOptJSONObject);
    }

    public static b g() {
        return new b();
    }

    public JSONArray c() {
        return this.f9546d;
    }

    public JSONObject d() {
        return this.f9544b;
    }

    public Date e() {
        return this.f9545c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            return this.f9543a.toString().equals(((f) obj).toString());
        }
        return false;
    }

    public JSONObject f() {
        return this.f9547e;
    }

    public int hashCode() {
        return this.f9543a.hashCode();
    }

    public String toString() {
        return this.f9543a.toString();
    }

    private f(JSONObject jSONObject, Date date, JSONArray jSONArray, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("configs_key", jSONObject);
        jSONObject3.put("fetch_time_key", date.getTime());
        jSONObject3.put("abt_experiments_key", jSONArray);
        jSONObject3.put("personalization_metadata_key", jSONObject2);
        this.f9544b = jSONObject;
        this.f9545c = date;
        this.f9546d = jSONArray;
        this.f9547e = jSONObject2;
        this.f9543a = jSONObject3;
    }
}

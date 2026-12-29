package com.facebook.v.r.g;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PathComponent.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4145f;
    public final String g;
    public final int h;

    /* JADX INFO: compiled from: PathComponent.java */
    public enum a {
        ID(1),
        TEXT(2),
        TAG(4),
        DESCRIPTION(8),
        HINT(16);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f4146f;

        a(int i) {
            this.f4146f = i;
        }

        public int a() {
            return this.f4146f;
        }
    }

    c(JSONObject jSONObject) throws JSONException {
        this.f4140a = jSONObject.getString("class_name");
        this.f4141b = jSONObject.optInt("index", -1);
        this.f4142c = jSONObject.optInt("id");
        this.f4143d = jSONObject.optString("text");
        this.f4144e = jSONObject.optString("tag");
        this.f4145f = jSONObject.optString("description");
        this.g = jSONObject.optString("hint");
        this.h = jSONObject.optInt("match_bitmask");
    }
}

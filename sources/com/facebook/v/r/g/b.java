package com.facebook.v.r.g;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ParameterComponent.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<c> f4138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4139d;

    public b(JSONObject jSONObject) throws JSONException {
        this.f4136a = jSONObject.getString("name");
        this.f4137b = jSONObject.optString("value");
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("path");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(new c(jSONArrayOptJSONArray.getJSONObject(i)));
            }
        }
        this.f4138c = arrayList;
        this.f4139d = jSONObject.optString("path_type", "absolute");
    }
}

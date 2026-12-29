package com.facebook.v.r.g;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: EventBinding.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f4131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<com.facebook.v.r.g.b> f4132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4133d;

    /* JADX INFO: renamed from: com.facebook.v.r.g.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EventBinding.java */
    public enum EnumC0156a {
        CLICK,
        SELECTED,
        TEXT_CHANGED
    }

    /* JADX INFO: compiled from: EventBinding.java */
    public enum b {
        MANUAL,
        INFERENCE
    }

    public a(String str, b bVar, EnumC0156a enumC0156a, String str2, List<c> list, List<com.facebook.v.r.g.b> list2, String str3, String str4, String str5) {
        this.f4130a = str;
        this.f4131b = list;
        this.f4132c = list2;
        this.f4133d = str5;
    }

    public static a c(JSONObject jSONObject) throws JSONException, IllegalArgumentException {
        String string = jSONObject.getString("event_name");
        String string2 = jSONObject.getString("method");
        Locale locale = Locale.ENGLISH;
        b bVarValueOf = b.valueOf(string2.toUpperCase(locale));
        EnumC0156a enumC0156aValueOf = EnumC0156a.valueOf(jSONObject.getString("event_type").toUpperCase(locale));
        String string3 = jSONObject.getString("app_version");
        JSONArray jSONArray = jSONObject.getJSONArray("path");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(new c(jSONArray.getJSONObject(i)));
        }
        String strOptString = jSONObject.optString("path_type", "absolute");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("parameters");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                arrayList2.add(new com.facebook.v.r.g.b(jSONArrayOptJSONArray.getJSONObject(i2)));
            }
        }
        return new a(string, bVarValueOf, enumC0156aValueOf, string3, arrayList, arrayList2, jSONObject.optString("component_id"), strOptString, jSONObject.optString("activity_name"));
    }

    public static List<a> f(JSONArray jSONArray) {
        int length;
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            try {
                length = jSONArray.length();
            } catch (IllegalArgumentException | JSONException unused) {
            }
        } else {
            length = 0;
        }
        for (int i = 0; i < length; i++) {
            arrayList.add(c(jSONArray.getJSONObject(i)));
        }
        return arrayList;
    }

    public String a() {
        return this.f4133d;
    }

    public String b() {
        return this.f4130a;
    }

    public List<com.facebook.v.r.g.b> d() {
        return Collections.unmodifiableList(this.f4132c);
    }

    public List<c> e() {
        return Collections.unmodifiableList(this.f4131b);
    }
}

package com.facebook.v.q;

import com.facebook.v.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MetadataRule.java */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static List<c> f4090d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f4092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f4093c;

    private c(String str, List<String> list, String str2) {
        this.f4091a = str;
        this.f4092b = list;
        this.f4093c = str2;
    }

    private static void a(JSONObject jSONObject) {
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObject.get(next) instanceof JSONObject) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    if (jSONObject2.has("k") && jSONObject2.has("v") && !jSONObject2.getString("k").isEmpty() && !jSONObject2.getString("v").isEmpty()) {
                        f4090d.add(new c(next, Arrays.asList(jSONObject2.getString("k").split(",")), jSONObject2.getString("v")));
                    }
                }
            }
        } catch (JSONException unused) {
        }
    }

    static List<c> d() {
        return new ArrayList(f4090d);
    }

    private static void f() {
        Map<String, String> mapE = p.e();
        if (mapE.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator<c> it = f4090d.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().c());
        }
        ArrayList arrayList = new ArrayList();
        for (String str : mapE.keySet()) {
            if (!hashSet.contains(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        p.i(arrayList);
    }

    static void g(String str) {
        try {
            f4090d.clear();
            a(new JSONObject(str));
            f();
        } catch (JSONException unused) {
        }
    }

    List<String> b() {
        return new ArrayList(this.f4092b);
    }

    String c() {
        return this.f4091a;
    }

    String e() {
        return this.f4093c;
    }
}

package com.facebook.v.v;

import android.util.Log;
import com.facebook.h;
import com.facebook.internal.l;
import com.facebook.internal.m;
import com.facebook.internal.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: RestrictiveDataManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f4211a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f4212b = "com.facebook.v.v.b";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<a> f4213c = new ArrayList();

    /* JADX INFO: compiled from: RestrictiveDataManager.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f4214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map<String, String> f4215b;

        a(String str, Map<String, String> map) {
            this.f4214a = str;
            this.f4215b = map;
        }
    }

    public static void a() {
        f4211a = true;
        c();
    }

    private static String b(String str, String str2) {
        try {
            for (a aVar : new ArrayList(f4213c)) {
                if (aVar != null && str.equals(aVar.f4214a)) {
                    for (String str3 : aVar.f4215b.keySet()) {
                        if (str2.equals(str3)) {
                            return aVar.f4215b.get(str3);
                        }
                    }
                }
            }
            return null;
        } catch (Exception e2) {
            Log.w(f4212b, "getMatchedRuleType failed", e2);
            return null;
        }
    }

    private static void c() {
        String strI;
        try {
            l lVarO = m.o(h.f(), false);
            if (lVarO == null || (strI = lVarO.i()) == null || strI.isEmpty()) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strI);
            f4213c.clear();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                if (jSONObject2 != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("restrictive_param");
                    a aVar = new a(next, new HashMap());
                    if (jSONObjectOptJSONObject != null) {
                        aVar.f4215b = x.l(jSONObjectOptJSONObject);
                        f4213c.add(aVar);
                    } else {
                        continue;
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public static void d(Map<String, String> map, String str) {
        if (f4211a) {
            HashMap map2 = new HashMap();
            for (String str2 : new ArrayList(map.keySet())) {
                String strB = b(str, str2);
                if (strB != null) {
                    map2.put(str2, strB);
                    map.remove(str2);
                }
            }
            if (map2.size() > 0) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : map2.entrySet()) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                    map.put("_restrictedParams", jSONObject.toString());
                } catch (JSONException unused) {
                }
            }
        }
    }
}

package com.facebook.v.u;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.GraphRequest;
import com.facebook.h;
import com.facebook.internal.j;
import com.facebook.internal.x;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ModelManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SharedPreferences f4207b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentMap<String, com.facebook.v.u.a> f4206a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f4208c = {"version_id", "asset_uri", "use_case", "thresholds", "rules_uri"};

    /* JADX INFO: compiled from: ModelManager.java */
    static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObjectJ = b.j();
                if (jSONObjectJ != null) {
                    b.f4207b.edit().putString("models", jSONObjectJ.toString()).apply();
                } else {
                    jSONObjectJ = new JSONObject(b.f4207b.getString("models", BuildConfig.FLAVOR));
                }
                b.f(jSONObjectJ);
                b.i();
                b.h();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.v.u.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ModelManager.java */
    static class C0162b implements j.c {

        /* JADX INFO: renamed from: com.facebook.v.u.b$b$a */
        /* JADX INFO: compiled from: ModelManager.java */
        class a implements Runnable {
            a(C0162b c0162b) {
            }

            @Override // java.lang.Runnable
            public void run() {
                com.facebook.v.w.d.a();
            }
        }

        C0162b() {
        }

        @Override // com.facebook.internal.j.c
        public void a(boolean z) {
            if (z) {
                ((com.facebook.v.u.a) b.f4206a.get("SUGGEST_EVENT")).g(new a(this));
            }
        }
    }

    /* JADX INFO: compiled from: ModelManager.java */
    static class c implements j.c {

        /* JADX INFO: compiled from: ModelManager.java */
        class a implements Runnable {
            a(c cVar) {
            }

            @Override // java.lang.Runnable
            public void run() {
                com.facebook.v.v.a.a();
            }
        }

        c() {
        }

        @Override // com.facebook.internal.j.c
        public void a(boolean z) {
            if (z) {
                ((com.facebook.v.u.a) b.f4206a.get("DATA_DETECTION_ADDRESS")).g(new a(this));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                com.facebook.v.u.a aVarN = n(jSONObject.getJSONObject(next));
                if (aVarN != null) {
                    f4206a.put(next, aVarN);
                }
            } catch (JSONException unused) {
                return;
            }
        }
    }

    public static void g() {
        l();
    }

    public static void h() {
        if (f4206a.containsKey("DATA_DETECTION_ADDRESS")) {
            j.a(j.d.PIIFiltering, new c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i() {
        if (f4206a.containsKey("SUGGEST_EVENT")) {
            Locale localeB = x.B();
            if (localeB == null || localeB.getLanguage().contains("en")) {
                j.a(j.d.SuggestedEvents, new C0162b());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject j() {
        ArrayList arrayList = new ArrayList(Arrays.asList(f4208c));
        Bundle bundle = new Bundle();
        bundle.putString("fields", TextUtils.join(",", arrayList));
        GraphRequest graphRequestJ = GraphRequest.J(null, String.format("%s/model_asset", h.f()), null);
        graphRequestJ.b0(true);
        graphRequestJ.a0(bundle);
        JSONObject jSONObjectH = graphRequestJ.g().h();
        if (jSONObjectH == null) {
            return null;
        }
        return p(jSONObjectH);
    }

    public static File k(String str) {
        ConcurrentMap<String, com.facebook.v.u.a> concurrentMap = f4206a;
        if (concurrentMap.containsKey(str)) {
            return concurrentMap.get(str).f();
        }
        return null;
    }

    public static void l() {
        f4207b = h.e().getSharedPreferences("com.facebook.internal.MODEL_STORE", 0);
        m();
    }

    private static void m() {
        x.k0(new a());
    }

    private static com.facebook.v.u.a n(JSONObject jSONObject) {
        try {
            return new com.facebook.v.u.a(jSONObject.getString("use_case"), Integer.parseInt(jSONObject.getString("version_id")), jSONObject.getString("asset_uri"), jSONObject.optString("rules_uri", null), o(jSONObject.getJSONArray("thresholds")));
        } catch (JSONException unused) {
            return null;
        }
    }

    private static float[] o(JSONArray jSONArray) {
        float[] fArr = new float[jSONArray.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                fArr[i] = Float.parseFloat(jSONArray.getString(i));
            } catch (JSONException unused) {
            }
        }
        return fArr;
    }

    private static JSONObject p(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("data");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("version_id", jSONObject3.getString("version_id"));
                jSONObject4.put("use_case", jSONObject3.getString("use_case"));
                jSONObject4.put("thresholds", jSONObject3.getJSONArray("thresholds"));
                jSONObject4.put("asset_uri", jSONObject3.getString("asset_uri"));
                if (jSONObject3.has("rules_uri")) {
                    jSONObject4.put("rules_uri", jSONObject3.getString("rules_uri"));
                }
                jSONObject2.put(jSONObject3.getString("use_case"), jSONObject4);
            }
            return jSONObject2;
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    public static String q(String str, float[] fArr, String str2) {
        ConcurrentMap<String, com.facebook.v.u.a> concurrentMap = f4206a;
        if (concurrentMap.containsKey(str)) {
            return concurrentMap.get(str).i(fArr, str2);
        }
        return null;
    }
}

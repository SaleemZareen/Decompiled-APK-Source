package com.facebook.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.GraphRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FetchedAppSettingsManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3828a = "m";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f3829b = {"supports_implicit_sdk_logging", "gdpv4_nux_content", "gdpv4_nux_enabled", "android_dialog_configs", "android_sdk_error_categories", "app_events_session_timeout", "app_events_feature_bitmask", "auto_event_mapping_android", "seamless_login", "smart_login_bookmark_icon_url", "smart_login_menu_icon_url", "restrictive_data_filter_params", "aam_rules", "suggested_events_setting"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, l> f3830c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicReference<d> f3831d = new AtomicReference<>(d.NOT_LOADED);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ConcurrentLinkedQueue<e> f3832e = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f3833f = false;
    private static JSONArray g = null;

    /* JADX INFO: compiled from: FetchedAppSettingsManager.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Context f3834f;
        final /* synthetic */ String g;
        final /* synthetic */ String h;

        a(Context context, String str, String str2) {
            this.f3834f = context;
            this.g = str;
            this.h = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObject;
            SharedPreferences sharedPreferences = this.f3834f.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0);
            l lVarL = null;
            String string = sharedPreferences.getString(this.g, null);
            if (!x.O(string)) {
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException e2) {
                    x.S("FacebookSDK", e2);
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    lVarL = m.l(this.h, jSONObject);
                }
            }
            JSONObject jSONObjectI = m.i(this.h);
            if (jSONObjectI != null) {
                m.l(this.h, jSONObjectI);
                sharedPreferences.edit().putString(this.g, jSONObjectI.toString()).apply();
            }
            if (lVarL != null) {
                String strJ = lVarL.j();
                if (!m.f3833f && strJ != null && strJ.length() > 0) {
                    boolean unused = m.f3833f = true;
                    Log.w(m.f3828a, strJ);
                }
            }
            k.m(this.h, true);
            com.facebook.v.t.d.d();
            com.facebook.v.t.g.h();
            m.f3831d.set(m.f3830c.containsKey(this.h) ? d.SUCCESS : d.ERROR);
            m.n();
        }
    }

    /* JADX INFO: compiled from: FetchedAppSettingsManager.java */
    static class b implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ e f3835f;

        b(e eVar) {
            this.f3835f = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3835f.a();
        }
    }

    /* JADX INFO: compiled from: FetchedAppSettingsManager.java */
    static class c implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ e f3836f;
        final /* synthetic */ l g;

        c(e eVar, l lVar) {
            this.f3836f = eVar;
            this.g = lVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3836f.b(this.g);
        }
    }

    /* JADX INFO: compiled from: FetchedAppSettingsManager.java */
    enum d {
        NOT_LOADED,
        LOADING,
        SUCCESS,
        ERROR
    }

    /* JADX INFO: compiled from: FetchedAppSettingsManager.java */
    public interface e {
        void a();

        void b(l lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject i(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("fields", TextUtils.join(",", new ArrayList(Arrays.asList(f3829b))));
        GraphRequest graphRequestJ = GraphRequest.J(null, str, null);
        graphRequestJ.b0(true);
        graphRequestJ.a0(bundle);
        return graphRequestJ.g().h();
    }

    public static l j(String str) {
        if (str != null) {
            return f3830c.get(str);
        }
        return null;
    }

    public static void k() {
        Context contextE = com.facebook.h.e();
        String strF = com.facebook.h.f();
        if (x.O(strF)) {
            f3831d.set(d.ERROR);
            n();
            return;
        }
        if (f3830c.containsKey(strF)) {
            f3831d.set(d.SUCCESS);
            n();
            return;
        }
        AtomicReference<d> atomicReference = f3831d;
        d dVar = d.NOT_LOADED;
        d dVar2 = d.LOADING;
        if (atomicReference.compareAndSet(dVar, dVar2) || atomicReference.compareAndSet(d.ERROR, dVar2)) {
            com.facebook.h.m().execute(new a(contextE, String.format("com.facebook.internal.APP_SETTINGS.%s", strF), strF));
        } else {
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static l l(String str, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("android_sdk_error_categories");
        g gVarC = jSONArrayOptJSONArray == null ? g.c() : g.b(jSONArrayOptJSONArray);
        int iOptInt = jSONObject.optInt("app_events_feature_bitmask", 0);
        boolean z = (iOptInt & 8) != 0;
        boolean z2 = (iOptInt & 16) != 0;
        boolean z3 = (iOptInt & 32) != 0;
        boolean z4 = (iOptInt & 256) != 0;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("auto_event_mapping_android");
        g = jSONArrayOptJSONArray2;
        if (jSONArrayOptJSONArray2 != null && p.b()) {
            com.facebook.v.r.g.e.b(jSONArrayOptJSONArray2.toString());
        }
        l lVar = new l(jSONObject.optBoolean("supports_implicit_sdk_logging", false), jSONObject.optString("gdpv4_nux_content", BuildConfig.FLAVOR), jSONObject.optBoolean("gdpv4_nux_enabled", false), jSONObject.optInt("app_events_session_timeout", com.facebook.v.t.e.a()), w.g(jSONObject.optLong("seamless_login")), m(jSONObject.optJSONObject("android_dialog_configs")), z, gVarC, jSONObject.optString("smart_login_bookmark_icon_url"), jSONObject.optString("smart_login_menu_icon_url"), z2, z3, jSONArrayOptJSONArray2, jSONObject.optString("sdk_update_message"), z4, jSONObject.optString("aam_rules"), jSONObject.optString("suggested_events_setting"), jSONObject.optString("restrictive_data_filter_params"));
        f3830c.put(str, lVar);
        return lVar;
    }

    private static Map<String, Map<String, l.a>> m(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        HashMap map = new HashMap();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("data")) != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                l.a aVarC = l.a.c(jSONArrayOptJSONArray.optJSONObject(i));
                if (aVarC != null) {
                    String strA = aVarC.a();
                    Map map2 = (Map) map.get(strA);
                    if (map2 == null) {
                        map2 = new HashMap();
                        map.put(strA, map2);
                    }
                    map2.put(aVarC.b(), aVarC);
                }
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void n() {
        d dVar = f3831d.get();
        if (!d.NOT_LOADED.equals(dVar) && !d.LOADING.equals(dVar)) {
            l lVar = f3830c.get(com.facebook.h.f());
            Handler handler = new Handler(Looper.getMainLooper());
            if (d.ERROR.equals(dVar)) {
                while (true) {
                    ConcurrentLinkedQueue<e> concurrentLinkedQueue = f3832e;
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    } else {
                        handler.post(new b(concurrentLinkedQueue.poll()));
                    }
                }
            } else {
                while (true) {
                    ConcurrentLinkedQueue<e> concurrentLinkedQueue2 = f3832e;
                    if (concurrentLinkedQueue2.isEmpty()) {
                        return;
                    } else {
                        handler.post(new c(concurrentLinkedQueue2.poll(), lVar));
                    }
                }
            }
        }
    }

    public static l o(String str, boolean z) {
        if (!z) {
            Map<String, l> map = f3830c;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        JSONObject jSONObjectI = i(str);
        if (jSONObjectI == null) {
            return null;
        }
        l lVarL = l(str, jSONObjectI);
        if (str.equals(com.facebook.h.f())) {
            f3831d.set(d.SUCCESS);
            n();
        }
        return lVarL;
    }
}

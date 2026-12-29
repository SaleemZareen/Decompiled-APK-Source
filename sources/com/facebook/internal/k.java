package com.facebook.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.facebook.GraphRequest;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FetchedAppGateKeepersManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicBoolean f3814a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentLinkedQueue<c> f3815b = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, JSONObject> f3816c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Long f3817d;

    /* JADX INFO: compiled from: FetchedAppGateKeepersManager.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f3818f;
        final /* synthetic */ Context g;
        final /* synthetic */ String h;

        a(String str, Context context, String str2) {
            this.f3818f = str;
            this.g = context;
            this.h = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObjectF = k.f(this.f3818f);
            if (jSONObjectF != null) {
                k.k(this.f3818f, jSONObjectF);
                this.g.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(this.h, jSONObjectF.toString()).apply();
                Long unused = k.f3817d = Long.valueOf(System.currentTimeMillis());
            }
            k.l();
            k.f3814a.set(false);
        }
    }

    /* JADX INFO: compiled from: FetchedAppGateKeepersManager.java */
    static class b implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ c f3819f;

        b(c cVar) {
            this.f3819f = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3819f.a();
        }
    }

    /* JADX INFO: compiled from: FetchedAppGateKeepersManager.java */
    public interface c {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject f(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("platform", "android");
        bundle.putString("sdk_version", com.facebook.h.r());
        bundle.putString("fields", "gatekeepers");
        GraphRequest graphRequestJ = GraphRequest.J(null, String.format("%s/%s", str, "mobile_sdk_gk"), null);
        graphRequestJ.b0(true);
        graphRequestJ.a0(bundle);
        return graphRequestJ.g().h();
    }

    public static boolean g(String str, String str2, boolean z) {
        i();
        if (str2 != null) {
            Map<String, JSONObject> map = f3816c;
            if (map.containsKey(str2)) {
                return map.get(str2).optBoolean(str, z);
            }
        }
        return z;
    }

    private static boolean h(Long l) {
        return l != null && System.currentTimeMillis() - l.longValue() < 3600000;
    }

    static void i() {
        j(null);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017 A[Catch: all -> 0x006e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x0005, B:6:0x000a, B:8:0x0012, B:11:0x0017, B:15:0x002f, B:17:0x0040, B:22:0x004f, B:23:0x0052, B:27:0x005a, B:31:0x0064, B:20:0x0048), top: B:39:0x0005, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:13:0x002d A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:15:0x002f A[Catch: all -> 0x006e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x0005, B:6:0x000a, B:8:0x0012, B:11:0x0017, B:15:0x002f, B:17:0x0040, B:22:0x004f, B:23:0x0052, B:27:0x005a, B:31:0x0064, B:20:0x0048), top: B:39:0x0005, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x004f A[Catch: all -> 0x006e, TryCatch #1 {, blocks: (B:5:0x0005, B:6:0x000a, B:8:0x0012, B:11:0x0017, B:15:0x002f, B:17:0x0040, B:22:0x004f, B:23:0x0052, B:27:0x005a, B:31:0x0064, B:20:0x0048), top: B:39:0x0005, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0058 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:27:0x005a A[Catch: all -> 0x006e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x0005, B:6:0x000a, B:8:0x0012, B:11:0x0017, B:15:0x002f, B:17:0x0040, B:22:0x004f, B:23:0x0052, B:27:0x005a, B:31:0x0064, B:20:0x0048), top: B:39:0x0005, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0062 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:31:0x0064 A[Catch: all -> 0x006e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x0005, B:6:0x000a, B:8:0x0012, B:11:0x0017, B:15:0x002f, B:17:0x0040, B:22:0x004f, B:23:0x0052, B:27:0x005a, B:31:0x0064, B:20:0x0048), top: B:39:0x0005, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0012 A[Catch: all -> 0x006e, TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x0005, B:6:0x000a, B:8:0x0012, B:11:0x0017, B:15:0x002f, B:17:0x0040, B:22:0x004f, B:23:0x0052, B:27:0x005a, B:31:0x0064, B:20:0x0048), top: B:39:0x0005, inners: #0 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:13:0x002d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x0058, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x0062, please report this as an issue */
    static synchronized void j(c cVar) {
        Context contextE;
        String strF;
        String str;
        JSONObject jSONObject;
        String string;
        Executor executorM;
        if (cVar == null) {
            if (h(f3817d)) {
                l();
                return;
            }
            contextE = com.facebook.h.e();
            strF = com.facebook.h.f();
            str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", strF);
            if (contextE == null) {
                return;
            }
            jSONObject = null;
            string = contextE.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).getString(str, null);
            if (!x.O(string)) {
                jSONObject = new JSONObject(string);
                if (jSONObject != null) {
                    k(strF, jSONObject);
                }
            }
            executorM = com.facebook.h.m();
            if (executorM == null) {
                return;
            }
            if (f3814a.compareAndSet(false, true)) {
                executorM.execute(new a(strF, contextE, str));
                return;
            }
            return;
        }
        f3815b.add(cVar);
        if (h(f3817d)) {
            l();
            return;
        }
        contextE = com.facebook.h.e();
        strF = com.facebook.h.f();
        str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", strF);
        if (contextE == null) {
            return;
        }
        jSONObject = null;
        string = contextE.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).getString(str, null);
        if (!x.O(string)) {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e2) {
                x.S("FacebookSDK", e2);
            }
            if (jSONObject != null) {
                k(strF, jSONObject);
            }
        }
        executorM = com.facebook.h.m();
        if (executorM == null) {
            return;
        }
        if (f3814a.compareAndSet(false, true)) {
            return;
        }
        executorM.execute(new a(strF, contextE, str));
        return;
        throw th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized JSONObject k(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        Map<String, JSONObject> map = f3816c;
        jSONObject2 = map.containsKey(str) ? map.get(str) : new JSONObject();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optJSONObject(0) : null;
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optJSONArray("gatekeepers") != null) {
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("gatekeepers");
            for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                try {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i);
                    jSONObject2.put(jSONObject3.getString("key"), jSONObject3.getBoolean("value"));
                } catch (JSONException e2) {
                    x.S("FacebookSDK", e2);
                }
            }
        }
        f3816c.put(str, jSONObject2);
        return jSONObject2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue<c> concurrentLinkedQueue = f3815b;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            c cVarPoll = concurrentLinkedQueue.poll();
            if (cVarPoll != null) {
                handler.post(new b(cVarPoll));
            }
        }
    }

    static JSONObject m(String str, boolean z) {
        if (!z) {
            Map<String, JSONObject> map = f3816c;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        JSONObject jSONObjectF = f(str);
        if (jSONObjectF == null) {
            return null;
        }
        com.facebook.h.e().getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(String.format("com.facebook.internal.APP_GATEKEEPERS.%s", str), jSONObjectF.toString()).apply();
        return k(str, jSONObjectF);
    }
}

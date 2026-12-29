package com.facebook.v.w;

import android.content.SharedPreferences;
import android.view.View;
import com.facebook.h;
import com.facebook.internal.x;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.json.JSONObject;

/* JADX INFO: compiled from: PredictionHistoryManager.java */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SharedPreferences f4222b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, String> f4221a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicBoolean f4223c = new AtomicBoolean(false);

    static void a(String str, String str2) {
        if (!f4223c.get()) {
            c();
        }
        Map<String, String> map = f4221a;
        map.put(str, str2);
        f4222b.edit().putString("SUGGESTED_EVENTS_HISTORY", x.V(map)).apply();
    }

    static String b(View view) {
        JSONObject jSONObject = new JSONObject();
        while (view != null) {
            c.c(view, jSONObject);
            view = com.facebook.v.r.g.f.i(view);
        }
        return x.o0(jSONObject.toString());
    }

    private static void c() {
        AtomicBoolean atomicBoolean = f4223c;
        if (atomicBoolean.get()) {
            return;
        }
        SharedPreferences sharedPreferences = h.e().getSharedPreferences("com.facebook.internal.SUGGESTED_EVENTS_HISTORY", 0);
        f4222b = sharedPreferences;
        f4221a.putAll(x.a(sharedPreferences.getString("SUGGESTED_EVENTS_HISTORY", BuildConfig.FLAVOR)));
        atomicBoolean.set(true);
    }

    static String d(String str) {
        Map<String, String> map = f4221a;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        return null;
    }
}

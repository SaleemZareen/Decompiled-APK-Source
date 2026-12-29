package com.facebook.internal;

import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: ProfileInformationCache.java */
/* JADX INFO: loaded from: classes.dex */
class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap<String, JSONObject> f3865a = new ConcurrentHashMap<>();

    public static JSONObject a(String str) {
        return f3865a.get(str);
    }

    public static void b(String str, JSONObject jSONObject) {
        f3865a.put(str, jSONObject);
    }
}

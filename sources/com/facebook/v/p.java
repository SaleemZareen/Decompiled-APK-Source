package com.facebook.v;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import android.util.Patterns;
import com.facebook.internal.x;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: UserDataStore.java */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4082a = "p";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SharedPreferences f4083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static AtomicBoolean f4084c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ConcurrentHashMap<String, String> f4085d = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ConcurrentHashMap<String, String> f4086e = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: UserDataStore.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f4087f;
        final /* synthetic */ String g;

        a(String str, String str2) {
            this.f4087f = str;
            this.g = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!p.f4084c.get()) {
                p.f();
            }
            p.f4083b.edit().putString(this.f4087f, this.g).apply();
        }
    }

    public static String d() {
        if (!f4084c.get()) {
            f();
        }
        HashMap map = new HashMap();
        map.putAll(f4085d);
        map.putAll(f4086e);
        return x.V(map);
    }

    public static Map<String, String> e() {
        if (!f4084c.get()) {
            f();
        }
        return new HashMap(f4086e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void f() {
        if (f4084c.get()) {
            return;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(com.facebook.h.e());
        f4083b = defaultSharedPreferences;
        String string = defaultSharedPreferences.getString("com.facebook.appevents.UserDataStore.userData", BuildConfig.FLAVOR);
        String string2 = f4083b.getString("com.facebook.appevents.UserDataStore.internalUserData", BuildConfig.FLAVOR);
        f4085d.putAll(x.a(string));
        f4086e.putAll(x.a(string2));
        f4084c.set(true);
    }

    static void g() {
        if (f4084c.get()) {
            return;
        }
        f();
    }

    private static String h(String str, String str2) {
        String lowerCase = str2.trim().toLowerCase();
        if ("em".equals(str)) {
            if (Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                return lowerCase;
            }
            Log.e(f4082a, "Setting email failure: this is not a valid email address");
            return BuildConfig.FLAVOR;
        }
        if ("ph".equals(str)) {
            return lowerCase.replaceAll("[^0-9]", BuildConfig.FLAVOR);
        }
        if (!"ge".equals(str)) {
            return lowerCase;
        }
        String strSubstring = lowerCase.length() > 0 ? lowerCase.substring(0, 1) : BuildConfig.FLAVOR;
        if ("f".equals(strSubstring) || "m".equals(strSubstring)) {
            return strSubstring;
        }
        Log.e(f4082a, "Setting gender failure: the supported value for gender is f or m");
        return BuildConfig.FLAVOR;
    }

    public static void i(List<String> list) {
        if (!f4084c.get()) {
            f();
        }
        for (String str : list) {
            ConcurrentHashMap<String, String> concurrentHashMap = f4086e;
            if (concurrentHashMap.containsKey(str)) {
                concurrentHashMap.remove(str);
            }
        }
        k("com.facebook.appevents.UserDataStore.internalUserData", x.V(f4086e));
    }

    static void j(Map<String, String> map) {
        if (!f4084c.get()) {
            f();
        }
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            String strO0 = x.o0(h(key, map.get(key).trim()));
            ConcurrentHashMap<String, String> concurrentHashMap = f4086e;
            if (concurrentHashMap.containsKey(key)) {
                String str = concurrentHashMap.get(key);
                String[] strArrSplit = str != null ? str.split(",") : new String[0];
                HashSet hashSet = new HashSet(Arrays.asList(strArrSplit));
                if (hashSet.contains(strO0)) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                if (strArrSplit.length == 0) {
                    sb.append(strO0);
                } else if (strArrSplit.length < 5) {
                    sb.append(str);
                    sb.append(",");
                    sb.append(strO0);
                } else {
                    for (int i = 1; i < 5; i++) {
                        sb.append(strArrSplit[i]);
                        sb.append(",");
                    }
                    sb.append(strO0);
                    hashSet.remove(strArrSplit[0]);
                }
                f4086e.put(key, sb.toString());
            } else {
                concurrentHashMap.put(key, strO0);
            }
        }
        k("com.facebook.appevents.UserDataStore.internalUserData", x.V(f4086e));
    }

    private static void k(String str, String str2) {
        com.facebook.h.m().execute(new a(str, str2));
    }
}

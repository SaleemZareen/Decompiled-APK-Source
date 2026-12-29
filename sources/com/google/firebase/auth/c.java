package com.google.firebase.auth;

import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth-interop@@19.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, Object> f7949b;

    public c(String str, Map<String, Object> map) {
        this.f7948a = str;
        this.f7949b = map;
    }

    public Map<String, Object> a() {
        return this.f7949b;
    }

    public String b() {
        Map map = (Map) this.f7949b.get("firebase");
        if (map != null) {
            return (String) map.get("sign_in_provider");
        }
        return null;
    }

    public String c() {
        return this.f7948a;
    }
}

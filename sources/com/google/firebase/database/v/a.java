package com.google.firebase.database.v;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: GAuthToken.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Object> f9052b;

    public a(String str, Map<String, Object> map) {
        this.f9051a = str;
        this.f9052b = map;
    }

    public static a c(String str) {
        if (!str.startsWith("gauth|")) {
            return null;
        }
        try {
            Map<String, Object> mapA = b.a(str.substring(6));
            return new a((String) mapA.get("token"), (Map) mapA.get("auth"));
        } catch (IOException e2) {
            throw new RuntimeException("Failed to parse gauth token", e2);
        }
    }

    public Map<String, Object> a() {
        return this.f9052b;
    }

    public String b() {
        return this.f9051a;
    }
}

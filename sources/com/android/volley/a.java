package com.android.volley;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Cache.java */
/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: com.android.volley.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Cache.java */
    public static class C0110a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f3023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f3024b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f3025c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f3026d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f3027e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f3028f;
        public Map<String, String> g = Collections.emptyMap();
        public List<e> h;

        public boolean a() {
            return this.f3027e < System.currentTimeMillis();
        }

        public boolean b() {
            return this.f3028f < System.currentTimeMillis();
        }
    }

    void a();

    C0110a b(String str);

    void c(String str, C0110a c0110a);
}

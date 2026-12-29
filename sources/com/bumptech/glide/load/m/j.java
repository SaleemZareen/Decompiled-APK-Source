package com.bumptech.glide.load.m;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LazyHeaders.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, List<i>> f3395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Map<String, String> f3396c;

    /* JADX INFO: compiled from: LazyHeaders.java */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f3397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Map<String, List<i>> f3398c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map<String, List<i>> f3399a = f3398c;

        static {
            String strB = b();
            f3397b = strB;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strB)) {
                map.put("User-Agent", Collections.singletonList(new b(strB)));
            }
            f3398c = Collections.unmodifiableMap(map);
        }

        static String b() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i = 0; i < length; i++) {
                char cCharAt = property.charAt(i);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb.append(cCharAt);
                } else {
                    sb.append('?');
                }
            }
            return sb.toString();
        }

        public j a() {
            return new j(this.f3399a);
        }
    }

    /* JADX INFO: compiled from: LazyHeaders.java */
    static final class b implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f3400a;

        b(String str) {
            this.f3400a = str;
        }

        @Override // com.bumptech.glide.load.m.i
        public String a() {
            return this.f3400a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f3400a.equals(((b) obj).f3400a);
            }
            return false;
        }

        public int hashCode() {
            return this.f3400a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f3400a + "'}";
        }
    }

    j(Map<String, List<i>> map) {
        this.f3395b = Collections.unmodifiableMap(map);
    }

    private String b(List<i> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String strA = list.get(i).a();
            if (!TextUtils.isEmpty(strA)) {
                sb.append(strA);
                if (i != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }

    private Map<String, String> c() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<i>> entry : this.f3395b.entrySet()) {
            String strB = b(entry.getValue());
            if (!TextUtils.isEmpty(strB)) {
                map.put(entry.getKey(), strB);
            }
        }
        return map;
    }

    @Override // com.bumptech.glide.load.m.h
    public Map<String, String> a() {
        if (this.f3396c == null) {
            synchronized (this) {
                if (this.f3396c == null) {
                    this.f3396c = Collections.unmodifiableMap(c());
                }
            }
        }
        return this.f3396c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f3395b.equals(((j) obj).f3395b);
        }
        return false;
    }

    public int hashCode() {
        return this.f3395b.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f3395b + '}';
    }
}

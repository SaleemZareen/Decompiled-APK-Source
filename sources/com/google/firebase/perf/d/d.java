package com.google.firebase.perf.d;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes.dex */
public final class d extends t<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f9353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Long, String> f9354b = Collections.unmodifiableMap(new a());

    /* JADX INFO: compiled from: ConfigurationConstants.java */
    class a extends HashMap<Long, String> {
        a() {
            put(461L, "FIREPERF_AUTOPUSH");
            put(462L, "FIREPERF");
            put(675L, "FIREPERF_INTERNAL_LOW");
            put(676L, "FIREPERF_INTERNAL_HIGH");
        }
    }

    private d() {
    }

    public static synchronized d e() {
        if (f9353a == null) {
            f9353a = new d();
        }
        return f9353a;
    }

    protected static String f(long j) {
        return f9354b.get(Long.valueOf(j));
    }

    protected static boolean g(long j) {
        return f9354b.containsKey(Long.valueOf(j));
    }

    @Override // com.google.firebase.perf.d.t
    protected String a() {
        return "com.google.firebase.perf.LogSourceName";
    }

    @Override // com.google.firebase.perf.d.t
    protected String c() {
        return "fpr_log_source";
    }

    protected String d() {
        return com.google.firebase.perf.a.f9341c;
    }
}

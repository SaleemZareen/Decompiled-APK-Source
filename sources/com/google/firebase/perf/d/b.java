package com.google.firebase.perf.d;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends t<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f9351a;

    private b() {
    }

    protected static synchronized b e() {
        if (f9351a == null) {
            f9351a = new b();
        }
        return f9351a;
    }

    @Override // com.google.firebase.perf.d.t
    protected String b() {
        return "firebase_performance_collection_deactivated";
    }

    protected Boolean d() {
        return Boolean.FALSE;
    }
}
